package com.app.booksplus.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.booksplus.ui.components.FolioDivider
import com.app.booksplus.ui.components.ProgressBar
import com.app.booksplus.ui.model.Book
import com.app.booksplus.ui.theme.FolioColors

@Composable
fun ReaderScreen(
    book: Book,
    onBack: () -> Unit
) {
    var barsVisible by remember { mutableStateOf(true) }
    val currentPage = remember { mutableIntStateOf(book.currentPage) }
    val fraction = currentPage.intValue.toFloat() / book.totalPages

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { barsVisible = !barsVisible }
    ) {
        // ── PDF content area ────────────────────────────────────────────────
        // Replace this Box with a real PDF viewer once you add the dependency:
        //   implementation("com.github.barteksc:android-pdf-viewer:3.2.0-beta.1")
        //   or use PdfRenderer from Android framework for API 21+
        PdfViewerPlaceholder(
            book = book,
            modifier = Modifier.fillMaxSize()
        )

        // ── Top bar (animated) ──────────────────────────────────────────────
        AnimatedVisibility(
            visible = barsVisible,
            enter = fadeIn() + slideInVertically(),
            exit  = fadeOut() + slideOutVertically(),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Outlined.ArrowBackIosNew,
                            contentDescription = "Back",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Text(
                        text = book.chapters.lastOrNull { it.startPage <= currentPage.intValue }?.title
                            ?: book.title,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )

                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Outlined.Bookmark,
                            contentDescription = "Bookmark",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Outlined.FormatSize,
                            contentDescription = "Font size",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                FolioDivider()
            }
        }

        // ── Bottom bar (animated) ───────────────────────────────────────────
        AnimatedVisibility(
            visible = barsVisible,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it }),
            exit  = fadeOut() + slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                FolioDivider()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(48.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "p. ${currentPage.intValue}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.width(12.dp))

                    ProgressBar(
                        fraction = fraction,
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(Modifier.width(12.dp))

                    Text(
                        text = "${book.totalPages}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ── PDF viewer placeholder ────────────────────────────────────────────────────
// Swap this out for your real PDF renderer integration.
// Recommended: android-pdf-viewer (PdfView) or Android's PdfRenderer API.

@Composable
fun PdfViewerPlaceholder(book: Book, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFFF5F3ED)), // paper-like tone
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(40.dp)
        ) {
            Text(
                text = "PDF Renderer",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF888780)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Add android-pdf-viewer dependency\nand replace this composable\nwith PdfView or PdfRenderer.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFB4B2A9),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
            // Decorative lines mimicking text
            repeat(8) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(if (it % 3 == 2) 0.6f else 0.95f)
                        .height(8.dp)
                        .background(Color(0xFFD3D1C7), RoundedCornerShape(4.dp))
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
