package com.example.shared.details

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.WebKit.WKWebView
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun RecipeSourceView(
    url: String,
    modifier: Modifier
) {
    UIKitView(factory = {
        val webView = WKWebView()
        val request = NSURLRequest(NSURL(string = url))
        webView.loadRequest(request)
        webView
    },
        modifier = modifier,
        update = { webView ->
            val request = NSURLRequest(NSURL(string = url))
            webView.loadRequest(request)
        },
        properties = UIKitInteropProperties(isInteractive = true, isNativeAccessibilityEnabled = true))
}
