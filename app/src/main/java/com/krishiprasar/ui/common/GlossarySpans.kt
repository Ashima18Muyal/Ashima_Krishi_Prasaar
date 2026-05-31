package com.krishiprasar.ui.common

import android.app.AlertDialog
import android.content.Context
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.TextView
import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.data.repository.SampleData

object GlossarySpans {
    fun apply(textView: TextView, text: String, terms: List<GlossaryTerm> = SampleData.glossary) {
        val spannable = SpannableString(text)
        terms.forEach { term ->
            var start = text.indexOf(term.term, ignoreCase = true)
            while (start >= 0) {
                val end = start + term.term.length
                spannable.setSpan(DefinitionSpan(textView.context, term), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                start = text.indexOf(term.term, startIndex = end, ignoreCase = true)
            }
        }
        textView.text = spannable
        textView.movementMethod = LinkMovementMethod.getInstance()
    }

    private class DefinitionSpan(
        private val context: Context,
        private val term: GlossaryTerm
    ) : ClickableSpan() {
        override fun onClick(widget: View) {
            AlertDialog.Builder(context)
                .setTitle(term.term)
                .setMessage("${term.definition}\n\nHindi: ${term.hindi}")
                .setPositiveButton("Got it", null)
                .show()
        }

        override fun updateDrawState(ds: TextPaint) {
            super.updateDrawState(ds)
            ds.isUnderlineText = true
        }
    }
}
