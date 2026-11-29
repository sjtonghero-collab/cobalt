package com.example.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.R

/**
 * Category/folder keys are persisted identifiers ("All", "Links", "Archive", ...).
 * Never translate the keys themselves - only map them for display.
 */
@Composable
fun folderDisplayLabel(key: String): String = when (key) {
    "All" -> stringResource(R.string.category_all)
    "Links" -> stringResource(R.string.category_links)
    "Images" -> stringResource(R.string.category_images)
    "Videos" -> stringResource(R.string.category_videos)
    "Code" -> stringResource(R.string.category_code)
    "Text", "Notes" -> stringResource(R.string.category_text)
    "Audio" -> stringResource(R.string.category_audio)
    "Movies & Anime" -> stringResource(R.string.category_movies)
    "Archive" -> stringResource(R.string.category_archive)
    else -> key
}

/**
 * Sort keys are persisted identifiers ("Newest", "Oldest", "Title A-Z", "Size").
 */
@Composable
fun sortDisplayLabel(key: String): String = when (key) {
    "Newest" -> stringResource(R.string.sort_newest)
    "Oldest" -> stringResource(R.string.sort_oldest)
    "Title A-Z" -> stringResource(R.string.sort_title)
    "Size" -> stringResource(R.string.sort_size)
    else -> key
}
