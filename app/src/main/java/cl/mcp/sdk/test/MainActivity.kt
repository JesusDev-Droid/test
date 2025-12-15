package cl.mcp.sdk.test

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val webView = WebView(this)
        
        // Enable JavaScript
        webView.settings.javaScriptEnabled = true
        
        // Add JavaScript interface for native bridge
        webView.addJavascriptInterface(WebAppInterface(), "Android")
        
        // Set WebViewClient to handle page navigation
        webView.webViewClient = WebViewClient()
        
        // Load HTML from assets
        webView.loadUrl("file:///android_asset/online_viewer_net.html")
        
        setContentView(webView)
    }
    
    inner class WebAppInterface {
        @JavascriptInterface
        fun onAction(action: String) {
            // Handle JavaScript calls from the HTML
            runOnUiThread {
                when (action) {
                    "continue" -> {
                        // Handle continue action
                        println("Continue action called")
                    }
                    "showModal" -> {
                        // Handle show modal action
                        println("Show modal action called")
                    }
                    else -> {
                        println("Unknown action: $action")
                    }
                }
            }
        }
    }
}