package com.example.bookapp.presentation.library

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus

@Composable
fun LibraryScreen(
    onBookClick: (String) -> Unit,
    viewModel: LibraryViewModel = hiltViewModel()
) {
    val books by viewModel.books.collectAsState()
    val selectedStatus by viewModel.selectedStatus.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Filter chips
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedStatus == null,
                onClick = { viewModel.filterByStatus(null) },
                label = { Text("All") }
            )
            FilterChip(
                selected = selectedStatus == ReadingStatus.TO_READ,
                onClick = { viewModel.filterByStatus(ReadingStatus.TO_READ) },
                label = { Text("To Read") }
            )
            FilterChip(
                selected = selectedStatus == ReadingStatus.READING,
                onClick = { viewModel.filterByStatus(ReadingStatus.READING) },
                label = { Text("Reading") }
            )
            FilterChip(
                selected = selectedStatus == ReadingStatus.FINISHED,
                onClick = { viewModel.filterByStatus(ReadingStatus.FINISHED) },
                label = { Text("Finished") }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (books.isEmpty()) {
            Text("No books in your library yet.")
        } else {
            LazyColumn {
                items(
                    items = books,
                    key = { book -> book.id }
                ) { book ->
                    LibraryBookItem(
                        book = book,
                        onClick = { onBookClick(book.id) },
                        onStatusChange = { newStatus ->
                            viewModel.updateStatus(book.id, newStatus)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LibraryBookItem(
    book: Book,
    onClick: () -> Unit,
    onStatusChange: (ReadingStatus) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            AsyncImage(
                model = book.thumbnailUrl,
                contentDescription = book.title,
                modifier = Modifier
                    .width(70.dp)
                    .height(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = book.authors.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    ReadingStatus.entries.forEach { status ->
                        FilterChip(
                            selected = book.status == status,
                            onClick = { onStatusChange(status) },
                            label = {
                                Text(
                                    text = when (status) {
                                        ReadingStatus.TO_READ -> "To Read"
                                        ReadingStatus.READING -> "Reading"
                                        ReadingStatus.FINISHED -> "Finished"
                                    },
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            modifier = Modifier.padding(end = 4.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }
        }
    }
}