package org.example.project.utils

import androidx.compose.ui.focus.FocusManager

actual fun hideKeyBoard(focusManager: FocusManager) {
    focusManager.clearFocus()
}