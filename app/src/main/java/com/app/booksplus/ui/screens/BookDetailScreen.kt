package com.app.booksplus.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.app.booksplus.ui.components.*
import com.app.booksplus.ui.model.Book
import com.app.booksplus.ui.model.Chapter

@Composable
fun BookDetailScreen(
    book: Book,
    onBack: () -> Unit,
    onRead: () -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            FolioTopBar(
                title = "",
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Outlined.ArrowBackIosNew,
                            contentDescription = "Back",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Outlined.MoreHoriz,
                            contentDescription = "More",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            // Hero section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BookCover(
                        color = book.coverColor,
                        modifier = Modifier.size(width = 90.dp, height = 126.dp),
                        cornerRadius = 8.dp
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = "${book.author} · ${book.year}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetaPill("${book.totalPages} pages")
                        MetaPill(book.genre)
                    }
                }

                FolioDivider()
            }

            // CTA
            item {
                PillButton(
                    text = if (book.isNew) "Start reading" else "Continue — p. ${book.currentPage}",
                    onClick = onRead,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                )
            }

            // Chapters header
            item {
                SectionLabel(
                    text = "Chapters",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                FolioDivider()
            }

            // Chapter rows
            items(book.chapters) { chapter ->
                ChapterRow(chapter = chapter)
                FolioDivider()
            }

            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun ChapterRow(chapter: Chapter) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (chapter.isRead) 1f else 0.45f)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${chapter.index}. ${chapter.title}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = "p. ${chapter.startPage}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
