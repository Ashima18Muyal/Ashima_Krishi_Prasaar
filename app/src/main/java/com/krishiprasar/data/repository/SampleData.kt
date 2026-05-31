package com.krishiprasar.data.repository

import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.data.model.SummaryNote
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object SampleData {
    fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    val news = listOf(
        NewsArticle(
            id = "sample-news-1",
            title = "PM-Kisan verification drive expands to more villages",
            description = "State agriculture departments are using village camps to help eligible farmers complete e-KYC.",
            content = "The latest PM-Kisan verification drive focuses on e-KYC, land record validation and faster benefit transfer. Agriculture students should note how direct benefit transfer, beneficiary targeting and local extension workers connect in scheme delivery.",
            imageUrl = "https://images.unsplash.com/photo-1500382017468-9049fed747ef",
            sourceUrl = "https://pmkisan.gov.in/",
            category = "Government Schemes",
            sourceName = "Sample Desk"
        ),
        NewsArticle(
            id = "sample-news-2",
            title = "Drone-based crop monitoring gains traction in precision farming",
            description = "Agri-tech startups are combining drone imagery with advisory models for pest and nutrient alerts.",
            content = "Drone-based monitoring helps detect stress, pest incidence and moisture variation. It supports precision agriculture by reducing blanket input use and improving field-level decision making.",
            imageUrl = "https://images.unsplash.com/photo-1523741543316-beb7fc7023d8",
            sourceUrl = "https://agricoop.nic.in/",
            category = "Agri-Tech",
            sourceName = "Sample Desk"
        ),
        NewsArticle(
            id = "sample-news-3",
            title = "Rural development fellowships announce new application cycle",
            description = "Aspirants preparing for agriculture and rural sector exams can use fellowships for practical exposure.",
            content = "Rural fellowships build field understanding of livelihoods, farmer producer organizations, watershed management and market linkages. Such programs are relevant for NABARD, ICAR and state agriculture service preparation.",
            imageUrl = "https://images.unsplash.com/photo-1592982537447-7440770cbfc9",
            sourceUrl = "https://www.nabard.org/",
            category = "Jobs & Exams",
            sourceName = "Sample Desk"
        )
    )

    fun quizzes(dateKey: String = todayKey()) = listOf(
        QuizQuestion(
            id = "$dateKey-q1",
            question = "Which process is essential for PM-Kisan benefit verification?",
            options = listOf("e-KYC", "Seed dormancy", "Grafting", "Vernalization"),
            correctIndex = 0,
            explanation = "e-KYC helps confirm eligible beneficiaries for direct benefit transfer.",
            dateKey = dateKey,
            sourceNewsId = "sample-news-1"
        ),
        QuizQuestion(
            id = "$dateKey-q2",
            question = "Drone imagery is most closely linked with which farming approach?",
            options = listOf("Subsistence farming", "Precision agriculture", "Nomadic herding", "Shifting cultivation"),
            correctIndex = 1,
            explanation = "Precision agriculture uses field-level data to optimize input use.",
            dateKey = dateKey,
            sourceNewsId = "sample-news-2"
        ),
        QuizQuestion(
            id = "$dateKey-q3",
            question = "Farmer Producer Organizations are mainly formed to improve:",
            options = listOf("Collective bargaining and market access", "Soil erosion", "Seed dormancy", "Photoperiodism"),
            correctIndex = 0,
            explanation = "FPOs help small farmers aggregate produce, inputs and market power.",
            dateKey = dateKey,
            sourceNewsId = "sample-news-3"
        ),
        QuizQuestion(
            id = "$dateKey-q4",
            question = "Which institution is commonly linked with rural credit and development in India?",
            options = listOf("NABARD", "ISRO", "CBSE", "SAIL"),
            correctIndex = 0,
            explanation = "NABARD supports agriculture credit, rural infrastructure and development finance.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q5",
            question = "What does DBT stand for in government scheme delivery?",
            options = listOf("Direct Benefit Transfer", "Daily Budget Table", "Digital Banking Token", "District Block Training"),
            correctIndex = 0,
            explanation = "Direct Benefit Transfer sends scheme benefits directly to eligible bank accounts.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q6",
            question = "Which data source is useful for detecting crop stress in drone monitoring?",
            options = listOf("Aerial imagery", "Only rainfall records", "Seed labels", "Market receipts"),
            correctIndex = 0,
            explanation = "Aerial imagery can reveal crop stress patterns across a field.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q7",
            question = "The main goal of precision agriculture is to:",
            options = listOf("Apply inputs uniformly everywhere", "Optimize input use based on field variability", "Avoid technology", "Replace all extension workers"),
            correctIndex = 1,
            explanation = "Precision agriculture responds to field variability for better efficiency.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q8",
            question = "Which activity best supports rural livelihood development?",
            options = listOf("Market linkage for producer groups", "Ignoring local skills", "Reducing extension services", "Removing credit access"),
            correctIndex = 0,
            explanation = "Market linkages help producer groups improve income and stability.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q9",
            question = "Why are current affairs useful for agriculture exam aspirants?",
            options = listOf("They connect schemes, technology and policy with static concepts", "They replace the syllabus", "They are only for interviews", "They remove the need for revision"),
            correctIndex = 0,
            explanation = "Agriculture exams often mix static knowledge with schemes and recent developments.",
            dateKey = dateKey
        ),
        QuizQuestion(
            id = "$dateKey-q10",
            question = "Which feature helps students revise daily news quickly?",
            options = listOf("Concise summary notes", "Unsorted links only", "Hidden menus", "Offline-only login"),
            correctIndex = 0,
            explanation = "Summary notes convert news into exam-friendly revision points.",
            dateKey = dateKey
        )
    )

    fun summaries(dateKey: String = todayKey()) = listOf(
        SummaryNote(
            id = "$dateKey-summary",
            title = "Daily Agriculture Brief",
            dateKey = dateKey,
            bullets = listOf(
                "PM-Kisan camps are prioritizing e-KYC and land record validation.",
                "Drone monitoring is becoming useful for pest, moisture and nutrient stress detection.",
                "Rural fellowships can strengthen practical knowledge for agriculture service exams."
            )
        )
    )

    val glossary = listOf(
        GlossaryTerm("g1", "e-KYC", "Electronic Know Your Customer verification used to authenticate a beneficiary digitally.", "इलेक्ट्रॉनिक पहचान सत्यापन", "Government Schemes"),
        GlossaryTerm("g2", "Precision agriculture", "A farming approach that uses data and technology to apply inputs at the right place and time.", "सटीक कृषि", "Agri-Tech"),
        GlossaryTerm("g3", "FPO", "Farmer Producer Organization, a collective of farmers for aggregation, input access and marketing.", "किसान उत्पादक संगठन", "Rural Development"),
        GlossaryTerm("g4", "Direct Benefit Transfer", "A system that transfers welfare benefits directly to beneficiaries' bank accounts.", "प्रत्यक्ष लाभ अंतरण", "Government Schemes")
    )
}
