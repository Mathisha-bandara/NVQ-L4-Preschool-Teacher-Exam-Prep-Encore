package com.encore.nvql4prep.data

data class QuestionPool(
    val id: String,
    val title: String,
    val description: String,
    val pdfAssetPath: String? = null
)

object QuestionPools {

    const val FIRST_POOL_ID = "preschool_social_relationships"
    const val BASIC_MATHEMATICAL_SKILLS_POOL_ID = "basic_mathematical_skills"

    val all = listOf(
        QuestionPool(
            id = FIRST_POOL_ID,
            title = "සමාජ හා චිත්තවේගීය සංවර්ධනය",
            description = "පෙර පාසල් දරුවන්ගේ සමාජ හා චිත්තවේගීය සංවර්ධනය",
            pdfAssetPath = "pdfs/preschool_social_emotional_development.pdf"
        ),
        QuestionPool(
            id = BASIC_MATHEMATICAL_SKILLS_POOL_ID,
            title = "මූලික ගණිත දක්ෂතා",
            description = "මූලික ගණිත දක්ෂතා පිළිබඳ සිංහල බහුවරණ ප්‍රශ්න",
            pdfAssetPath = "pdfs/basic_mathematical_skills.pdf"
        )
    )
}
