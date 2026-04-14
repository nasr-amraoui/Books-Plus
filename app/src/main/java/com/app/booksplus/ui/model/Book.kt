package com.app.booksplus.ui.model

import androidx.compose.ui.graphics.Color
import com.app.booksplus.ui.theme.FolioColors

data class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalPages: Int,
    val currentPage: Int,
    val filePath: String,
    val coverColor: Color,
    val genre: String = "Non-fiction",
    val chapters: List<Chapter> = emptyList()
) {
    val progressFraction: Float
        get() = if (totalPages == 0) 0f else currentPage.toFloat() / totalPages
    val progressPercent: Int
        get() = (progressFraction * 100).toInt()
    val isNew: Boolean
        get() = currentPage <= 1
}

data class Chapter(
    val index: Int,
    val title: String,
    val startPage: Int,
    val isRead: Boolean = false
)

// ── Sample data ───────────────────────────────────────────────────────────────

val SampleBooks = listOf(
    Book(
        id = "1",
        title = "The Design of Everyday Things",
        author = "Don Norman",
        year = 2013,
        totalPages = 368,
        currentPage = 214,
        filePath = "",
        coverColor = FolioColors.CoverPurple,
        genre = "Design",
        chapters = listOf(
            Chapter(1, "The Psychopathology of Everyday Things", 1, true),
            Chapter(2, "The Psychology of Everyday Actions", 51, true),
            Chapter(3, "Knowledge in the Head and in the World", 104, true),
            Chapter(4, "Knowing What to Do", 147, false),
            Chapter(5, "To Err is Human", 199, false),
            Chapter(6, "Design Thinking", 260, false),
        )
    ),
    Book(
        id = "2",
        title = "Thinking, Fast and Slow",
        author = "Daniel Kahneman",
        year = 2011,
        totalPages = 499,
        currentPage = 154,
        filePath = "",
        coverColor = FolioColors.CoverTeal,
        genre = "Psychology",
        chapters = listOf(
            Chapter(1, "The Characters of the Story", 1, true),
            Chapter(2, "Attention and Effort", 35, true),
            Chapter(3, "The Lazy Controller", 51, false),
        )
    ),
    Book(
        id = "3",
        title = "Sapiens",
        author = "Yuval Noah Harari",
        year = 2011,
        totalPages = 443,
        currentPage = 1,
        filePath = "",
        coverColor = FolioColors.CoverCoral,
        genre = "History",
        chapters = listOf(
            Chapter(1, "An Animal of No Significance", 1, false),
            Chapter(2, "The Tree of Knowledge", 21, false),
        )
    )
)
