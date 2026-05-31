package com.krishiprasar.ui.quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.krishiprasar.R
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {
    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!
    private val viewModel: QuizViewModel by viewModels()
    private var questions: List<QuizQuestion> = emptyList()
    private var answered = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.nextButton.setOnClickListener { nextQuestion() }
        binding.analyticsButton.setOnClickListener { findNavController().navigate(R.id.analyticsFragment) }
        viewModel.questions.observe(viewLifecycleOwner) {
            questions = it
            if (it.isNotEmpty()) renderQuestion()
        }
    }

    private fun renderQuestion() {
        val current = questions.getOrNull(viewModel.index) ?: return finishQuiz()
        answered = false
        binding.feedbackText.text = ""
        binding.nextButton.text = if (viewModel.index == questions.lastIndex) "Finish" else "Next"
        binding.quizProgress.max = questions.size
        binding.quizProgress.progress = viewModel.index + 1
        binding.timerText.text = "Question ${viewModel.index + 1} of ${questions.size} - Score ${viewModel.score}"
        binding.questionText.text = current.question
        binding.optionsContainer.removeAllViews()
        current.options.forEachIndexed { optionIndex, option ->
            val optionView = layoutInflater.inflate(R.layout.item_quiz_option, binding.optionsContainer, false) as TextView
            optionView.text = option
            optionView.setOnClickListener { selectOption(optionView, optionIndex, current) }
            binding.optionsContainer.addView(optionView)
        }
    }

    private fun selectOption(selectedView: TextView, optionIndex: Int, question: QuizQuestion) {
        if (answered) return
        answered = true
        val correct = optionIndex == question.correctIndex
        if (correct) viewModel.score += 1
        selectedView.background = ContextCompat.getDrawable(requireContext(), if (correct) R.drawable.bg_option_correct else R.drawable.bg_option_wrong)
        binding.feedbackText.text = if (correct) "Correct. ${question.explanation}" else "Incorrect. ${question.explanation}"
    }

    private fun nextQuestion() {
        if (!answered && questions.isNotEmpty()) {
            Snackbar.make(binding.root, "Choose an option first.", Snackbar.LENGTH_SHORT).show()
            return
        }
        if (viewModel.index >= questions.lastIndex) finishQuiz() else {
            viewModel.index += 1
            renderQuestion()
        }
    }

    private fun finishQuiz() {
        if (questions.isEmpty()) {
            binding.questionText.text = "Preparing today's quiz..."
            return
        }
        viewModel.saveResult(questions.size)
        binding.optionsContainer.removeAllViews()
        binding.questionText.text = "Quiz complete"
        binding.feedbackText.text = "Your score: ${viewModel.score}/${questions.size}"
        binding.nextButton.text = "Restart Quiz"
        binding.nextButton.setOnClickListener {
            viewModel.reset()
            renderQuestion()
            binding.nextButton.setOnClickListener { nextQuestion() }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
