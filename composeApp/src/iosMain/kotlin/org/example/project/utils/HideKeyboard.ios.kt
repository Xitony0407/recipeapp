package org.example.project.utils

import androidx.compose.ui.focus.FocusManager
import platform.UIKit.UIApplication
import platform.UIKit.endEditing

actual fun hideKeyBoard(focusManager: FocusManager) {
    UIApplication.sharedApplication.keyWindow?.endEditing(true)
}