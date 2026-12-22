package com.example.ui

import android.annotation.SuppressLint
import android.os.Build
import android.view.View
import android.view.ViewGroup
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import com.example.model.GameItem

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun GamePlayerScreen(
    game: GameItem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler { onBack() }

    val lifecycleOwner = LocalLifecycleOwner.current
    val context = LocalContext.current

    var isLoading by remember(game.id) { mutableStateOf(true) }
    var webViewInstance by remember(game.id) { mutableStateOf<WebView?>(null) }
    var rendererAttempt by remember(game.id) { mutableIntStateOf(0) }
    var useSoftwareLayer by remember(game.id) { mutableStateOf(false) }
    var hasCrashed by remember(game.id) { mutableStateOf(false) }

    val assetUrl = remember(game.assetFile) {
        "file:///android_asset/games/${game.assetFile.orEmpty()}"
    }

    // Pause/resume only this WebView without touching global pauseTimers().
    DisposableEffect(lifecycleOwner, webViewInstance) {
        val currentWebView = webViewInstance
        if (currentWebView == null) {
            return@DisposableEffect onDispose {}
        }
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> currentWebView.onResume()
                Lifecycle.Event.ON_PAUSE -> currentWebView.onPause()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
        ) {
            Column(modifier = Modifier.statusBarsPadding()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("player_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.player_back_cd),
                            tint = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(game.accent.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = game.icon,
                            contentDescription = null,
                            tint = game.accent,
                            modifier = Modifier.size(18.dp),
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp),
                    ) {
                        Text(
                            text = stringResource(game.titleRes),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = stringResource(game.badgeRes),
                            style = MaterialTheme.typography.labelSmall,
                            color = game.accent,
                            maxLines = 1,
                        )
                    }

                    IconButton(
                        onClick = {
                            if (hasCrashed) {
                                hasCrashed = false
                                isLoading = true
                                rendererAttempt++
                            } else {
                                isLoading = true
                                webViewInstance?.reload()
                            }
                        },
                        modifier = Modifier.testTag("player_restart_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = stringResource(R.string.player_restart_cd),
                            tint = MaterialTheme.colorScheme.secondary,
                        )
                    }
                }

                if (isLoading && !hasCrashed) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.dp),
                        color = game.accent,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .imePadding()
                .background(MaterialTheme.colorScheme.background),
        ) {
            if (hasCrashed) {
                RendererRecoveryCard(
                    onRetry = {
                        hasCrashed = false
                        isLoading = true
                        rendererAttempt++
                    },
                    onBack = onBack,
                    modifier = Modifier.align(Alignment.Center),
                )
            } else {
                key(game.id, rendererAttempt, useSoftwareLayer) {
                    AndroidView(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("game_webview"),
                        factory = { ctx ->
                            WebView(ctx).apply {
                                layoutParams = ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                )
                                setBackgroundColor(
                                    ContextCompat.getColor(context, R.color.arcade_void)
                                )
                                isVerticalScrollBarEnabled = false
                                isHorizontalScrollBarEnabled = false
                                overScrollMode = WebView.OVER_SCROLL_NEVER

                                // Fall back to software layer only after a GPU renderer crash.
                                setLayerType(
                                    if (useSoftwareLayer) View.LAYER_TYPE_SOFTWARE
                                    else View.LAYER_TYPE_HARDWARE,
                                    null,
                                )

                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                    setRendererPriorityPolicy(
                                        WebView.RENDERER_PRIORITY_IMPORTANT,
                                        true,
                                    )
                                }

                                settings.apply {
                                    javaScriptEnabled = true
                                    domStorageEnabled = true
                                    mediaPlaybackRequiresUserGesture = false
                                    allowFileAccess = true
                                    allowContentAccess = false
                                    @Suppress("DEPRECATION")
                                    allowFileAccessFromFileURLs = false
                                    @Suppress("DEPRECATION")
                                    allowUniversalAccessFromFileURLs = false
                                    loadWithOverviewMode = true
                                    useWideViewPort = true
                                    setSupportZoom(false)
                                    builtInZoomControls = false
                                    displayZoomControls = false
                                    cacheMode = WebSettings.LOAD_DEFAULT
                                    mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                                }

                                webChromeClient = WebChromeClient()
                                webViewClient = object : WebViewClient() {
                                    override fun shouldOverrideUrlLoading(
                                        view: WebView?,
                                        request: WebResourceRequest?,
                                    ): Boolean {
                                        val uri = request?.url?.toString().orEmpty()
                                        // Keep navigation strictly inside local bundled game assets.
                                        return !uri.startsWith("file:///android_asset/games/")
                                    }

                                    override fun onPageFinished(view: WebView?, url: String?) {
                                        super.onPageFinished(view, url)
                                        if (url != "about:blank") {
                                            isLoading = false
                                        }
                                    }

                                    override fun onRenderProcessGone(
                                        view: WebView?,
                                        detail: RenderProcessGoneDetail?,
                                    ): Boolean {
                                        // Detach and dispose the dead WebView safely so the app stays alive.
                                        if (webViewInstance === view) {
                                            webViewInstance = null
                                        }
                                        view?.let { destroyWebViewSafely(it, rendererAlive = false) }

                                        if (!useSoftwareLayer) {
                                            // Retry automatically once with software rendering.
                                            useSoftwareLayer = true
                                            isLoading = true
                                            rendererAttempt++
                                        } else {
                                            isLoading = false
                                            hasCrashed = true
                                        }
                                        return true
                                    }
                                }

                                webViewInstance = this
                                loadUrl(assetUrl)
                            }
                        },
                        onRelease = { view ->
                            if (webViewInstance === view) {
                                webViewInstance = null
                            }
                            destroyWebViewSafely(view, rendererAlive = true)
                        },
                    )
                }
            }
        }
    }
}

private const val TAG_WEBVIEW_DESTROYED = "webview_destroyed"

private fun destroyWebViewSafely(webView: WebView, rendererAlive: Boolean) {
    if (webView.tag == TAG_WEBVIEW_DESTROYED) return
    webView.tag = TAG_WEBVIEW_DESTROYED
    try {
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.stopLoading()
        webView.webChromeClient = null
        webView.webViewClient = WebViewClient()
        webView.onPause()
        if (rendererAlive) {
            webView.loadUrl("about:blank")
            webView.clearHistory()
        }
        webView.removeAllViews()
        webView.destroy()
    } catch (_: Throwable) {
        // Ignore teardown exceptions if the renderer process already exited.
    }
}

@Composable
private fun RendererRecoveryCard(
    onRetry: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Warning,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(38.dp),
            )
            Text(
                text = stringResource(R.string.player_error_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(R.string.player_error_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("player_error_back_button"),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text(text = stringResource(R.string.player_back_hub))
                }
                Button(
                    onClick = onRetry,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("player_error_retry_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                ) {
                    Text(text = stringResource(R.string.player_retry))
                }
            }
        }
    }
}
