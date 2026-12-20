package com.aurora.browser

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import android.app.DownloadManager
import android.content.SharedPreferences
import android.os.Environment
import android.view.ViewGroup
import android.webkit.URLUtil
import android.widget.FrameLayout
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Circle
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import org.json.JSONArray
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Slider
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.NorthWest
import androidx.compose.material.icons.rounded.DragHandle
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CompletableDeferred
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Edit
import kotlin.math.roundToInt
import kotlin.math.sin
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.app.PendingIntent
import android.content.ComponentName
import android.widget.RemoteViews
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.common.BitMatrix
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.material.icons.rounded.Screenshot
import androidx.compose.material.icons.rounded.AutoDelete
import androidx.compose.material.icons.rounded.QrCode2
import android.webkit.WebResourceResponse
import java.io.ByteArrayInputStream
import java.util.concurrent.atomic.AtomicReference
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.ui.graphics.toArgb
import kotlin.math.cos
import androidx.compose.foundation.Canvas
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import android.view.MotionEvent
import androidx.compose.material.icons.rounded.Language
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.material3.FilledTonalButton
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.layout.ContentScale
import android.app.KeyguardManager
import android.os.SystemClock
import androidx.compose.animation.SizeTransform
import androidx.webkit.ProfileStore
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.animation.animateContentSize
import android.webkit.JavascriptInterface
import android.os.Handler
import android.os.Looper
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.activity.result.PickVisualMediaRequest
import androidx.compose.animation.core.animateIntOffsetAsState
import java.io.File
import java.io.ByteArrayOutputStream
import android.graphics.BitmapFactory
import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.round
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onPlaced
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.key
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.composed
import androidx.compose.foundation.Image
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import android.content.ContextWrapper
import android.app.Activity
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material.icons.outlined.Settings as OSettings
import androidx.compose.material.icons.outlined.History as OHistory
import androidx.compose.material.icons.outlined.Bookmarks as OBookmarks
import androidx.compose.material.icons.outlined.FileDownload as OFileDownload
import androidx.compose.material.icons.outlined.AccountBalanceWallet as OWallet
import androidx.compose.material.icons.outlined.Key as OKey
import androidx.compose.material.icons.outlined.VisibilityOff as OVisibilityOff
import androidx.compose.material.icons.outlined.AddBox as OAddBox
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.Thunderstorm
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Umbrella
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.Dehaze
import androidx.compose.material.icons.rounded.CloudQueue
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.FilterChip
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyColumn
import android.net.NetworkCapabilities
import android.net.Network
import android.net.ConnectivityManager
import androidx.compose.material.icons.rounded.Translate
import org.json.JSONTokener
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.languageid.LanguageIdentification
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.AspectRatio
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Texture
import androidx.compose.material.icons.rounded.BatteryFull
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Image as RImage
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.FolderZip
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Menu
import android.content.ClipboardManager
import android.content.ClipData
import android.text.format.Formatter
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.SideEffect
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Checkbox
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.Density
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.window.PopupProperties
import androidx.compose.ui.window.Popup
import androidx.compose.animation.core.MutableTransitionState
import java.util.Date
import java.text.SimpleDateFormat
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.rounded.History
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.webkit.CookieManager
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.PermissionRequest
import android.webkit.GeolocationPermissions
import android.provider.MediaStore
import androidx.core.content.FileProvider
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Folder
import android.webkit.WebResourceRequest
import android.webkit.WebStorage
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility as AnimVis
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.DesktopWindows
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Pause
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.GppMaybe
import androidx.compose.material.icons.rounded.AddHome
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.delay
import java.util.Calendar

private const val DESKTOP_UA =
    "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) " +
        "Chrome/124.0.0.0 Safari/537.36"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        runCatching { WebView.enableSlowWholeDocumentDraw() }
        val startUrl = intent?.data?.toString()?.takeIf { UrlSafety.isWebUrl(it) }
        if (intent?.getBooleanExtra("sivo_search", false) == true) Launch.search = true
        val prefs = getSharedPreferences("aurora", Context.MODE_PRIVATE)
        AutoClear.init(prefs)
        if (savedInstanceState == null) AutoClear.run(applicationContext)
        ThemeSettings.init(prefs)
        PaletteSettings.init(prefs)
        Security.init(prefs)
        PageTranslator.init(prefs)
        Extras.init(prefs)
        Accounts.init(prefs)
        Accounts.attach(applicationContext)
        Srv.init(prefs)
        Avatar.init(prefs)
        AppLock.init(prefs)
        if (AppLock.secure) window.setFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE, android.view.WindowManager.LayoutParams.FLAG_SECURE)
        VpnWatch.init(prefs)
        VpnWatch.start(applicationContext)
        AdBlock.init(prefs)
        setContent {
            var accent by remember {
                mutableIntStateOf(
                    prefs.getInt("accent", if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) -1 else 265)
                )
            }
            val haptics = remember { Haptics(applicationContext, prefs.getBoolean("haptics", true)) }
            CompositionLocalProvider(LocalHaptics provides haptics) {
                AuroraTheme(accent) {
                    BrowserApp(startUrl, accent) {
                        accent = it
                        prefs.edit().putInt("accent", it).apply()
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra("sivo_search", false)) Launch.search = true
        else intent.data?.toString()?.takeIf { UrlSafety.isWebUrl(it) }?.let { Launch.url = it }
    }

    override fun onStart() {
        super.onStart()
        AppLock.onStart()
    }

    override fun onStop() {
        super.onStop()
        AppLock.onStop()
        Accounts.saveAsync(applicationContext)
    }

    override fun onDestroy() {
        if (isFinishing) AutoClear.run(applicationContext)
        super.onDestroy()
    }
}

/* ───────────────────────── Theme (Material You) ───────────────────────── */

private const val CUSTOM_BASE = 1_000_000_000

/** hue: 0..360 — оттенок, −1 — из обоев, −2 — белый, −3 — тёмный, ≥ CUSTOM_BASE — свой цвет. */
private class Accent(val name: String, val hue: Int, val shape: Int, val color: Color? = null)

/** Шесть цветов, у каждого своя «пиксельная» форма. */
private val ACCENTS = listOf(
    Accent("Синий", 215, 0), Accent("Фиолетовый", 265, 1), Accent("Розовый", 330, 2),
    Accent("Оранжевый", 22, 3), Accent("Зелёный", 95, 4), Accent("Бирюзовый", 163, 5),
    Accent("Белый", -2, 6, Color(0xFFF2F2F2)), Accent("Тёмный", -3, 7, Color(0xFF1F1F1F))
)

/* ── Формы как в Google Pixel: цветок, клевер, солнышко, клякса, ромб, круг ── */

/** Фигура, которую можно описать массивом точек (x, y подряд). Нужна для плавного перетекания одной формы в другую. */
private interface Pts {
    fun pts(size: Size): FloatArray
}

private fun outlineOfPts(a: FloatArray): Outline {
    val path = Path()
    for (i in 0 until a.size / 2) {
        if (i == 0) path.moveTo(a[0], a[1]) else path.lineTo(a[2 * i], a[2 * i + 1])
    }
    path.close()
    return Outline.Generic(path)
}

private class PolarShape(private val lobes: Int, private val amp: Float, private val spin: Float = -90f) : Shape, Pts {
    override fun pts(size: Size): FloatArray {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val base = minOf(size.width, size.height) / 2f / (1f + kotlin.math.abs(amp))
        val rot = Math.toRadians(spin.toDouble())
        val steps = 180
        val a = FloatArray((steps + 1) * 2)
        for (i in 0..steps) {
            val t = i * 2.0 * Math.PI / steps
            val r = base * (1.0 + amp * Math.cos(lobes * t))
            a[2 * i] = cx + (r * Math.cos(t + rot)).toFloat()
            a[2 * i + 1] = cy + (r * Math.sin(t + rot)).toFloat()
        }
        return a
    }

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline =
        outlineOfPts(pts(size))
}

private class SquircleShape(private val power: Float, private val spin: Float) : Shape, Pts {
    override fun pts(size: Size): FloatArray {
        val steps = 180
        val rot = Math.toRadians(spin.toDouble())
        val xs = DoubleArray(steps + 1)
        val ys = DoubleArray(steps + 1)
        var ext = 0.0
        for (i in 0..steps) {
            val t = i * 2.0 * Math.PI / steps
            val c = Math.cos(t)
            val sn = Math.sin(t)
            val r = Math.pow(
                Math.pow(kotlin.math.abs(c), power.toDouble()) + Math.pow(kotlin.math.abs(sn), power.toDouble()),
                -1.0 / power
            )
            val x = r * c
            val y = r * sn
            xs[i] = x * Math.cos(rot) - y * Math.sin(rot)
            ys[i] = x * Math.sin(rot) + y * Math.cos(rot)
            ext = maxOf(ext, kotlin.math.abs(xs[i]), kotlin.math.abs(ys[i]))
        }
        val k = minOf(size.width, size.height) / 2.0 / ext
        val a = FloatArray((steps + 1) * 2)
        for (i in 0..steps) {
            a[2 * i] = (size.width / 2.0 + xs[i] * k).toFloat()
            a[2 * i + 1] = (size.height / 2.0 + ys[i] * k).toFloat()
        }
        return a
    }

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline =
        outlineOfPts(pts(size))
}

/** Плавно перетекает из формы a в форму b (t от 0 до 1, можно с «пружиной» за пределы). */
private class MorphShape(private val a: Pts, private val b: Pts, private val t: Float) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val p = a.pts(size)
        val q = b.pts(size)
        val r = FloatArray(p.size)
        for (i in p.indices) r[i] = p[i] + (q[i] - p[i]) * t
        return outlineOfPts(r)
    }
}

/** calm = 0..1: форма плавно «успокаивается» в круг (когда цвет выбран). */
private fun pixelShape(i: Int, calm: Float = 0f): Shape {
    val k = 1f - calm.coerceIn(0f, 1f)
    return when (((i % 8) + 8) % 8) {
        0 -> PolarShape(6, 0.075f * k)
        1 -> PolarShape(4, 0.26f * k)
        2 -> PolarShape(12, 0.05f * k)
        3 -> PolarShape(5, 0.11f * k)
        4 -> SquircleShape(2f + 0.8f * k, 45f * k)
        5 -> CircleShape
        7 -> PolarShape(3, 0.20f * k)
        else -> PolarShape(8, 0.06f * k)
    }
}

private fun hsl(h: Float, s: Float, l: Float): Color {
    val hh = ((h % 360f) + 360f) % 360f
    val c = (1f - kotlin.math.abs(2f * l - 1f)) * s
    val x = c * (1f - kotlin.math.abs((hh / 60f) % 2f - 1f))
    val m = l - c / 2f
    val (r, g, b) = when {
        hh < 60f -> Triple(c, x, 0f)
        hh < 120f -> Triple(x, c, 0f)
        hh < 180f -> Triple(0f, c, x)
        hh < 240f -> Triple(0f, x, c)
        hh < 300f -> Triple(x, 0f, c)
        else -> Triple(c, 0f, x)
    }
    return Color(r + m, g + m, b + m)
}

private fun accentScheme(hue: Int, dark: Boolean, sat: Float = 1f, multi: Boolean = true): ColorScheme {
    val h = hue.toFloat()
    // Разноцветная палитра: третичный цвет сдвинут на 60° (жёлтый внутри розового). Однотонная: оттенки рядом.
    val t = h + (if (multi) 60f else 12f)
    fun hs(hh: Float, s: Float, l: Float) = hsl(hh, (s * sat).coerceIn(0f, 1f), l)
    return if (dark) darkColorScheme(
        primary = hs(h, 0.75f, 0.80f), onPrimary = hs(h, 0.70f, 0.20f),
        primaryContainer = hs(h, 0.50f, 0.30f), onPrimaryContainer = hs(h, 0.85f, 0.90f),
        secondary = hs(h, 0.30f, 0.80f), onSecondary = hs(h, 0.30f, 0.20f),
        secondaryContainer = hs(h, 0.20f, 0.28f), onSecondaryContainer = hs(h, 0.30f, 0.90f),
        tertiary = hs(t, 0.65f, 0.82f), onTertiary = hs(t, 0.60f, 0.20f),
        tertiaryContainer = hs(t, 0.35f, 0.30f), onTertiaryContainer = hs(t, 0.80f, 0.90f),
        background = hs(h, 0.14f, 0.08f), onBackground = hs(h, 0.10f, 0.90f),
        surface = hs(h, 0.14f, 0.08f), onSurface = hs(h, 0.10f, 0.90f),
        surfaceVariant = hs(h, 0.10f, 0.24f), onSurfaceVariant = hs(h, 0.12f, 0.76f),
        surfaceContainerLow = hs(h, 0.12f, 0.11f), surfaceContainer = hs(h, 0.12f, 0.14f),
        surfaceContainerHigh = hs(h, 0.11f, 0.18f), surfaceContainerHighest = hs(h, 0.10f, 0.22f),
        outline = hs(h, 0.08f, 0.60f)
    ) else lightColorScheme(
        primary = hs(h, 0.50f, 0.40f), onPrimary = Color.White,
        primaryContainer = hs(h, 0.80f, 0.90f), onPrimaryContainer = hs(h, 0.85f, 0.12f),
        secondary = hs(h, 0.28f, 0.40f), onSecondary = Color.White,
        secondaryContainer = hs(h, 0.35f, 0.90f), onSecondaryContainer = hs(h, 0.35f, 0.12f),
        tertiary = hs(t, 0.40f, 0.40f), onTertiary = Color.White,
        tertiaryContainer = hs(t, 0.75f, 0.91f), onTertiaryContainer = hs(t, 0.75f, 0.12f),
        background = hs(h, 0.40f, 0.98f), onBackground = hs(h, 0.15f, 0.10f),
        surface = hs(h, 0.40f, 0.98f), onSurface = hs(h, 0.15f, 0.10f),
        surfaceVariant = hs(h, 0.25f, 0.90f), onSurfaceVariant = hs(h, 0.12f, 0.30f),
        surfaceContainerLow = hs(h, 0.35f, 0.96f), surfaceContainer = hs(h, 0.30f, 0.94f),
        surfaceContainerHigh = hs(h, 0.25f, 0.92f), surfaceContainerHighest = hs(h, 0.22f, 0.90f),
        outline = hs(h, 0.08f, 0.46f)
    )
}

private fun neutralScheme(white: Boolean, dark: Boolean): ColorScheme {
    fun g(v: Int) = Color(v / 255f, v / 255f, v / 255f)
    return if (dark) {
        if (white) darkColorScheme(
            primary = g(255), onPrimary = g(27),
            primaryContainer = g(237), onPrimaryContainer = g(27),
            secondary = g(214), onSecondary = g(27),
            secondaryContainer = g(214), onSecondaryContainer = g(27),
            tertiary = g(230), onTertiary = g(27),
            tertiaryContainer = g(189), onTertiaryContainer = g(27),
            background = g(18), onBackground = g(236), surface = g(18), onSurface = g(236),
            surfaceVariant = g(42), onSurfaceVariant = g(200),
            surfaceContainerLow = g(23), surfaceContainer = g(28),
            surfaceContainerHigh = g(36), surfaceContainerHighest = g(46),
            outline = g(138)
        ) else darkColorScheme(
            primary = g(110), onPrimary = g(255),
            primaryContainer = g(46), onPrimaryContainer = g(245),
            secondary = g(150), onSecondary = g(0),
            secondaryContainer = g(38), onSecondaryContainer = g(235),
            tertiary = g(170), onTertiary = g(0),
            tertiaryContainer = g(54), onTertiaryContainer = g(245),
            background = g(0), onBackground = g(236), surface = g(0), onSurface = g(236),
            surfaceVariant = g(30), onSurfaceVariant = g(190),
            surfaceContainerLow = g(10), surfaceContainer = g(16),
            surfaceContainerHigh = g(24), surfaceContainerHighest = g(34),
            outline = g(120)
        )
    } else {
        if (white) lightColorScheme(
            primary = g(58), onPrimary = g(255),
            primaryContainer = g(255), onPrimaryContainer = g(27),
            secondary = g(90), onSecondary = g(255),
            secondaryContainer = g(238), onSecondaryContainer = g(27),
            tertiary = g(110), onTertiary = g(255),
            tertiaryContainer = g(246), onTertiaryContainer = g(27),
            background = g(246), onBackground = g(27), surface = g(246), onSurface = g(27),
            surfaceVariant = g(232), onSurfaceVariant = g(70),
            surfaceContainerLow = g(250), surfaceContainer = g(255),
            surfaceContainerHigh = g(255), surfaceContainerHighest = g(240),
            outline = g(120)
        ) else lightColorScheme(
            primary = g(17), onPrimary = g(255),
            primaryContainer = g(43), onPrimaryContainer = g(245),
            secondary = g(58), onSecondary = g(255),
            secondaryContainer = g(58), onSecondaryContainer = g(245),
            tertiary = g(80), onTertiary = g(255),
            tertiaryContainer = g(74), onTertiaryContainer = g(245),
            background = g(250), onBackground = g(27), surface = g(250), onSurface = g(27),
            surfaceVariant = g(232), onSurfaceVariant = g(70),
            surfaceContainerLow = g(244), surfaceContainer = g(238),
            surfaceContainerHigh = g(232), surfaceContainerHighest = g(224),
            outline = g(120)
        )
    }
}

private fun customScheme(rgb: Int, dark: Boolean, multi: Boolean = true): ColorScheme {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(0xFF000000.toInt() or rgb, hsv)
    val sat = if (hsv[1] < 0.08f) 0f else (hsv[1] / 0.6f).coerceIn(0.35f, 1.6f)
    return accentScheme(hsv[0].toInt(), dark, sat, multi)
}

/** Цвета плиток и значков: все оттенки берутся из выбранного акцента. */
private fun accentTone(cs: ColorScheme, i: Int): Pair<Color, Color> =
    if (PaletteSettings.multi) when (((i % 3) + 3) % 3) {
        0 -> cs.primaryContainer to cs.onPrimaryContainer
        1 -> cs.secondaryContainer to cs.onSecondaryContainer
        else -> cs.tertiaryContainer to cs.onTertiaryContainer
    } else when (((i % 3) + 3) % 3) {
        0 -> cs.primaryContainer to cs.onPrimaryContainer
        1 -> lerp(cs.primaryContainer, cs.primary, 0.30f) to cs.onPrimaryContainer
        else -> lerp(cs.primaryContainer, cs.secondaryContainer, 0.55f) to cs.onPrimaryContainer
    }

/** Палитра: true — разноцветная (основной, вторичный, третичный), false — однотонная. */
private object PaletteSettings {
    private var prefs: SharedPreferences? = null
    var multi by mutableStateOf(true)

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        multi = p.getBoolean("palette_multi", true)
    }

    fun choose(m: Boolean) {
        multi = m
        prefs?.edit()?.putBoolean("palette_multi", m)?.apply()
    }
}

/** Сдвиг форм интерфейса: у каждого акцента свой набор форм. Фиксированные формы только у кружков выбора цвета. */
private val LocalShapeShift = staticCompositionLocalOf { 0 }

private fun shapeShiftFor(accent: Int): Int = when {
    accent >= CUSTOM_BASE -> ((accent - CUSTOM_BASE) % 7) + 1
    else -> {
        val i = ACCENTS.indexOfFirst { it.hue == accent }
        if (i >= 0) (i * 3) % 8 else 3
    }
}

@Composable
private fun uiShape(i: Int, calm: Float = 0f): Shape = pixelShape(i + LocalShapeShift.current, calm)

@Composable
private fun anim(c: Color): Color = animateColorAsState(c, tween(550), label = "accent").value

@Composable
private fun ColorScheme.animated(): ColorScheme = copy(
    primary = anim(primary), onPrimary = anim(onPrimary),
    primaryContainer = anim(primaryContainer), onPrimaryContainer = anim(onPrimaryContainer),
    secondary = anim(secondary), secondaryContainer = anim(secondaryContainer),
    onSecondaryContainer = anim(onSecondaryContainer),
    tertiary = anim(tertiary), tertiaryContainer = anim(tertiaryContainer),
    onTertiaryContainer = anim(onTertiaryContainer),
    background = anim(background), surface = anim(surface),
    onSurface = anim(onSurface), onSurfaceVariant = anim(onSurfaceVariant),
    surfaceContainerLow = anim(surfaceContainerLow), surfaceContainer = anim(surfaceContainer),
    surfaceContainerHigh = anim(surfaceContainerHigh)
)

/** accent: -1 = цвета из обоев (Material You), иначе оттенок 0..360. */
/** 0 — как в системе, 1 — светлая, 2 — тёмная. */
private object ThemeSettings {
    private var prefs: SharedPreferences? = null
    var mode by mutableIntStateOf(0)

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        mode = p.getInt("theme_mode", 0)
    }

    fun choose(m: Int) {
        mode = m
        prefs?.edit()?.putInt("theme_mode", m)?.apply()
    }
}

private val LocalDark = staticCompositionLocalOf { false }

private fun findActivity(c: Context): Activity? {
    var ctx: Context? = c
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

@Composable
fun AuroraTheme(accent: Int, content: @Composable () -> Unit) {
    val sys = isSystemInDarkTheme()
    val incog = Incognito.active
    val dark = incog || when (ThemeSettings.mode) {
        1 -> false
        2 -> true
        else -> sys
    }
    val ctx = LocalContext.current
    val multi = PaletteSettings.multi
    val target = when {
        incog -> accentScheme(272, true, sat = 0.32f, multi = false)
        accent == -1 && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        accent == -2 -> neutralScheme(true, dark)
        accent == -3 -> neutralScheme(false, dark)
        accent >= CUSTOM_BASE -> customScheme(accent - CUSTOM_BASE, dark, multi)
        else -> accentScheme(if (accent < 0) 265 else accent, dark, multi = multi)
    }
    val scheme = target.animated()
    val view = LocalView.current
    SideEffect {
        val window = findActivity(view.context)?.window
        if (window != null) {
            val c = WindowCompat.getInsetsController(window, window.decorView)
            c.isAppearanceLightStatusBars = !dark
            c.isAppearanceLightNavigationBars = !dark
        }
    }
    CompositionLocalProvider(
        LocalDark provides dark,
        LocalShapeShift provides shapeShiftFor(accent),
        LocalContentColor provides scheme.onSurface
    ) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}

/* ───────────────────────────── Browser root ───────────────────────────── */

private fun isSearchQuery(t: String): Boolean =
    !(t.startsWith("http://") || t.startsWith("https://")) && !(t.contains(".") && !t.contains(" "))

private fun resolveInput(input: String): String {
    val t = input.trim()
    return when {
        t.startsWith("http://") || t.startsWith("https://") -> t
        t.contains(".") && !t.contains(" ") -> "https://$t"
        else -> "https://www.google.com/search?q=" + Uri.encode(t)
    }
}

private fun hostOf(url: String): String =
    runCatching { Uri.parse(url).host?.removePrefix("www.") }.getOrNull()
        ?.takeIf { it.isNotEmpty() } ?: url

/* ───────────────────────────── Вкладки и закладки ───────────────────────────── */

private class BrowserTab(val webView: WebView, val incognito: Boolean = false) {
    var url by mutableStateOf("")
    var title by mutableStateOf("")
    var loading by mutableStateOf(false)
    var progress by mutableIntStateOf(0)
    var canBack by mutableStateOf(false)
    var canForward by mutableStateOf(false)
    var isHome by mutableStateOf(true)
    var desktop by mutableStateOf(false)
    var findActive by mutableIntStateOf(0)
    var findTotal by mutableIntStateOf(0)
    var reader by mutableStateOf(false)
    var blocked by mutableIntStateOf(0)
    var group by mutableIntStateOf(0)
    /** Сайты, с которых страница реально загрузила ресурсы (без заблокированных). */
    val reqHosts: MutableSet<String> = java.util.concurrent.ConcurrentHashMap.newKeySet()

    /** Перевод: 0 ничего, 1 предложение, 2 идёт перевод, 3 готово. */
    var trState by mutableIntStateOf(0)
    var trDone by mutableStateOf(false)
    var trMsg by mutableStateOf("")
    var trSrc: String = ""
    var trGen: Int = 0
    var trChecked: String = ""
}

private data class Bookmark(val title: String, val url: String)

private fun loadBookmarks(prefs: SharedPreferences): List<Bookmark> = runCatching {
    val arr = JSONArray(prefs.getString("bookmarks", "[]"))
    List(arr.length()) { i ->
        val o = arr.getJSONObject(i)
        Bookmark(o.getString("t"), o.getString("u"))
    }
}.getOrDefault(emptyList())

private fun saveBookmarks(prefs: SharedPreferences, list: List<Bookmark>) {
    val arr = JSONArray()
    list.forEach { arr.put(JSONObject().put("t", it.title).put("u", it.url)) }
    prefs.edit().putString("bookmarks", arr.toString()).apply()
}

private data class HistoryItem(val title: String, val url: String, val time: Long)

private fun loadHistory(prefs: SharedPreferences, key: String): List<HistoryItem> = runCatching {
    val arr = JSONArray(prefs.getString(key, "[]"))
    List(arr.length()) { i ->
        val o = arr.getJSONObject(i)
        HistoryItem(o.getString("t"), o.getString("u"), o.getLong("d"))
    }
}.getOrDefault(emptyList())

private fun saveHistory(prefs: SharedPreferences, key: String, list: List<HistoryItem>) {
    val arr = JSONArray()
    list.forEach { arr.put(JSONObject().put("t", it.title).put("u", it.url).put("d", it.time)) }
    prefs.edit().putString(key, arr.toString()).apply()
}

/** История сайтов и поисковых запросов. Хранится только на устройстве. */
private object HistoryStore {
    private var prefs: SharedPreferences? = null
    val visits = mutableStateListOf<HistoryItem>()
    val searches = mutableStateListOf<HistoryItem>()
    var enabled by mutableStateOf(true)
        private set

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        enabled = p.getBoolean("history_on", true)
        visits.addAll(loadHistory(p, "h_visits"))
        searches.addAll(loadHistory(p, "h_search"))
    }

    private fun persist() {
        val p = prefs ?: return
        saveHistory(p, "h_visits", visits)
        saveHistory(p, "h_search", searches)
    }

    fun updateEnabled(on: Boolean) {
        enabled = on
        prefs?.edit()?.putBoolean("history_on", on)?.apply()
    }

    fun addVisit(title: String, url: String) {
        if (!enabled) return
        if (!(url.startsWith("http://") || url.startsWith("https://"))) return
        val now = System.currentTimeMillis()
        val first = visits.firstOrNull()
        if (first != null && first.url == url) {
            visits[0] = first.copy(title = title.ifBlank { first.title }, time = now)
        } else {
            visits.add(0, HistoryItem(title.ifBlank { hostOf(url) }, url, now))
            while (visits.size > 300) visits.removeAt(visits.lastIndex)
        }
        persist()
    }

    fun addSearch(query: String) {
        if (!enabled) return
        val t = query.trim()
        if (t.isEmpty()) return
        searches.removeAll { it.title.equals(t, ignoreCase = true) }
        searches.add(0, HistoryItem(t, "", System.currentTimeMillis()))
        while (searches.size > 100) searches.removeAt(searches.lastIndex)
        persist()
    }

    fun remove(item: HistoryItem, isSearch: Boolean) {
        (if (isSearch) searches else visits).remove(item)
        persist()
    }

    fun clear(isSearch: Boolean) {
        (if (isSearch) searches else visits).clear()
        persist()
    }
}

/* ───────────────────────────── Пароли ───────────────────────────── */

/** Шифрование паролей: ключ AES-256 лежит в Android Keystore и не покидает устройство. */
private object Vault {
    private const val ALIAS = "aurora_pw_key"

    private fun key(): javax.crypto.SecretKey {
        val ks = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (ks.getKey(ALIAS, null) as? javax.crypto.SecretKey)?.let { return it }
        val gen = javax.crypto.KeyGenerator.getInstance(
            android.security.keystore.KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore"
        )
        gen.init(
            android.security.keystore.KeyGenParameterSpec.Builder(
                ALIAS,
                android.security.keystore.KeyProperties.PURPOSE_ENCRYPT or
                    android.security.keystore.KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(android.security.keystore.KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build()
        )
        return gen.generateKey()
    }

    fun encrypt(plain: String): String? = runCatching {
        val c = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding")
        c.init(javax.crypto.Cipher.ENCRYPT_MODE, key())
        val out = c.iv + c.doFinal(plain.toByteArray(Charsets.UTF_8))
        android.util.Base64.encodeToString(out, android.util.Base64.NO_WRAP)
    }.getOrNull()

    fun decrypt(text: String): String? = runCatching {
        val b = android.util.Base64.decode(text, android.util.Base64.NO_WRAP)
        val c = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding")
        c.init(javax.crypto.Cipher.DECRYPT_MODE, key(), javax.crypto.spec.GCMParameterSpec(128, b, 0, 12))
        String(c.doFinal(b, 12, b.size - 12), Charsets.UTF_8)
    }.getOrNull()
}

private class SavedLogin(val id: Long, val host: String, val user: String, val enc: String)

private class PendingLogin(val host: String, val user: String, val pass: String, val update: SavedLogin?)

private fun normHost(h: String?): String? {
    val x = h?.trim()?.lowercase()?.removePrefix("www.")
    return if (x.isNullOrEmpty()) null else x
}

private val CAPTURE_JS = """
(function(){
 if (window.__auroraPw) return; window.__auroraPw = true;
 function vis(e){ return !!(e && e.getClientRects().length); }
 function findUser(pw){
   var scope = pw.form || document;
   var inputs = Array.prototype.slice.call(scope.querySelectorAll('input'));
   var idx = inputs.indexOf(pw);
   for (var i = idx - 1; i >= 0; i--) {
     var t = (inputs[i].type || 'text').toLowerCase();
     if (['text','email','tel','url',''].indexOf(t) >= 0 && inputs[i].value) return inputs[i];
   }
   return null;
 }
 function grab(){
   var pws = document.querySelectorAll('input[type=password]');
   for (var i = 0; i < pws.length; i++) {
     var p = pws[i];
     if (p.value && vis(p)) { var u = findUser(p); return {u: u ? u.value : '', p: p.value}; }
   }
   return null;
 }
 var last = '';
 function send(){
   var g = grab(); if (!g) return;
   var k = g.u + '\n' + g.p; if (k === last) return; last = k;
   try { if (AuroraPw.postMessage) { AuroraPw.postMessage(JSON.stringify({u: g.u, p: g.p})); } else { AuroraPw.save(g.u, g.p); } } catch (e) {}
 }
 document.addEventListener('submit', send, true);
 document.addEventListener('click', function(e){
   var t = e.target; if (!t || !t.closest) return;
   var b = t.closest('button,input[type=submit],[role=button]'); if (!b) return;
   var d = ((b.getAttribute('aria-label') || '') + ' ' + (b.title || '') + ' ' + (b.className || '') + ' ' + (b.innerText || '')).toLowerCase();
   if (/show|hide|toggle|eye|visible|показ|скры/.test(d)) return;
   send();
 }, true);
 document.addEventListener('keydown', function(e){ if (e.key === 'Enter') send(); }, true);
})();
"""

private val FILL_JS = """
(function(u, p, h){
 // страница могла смениться между загрузкой и вставкой: подставляем только на том же сайте и только по https
 if (location.protocol !== 'https:') return;
 if ((location.hostname || '').toLowerCase().replace(/^www\./, '') !== h) return;
 function setv(el, v){
   var d = Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value');
   d.set.call(el, v);
   el.dispatchEvent(new Event('input', {bubbles: true}));
   el.dispatchEvent(new Event('change', {bubbles: true}));
 }
 function fill(){
   var pws = Array.prototype.slice.call(document.querySelectorAll('input[type=password]'))
     .filter(function(e){ return e.getClientRects().length && !e.value; });
   if (!pws.length) return false;
   var pw = pws[0];
   // форма, которая отправляет данные на другой сайт, не заполняется
   if (pw.form) {
     var act = pw.form.getAttribute('action');
     if (act) {
       try { if (new URL(act, location.href).origin !== location.origin) return true; } catch (e) { return true; }
     }
   }
   var scope = pw.form || document;
   var inputs = Array.prototype.slice.call(scope.querySelectorAll('input'));
   var idx = inputs.indexOf(pw);
   for (var i = idx - 1; i >= 0; i--) {
     var t = (inputs[i].type || 'text').toLowerCase();
     if (['text','email','tel',''].indexOf(t) >= 0 && !inputs[i].value && inputs[i].getClientRects().length) {
       if (u) setv(inputs[i], u);
       break;
     }
   }
   setv(pw, p);
   return true;
 }
 if (fill()) return;
 var n = 0;
 var iv = setInterval(function(){ if (fill() || ++n > 20) clearInterval(iv); }, 500);
})
"""

/** Подтверждение личности блокировкой экрана телефона (PIN, графический ключ, пароль или отпечаток). */
private object Auth {
    var launcher: ((Intent) -> Unit)? = null
    private var pending: (() -> Unit)? = null
    private var lastOk = 0L

    /** Выполняет action после подтверждения. Если подтверждали меньше минуты назад, спрашивать не будет. */
    fun require(context: Context, action: () -> Unit) {
        val now = SystemClock.elapsedRealtime()
        if (lastOk != 0L && now - lastOk < 60_000L) {
            action()
            return
        }
        val km = context.getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
        val intent = if (km.isDeviceSecure) {
            km.createConfirmDeviceCredentialIntent("Подтвердите, что это вы", "Доступ к данным Sivo")
        } else null
        val l = launcher
        if (intent == null || l == null) {
            Toast.makeText(
                context,
                "Чтобы открыть этот раздел, включите блокировку экрана в настройках телефона: PIN-код, графический ключ или пароль",
                Toast.LENGTH_LONG
            ).show()
            return
        }
        pending = action
        l(intent)
    }

    fun granted() {
        lastOk = SystemClock.elapsedRealtime()
        val a = pending
        pending = null
        a?.invoke()
    }

    fun denied() {
        pending = null
    }

    /** Закрыли раздел с паролями: в следующий раз спросим снова. */
    fun reset() {
        lastOk = 0L
        pending = null
    }
}

/** Сохранённые логины. Пароли хранятся только в зашифрованном виде. */
private object PasswordStore {
    private var prefs: SharedPreferences? = null
    val items = mutableStateListOf<SavedLogin>()
    var pending by mutableStateOf<PendingLogin?>(null)
    var offerSaves by mutableStateOf(true)
    private val declined = HashSet<String>()

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        offerSaves = p.getBoolean("pw_offer", true)
        runCatching {
            val arr = JSONArray(p.getString("pw_logins", "[]"))
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                items.add(SavedLogin(o.getLong("i"), o.getString("h"), o.getString("u"), o.getString("e")))
            }
        }
    }

    private fun persist() {
        val arr = JSONArray()
        items.forEach { arr.put(JSONObject().put("i", it.id).put("h", it.host).put("u", it.user).put("e", it.enc)) }
        prefs?.edit()?.putString("pw_logins", arr.toString())?.apply()
    }

    fun setOffer(v: Boolean) {
        offerSaves = v
        prefs?.edit()?.putBoolean("pw_offer", v)?.apply()
        if (!v) pending = null
    }

    /** Страница отправила форму входа: предлагаем сохранить, если такого логина ещё нет. */
    fun offer(host: String?, user: String, pass: String) {
        if (!offerSaves || pass.isEmpty()) return
        val h = normHost(host) ?: return
        val existing = items.firstOrNull { it.host == h && it.user == user }
        if (existing != null && Vault.decrypt(existing.enc) == pass) return
        if ("$h\n$user\n${pass.hashCode()}" in declined) return
        pending = PendingLogin(h, user, pass, existing)
    }

    fun confirm() {
        val p = pending ?: return
        pending = null
        val enc = Vault.encrypt(p.pass) ?: return
        if (p.update != null) items.remove(p.update)
        items.add(0, SavedLogin(System.currentTimeMillis(), p.host, p.user, enc))
        persist()
    }

    fun decline() {
        val p = pending ?: return
        declined.add("${p.host}\n${p.user}\n${p.pass.hashCode()}")
        pending = null
    }

    fun remove(item: SavedLogin) {
        items.remove(item)
        persist()
    }

    fun reveal(item: SavedLogin): String? = Vault.decrypt(item.enc)

    /** Загрузка страницы закончилась: ставим перехват форм и подставляем сохранённый логин (только https). */
    fun inject(view: WebView, url: String) {
        val u = Uri.parse(url)
        val host = normHost(u.host) ?: return
        view.evaluateJavascript(CAPTURE_JS, null)
        if (u.scheme != "https") return
        val login = items.firstOrNull { it.host == host } ?: return
        val pass = Vault.decrypt(login.enc) ?: return
        view.evaluateJavascript(
            FILL_JS + "(" + JSONObject.quote(login.user) + "," + JSONObject.quote(pass) + "," + JSONObject.quote(host) + ");", null
        )
    }
}

/** Мост для страницы: только передача введённого пароля в приложение. Читать из него ничего нельзя. */
private class PasswordBridge(private val wv: WebView) {
    @Volatile private var last = 0L

    @JavascriptInterface
    fun save(user: String?, pass: String?) = accept(user, pass)

    /** Общая точка приёма: и из WebMessageListener (с проверкой источника), и из запасного моста. */
    fun accept(user: String?, pass: String?) {
        // не чаще раза в 2 секунды: страница не должна заваливать запросами на сохранение
        val now = System.currentTimeMillis()
        if (now - last < 2000) return
        last = now
        Handler(Looper.getMainLooper()).post {
            // Адрес берём у самой вкладки, а не у страницы: страница не может подставить чужой сайт
            PasswordStore.offer(Uri.parse(wv.url ?: "").host, user.orEmpty(), pass.orEmpty())
        }
    }
}

@Composable
private fun SavePasswordCard(p: PendingLogin, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = cs.surfaceContainerHigh,
        tonalElevation = 6.dp,
        shadowElevation = 8.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(42.dp).clip(uiShape(2)).background(cs.primaryContainer),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Lock, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(22.dp)) }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        if (p.update != null) "Обновить пароль?" else "Сохранить пароль?",
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
                    )
                    Text(
                        p.user.ifBlank { "без логина" } + " · " + p.host,
                        maxLines = 1, overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { haptics.tick(); PasswordStore.decline() }) { Text("Не сейчас") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { haptics.confirm(); PasswordStore.confirm() }) {
                    Text(if (p.update != null) "Обновить" else "Сохранить")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PasswordsSheet(onDismiss: () -> Unit, onOpen: (String) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Text(
                "Пароли", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)
            )
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Предлагать сохранять пароли", Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                Switch(checked = PasswordStore.offerSaves, onCheckedChange = { haptics.tick(); PasswordStore.setOffer(it) })
            }
            Spacer(Modifier.height(8.dp))
            if (PasswordStore.items.isEmpty()) {
                Box(Modifier.fillMaxWidth().height(160.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
                    Text(
                        "Сохранённых паролей пока нет. Войдите на сайте, и браузер предложит сохранить пароль.",
                        color = cs.onSurfaceVariant, textAlign = TextAlign.Center
                    )
                }
            } else {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    PasswordStore.items.toList().forEach { item ->
                        key(item.id) { PasswordRow(item, onOpen) }
                    }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun PasswordRow(item: SavedLogin, onOpen: (String) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val context = LocalContext.current
    var shown by remember(item.id) { mutableStateOf(false) }
    val password = remember(item.id, shown) { if (shown) PasswordStore.reveal(item) else null }
    Column(Modifier.fillMaxWidth().animateContentSize()) {
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                .clickable { haptics.tick(); onOpen("https://" + item.host) }
                .padding(start = 8.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(40.dp).clip(CircleShape).background(cs.secondaryContainer),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.Lock, null, tint = cs.onSecondaryContainer, modifier = Modifier.size(20.dp)) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(item.host, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyLarge)
                Text(
                    item.user.ifBlank { "без логина" }, maxLines = 1, overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                )
            }
            IconButton(onClick = {
                haptics.tick()
                if (shown) shown = false else Auth.require(context) { shown = true }
            }) {
                Icon(if (shown) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility, "Показать", tint = cs.onSurfaceVariant)
            }
            IconButton(onClick = {
                haptics.tick()
                Auth.require(context) {
                    PasswordStore.reveal(item)?.let {
                        (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                            .setPrimaryClip(ClipData.newPlainText("password", it))
                        Toast.makeText(context, "Пароль скопирован", Toast.LENGTH_SHORT).show()
                    }
                }
            }) { Icon(Icons.Rounded.ContentCopy, "Копировать", tint = cs.onSurfaceVariant) }
            IconButton(onClick = { haptics.confirm(); PasswordStore.remove(item) }) {
                Icon(Icons.Rounded.Delete, "Удалить", tint = cs.onSurfaceVariant)
            }
        }
        if (shown && password != null) {
            Text(
                password, fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(start = 62.dp, bottom = 8.dp, end = 8.dp),
                color = cs.primary, style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

/** Переход между обычным режимом и инкогнито: цветной круг растёт от нижнего центра, закрывает экран и растворяется. */
@Composable
private fun ModeSwitchOverlay(incognito: Boolean) {
    val dark = LocalDark.current
    var first by remember { mutableStateOf(true) }
    var toIncog by remember { mutableStateOf(incognito) }
    val grow = remember { Animatable(0f) }
    val fade = remember { Animatable(0f) }
    LaunchedEffect(incognito) {
        if (first) {
            first = false
            return@LaunchedEffect
        }
        toIncog = incognito
        grow.snapTo(0f)
        fade.snapTo(1f)
        grow.animateTo(1f, tween(460, easing = androidx.compose.animation.core.FastOutSlowInEasing))
        delay(if (incognito) 380 else 120)
        fade.animateTo(0f, tween(420))
        grow.snapTo(0f)
    }
    if (fade.value <= 0.001f) return
    val color = if (toIncog) Color(0xFF17141C) else if (dark) Color(0xFF141218) else Color(0xFFFEF7FF)
    val iconAlpha = ((grow.value - 0.55f) * 2.2f).coerceIn(0f, 1f) * fade.value
    Box(
        Modifier.fillMaxSize()
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
            .drawBehind {
                val r = grow.value * kotlin.math.hypot(size.width, size.height)
                drawCircle(
                    color = color.copy(alpha = fade.value),
                    radius = r,
                    center = Offset(size.width / 2f, size.height)
                )
            },
        contentAlignment = Alignment.Center
    ) {
        if (toIncog) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer {
                    alpha = iconAlpha
                    val s = 0.7f + 0.3f * iconAlpha
                    scaleX = s
                    scaleY = s
                }
            ) {
                Box(
                    Modifier.size(84.dp).clip(uiShape(1)).background(Color(0xFF3A3346)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.VisibilityOff, null, tint = Color(0xFFD0BCFF), modifier = Modifier.size(42.dp))
                }
                Spacer(Modifier.height(16.dp))
                Text("Режим инкогнито", color = Color(0xFFE6E0E9), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Куки и история не сохраняются", color = Color(0xFFCAC4D0), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

/* ───────────────────────────── Факты под приветствием ───────────────────────────── */

private val DAY_FACTS = mapOf(
    "01-01" to "Новый год", "01-04" to "Всемирный день азбуки Брайля", "01-07" to "Рождество Христово",
    "01-11" to "Международный день «спасибо»", "01-21" to "Международный день объятий",
    "01-25" to "Татьянин день, день студентов", "02-04" to "Всемирный день борьбы против рака",
    "02-08" to "День российской науки", "02-14" to "День святого Валентина",
    "02-21" to "Международный день родного языка", "02-23" to "День защитника Отечества",
    "02-29" to "редкий високосный день", "03-01" to "Всемирный день кошек", "03-03" to "Всемирный день дикой природы",
    "03-08" to "Международный женский день", "03-14" to "день числа Пи", "03-20" to "Международный день счастья",
    "03-21" to "Всемирный день поэзии", "03-22" to "Всемирный день воды", "03-27" to "Всемирный день театра",
    "04-01" to "День смеха", "04-02" to "Международный день детской книги", "04-07" to "Всемирный день здоровья",
    "04-12" to "День космонавтики", "04-15" to "Международный день культуры", "04-22" to "День Земли",
    "04-23" to "Всемирный день книги", "04-29" to "Международный день танца", "05-01" to "Праздник Весны и Труда",
    "05-09" to "День Победы", "05-15" to "Международный день семьи", "05-18" to "Международный день музеев",
    "05-24" to "День славянской письменности и культуры", "05-31" to "Всемирный день без табака",
    "06-01" to "Международный день защиты детей", "06-05" to "Всемирный день окружающей среды",
    "06-06" to "Пушкинский день России", "06-08" to "Всемирный день океанов", "06-12" to "День России",
    "06-21" to "Международный день йоги", "06-22" to "День памяти и скорби", "07-07" to "Всемирный день шоколада",
    "07-17" to "Всемирный день эмодзи", "07-30" to "Международный день дружбы", "08-12" to "Международный день молодёжи",
    "08-19" to "Всемирный день фотографии", "08-22" to "День Государственного флага России", "09-01" to "День знаний",
    "09-08" to "Международный день грамотности", "09-21" to "Международный день мира", "09-27" to "Всемирный день туризма",
    "09-29" to "Всемирный день сердца", "10-01" to "Международный день музыки", "10-04" to "Всемирный день животных",
    "10-05" to "Всемирный день учителя", "10-16" to "Всемирный день хлеба", "10-31" to "Хэллоуин",
    "11-04" to "День народного единства", "11-10" to "Всемирный день науки", "11-13" to "Всемирный день доброты",
    "11-16" to "Международный день терпимости", "11-21" to "Всемирный день приветствий",
    "12-01" to "Всемирный день борьбы со СПИДом", "12-05" to "Международный день волонтёров",
    "12-10" to "Международный день прав человека", "12-12" to "День Конституции России",
    "12-25" to "Рождество у католиков", "12-31" to "Новогодняя ночь"
)

private val RANDOM_FACTS = listOf(
    "Первый в мире сайт появился в 1991 году, и его до сих пор можно открыть.",
    "Первое электронное письмо отправили в 1971 году.",
    "Знак @ называют «собакой» в России, «улиткой» в Италии и «обезьяньим хвостиком» в Нидерландах.",
    "Первую компьютерную мышь сделали из дерева в 1964 году.",
    "Слово «браузер» происходит от английского to browse, то есть «просматривать».",
    "Google начинался как студенческий проект в Стэнфорде в 1996 году.",
    "Первый домен .com зарегистрировали в 1985 году.",
    "На экранах OLED тёмная тема помогает экономить заряд.",
    "Тетрис придумал Алексей Пажитнов в Москве в 1984 году.",
    "У осьминога три сердца.",
    "На Венере сутки длиннее года.",
    "Банан с точки зрения ботаники ягода, а клубника нет.",
    "Летом Эйфелева башня становится выше на несколько сантиметров: металл расширяется от жары.",
    "Молния нагревает воздух сильнее, чем поверхность Солнца.",
    "У каждого дельфина есть свой собственный свист, похожий на имя.",
    "Кошки спят по 12–16 часов в сутки.",
    "Юрий Гагарин облетел Землю за 108 минут.",
    "Радуга на самом деле круг, мы видим лишь его часть.",
    "Свет от Солнца добирается до Земли примерно за 8 минут.",
    "Лунный свет доходит до нас примерно за 1,3 секунды.",
    "Слово «робот» вошло в мир благодаря пьесе Карела Чапека 1920 года.",
    "Первый искусственный спутник Земли запустили в 1957 году.",
    "Мёд почти не портится: съедобный мёд находили в древних гробницах.",
    "Язык жирафа бывает около 45 сантиметров в длину.",
    "Метро в Москве открыли в 1935 году.",
    "Первый смайлик :-) предложил Скотт Фалман в 1982 году.",
    "Первое SMS отправили в 1992 году, в нём было поздравление с Рождеством.",
    "Первое видео на YouTube загрузили в 2005 году, оно снято в зоопарке.",
    "Слово «спам» пришло из скетча «Монти Пайтон» про консервы.",
    "Первый браузер назывался WorldWideWeb, позже его переименовали в Nexus.",
    "Википедию запустили в 2001 году.",
    "В 1947 году в реле компьютера нашли моль, и это стало знаменитым «багом».",
    "Bluetooth назвали в честь датского короля Харальда Синезубого.",
    "Первый iPhone представили в 2007 году.",
    "Раскладку QWERTY придумали ещё для печатных машинок в XIX веке.",
    "Жёсткий диск IBM 1956 года хранил около 3,75 мегабайта и весил больше тонны.",
    "Домен .ru зарегистрировали 7 апреля 1994 года, этот день считают днём рождения Рунета.",
    "Первая веб-камера показывала кофейник в Кембриджском университете.",
    "Пароль «123456» годами остаётся одним из самых популярных и самых слабых.",
    "QR-код придумали в Японии в 1994 году для учёта автодеталей.",
    "Сочетание Ctrl+Alt+Del придумал инженер IBM Дэвид Брэдли.",
    "Одну из первых видеоигр, Tennis for Two, создали в 1958 году.",
    "Шрифт Comic Sans появился в 1994 году для мультяшной собаки в программе Microsoft Bob.",
    "Первый твит написали в 2006 году.",
    "Название Google происходит от «гугола» — единицы со ста нулями.",
    "HTTPS шифрует данные между браузером и сайтом, поэтому их сложнее подслушать.",
    "Инкогнито не прячет вас от провайдера и сайтов, он лишь не сохраняет историю на устройстве.",
    "Первый вирус для IBM PC, Brain, написали в Пакистане в 1986 году.",
    "Компьютер ENIAC весил около 27 тонн.",
    "Набор эмодзи для японских телефонов нарисовал Сигэтака Курита в 1999 году.",
    "Знак # называют октоторпом.",
    "Первый интернет-баннер появился в 1994 году.",
    "Сутки на Марсе длятся около 24 часов 37 минут.",
    "На Луне нет ветра, поэтому следы астронавтов сохраняются очень долго.",
    "Юпитер тяжелее всех остальных планет Солнечной системы, вместе взятых.",
    "Год на Меркурии длится всего 88 земных суток.",
    "МКС облетает Землю примерно за полтора часа.",
    "Белка и Стрелка вернулись из космоса живыми в 1960 году.",
    "Валентина Терешкова стала первой женщиной в космосе в 1963 году.",
    "Алексей Леонов первым вышел в открытый космос в 1965 году.",
    "Плотность Сатурна меньше плотности воды.",
    "На Солнце приходится около 99,8% массы Солнечной системы.",
    "Каждое время года на Уране длится около 21 земного года.",
    "Гора Олимп на Марсе почти в три раза выше Эвереста.",
    "Луна каждый год отдаляется от Земли примерно на 3,8 сантиметра.",
    "Совы не могут двигать глазами, поэтому поворачивают голову почти на 270 градусов.",
    "Пчёлы танцем показывают друг другу, где искать цветы.",
    "Каланы во сне иногда держатся за лапы, чтобы их не разнесло течением.",
    "Рисунок на носу собаки уникален, как отпечатки пальцев у человека.",
    "Колибри умеют летать задом наперёд.",
    "В шее жирафа всего семь позвонков, как у человека.",
    "Слоны узнают себя в зеркале.",
    "Вороны запоминают лица людей.",
    "Морская звезда может отрастить потерянный луч.",
    "Медузы живут на Земле дольше, чем существовали динозавры.",
    "Некоторые виды бамбука вырастают почти на метр за сутки.",
    "Одной из сосен в Калифорнии больше 4800 лет.",
    "Самое высокое известное дерево, секвойя Гиперион, выше 115 метров.",
    "Байкал — самое глубокое озеро на планете, больше 1600 метров.",
    "В Байкале около пятой части всей пресной озёрной воды Земли.",
    "Глаз гигантского кальмара размером с тарелку.",
    "Почти все пингвины живут в Южном полушарии.",
    "Кошки не чувствуют сладкий вкус.",
    "Утконос откладывает яйца, хотя он млекопитающее.",
    "Тихоходки выживали даже в открытом космосе.",
    "У белого медведя кожа чёрная, а шерсть прозрачная.",
    "Лосось возвращается на нерест в ту же реку, где родился.",
    "Фламинго розовые из-за пигментов в их еде.",
    "Коалы спят до 20 часов в сутки.",
    "У улитки тысячи крошечных зубов.",
    "Сердце синего кита весит сотни килограммов.",
    "У взрослого человека 206 костей, а у новорождённого около 300.",
    "Сердце человека за сутки бьётся около 100 тысяч раз.",
    "Самая маленькая кость человека, стремечко, находится в ухе.",
    "Мозг тратит около пятой части всей энергии тела.",
    "Отпечатки пальцев различаются даже у однояйцевых близнецов.",
    "Пощекотать самого себя трудно: мозг заранее знает, куда будет движение.",
    "Человек моргает примерно 15–20 раз в минуту.",
    "В Эрмитаже больше трёх миллионов экспонатов.",
    "Эрмитаж охраняют от мышей настоящие коты.",
    "Транссибирская магистраль длиннее 9000 километров.",
    "Россия раскинулась на 11 часовых поясов.",
    "Оймякон считают одним из самых холодных населённых мест планеты.",
    "Менделеев опубликовал периодическую таблицу в 1869 году.",
    "Александр Попов показал свой радиоприёмник в 1895 году.",
    "Первая матрёшка появилась в конце XIX века.",
    "Царь-колокол весит около 200 тонн и ни разу не звонил.",
    "Великую Китайскую стену не видно с Луны невооружённым глазом.",
    "Пирамиде Хеопса около 4500 лет.",
    "Колизей вмещал около 50 тысяч зрителей.",
    "Шахматы появились в Индии около полутора тысяч лет назад.",
    "«Война и мир» занимает больше тысячи страниц.",
    "Пушкин писал «Евгения Онегина» больше семи лет.",
    "Античные Олимпийские игры проводились больше тысячи лет.",
    "Бумагу изобрели в Китае около двух тысяч лет назад.",
    "Первый полёт братьев Райт в 1903 году длился 12 секунд.",
    "Букву «ё» предложила княгиня Екатерина Дашкова в 1783 году.",
    "Лёд плавает, потому что вода при замерзании расширяется.",
    "В воде звук идёт примерно в четыре раза быстрее, чем в воздухе.",
    "Свет за секунду мог бы обогнуть Землю по экватору около 7,5 раза.",
    "Алмаз и графит состоят из одного и того же углерода.",
    "Сусальное золото в сотни раз тоньше человеческого волоса.",
    "На вершине Эвереста вода закипает примерно при 70 °C.",
    "Гром — это звук резкого расширения воздуха вокруг молнии.",
    "Каждую секунду в Землю бьют несколько десятков молний.",
    "Снежинки шестиугольные из-за того, как соединяются молекулы воды.",
    "Стекло — твёрдое тело, а не очень медленная жидкость.",
    "ДНК человека и шимпанзе совпадает примерно на 98–99%.",
    "Самый распространённый элемент во Вселенной — водород.",
    "Электрон легче протона примерно в 1836 раз.",
    "Если бы лист бумаги удалось сложить 42 раза, его толщина достала бы до Луны.",
    "Арахис — это бобовое растение, а не орех.",
    "Ацтеки использовали какао-бобы как деньги.",
    "Огурец примерно на 95% состоит из воды.",
    "С точки зрения ботаники помидор — ягода.",
    "Шафран — самая дорогая пряность в мире.",
    "Ваниль — это плод орхидеи.",
    "Родина кофе — Эфиопия.",
    "Чай — самый популярный напиток в мире после воды.",
    "Слово «вокзал» связано с лондонским парком развлечений Воксхолл.",
    "В японском письме используют сразу три системы: хирагану, катакану и кандзи.",
    "В гавайском алфавите всего 13 букв.",
    "Англо-занзибарская война длилась меньше часа.",
    "Учёные до сих пор спорят, что длиннее: Нил или Амазонка.",
    "Антарктида — самый сухой и самый ветреный континент.",
    "В Сахаре иногда выпадает снег.",
    "В Мёртвом море вода такая солёная, что держаться на ней очень легко.",
    "Монголия — самая малонаселённая независимая страна мира.",
    "Ватикан — самое маленькое государство в мире.",
    "Эверест каждый год становится выше на несколько миллиметров.",
    "Марианская впадина глубже, чем Эверест высок.",
    "В Исландии нет комаров.",
    "Самая длинная река Европы — Волга.",
    "Эльбрус — самая высокая гора Европы.",
    "Карандаш может провести линию длиной в десятки километров.",
    "Звезда Полярная не самая яркая на небе, зато почти не движется.",
    "Морская вода солёная, потому что реки веками приносят в океан соли.",
    "Самый большой океан — Тихий, он больше всей суши Земли.",
    "Кофеин начинает действовать примерно через 15–45 минут.",
    "Первые наручные часы стали популярны у лётчиков в начале XX века.",
    "Первый номер журнала «Мурзилка» вышел в 1924 году.",
    "Чебурашку придумал писатель Эдуард Успенский в 1966 году.",
    "Гречку назвали так, потому что на Русь её привозили из Византии, «от греков»."
)

private fun nextFact(first: Boolean, current: String?): String {
    if (first) {
        val c = Calendar.getInstance()
        val key = "%02d-%02d".format(c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH))
        DAY_FACTS[key]?.let { return "Вы знали, что сегодня — $it?" }
    }
    if (factDeck.isEmpty()) factDeck.addAll(RANDOM_FACTS.shuffled())
    var f = factDeck.removeFirst()
    if ("Вы знали? $f" == current && factDeck.isNotEmpty()) f = factDeck.removeFirst()
    return "Вы знали? $f"
}

/** Колода фактов: не повторяются, пока не покажутся все. */
private val factDeck = ArrayDeque<String>()

/* ───────────────────────────── Кошелёк и карты ───────────────────────────── */

private class SavedCard(val id: Long, val brand: String, val last4: String, val exp: String, val holder: String, val enc: String)

private fun luhnOk(d: String): Boolean {
    if (d.length < 13) return false
    var sum = 0
    var alt = false
    for (i in d.length - 1 downTo 0) {
        var n = d[i] - '0'
        if (alt) {
            n *= 2
            if (n > 9) n -= 9
        }
        sum += n
        alt = !alt
    }
    return sum % 10 == 0
}

private fun cardBrand(d: String): String {
    val p2 = d.take(2).toIntOrNull() ?: 0
    val p4 = d.take(4).toIntOrNull() ?: 0
    return when {
        d.startsWith("4") -> "Visa"
        p4 in 2200..2204 -> "МИР"
        p2 in 51..55 || p4 in 2221..2720 -> "Mastercard"
        p2 == 34 || p2 == 37 -> "Amex"
        p2 == 62 -> "UnionPay"
        else -> "Карта"
    }
}

/** Карты. Номер хранится только в зашифрованном виде, CVC-код не сохраняется совсем. */
private object WalletStore {
    private var prefs: SharedPreferences? = null
    val items = mutableStateListOf<SavedCard>()

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        runCatching {
            val arr = JSONArray(p.getString("wallet_cards", "[]"))
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                items.add(SavedCard(o.getLong("i"), o.getString("b"), o.getString("l"), o.getString("x"), o.getString("h"), o.getString("e")))
            }
        }
    }

    private fun persist() {
        val arr = JSONArray()
        items.forEach {
            arr.put(JSONObject().put("i", it.id).put("b", it.brand).put("l", it.last4).put("x", it.exp).put("h", it.holder).put("e", it.enc))
        }
        prefs?.edit()?.putString("wallet_cards", arr.toString())?.apply()
    }

    fun add(number: String, holder: String, exp: String): Boolean {
        val enc = Vault.encrypt(number) ?: return false
        items.add(0, SavedCard(System.currentTimeMillis(), cardBrand(number), number.takeLast(4), exp, holder.trim().uppercase(), enc))
        persist()
        return true
    }

    fun remove(c: SavedCard) {
        items.remove(c)
        persist()
    }

    fun number(c: SavedCard): String? = Vault.decrypt(c.enc)
}

private val CARD_FILL_JS = """
(function(num, name, mm, yy){
 function setv(el, v){
   var proto = el.tagName === 'SELECT' ? HTMLSelectElement.prototype : HTMLInputElement.prototype;
   var d = Object.getOwnPropertyDescriptor(proto, 'value');
   if (d && d.set) d.set.call(el, v); else el.value = v;
   el.dispatchEvent(new Event('input', {bubbles: true}));
   el.dispatchEvent(new Event('change', {bubbles: true}));
 }
 function hint(el){
   return ((el.getAttribute('autocomplete') || '') + ' ' + (el.name || '') + ' ' + (el.id || '') + ' ' +
     (el.placeholder || '') + ' ' + (el.getAttribute('aria-label') || '')).toLowerCase();
 }
 var all = Array.prototype.slice.call(document.querySelectorAll('input,select')).filter(function(e){
   return e.getClientRects().length && !e.disabled && e.type !== 'hidden' && e.type !== 'password';
 });
 function find(re){ for (var i = 0; i < all.length; i++) { if (re.test(hint(all[i]))) return all[i]; } return null; }
 function selOpt(el, c){
   if (el.tagName !== 'SELECT') return false;
   for (var i = 0; i < el.options.length; i++) {
     var o = el.options[i];
     for (var j = 0; j < c.length; j++) {
       if (o.value === c[j] || o.text.trim() === c[j]) { setv(el, o.value); return true; }
     }
   }
   return false;
 }
 var n = 0;
 var fNum = find(/cc-number|card.?number|cardnumber|cc-?num|номер.?карт/);
 var fName = find(/cc-name|card.?holder|cardholder|name.?on.?card|владел|держател/);
 var fMonth = find(/cc-exp-month|exp.?month|expiry.?month|card.?month|месяц/);
 var fYear = find(/cc-exp-year|exp.?year|expiry.?year|card.?year|год/);
 var fExp = (fMonth && fYear) ? null : find(/cc-exp(?!-)|exp.?date|expiry|valid|срок|mm.?\/?.?yy/);
 if (fNum) { setv(fNum, num); n++; }
 if (fName && name) { setv(fName, name); n++; }
 if (fMonth) { if (!selOpt(fMonth, [mm, String(parseInt(mm, 10))])) setv(fMonth, mm); n++; }
 if (fYear) {
   if (!selOpt(fYear, ['20' + yy, yy])) setv(fYear, fYear.maxLength === 2 ? yy : '20' + yy);
   n++;
 }
 if (fExp) { setv(fExp, mm + '/' + yy); n++; }
 return n;
})
"""

private object CardNumberTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val out = StringBuilder()
        text.text.forEachIndexed { i, ch ->
            if (i > 0 && i % 4 == 0) out.append(' ')
            out.append(ch)
        }
        val map = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int = if (offset <= 3) offset else offset + (offset - 1) / 4
            override fun transformedToOriginal(offset: Int): Int = (offset - offset / 5).coerceIn(0, text.length)
        }
        return TransformedText(AnnotatedString(out.toString()), map)
    }
}

private object ExpiryTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val t = text.text
        val out = if (t.length > 2) t.substring(0, 2) + "/" + t.substring(2) else t
        val map = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int = if (offset <= 2) offset else offset + 1
            override fun transformedToOriginal(offset: Int): Int = (if (offset <= 2) offset else offset - 1).coerceIn(0, t.length)
        }
        return TransformedText(AnnotatedString(out), map)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WalletSheet(onDismiss: () -> Unit, onFill: (SavedCard) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var adding by remember { mutableStateOf(false) }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Row(Modifier.fillMaxWidth().padding(start = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Кошелёк", Modifier.weight(1f), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                FilledTonalButton(onClick = { haptics.tick(); adding = true }) {
                    Icon(Icons.Rounded.Add, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Карта")
                }
            }
            if (WalletStore.items.isEmpty()) {
                Box(Modifier.fillMaxWidth().height(160.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
                    Text(
                        "Карт пока нет. Добавьте карту, и её можно будет подставить на странице оплаты одним нажатием. Код CVC не сохраняется.",
                        color = cs.onSurfaceVariant, textAlign = TextAlign.Center
                    )
                }
            } else {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    WalletStore.items.toList().forEachIndexed { i, card ->
                        key(card.id) { CardItem(card, i, onFill) }
                    }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
    if (adding) AddCardDialog(onDismiss = { adding = false })
}

@Composable
private fun CardItem(card: SavedCard, index: Int, onFill: (SavedCard) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val context = LocalContext.current
    var number by remember(card.id) { mutableStateOf<String?>(null) }
    val (bg, fg) = accentTone(cs, index)
    Column(Modifier.fillMaxWidth().padding(bottom = 14.dp).animateContentSize()) {
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                .background(Brush.linearGradient(listOf(bg, lerp(bg, cs.primary, 0.35f))))
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(34.dp).clip(uiShape(index)).background(fg.copy(alpha = 0.16f)))
                    Spacer(Modifier.weight(1f))
                    Text(card.brand, color = fg, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(22.dp))
                Text(
                    number?.chunked(4)?.joinToString(" ") ?: "•••• •••• •••• ${card.last4}",
                    color = fg, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(Modifier.height(18.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        card.holder.ifBlank { "ВЛАДЕЛЕЦ" }, Modifier.weight(1f), color = fg.copy(alpha = 0.8f),
                        maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium
                    )
                    Text(card.exp, color = fg.copy(alpha = 0.8f), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalButton(onClick = { haptics.confirm(); onFill(card) }) { Text("Заполнить на странице") }
            Spacer(Modifier.weight(1f))
            IconButton(onClick = {
                haptics.tick()
                if (number != null) number = null else Auth.require(context) { number = WalletStore.number(card) }
            }) { Icon(Icons.Rounded.Visibility, "Показать номер", tint = cs.onSurfaceVariant) }
            IconButton(onClick = {
                haptics.tick()
                Auth.require(context) {
                    WalletStore.number(card)?.let {
                        (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                            .setPrimaryClip(ClipData.newPlainText("card", it))
                        Toast.makeText(context, "Номер скопирован", Toast.LENGTH_SHORT).show()
                    }
                }
            }) { Icon(Icons.Rounded.ContentCopy, "Копировать", tint = cs.onSurfaceVariant) }
            IconButton(onClick = { haptics.confirm(); WalletStore.remove(card) }) {
                Icon(Icons.Rounded.Delete, "Удалить", tint = cs.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun CardField(
    value: String,
    onChange: (String) -> Unit,
    placeholder: String,
    color: Color,
    style: TextStyle,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    transformation: VisualTransformation = VisualTransformation.None
) {
    BasicTextField(
        value = value,
        onValueChange = onChange,
        singleLine = true,
        textStyle = style.copy(color = color),
        cursorBrush = SolidColor(color),
        keyboardOptions = keyboardOptions,
        visualTransformation = transformation,
        modifier = modifier,
        decorationBox = { inner ->
            Box(contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) Text(placeholder, color = color.copy(alpha = 0.38f), style = style, maxLines = 1)
                inner()
            }
        }
    )
}

/** Новая карта: поля ввода стоят прямо на карточке, как на настоящей. */
@Composable
private fun AddCardDialog(onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val haptics = LocalHaptics.current
    var number by remember { mutableStateOf("") }
    var holder by remember { mutableStateOf("") }
    var exp by remember { mutableStateOf("") }
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { focus.requestFocus() }
    val month = exp.take(2).toIntOrNull() ?: 0
    val numberBad = number.length >= 13 && !luhnOk(number)
    val valid = luhnOk(number) && exp.length == 4 && month in 1..12
    val (bg, fg) = accentTone(cs, 0)
    val mono = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
            Box(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                    .background(Brush.linearGradient(listOf(bg, lerp(bg, cs.primary, 0.35f))))
                    .padding(20.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(34.dp).clip(uiShape(0)).background(fg.copy(alpha = 0.16f)))
                        Spacer(Modifier.weight(1f))
                        Text(
                            if (number.isEmpty()) "Новая карта" else cardBrand(number),
                            color = fg, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(Modifier.height(26.dp))
                    CardField(
                        value = number, onChange = { number = it.filter(Char::isDigit).take(19) },
                        placeholder = "0000 0000 0000 0000", color = fg, style = mono,
                        modifier = Modifier.fillMaxWidth().focusRequester(focus),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        transformation = CardNumberTransformation
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        if (numberBad) "Проверьте номер карты" else " ",
                        color = if (numberBad) cs.error else fg, style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.Bottom) {
                        CardField(
                            value = holder, onChange = { holder = it.take(40) },
                            placeholder = "ИМЯ ФАМИЛИЯ", color = fg.copy(alpha = 0.9f),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters)
                        )
                        Spacer(Modifier.width(12.dp))
                        CardField(
                            value = exp, onChange = { exp = it.filter(Char::isDigit).take(4) },
                            placeholder = "ММ/ГГ", color = fg.copy(alpha = 0.9f),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.width(64.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            transformation = ExpiryTransformation
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Surface(shape = RoundedCornerShape(28.dp), color = cs.surfaceContainerHigh, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    Text(
                        "Код CVC на обратной стороне не сохраняется: вводите его сами при оплате.",
                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { haptics.tick(); onDismiss() }) { Text("Отмена") }
                        Spacer(Modifier.width(8.dp))
                        Button(enabled = valid, onClick = {
                            haptics.confirm()
                            if (WalletStore.add(number, holder, exp.take(2) + "/" + exp.drop(2))) onDismiss()
                            else Toast.makeText(context, "Не удалось сохранить карту", Toast.LENGTH_SHORT).show()
                        }) { Text("Сохранить") }
                    }
                }
            }
        }
    }
}

private fun snapView(v: View): ImageBitmap? {
    if (v.width <= 0 || v.height <= 0) return null
    return runCatching {
        val s = 0.5f
        val bmp = Bitmap.createBitmap(
            (v.width * s).toInt().coerceAtLeast(1), (v.height * s).toInt().coerceAtLeast(1), Bitmap.Config.ARGB_8888
        )
        val c = android.graphics.Canvas(bmp)
        c.scale(s, s)
        v.draw(c)
        bmp.asImageBitmap()
    }.getOrNull()
}

/* ───────────────────────────── Режим ИИ ───────────────────────────── */

private class AiProvider(val id: Int, val name: String, val url: String)

private val AI_PROVIDERS = listOf(
    AiProvider(0, "Режим ИИ Google", "https://www.google.com/ai"),
    AiProvider(1, "Gemini", "https://gemini.google.com/app"),
    AiProvider(2, "ChatGPT", "https://chatgpt.com/"),
    AiProvider(3, "Claude", "https://claude.ai/new"),
    AiProvider(4, "Perplexity", "https://www.perplexity.ai/"),
    AiProvider(5, "Microsoft Copilot", "https://copilot.microsoft.com/"),
    AiProvider(6, "Grok", "https://grok.com/"),
    AiProvider(7, "DeepSeek", "https://chat.deepseek.com/"),
    AiProvider(8, "Mistral Le Chat", "https://chat.mistral.ai/chat"),
    AiProvider(9, "Qwen", "https://chat.qwen.ai/"),
    AiProvider(10, "Kimi", "https://www.kimi.com/"),
    AiProvider(11, "Алиса (Яндекс)", "https://alice.yandex.ru/"),
    AiProvider(12, "GigaChat", "https://giga.chat/"),
    AiProvider(13, "Meta AI", "https://www.meta.ai/"),
    AiProvider(14, "Poe", "https://poe.com/")
)

/** Кнопка «ИИ» в строке поиска: можно выбрать сайт или отключить совсем. */
private object AiSettings {
    private var prefs: SharedPreferences? = null
    var enabled by mutableStateOf(true)
    var providerId by mutableIntStateOf(0)
    val provider: AiProvider get() = AI_PROVIDERS.firstOrNull { it.id == providerId } ?: AI_PROVIDERS[0]

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        enabled = p.getBoolean("ai_enabled", true)
        providerId = p.getInt("ai_provider", 0)
    }

    fun updateEnabled(v: Boolean) {
        enabled = v
        prefs?.edit()?.putBoolean("ai_enabled", v)?.apply()
    }

    fun choose(id: Int) {
        providerId = id
        prefs?.edit()?.putInt("ai_provider", id)?.apply()
    }
}

@Composable
private fun AiProviderList() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(cs.surfaceContainerHigh)
                .clickable { haptics.tick(); AiSettings.updateEnabled(!AiSettings.enabled) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Кнопка «ИИ» в поиске", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (AiSettings.enabled) "Показывается на главном экране" else "Скрыта",
                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                )
            }
            Switch(checked = AiSettings.enabled, onCheckedChange = { haptics.tick(); AiSettings.updateEnabled(it) })
        }
        Column(
            Modifier.fillMaxWidth().graphicsLayer { alpha = if (AiSettings.enabled) 1f else 0.45f },
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AI_PROVIDERS.forEachIndexed { i, p ->
                val sel = AiSettings.providerId == p.id
                val bg by animateColorAsState(
                    if (sel) cs.primaryContainer else cs.surfaceContainerHigh, tween(250), label = "aibg"
                )
                val calm by animateFloatAsState(
                    if (sel) 1f else 0f,
                    spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "aicalm"
                )
                val interaction = remember { MutableInteractionSource() }
                val pressed by interaction.collectIsPressedAsState()
                val sc by animateFloatAsState(
                    if (pressed) 0.97f else 1f,
                    spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "aisc"
                )
                Row(
                    Modifier.fillMaxWidth().scale(sc).clip(RoundedCornerShape(24.dp)).background(bg)
                        .clickable(enabled = AiSettings.enabled, interactionSource = interaction, indication = null) {
                            haptics.tick()
                            AiSettings.choose(p.id)
                        }
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier.size(46.dp).clip(uiShape(i % 6, calm))
                            .background(if (sel) cs.primary else cs.secondaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (sel) Icons.Rounded.Check else Icons.Rounded.AutoAwesome, null,
                            tint = if (sel) cs.onPrimary else cs.onSecondaryContainer,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(p.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            if (p.id == 0) "По умолчанию · " + hostOf(p.url) else hostOf(p.url),
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AiStep(onNext: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(
        Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.5f))
        Reveal(0) { StepIcon(Icons.Rounded.AutoAwesome, 1) }
        Spacer(Modifier.height(18.dp))
        Reveal(80) {
            Text(
                "Какой ИИ открывать?", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))
        Reveal(160) {
            Text(
                "Кнопка «ИИ» в строке поиска откроет выбранный сайт. Её можно отключить. Это меняется в Настройках.",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(20.dp))
        Reveal(240, Modifier.weight(3f, fill = false).fillMaxWidth()) {
            Column(Modifier.verticalScroll(rememberScrollState())) { AiProviderList() }
        }
        Spacer(Modifier.height(16.dp))
        Reveal(320, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.confirm(); onNext() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) { Text("Продолжить", style = MaterialTheme.typography.titleMedium) }
        }
        Spacer(Modifier.weight(0.4f))
        SkipText(onNext)
        Spacer(Modifier.height(8.dp))
    }
}

/* ───────────────────────────── Запуск из виджета и ссылок ───────────────────────────── */

private object Launch {
    /** Открыть поиск на главной (из виджета). */
    var search by mutableStateOf(false)
    /** Открыть ссылку в новой вкладке (пришла, когда браузер уже открыт). */
    var url by mutableStateOf<String?>(null)
}

/* ───────────────────────────── Автоочистка ───────────────────────────── */

private object AutoClear {
    private var prefs: SharedPreferences? = null
    var enabled by mutableStateOf(false)
        private set
    var history by mutableStateOf(true)
        private set
    var keep by mutableStateOf(emptySet<String>())
        private set

    fun init(p: SharedPreferences) {
        prefs = p
        enabled = p.getBoolean("ac_on", false)
        history = p.getBoolean("ac_history", true)
        keep = p.getStringSet("ac_keep", null)?.toSet() ?: emptySet()
    }

    fun turn(v: Boolean) {
        enabled = v
        prefs?.edit()?.putBoolean("ac_on", v)?.apply()
    }

    fun turnHistory(v: Boolean) {
        history = v
        prefs?.edit()?.putBoolean("ac_history", v)?.apply()
    }

    fun isKept(host: String): Boolean = (normHost(host) ?: "") in keep

    fun toggleKeep(host: String) {
        val h = normHost(host) ?: return
        keep = if (h in keep) keep - h else keep + h
        prefs?.edit()?.putStringSet("ac_keep", keep)?.apply()
    }

    /** Стирает cookie, данные сайтов, кэш и (по желанию) историю. Сайты из списка «Не очищать» остаются. */
    fun run(ctx: Context) {
        if (!enabled) return
        runCatching {
            val cm = CookieManager.getInstance()
            val saved = ArrayList<Pair<String, String>>()
            for (h in keep) {
                for (u in listOf("https://$h", "https://www.$h")) {
                    cm.getCookie(u)?.let { saved.add(u to it) }
                }
            }
            cm.removeAllCookies {
                for ((u, c) in saved) {
                    c.split(";").map { it.trim() }.filter { it.contains('=') }.forEach { kv ->
                        cm.setCookie(u, "$kv; Max-Age=31536000; Path=/")
                    }
                }
                cm.flush()
            }
        }
        runCatching {
            val ws = WebStorage.getInstance()
            ws.getOrigins { map ->
                map?.keys?.forEach { o ->
                    val origin = o.toString()
                    val h = normHost(Uri.parse(origin).host) ?: ""
                    if (h !in keep) ws.deleteOrigin(origin)
                }
            }
        }
        runCatching { GeolocationPermissions.getInstance().clearAll() }
        runCatching { WebView(ctx).apply { clearCache(true); destroy() } }
        if (history) {
            prefs?.edit()?.remove("h_visits")?.remove("h_search")?.apply()
            runCatching { HistoryStore.clear(false); HistoryStore.clear(true) }
        }
    }
}

@Composable
private fun SwitchCard(title: String, sub: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(cs.surfaceContainerHigh)
            .clickable { haptics.tick(); onChange(!checked) }
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(sub, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
        }
        Spacer(Modifier.width(12.dp))
        Switch(checked = checked, onCheckedChange = { haptics.tick(); onChange(it) })
    }
}

@Composable
private fun AutoClearPage() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var field by remember { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "При закрытии браузера стираются cookie, данные сайтов и кэш. Если система выгрузила браузер сама, очистка пройдёт при следующем запуске.",
            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
        )
        SwitchCard("Очищать при закрытии", if (AutoClear.enabled) "Включено" else "Выключено", AutoClear.enabled) {
            AutoClear.turn(it)
        }
        Vis(visible = AutoClear.enabled) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                SwitchCard("Историю тоже", "Посещения и поисковые запросы", AutoClear.history) { AutoClear.turnHistory(it) }
                Text(
                    "Не очищать эти сайты", style = MaterialTheme.typography.titleSmall,
                    color = cs.onSurfaceVariant, modifier = Modifier.padding(top = 6.dp, start = 4.dp)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PrettyField(
                        "Сайт", field, { field = it }, "например, vk.com", Icons.Rounded.Public,
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri)
                    )
                    Spacer(Modifier.width(8.dp))
                    FilledTonalButton(
                        onClick = {
                            val h = hostOf(normalizeUrl(field.trim()) ?: "https://" + field.trim())
                            if (field.isNotBlank() && !AutoClear.isKept(h)) AutoClear.toggleKeep(h)
                            haptics.confirm()
                            field = ""
                        },
                        enabled = field.isNotBlank(),
                        modifier = Modifier.height(56.dp)
                    ) { Text("Добавить") }
                }
                AutoClear.keep.sorted().forEach { h ->
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(cs.surfaceContainerHigh)
                            .padding(start = 18.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(h, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        IconButton(onClick = { haptics.tick(); AutoClear.toggleKeep(h) }) {
                            Icon(Icons.Rounded.Close, "Убрать", tint = cs.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

/* ───────────────────────────── QR-код и скриншот страницы ───────────────────────────── */

private fun qrMatrix(text: String): BitMatrix? = runCatching {
    QRCodeWriter().encode(
        text, BarcodeFormat.QR_CODE, 0, 0,
        mapOf(EncodeHintType.MARGIN to 0, EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M)
    )
}.getOrNull()

/** QR-код из круглых точек и скруглённых «глаз» в цвете акцента. */
@Composable
private fun QrCodeView(text: String, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val m = remember(text) { qrMatrix(text) } ?: return
    val fg = cs.primary
    val bg = cs.surfaceContainerLowest
    Box(modifier.clip(RoundedCornerShape(28.dp)).background(bg).padding(18.dp)) {
        Canvas(Modifier.fillMaxSize()) {
            val n = m.width
            val cell = size.minDimension / n
            fun finder(x: Int, y: Int) = (x < 7 && y < 7) || (x >= n - 7 && y < 7) || (x < 7 && y >= n - 7)
            for (y in 0 until n) for (x in 0 until n) {
                if (!m.get(x, y) || finder(x, y)) continue
                drawCircle(fg, radius = cell * 0.42f, center = Offset((x + 0.5f) * cell, (y + 0.5f) * cell))
            }
            for ((fx, fy) in listOf(0 to 0, n - 7 to 0, 0 to n - 7)) {
                val o = Offset(fx * cell, fy * cell)
                drawRoundRect(fg, o, Size(7 * cell, 7 * cell), CornerRadius(cell * 2.2f))
                drawRoundRect(bg, Offset(o.x + cell, o.y + cell), Size(5 * cell, 5 * cell), CornerRadius(cell * 1.6f))
                drawRoundRect(fg, Offset(o.x + 2 * cell, o.y + 2 * cell), Size(3 * cell, 3 * cell), CornerRadius(cell))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShareSheet(url: String, title: String, onShot: () -> Unit, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val context = LocalContext.current
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                title.ifBlank { hostOf(url) }, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center
            )
            Text(
                hostOf(url), style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 18.dp)
            )
            PopIn(60) { QrCodeView(url, Modifier.size(250.dp)) }
            Text(
                "Наведите камеру другого телефона, чтобы открыть страницу",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant, textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 14.dp, bottom = 18.dp)
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ShareAction(Icons.Rounded.ContentCopy, "Копировать", 0, Modifier.weight(1f)) {
                    (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                        .setPrimaryClip(ClipData.newPlainText("url", url))
                    Toast.makeText(context, "Ссылка скопирована", Toast.LENGTH_SHORT).show()
                }
                ShareAction(Icons.Rounded.Share, "Отправить", 1, Modifier.weight(1f)) {
                    runCatching {
                        context.startActivity(
                            Intent.createChooser(
                                Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, url), null
                            )
                        )
                    }
                }
                ShareAction(Icons.Rounded.Screenshot, "Скриншот", 2, Modifier.weight(1f)) { haptics.confirm(); onShot() }
            }
            Spacer(Modifier.navigationBarsPadding().height(20.dp))
        }
    }
}

@Composable
private fun ShareAction(icon: ImageVector, label: String, shape: Int, modifier: Modifier, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.88f else 1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "sa"
    )
    Column(
        modifier.scale(scale).clip(RoundedCornerShape(24.dp)).background(cs.surfaceContainerHigh)
            .clickable(interactionSource = src, indication = LocalIndication.current) { haptics.tick(); onClick() }
            .padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier.size(44.dp).clip(uiShape(shape)).background(cs.primaryContainer),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(22.dp)) }
        Spacer(Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}

/** Снимок всей страницы. Возвращает картинку и признак, что очень длинную страницу пришлось обрезать. */
@Suppress("DEPRECATION")
private fun captureFullPage(wv: WebView): Pair<Bitmap, Boolean>? = runCatching {
    val w = wv.width
    if (w <= 0) return null
    val full = (wv.contentHeight * wv.scale).toInt().coerceAtLeast(wv.height)
    val maxH = minOf(20000, (120_000_000L / (w * 4L)).toInt())
    val h = minOf(full, maxH)
    val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val c = android.graphics.Canvas(bmp)
    val sx = wv.scrollX
    val sy = wv.scrollY
    wv.scrollTo(0, 0)
    wv.draw(c)
    wv.scrollTo(sx, sy)
    bmp to (h < full)
}.getOrNull()

private fun shotFile(ctx: Context, bmp: Bitmap): File {
    val dir = File(ctx.cacheDir, "shots").apply { mkdirs() }
    dir.listFiles()?.forEach { it.delete() }
    val f = File(dir, "Sivo_" + SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date()) + ".jpg")
    f.outputStream().use { bmp.compress(Bitmap.CompressFormat.JPEG, 92, it) }
    return f
}

private fun saveToGallery(ctx: Context, bmp: Bitmap): Boolean = runCatching {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return false
    val values = android.content.ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, "Sivo_" + System.currentTimeMillis() + ".jpg")
        put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Sivo")
    }
    val uri = ctx.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
    ctx.contentResolver.openOutputStream(uri)?.use { bmp.compress(Bitmap.CompressFormat.JPEG, 92, it) } ?: return false
    true
}.getOrDefault(false)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShotSheet(bmp: Bitmap, cut: Boolean, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }
    val img = remember(bmp) { bmp.asImageBitmap() }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
            Text(
                "Скриншот страницы", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp)
            )
            Text(
                if (cut) "Страница очень длинная, сохранена её верхняя часть" else "${bmp.width} × ${bmp.height}",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp, bottom = 14.dp)
            )
            PopIn(40) {
                Box(
                    Modifier.fillMaxWidth().height(380.dp).clip(RoundedCornerShape(24.dp))
                        .background(cs.surfaceContainerHighest).verticalScroll(rememberScrollState())
                ) {
                    Image(img, null, modifier = Modifier.fillMaxWidth(), contentScale = ContentScale.FillWidth)
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        haptics.confirm()
                        busy = true
                        scope.launch {
                            val f = withContext(Dispatchers.IO) { runCatching { shotFile(context, bmp) }.getOrNull() }
                            busy = false
                            if (f == null) return@launch
                            val uri = FileProvider.getUriForFile(context, context.packageName + ".files", f)
                            runCatching {
                                context.startActivity(
                                    Intent.createChooser(
                                        Intent(Intent.ACTION_SEND).setType("image/jpeg")
                                            .putExtra(Intent.EXTRA_STREAM, uri)
                                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION), null
                                    )
                                )
                            }
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.weight(1f).height(56.dp)
                ) {
                    Icon(Icons.Rounded.Share, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Отправить")
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    FilledTonalButton(
                        onClick = {
                            haptics.confirm()
                            busy = true
                            scope.launch {
                                val ok = withContext(Dispatchers.IO) { saveToGallery(context, bmp) }
                                busy = false
                                Toast.makeText(
                                    context, if (ok) "Сохранено в Галерею, папка Sivo" else "Не удалось сохранить",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        enabled = !busy,
                        modifier = Modifier.weight(1f).height(56.dp)
                    ) {
                        Icon(Icons.Rounded.PhotoLibrary, null)
                        Spacer(Modifier.width(8.dp))
                        Text("В галерею")
                    }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

/* ───────────────────────────── Группы вкладок ───────────────────────────── */

private val GROUP_COLORS = listOf(
    Color(0xFF4285F4), Color(0xFFEA4335), Color(0xFFF9AB00), Color(0xFF34A853),
    Color(0xFFA142F4), Color(0xFF12B5CB), Color(0xFFF538A0), Color(0xFFFA7B17)
)

private class TabGroup(val id: Int, name: String, color: Int) {
    var name by mutableStateOf(name)
    var color by mutableIntStateOf(color)
    val tint: Color get() = GROUP_COLORS[color.coerceIn(0, GROUP_COLORS.lastIndex)]
}

private object TabGroups {
    val list = mutableStateListOf<TabGroup>()
    private var next = 1

    fun create(name: String, color: Int): TabGroup {
        val g = TabGroup(next++, name.ifBlank { "Группа ${list.size + 1}" }, color)
        list.add(g)
        return g
    }

    fun byId(id: Int): TabGroup? = list.firstOrNull { it.id == id }
}

@Composable
private fun GroupDialog(initial: TabGroup?, onDismiss: () -> Unit, onSave: (String, Int) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var color by remember { mutableIntStateOf(initial?.color ?: (TabGroups.list.size % GROUP_COLORS.size)) }
    FancyDialog(onDismiss) {
        Text(
            if (initial == null) "Новая группа" else "Группа",
            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))
        PrettyField("Название", name, { name = it }, "Например, Учёба", Icons.Rounded.Edit)
        Spacer(Modifier.height(16.dp))
        Text("Цвет", style = MaterialTheme.typography.labelLarge, color = cs.onSurfaceVariant)
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            GROUP_COLORS.forEachIndexed { i, c ->
                val sel = i == color
                val s by animateFloatAsState(
                    if (sel) 1.15f else 1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "gc"
                )
                Box(
                    Modifier.size(30.dp).scale(s).clip(CircleShape).background(c)
                        .border(3.dp, if (sel) cs.onSurface else Color.Transparent, CircleShape)
                        .clickable { haptics.tick(); color = i }
                )
            }
        }
        Spacer(Modifier.height(22.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onDismiss) { Text("Отмена") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { haptics.confirm(); onSave(name.trim(), color) }) { Text("Сохранить") }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun GroupChip(label: String, color: Color?, count: Int, selected: Boolean, onClick: () -> Unit, onLong: (() -> Unit)? = null) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val bg by animateColorAsState(if (selected) cs.secondaryContainer else cs.surfaceContainerHigh, tween(220), label = "gcb")
    Row(
        Modifier.clip(CircleShape).background(bg)
            .combinedClickable(
                onClick = { haptics.tick(); onClick() },
                onLongClick = onLong?.let { f -> { haptics.confirm(); f() } }
            )
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (color != null) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(color))
            Spacer(Modifier.width(8.dp))
        }
        Text(label, style = MaterialTheme.typography.labelLarge, color = if (selected) cs.onSecondaryContainer else cs.onSurface)
        if (count > 0) {
            Spacer(Modifier.width(6.dp))
            Text(count.toString(), style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MoveToGroupSheet(tab: BrowserTab, onNewGroup: () -> Unit, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            Text(
                "Переместить в группу", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp, bottom = 10.dp)
            )
            @Composable
            fun row(label: String, color: Color?, checked: Boolean, icon: ImageVector?, onClick: () -> Unit) {
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .clickable { haptics.tick(); onClick() }
                        .padding(horizontal = 12.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(28.dp), contentAlignment = Alignment.Center) {
                        if (color != null) Box(Modifier.size(16.dp).clip(CircleShape).background(color))
                        else if (icon != null) Icon(icon, null, tint = cs.onSurfaceVariant)
                    }
                    Spacer(Modifier.width(14.dp))
                    Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    if (checked) Icon(Icons.Rounded.Check, null, tint = cs.primary)
                }
            }
            TabGroups.list.forEach { g ->
                row(g.name, g.tint, tab.group == g.id, null) { tab.group = g.id; onDismiss() }
            }
            row("Без группы", null, tab.group == 0, Icons.Rounded.Close) { tab.group = 0; onDismiss() }
            row("Новая группа…", null, false, Icons.Rounded.Add) { onNewGroup() }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

/* ───────────────────────────── Виджет на рабочий стол ───────────────────────────── */

private fun wxLabel(code: Int): String = when (code) {
    0 -> "Ясно"
    1, 2 -> "Переменная облачность"
    3 -> "Пасмурно"
    45, 48 -> "Туман"
    in 51..67 -> "Дождь"
    in 71..77 -> "Снег"
    in 80..82 -> "Ливень"
    85, 86 -> "Снегопад"
    in 95..99 -> "Гроза"
    else -> ""
}

class SivoWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { draw(context, manager, it) }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_FACT) {
            val p = context.getSharedPreferences("aurora", Context.MODE_PRIVATE)
            p.edit().putInt("widget_fact", p.getInt("widget_fact", 0) + 1).apply()
            refresh(context)
        }
    }

    companion object {
        private const val ACTION_FACT = "io.github.cloaxyx.sivo.WIDGET_FACT"

        fun refresh(context: Context) {
            runCatching {
                val m = AppWidgetManager.getInstance(context)
                m.getAppWidgetIds(ComponentName(context, SivoWidget::class.java)).forEach { draw(context, m, it) }
            }
        }

        fun saveWeather(context: Context, w: CityWeather) {
            if (w.temp == Int.MIN_VALUE) return
            context.getSharedPreferences("aurora", Context.MODE_PRIVATE).edit()
                .putString("widget_wx_name", w.name).putInt("widget_wx_temp", w.temp).putInt("widget_wx_code", w.code)
                .apply()
            refresh(context)
        }

        private fun draw(context: Context, manager: AppWidgetManager, id: Int) {
            val p = context.getSharedPreferences("aurora", Context.MODE_PRIVATE)
            val v = RemoteViews(context.packageName, R.layout.widget_sivo)
            val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
            v.setTextViewText(
                R.id.w_greet,
                when (hour) {
                    in 5..11 -> "Доброе утро"
                    in 12..17 -> "Добрый день"
                    in 18..22 -> "Добрый вечер"
                    else -> "Доброй ночи"
                }
            )
            v.setTextViewText(
                R.id.w_date,
                SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date()).replaceFirstChar { it.uppercase() }
            )
            if (p.contains("widget_wx_temp")) {
                val t = p.getInt("widget_wx_temp", 0)
                v.setTextViewText(R.id.w_temp, (if (t > 0) "+$t" else "$t") + "°")
                v.setTextViewText(R.id.w_cond, wxLabel(p.getInt("widget_wx_code", -1)).ifEmpty { p.getString("widget_wx_name", "") ?: "" })
                v.setViewVisibility(R.id.w_wx, android.view.View.VISIBLE)
            } else {
                v.setViewVisibility(R.id.w_wx, android.view.View.GONE)
            }
            val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            val idx = (p.getInt("widget_fact", 0) + day) % RANDOM_FACTS.size
            v.setTextViewText(R.id.w_fact, RANDOM_FACTS[idx])

            val flags = PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            val open = PendingIntent.getActivity(
                context, 10, Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), flags
            )
            val search = PendingIntent.getActivity(
                context, 11,
                Intent(context, MainActivity::class.java).putExtra("sivo_search", true).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                flags
            )
            val fact = PendingIntent.getBroadcast(
                context, 12, Intent(context, SivoWidget::class.java).setAction(ACTION_FACT), flags
            )
            v.setOnClickPendingIntent(R.id.w_head, open)
            v.setOnClickPendingIntent(R.id.w_search, search)
            v.setOnClickPendingIntent(R.id.w_fact, fact)
            manager.updateAppWidget(id, v)
        }
    }
}

/* ───────────────────────────── Блокировщик рекламы и трекеров ───────────────────────────── */

private val AD_DOMAINS = hashSetOf(
    // Google
    "doubleclick.net", "googlesyndication.com", "googleadservices.com", "google-analytics.com",
    "googletagmanager.com", "googletagservices.com", "adservice.google.com", "adservice.google.ru",
    "imasdk.googleapis.com", "app-measurement.com",
    // Яндекс, Mail.ru, VK и Рунет
    "an.yandex.ru", "mc.yandex.ru", "yabs.yandex.ru", "adfstat.yandex.ru", "yandexadexchange.net",
    "adfox.ru", "adfox.yandex.ru", "adriver.ru", "top-fwz1.mail.ru", "top.mail.ru", "ad.mail.ru",
    "r3.mail.ru", "ads.vk.com", "ad.vk.com", "counter.yadro.ru", "betweendigital.com", "buzzoola.com",
    "otm-r.com", "relap.io", "smi2.ru", "smi2.net", "lentainform.com", "directadvert.ru", "adhigh.net",
    "tns-counter.ru", "mediametrics.ru", "begun.ru", "sape.ru", "ad.adriver.ru", "soloway.ru",
    // Соцсети
    "connect.facebook.net", "an.facebook.com", "pixel.facebook.com", "ads-twitter.com",
    "analytics.twitter.com", "ads.linkedin.com", "px.ads.linkedin.com", "analytics.tiktok.com",
    "ads.tiktok.com", "ads.pinterest.com", "ct.pinterest.com", "sc-static.net", "tr.snapchat.com",
    // Рекламные сети
    "criteo.com", "criteo.net", "taboola.com", "outbrain.com", "adnxs.com", "amazon-adsystem.com",
    "moatads.com", "pubmatic.com", "rubiconproject.com", "openx.net", "casalemedia.com",
    "advertising.com", "smartadserver.com", "adform.net", "adsrvr.org", "bidswitch.net",
    "media.net", "sharethrough.com", "teads.tv", "yieldmo.com", "3lift.com", "triplelift.com",
    "indexww.com", "contextweb.com", "spotxchange.com", "spotx.tv", "zedo.com", "popads.net",
    "popcash.net", "propellerads.com", "adsterra.com", "exoclick.com", "mgid.com", "revcontent.com",
    "adcolony.com", "applovin.com", "inmobi.com", "unityads.unity3d.com", "adsafeprotected.com",
    "doubleverify.com", "serving-sys.com", "flashtalking.com", "lijit.com", "sovrn.com",
    "33across.com", "gumgum.com", "kargo.com", "onetag-sys.com", "adition.com", "yieldlab.net",
    "stickyadstv.com", "mookie1.com", "adtech.de", "adgrx.com", "admixer.net", "hilltopads.net",
    "juicyads.com", "trafficjunky.net", "clickadu.com", "a-ads.com", "coinzilla.com",
    // Аналитика и слежка
    "scorecardresearch.com", "quantserve.com", "quantcount.com", "chartbeat.com", "chartbeat.net",
    "hotjar.com", "hotjar.io", "mixpanel.com", "segment.io", "cdn.segment.com", "api.segment.io",
    "crazyegg.com", "fullstory.com", "mouseflow.com", "clarity.ms", "bat.bing.com",
    "appsflyer.com", "adjust.com", "branch.io", "kochava.com", "amplitude.com", "heap.io",
    "heapanalytics.com", "luckyorange.com", "luckyorange.net", "inspectlet.com", "smartlook.com",
    "newrelic.com", "nr-data.net", "bluekai.com", "krxd.net", "demdex.net",
    "omtrdc.net", "everesttech.net", "agkn.com", "rlcdn.com", "exelator.com", "crwdcntrl.net",
    "eyeota.net", "tapad.com", "adsymptotic.com", "comscore.com", "imrworldwide.com", "statcounter.com"
)

private val ADHIDE_JS = """(function(){if(document.getElementById('sivo-ab'))return;var s=document.createElement('style');s.id='sivo-ab';s.textContent='ins.adsbygoogle,.adsbygoogle,[id^="google_ads_"],[id^="div-gpt-ad"],[data-ad-slot],[data-google-query-id],iframe[src*="doubleclick.net"],iframe[src*="googlesyndication"],[id^="yandex_rtb"],[id^="adfox_"],.yandex-rtb,amp-ad,.taboola,[id^="taboola-"],.OUTBRAIN,[id^="mgid"],.mgbox,[id^="smi2"],[class^="smi2"]{display:none!important}';(document.head||document.documentElement).appendChild(s);})();"""

private object AdBlock {
    private var prefs: SharedPreferences? = null
    var enabled by mutableStateOf(true)
        private set
    @Volatile private var on = true
    var allowed by mutableStateOf(emptySet<String>())
        private set
    @Volatile private var allowedRaw = emptySet<String>()
    var today by mutableIntStateOf(0)
        private set
    var total by mutableIntStateOf(0)
        private set
    private var day = ""
    private var dirty = 0

    private fun todayKey(): String = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())

    fun init(p: SharedPreferences) {
        prefs = p
        enabled = p.getBoolean("adblock", true)
        on = enabled
        allowed = p.getStringSet("adblock_allow", null)?.toSet() ?: emptySet()
        allowedRaw = allowed
        total = p.getInt("adblock_total", 0)
        day = p.getString("adblock_day", "") ?: ""
        today = if (day == todayKey()) p.getInt("adblock_today", 0) else 0
    }

    fun turn(v: Boolean) {
        enabled = v
        on = v
        prefs?.edit()?.putBoolean("adblock", v)?.apply()
    }

    fun isAllowed(host: String): Boolean = (normHost(host) ?: "") in allowed

    fun toggleSite(host: String) {
        val h = normHost(host) ?: return
        allowed = if (h in allowed) allowed - h else allowed + h
        allowedRaw = allowed
        prefs?.edit()?.putStringSet("adblock_allow", allowed)?.apply()
    }

    /** Работает ли блокировка на этой странице. */
    fun activeFor(pageHost: String): Boolean = on && (normHost(pageHost) ?: "") !in allowedRaw

    private fun matches(h: String): Boolean {
        var x = h.lowercase()
        while (true) {
            if (x in AD_DOMAINS) return true
            val i = x.indexOf('.')
            if (i < 0) return false
            x = x.substring(i + 1)
        }
    }

    /** Вызывается из фонового потока WebView. */
    fun shouldBlock(host: String, pageHost: String): Boolean {
        if (!activeFor(pageHost)) return false
        if (pageHost.isNotEmpty() && matches(pageHost)) return false
        return matches(host)
    }

    /** Только на главном потоке. */
    fun counted() {
        val k = todayKey()
        if (k != day) {
            day = k
            today = 0
        }
        today += 1
        total += 1
        dirty += 1
        if (dirty >= 25) flush()
    }

    fun flush() {
        if (dirty == 0) return
        dirty = 0
        prefs?.edit()?.putInt("adblock_today", today)?.putInt("adblock_total", total)
            ?.putString("adblock_day", day)?.apply()
    }

    fun empty(): WebResourceResponse = WebResourceResponse("text/plain", "utf-8", ByteArrayInputStream(ByteArray(0)))
}

@Composable
private fun StatCard(label: String, value: Int, shape: Int, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val n by animateIntAsState(value, tween(800), label = "stat")
    Column(modifier.clip(RoundedCornerShape(24.dp)).background(cs.primaryContainer).padding(18.dp)) {
        Box(
            Modifier.size(40.dp).clip(uiShape(shape)).background(cs.primary),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Rounded.Shield, null, tint = cs.onPrimary, modifier = Modifier.size(20.dp)) }
        Spacer(Modifier.height(12.dp))
        Text(
            "%,d".format(n).replace(',', ' '), style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold, color = cs.onPrimaryContainer
        )
        Text(label, style = MaterialTheme.typography.bodyMedium, color = cs.onPrimaryContainer.copy(alpha = 0.75f))
    }
}

@Composable
private fun AdBlockPage() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "Убирает рекламу и счётчики слежки. Страницы грузятся быстрее и тратят меньше трафика.",
            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
        )
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(cs.surfaceContainerHigh)
                .clickable { haptics.tick(); AdBlock.turn(!AdBlock.enabled) }
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Блокировать рекламу", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (AdBlock.enabled) "Включено" else "Выключено",
                    style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant
                )
            }
            Switch(checked = AdBlock.enabled, onCheckedChange = { haptics.tick(); AdBlock.turn(it) })
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("Сегодня", AdBlock.today, 0, Modifier.weight(1f))
            StatCard("За всё время", AdBlock.total, 1, Modifier.weight(1f))
        }
        if (AdBlock.allowed.isNotEmpty()) {
            Text(
                "Отключено на сайтах", style = MaterialTheme.typography.titleSmall,
                color = cs.onSurfaceVariant, modifier = Modifier.padding(top = 6.dp, start = 4.dp)
            )
            AdBlock.allowed.sorted().forEach { h ->
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(cs.surfaceContainerHigh)
                        .padding(start = 18.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(h, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    TextButton(onClick = { haptics.tick(); AdBlock.toggleSite(h) }) { Text("Включить") }
                }
            }
        }
    }
}

/* ───────────────────────────── Режим чтения ───────────────────────────── */

private fun cssHex(c: Color): String = String.format("#%06X", c.toArgb() and 0xFFFFFF)

private fun readerJs(bg: Color, fg: Color, acc: Color, muted: Color): String = """
(function(){try{
var cands=new Map();var ps=document.querySelectorAll('p');
for(var i=0;i<ps.length;i++){var p=ps[i];var t=(p.innerText||'').trim();if(t.length<40)continue;
var a=p.parentElement;if(!a)continue;cands.set(a,(cands.get(a)||0)+t.length);
var b=a.parentElement;if(b)cands.set(b,(cands.get(b)||0)+t.length/2);}
var best=null,score=0;cands.forEach(function(v,k){if(v>score){score=v;best=k;}});
if(!best||score<400)return 'none';
var c=best.cloneNode(true);
c.querySelectorAll('script,style,noscript,iframe,form,button,input,select,textarea,nav,aside,footer,svg,canvas,video,audio,object,embed,h1').forEach(function(x){x.remove();});
c.querySelectorAll('img').forEach(function(im){var s=im.getAttribute('data-src')||im.getAttribute('data-lazy-src')||im.getAttribute('data-original');if(s)im.setAttribute('src',s);});
c.querySelectorAll('*').forEach(function(x){['style','class','id','width','height','align'].forEach(function(n){x.removeAttribute(n);});});
var h1=document.querySelector('h1');var title=(h1&&h1.innerText.trim())||document.title||'';
var words=(c.innerText||'').trim().split(/\s+/).length;var min=Math.max(1,Math.round(words/180));
var host=location.hostname.replace(/^www\./,'');
var esc=function(s){var d=document.createElement('div');d.textContent=s;return d.innerHTML;};
var css='html,body{background:%BG%!important;color:%FG%!important;margin:0}'+
'#sivo-r{max-width:680px;margin:0 auto;padding:28px 22px 96px;font:19px/1.7 Roboto,"Noto Sans",sans-serif;overflow-wrap:break-word}'+
'#sivo-r h1{font-size:30px;line-height:1.25;margin:6px 0 24px}'+
'#sivo-r .m{color:%MUTED%;font-size:15px}'+
'#sivo-r a{color:%ACC%}'+
'#sivo-r img,#sivo-r figure{max-width:100%!important;height:auto!important;border-radius:18px;margin:12px 0}'+
'#sivo-r h2,#sivo-r h3{line-height:1.3;margin-top:1.6em}'+
'#sivo-r blockquote{margin:1em 0;padding:4px 18px;border-left:4px solid %ACC%;color:%MUTED%}'+
'#sivo-r pre{overflow:auto;white-space:pre-wrap}#sivo-r table{display:block;overflow:auto}';
document.head.innerHTML='<meta name="viewport" content="width=device-width,initial-scale=1"><title>'+esc(document.title)+'</title><style>'+css+'</style>';
document.body.removeAttribute('class');document.body.removeAttribute('style');
document.body.innerHTML='<div id="sivo-r"><div class="m">'+esc(host)+' · '+min+' мин чтения</div><h1>'+esc(title)+'</h1>'+c.innerHTML+'</div>';
window.scrollTo(0,0);return 'ok';
}catch(e){return 'err';}})();
""".replace("%BG%", cssHex(bg)).replace("%FG%", cssHex(fg)).replace("%ACC%", cssHex(acc)).replace("%MUTED%", cssHex(muted))

/* ───────────────────────────── Перевод страниц ───────────────────────────── */

/** Берёт кусок текста страницы и язык из разметки, чтобы определить язык. */
private const val TR_SAMPLE_JS = """
(function(){try{
var r=document.querySelector('article,main')||document.body;
var t=(r.innerText||'').replace(/\s+/g,' ').trim().slice(0,800);
return JSON.stringify({l:(document.documentElement.lang||'').toLowerCase(),t:t});
}catch(e){return '{}';}})();
"""

/** Собирает текстовые узлы страницы и запоминает их, чтобы потом подставить перевод. */
private const val TR_COLLECT_JS = """
(function(){try{
var skip={SCRIPT:1,STYLE:1,NOSCRIPT:1,CODE:1,PRE:1,TEXTAREA:1,INPUT:1,SELECT:1,OPTION:1,IFRAME:1,CANVAS:1,MATH:1};
var nodes=[],orig=[],lead=[],trail=[],texts=[],chars=0;
var w=document.createTreeWalker(document.body,NodeFilter.SHOW_TEXT,{acceptNode:function(n){
  var p=n.parentElement;if(!p)return NodeFilter.FILTER_REJECT;
  if(skip[String(p.tagName).toUpperCase()])return NodeFilter.FILTER_REJECT;
  if(p.isContentEditable)return NodeFilter.FILTER_REJECT;
  if(p.closest('[translate=no],.notranslate'))return NodeFilter.FILTER_REJECT;
  var t=n.nodeValue;if(!t||!/\p{L}/u.test(t))return NodeFilter.FILTER_REJECT;
  return NodeFilter.FILTER_ACCEPT;}});
var n;
while((n=w.nextNode())&&nodes.length<1500&&chars<80000){
  var t=n.nodeValue,m=t.match(/^(\s*)([\s\S]*?)(\s*)${'$'}/);
  if(!m[2])continue;
  nodes.push(n);orig.push(t);lead.push(m[1]);trail.push(m[3]);texts.push(m[2]);chars+=m[2].length;
}
window.__sivoTr={nodes:nodes,orig:orig,lead:lead,trail:trail};
return JSON.stringify(texts);
}catch(e){return '[]';}})();
"""

private const val TR_RESTORE_JS = """
(function(){var T=window.__sivoTr;if(!T)return;
for(var i=0;i<T.nodes.length;i++){T.nodes[i].nodeValue=T.orig[i];}
window.__sivoTr=null;})();
"""

/** Перевод страниц прямо на телефоне (ML Kit): текст не уходит на сервер, язык скачивается один раз. */
private object PageTranslator {
    var offerEnabled by mutableStateOf(true)
        private set
    private var prefs: SharedPreferences? = null
    private val skip = HashSet<String>()
    private val translators = HashMap<String, Translator>()
    private val identifier by lazy {
        LanguageIdentification.getClient(
            LanguageIdentificationOptions.Builder().setConfidenceThreshold(0.5f).build()
        )
    }

    fun init(p: SharedPreferences) {
        prefs = p
        offerEnabled = p.getBoolean("tr_offer", true)
        skip.addAll(p.getStringSet("tr_skip", emptySet()) ?: emptySet())
    }

    fun setOffer(on: Boolean) {
        offerEnabled = on
        prefs?.edit()?.putBoolean("tr_offer", on)?.apply()
    }

    /** Больше не предлагать перевод на этом сайте. */
    fun skipHost(host: String) {
        if (host.isBlank()) return
        skip.add(host)
        prefs?.edit()?.putStringSet("tr_skip", HashSet(skip))?.apply()
    }

    /** Язык системы, если ML Kit умеет переводить на него. */
    val target: String? get() = TranslateLanguage.fromLanguageTag(Locale.getDefault().language)

    val targetName: String
        get() = Locale.forLanguageTag(target ?: "ru").getDisplayLanguage(Locale.forLanguageTag("ru"))

    fun reset(tab: BrowserTab) {
        tab.trGen++
        tab.trState = 0
        tab.trDone = false
        tab.trSrc = ""
    }

    private fun parse(raw: String?): Any? = try {
        if (raw == null || raw == "null") null else JSONTokener(raw).nextValue()
    } catch (_: Exception) {
        null
    }

    /** Определяет язык страницы. Без force просто предлагает перевод, с force отдаёт язык в onFound. */
    fun detect(tab: BrowserTab, view: WebView, url: String, force: Boolean = false, onFound: ((String) -> Unit)? = null) {
        val tgt = target ?: return
        if (!force && (!offerEnabled || tab.trState != 0 || tab.trDone || tab.trChecked == url)) return
        if (Security.mode >= 4 || tab.reader) return
        if (!(url.startsWith("http://") || url.startsWith("https://"))) return
        if (!force && skip.contains(hostOf(url))) return
        tab.trChecked = url
        val gen = tab.trGen
        view.evaluateJavascript(TR_SAMPLE_JS) { raw ->
            if (tab.trGen != gen) return@evaluateJavascript
            val o = runCatching { JSONObject(parse(raw) as String) }.getOrNull() ?: return@evaluateJavascript
            val htmlLang = o.optString("l").substringBefore('-').substringBefore('_')
            val text = o.optString("t")
            fun found(src: String?) {
                if (tab.trGen != gen) return
                val code = src?.let { TranslateLanguage.fromLanguageTag(it) }
                if (code == null || code == tgt) {
                    onFound?.invoke("")
                    return
                }
                tab.trSrc = code
                if (onFound != null) onFound(code) else tab.trState = 1
            }
            if (text.length >= 40) {
                identifier.identifyLanguage(text)
                    .addOnSuccessListener { tag -> found(if (tag == "und") htmlLang else tag) }
                    .addOnFailureListener { found(htmlLang) }
            } else found(htmlLang)
        }
    }

    /** Вручную из меню: сначала определяем язык, потом переводим. */
    fun manual(context: Context, tab: BrowserTab) {
        if (tab.trSrc.isNotBlank()) {
            translate(context, tab)
            return
        }
        detect(tab, tab.webView, tab.url, force = true) { code ->
            if (code.isBlank()) {
                Toast.makeText(context, "Страница уже на вашем языке или язык не поддерживается", Toast.LENGTH_SHORT).show()
            } else translate(context, tab)
        }
    }

    fun translate(context: Context, tab: BrowserTab) {
        val tgt = target ?: return
        val src = tab.trSrc
        if (src.isBlank() || tab.trState == 2) return
        val gen = tab.trGen
        tab.trState = 2
        tab.trMsg = "Загружаю язык…"
        val tr = translators.getOrPut("$src>$tgt") {
            Translation.getClient(
                TranslatorOptions.Builder().setSourceLanguage(src).setTargetLanguage(tgt).build()
            )
        }
        tr.downloadModelIfNeeded(DownloadConditions.Builder().build())
            .addOnSuccessListener {
                if (tab.trGen != gen) return@addOnSuccessListener
                tab.trMsg = "Перевожу…"
                tab.webView.evaluateJavascript(TR_COLLECT_JS) { raw ->
                    if (tab.trGen != gen) return@evaluateJavascript
                    val arr = runCatching { JSONArray(parse(raw) as String) }.getOrNull()
                    if (arr == null || arr.length() == 0) {
                        tab.trState = 0
                        Toast.makeText(context, "На странице нет текста для перевода", Toast.LENGTH_SHORT).show()
                        return@evaluateJavascript
                    }
                    run(tr, tab, gen, List(arr.length()) { arr.getString(it) })
                }
            }
            .addOnFailureListener {
                if (tab.trGen != gen) return@addOnFailureListener
                tab.trState = 1
                Toast.makeText(context, "Не удалось загрузить язык. Нужен интернет.", Toast.LENGTH_LONG).show()
            }
    }

    private fun run(tr: Translator, tab: BrowserTab, gen: Int, texts: List<String>) {
        val out = ArrayList<String>(texts.size)
        val cache = HashMap<String, String>()
        var sent = 0
        fun flush() {
            if (out.size <= sent) return
            val part = JSONArray(out.subList(sent, out.size))
            tab.webView.evaluateJavascript(
                "(function(s,a){var T=window.__sivoTr;if(!T)return;" +
                    "for(var i=0;i<a.length;i++){var n=T.nodes[s+i];" +
                    "if(n&&a[i]!=null)n.nodeValue=T.lead[s+i]+a[i]+T.trail[s+i];}})($sent,$part)",
                null
            )
            sent = out.size
        }
        fun step(i: Int) {
            if (tab.trGen != gen) return
            if (i >= texts.size) {
                flush()
                tab.trDone = true
                tab.trState = 3
                return
            }
            val t = texts[i]
            val hit = cache[t]
            if (hit != null) {
                out.add(hit)
                if (out.size - sent >= 30) flush()
                step(i + 1)
                return
            }
            tr.translate(t)
                .addOnSuccessListener { r ->
                    cache[t] = r
                    out.add(r)
                    if (out.size - sent >= 30) flush()
                    step(i + 1)
                }
                .addOnFailureListener {
                    out.add(t)
                    step(i + 1)
                }
        }
        step(0)
    }

    fun restore(tab: BrowserTab) {
        tab.trGen++
        tab.webView.evaluateJavascript(TR_RESTORE_JS, null)
        tab.trDone = false
        tab.trState = 0
    }
}

/** Небольшая плашка внизу страницы: исчезает сама и закрывает только свою площадь. */
@Composable
private fun TranslateBanner(tab: BrowserTab, onTranslate: () -> Unit, onOriginal: () -> Unit, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Surface(
        shape = CircleShape,
        color = cs.surfaceContainerHighest,
        contentColor = cs.onSurface,
        tonalElevation = 3.dp,
        shadowElevation = 6.dp
    ) {
        Row(
            Modifier.height(44.dp).padding(start = 14.dp, end = 4.dp).animateContentSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when (tab.trState) {
                1 -> {
                    Icon(Icons.Rounded.Translate, null, tint = cs.primary, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Перевести на ${PageTranslator.targetName}?",
                        style = MaterialTheme.typography.labelLarge, maxLines = 1
                    )
                    TextButton(onClick = onTranslate, contentPadding = PaddingValues(horizontal = 10.dp)) { Text("Да") }
                    IconButton(onClick = onDismiss, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Rounded.Close, "Не предлагать для этого сайта", modifier = Modifier.size(18.dp))
                    }
                }
                2 -> {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(10.dp))
                    Text(tab.trMsg, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                    Spacer(Modifier.width(14.dp))
                }
                else -> {
                    Icon(Icons.Rounded.Check, null, tint = cs.primary, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Переведено", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                    TextButton(onClick = onOriginal, contentPadding = PaddingValues(horizontal = 10.dp)) { Text("Оригинал") }
                }
            }
        }
    }
}

/* ───────────────────────────── VPN ───────────────────────────── */

/** Следит за VPN и умеет определить страну выхода, чтобы подобрать под неё данные. */
private object VpnWatch {
    class Geo(val code: String, val country: String, val city: String, val tz: String)

    var active by mutableStateOf(false)
        private set
    var offer by mutableStateOf(false)
    var offerEnabled by mutableStateOf(true)
        private set
    private var asked = false
    private var appCtx: Context? = null
    private var pending = false
    private var started = false
    private var prefs: SharedPreferences? = null
    private var cm: ConnectivityManager? = null
    private val main = Handler(Looper.getMainLooper())

    fun init(p: SharedPreferences) {
        prefs = p
        offerEnabled = p.getBoolean("vpn_offer", true)
    }

    fun changeOffer(on: Boolean) {
        offerEnabled = on
        prefs?.edit()?.putBoolean("vpn_offer", on)?.apply()
        if (!on) {
            offer = false
            pending = false
        }
    }

    /** Вызывается, когда загружена страница сайта: только теперь показываем предложение. */
    fun onSite() {
        if (pending && active && offerEnabled) {
            pending = false
            offer = true
        }
    }

    fun start(ctx: Context) {
        if (started) return
        started = true
        appCtx = ctx
        val m = ctx.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return
        cm = m
        recheck()
        runCatching {
            m.registerDefaultNetworkCallback(object : ConnectivityManager.NetworkCallback() {
                override fun onCapabilitiesChanged(network: Network, caps: NetworkCapabilities) {
                    val v = caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
                    main.post { set(v) }
                }

                override fun onLost(network: Network) {
                    main.postDelayed({ recheck() }, 2500)
                }
            })
        }
    }

    private fun recheck() {
        val m = cm ?: return
        val v = runCatching {
            m.getNetworkCapabilities(m.activeNetwork)?.hasTransport(NetworkCapabilities.TRANSPORT_VPN) == true
        }.getOrDefault(false)
        set(v)
        if (!v) asked = false
    }

    private fun set(v: Boolean) {
        val was = active
        active = v
        if (was != v) Security.bump()
        if (v && !asked && Extras.autoVpn) {
            asked = true
            autoApply()
        } else if (v && !asked && offerEnabled) {
            asked = true
            pending = true
        }
        if (!v) {
            offer = false
            pending = false
        }
    }

    /** Определяет страну и часовой пояс по текущему внешнему адресу (через VPN, если он включён). */
    /** Автоподбор: ждём, пока VPN поднимется, и ставим данные его страны без вопросов. */
    private fun autoApply() {
        main.postDelayed({
            lookup { g ->
                if (g != null && active) {
                    val info = Security.applyGeo(g)
                    appCtx?.let { Toast.makeText(it, "Профиль VPN: " + info, Toast.LENGTH_LONG).show() }
                }
            }
        }, 2000)
    }

    fun lookup(onDone: (Geo?) -> Unit) {
        Thread {
            val g = (fetch("https://ipwho.is/?fields=success,country,country_code,city,timezone") { o ->
                if (!o.optBoolean("success", false)) null
                else Geo(
                    o.optString("country_code"), o.optString("country"), o.optString("city"),
                    o.optJSONObject("timezone")?.optString("id").orEmpty()
                )
            } ?: fetch("https://ipapi.co/json/") { o ->
                if (o.has("error")) null
                else Geo(o.optString("country_code"), o.optString("country_name"), o.optString("city"), o.optString("timezone"))
            })?.takeIf { it.code.length == 2 }
            main.post { onDone(g) }
        }.start()
    }

    private fun fetch(url: String, parse: (JSONObject) -> Geo?): Geo? = try {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 6000
        c.readTimeout = 6000
        c.setRequestProperty("Accept", "application/json")
        c.setRequestProperty("User-Agent", "Mozilla/5.0")
        try {
            if (c.responseCode != 200) null
            else parse(JSONObject(c.inputStream.bufferedReader().use { it.readText() }))
        } finally {
            c.disconnect()
        }
    } catch (_: Exception) {
        null
    }
}

/** Плашка «Подобрать данные под VPN?»: маленькая и без помех для страницы. */
@Composable
private fun VpnBanner(busy: Boolean, onAccept: () -> Unit, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Surface(
        shape = CircleShape,
        color = cs.surfaceContainerHighest,
        contentColor = cs.onSurface,
        tonalElevation = 3.dp,
        shadowElevation = 6.dp
    ) {
        Row(
            Modifier.height(44.dp).padding(start = 14.dp, end = 4.dp).animateContentSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (busy) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(10.dp))
                Text("Определяю страну VPN…", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                Spacer(Modifier.width(14.dp))
            } else {
                Icon(Icons.Rounded.VpnKey, null, tint = cs.primary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Подобрать данные под ваш VPN?", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                TextButton(onClick = onAccept, contentPadding = PaddingValues(horizontal = 10.dp)) { Text("Да") }
                IconButton(onClick = onDismiss, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Rounded.Close, "Не сейчас", modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

/* ───────────────────────────── Настройка «Маскировки» ───────────────────────────── */

@Composable
private fun MaskChip(text: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(selected = selected, onClick = onClick, label = { Text(text) })
}

@Composable
private fun MaskSection(
    i: Int,
    icon: ImageVector,
    title: String,
    summary: String,
    on: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(28.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp).animateContentSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(44.dp).clip(uiShape(i))
                        .background(if (on) cs.primaryContainer else cs.surfaceContainerHighest),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = if (on) cs.onPrimaryContainer else cs.onSurfaceVariant, modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        summary, style = MaterialTheme.typography.bodySmall,
                        color = cs.onSurfaceVariant, maxLines = 2
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(checked = on, onCheckedChange = { onToggle() })
            }
            if (on) {
                Spacer(Modifier.height(14.dp))
                content()
            }
        }
    }
}

@Composable
private fun HeroLine(icon: ImageVector, text: String, color: Color) {
    Row(Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = color.copy(alpha = 0.8f), modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(10.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium, color = color, maxLines = 1)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MaskStudio(first: Boolean, onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val haptics = LocalHaptics.current
    var opts by remember { mutableIntStateOf(Security.opts) }
    var p by remember { mutableStateOf(Security.profile) }
    var hide by remember { mutableStateOf(Security.hideVpn) }
    var offerVpn by remember { mutableStateOf(VpnWatch.offerEnabled) }
    var zones by remember { mutableStateOf(false) }
    var geoBusy by remember { mutableStateOf(false) }
    var geoNote by remember { mutableStateOf("") }
    var wText by remember { mutableStateOf(p.sw.toString()) }
    var hText by remember { mutableStateOf(p.sh.toString()) }
    fun isOn(bit: Int): Boolean = (opts and bit) != 0
    fun flip(bit: Int) {
        opts = opts xor bit
    }

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Box(Modifier.fillMaxSize()) {
                Column(Modifier.fillMaxSize().statusBarsPadding()) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Закрыть без сохранения") }
                        Column(Modifier.weight(1f)) {
                            Text("Маскировка", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                            Text(
                                "Свои данные для сайтов", style = MaterialTheme.typography.bodySmall,
                                color = cs.onSurfaceVariant
                            )
                        }
                        TextButton(onClick = {
                            p = MaskProfile()
                            opts = MASK_ALL
                            wText = p.sw.toString()
                            hText = p.sh.toString()
                            geoNote = ""
                        }) {
                            Icon(Icons.Rounded.Restore, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Сбросить")
                        }
                    }
                    Column(
                        Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // ── Как вас видят сайты ──
                        Box(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp))
                                .background(Brush.linearGradient(listOf(cs.primaryContainer, lerp(cs.primaryContainer, cs.tertiaryContainer, 0.7f))))
                                .padding(20.dp)
                        ) {
                            Column {
                                Text(
                                    "Так вас видят сайты", style = MaterialTheme.typography.labelLarge,
                                    color = cs.onPrimaryContainer.copy(alpha = 0.75f)
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    if (isOn(MASK_TZ)) zoneNow(p.tz) else "Настоящее время",
                                    style = MaterialTheme.typography.displaySmall,
                                    fontWeight = FontWeight.Bold, color = cs.onPrimaryContainer
                                )
                                Spacer(Modifier.height(10.dp))
                                HeroLine(
                                    Icons.Rounded.Schedule,
                                    if (isOn(MASK_TZ)) zoneTitle(p.tz) + " · " + zoneOffsetLabel(p.tz) else "Часовой пояс как есть",
                                    cs.onPrimaryContainer
                                )
                                HeroLine(
                                    Icons.Rounded.Language,
                                    if (isOn(MASK_LANG)) langName(p.lang) else "Язык как есть",
                                    cs.onPrimaryContainer
                                )
                                HeroLine(
                                    Icons.Rounded.AspectRatio,
                                    if (isOn(MASK_SCREEN)) "${p.sw}×${p.sh}" else "Экран как есть",
                                    cs.onPrimaryContainer
                                )
                                HeroLine(
                                    Icons.Rounded.PhoneAndroid,
                                    if (isOn(MASK_DEV)) p.model + " · Android " + p.android else "Устройство как есть",
                                    cs.onPrimaryContainer
                                )
                            }
                        }

                        // ── VPN ──
                        Surface(shape = RoundedCornerShape(28.dp), color = cs.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp).animateContentSize()) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        Modifier.size(44.dp).clip(uiShape(7)).background(cs.onSecondaryContainer.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Rounded.VpnKey, null, tint = cs.onSecondaryContainer, modifier = Modifier.size(22.dp))
                                    }
                                    Spacer(Modifier.width(14.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            "VPN", style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold, color = cs.onSecondaryContainer
                                        )
                                        Text(
                                            if (VpnWatch.active) "Обнаружен" else "Не обнаружен",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = cs.onSecondaryContainer.copy(alpha = 0.75f)
                                        )
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("Скрывать VPN от сайтов", style = MaterialTheme.typography.bodyMedium, color = cs.onSecondaryContainer)
                                        Text(
                                            "Пока VPN включён, сайты не смогут узнать адрес через WebRTC. Видеозвонки в браузере могут не работать.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = cs.onSecondaryContainer.copy(alpha = 0.7f)
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    Switch(checked = hide, onCheckedChange = { hide = it })
                                }
                                Spacer(Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        "Предлагать подобрать данные при включении VPN",
                                        style = MaterialTheme.typography.bodyMedium, color = cs.onSecondaryContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Switch(checked = offerVpn, onCheckedChange = { offerVpn = it })
                                }
                                Spacer(Modifier.height(10.dp))
                                Button(
                                    enabled = VpnWatch.active && !geoBusy,
                                    onClick = {
                                        haptics.tick()
                                        geoBusy = true
                                        geoNote = ""
                                        VpnWatch.lookup { g ->
                                            geoBusy = false
                                            if (g == null) {
                                                geoNote = "Не удалось определить страну. Проверьте интернет."
                                            } else {
                                                val c = COUNTRIES[g.code.uppercase()]
                                                val zoneOk = g.tz.isNotBlank() && runCatching { java.time.ZoneId.of(g.tz) }.isSuccess
                                                val tz = if (zoneOk) g.tz else (c?.tz ?: p.tz)
                                                val lang = c?.tag ?: p.lang
                                                p = p.copy(tz = tz, lang = lang)
                                                opts = opts or MASK_TZ or MASK_LANG
                                                geoNote = (c?.ru ?: g.country) + " · " + tz + " · " + langName(lang)
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    if (geoBusy) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = cs.onPrimary)
                                        Spacer(Modifier.width(10.dp))
                                        Text("Определяю страну…")
                                    } else {
                                        Icon(Icons.Rounded.Public, null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text("Подобрать данные под VPN")
                                    }
                                }
                                Text(
                                    when {
                                        geoNote.isNotEmpty() -> "Подобрано: " + geoNote
                                        VpnWatch.active -> "Для этого один раз отправится запрос на сервис определения страны по адресу (ipwho.is)."
                                        else -> "Включите VPN, и здесь можно будет подобрать данные под его страну."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = cs.onSecondaryContainer.copy(alpha = 0.75f),
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        }

                        // ── Профили стран ──
                        GeoProfilesCard { c ->
                            p = p.copy(tz = c.tz, lang = c.tag)
                            opts = opts or MASK_TZ or MASK_LANG
                        }

                        // ── Часовой пояс ──
                        MaskSection(
                            0, Icons.Rounded.Schedule, "Часовой пояс",
                            if (isOn(MASK_TZ)) zoneTitle(p.tz) + " · " + zoneOffsetLabel(p.tz) else "Не подменяется",
                            isOn(MASK_TZ), { flip(MASK_TZ) }
                        ) {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                POPULAR_ZONES.forEach { (id, name) -> MaskChip(name, p.tz == id) { p = p.copy(tz = id) } }
                            }
                            TextButton(onClick = { zones = true }) {
                                Icon(Icons.Rounded.Search, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Все часовые пояса")
                            }
                        }

                        // ── Язык ──
                        MaskSection(
                            1, Icons.Rounded.Language, "Язык",
                            if (isOn(MASK_LANG)) langName(p.lang) + " · " + p.lang else "Не подменяется",
                            isOn(MASK_LANG), { flip(MASK_LANG) }
                        ) {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (MASK_LANGS.none { it.first == p.lang }) {
                                    MaskChip(langName(p.lang), true) { }
                                }
                                MASK_LANGS.forEach { (tag, name) -> MaskChip(name, p.lang == tag) { p = p.copy(lang = tag) } }
                            }
                        }

                        // ── Экран ──
                        MaskSection(
                            2, Icons.Rounded.AspectRatio, "Экран",
                            if (isOn(MASK_SCREEN)) "${p.sw}×${p.sh}" else "Не подменяется",
                            isOn(MASK_SCREEN), { flip(MASK_SCREEN) }
                        ) {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                SCREEN_PRESETS.forEach { (w, h) ->
                                    MaskChip("$w×$h", p.sw == w && p.sh == h) {
                                        p = p.copy(sw = w, sh = h)
                                        wText = w.toString()
                                        hText = h.toString()
                                    }
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedTextField(
                                    value = wText,
                                    onValueChange = { v ->
                                        wText = v.filter { it.isDigit() }.take(4)
                                        wText.toIntOrNull()?.let { if (it in 200..4000) p = p.copy(sw = it) }
                                    },
                                    label = { Text("Ширина") }, singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = hText,
                                    onValueChange = { v ->
                                        hText = v.filter { it.isDigit() }.take(4)
                                        hText.toIntOrNull()?.let { if (it in 200..4000) p = p.copy(sh = it) }
                                    },
                                    label = { Text("Высота") }, singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        // ── Устройство и система ──
                        MaskSection(
                            3, Icons.Rounded.PhoneAndroid, "Устройство и система",
                            if (isOn(MASK_DEV)) p.model + " · Android " + p.android else "Не подменяется",
                            isOn(MASK_DEV), { flip(MASK_DEV) }
                        ) {
                            Text(
                                "Готовый набор подставит ещё экран, процессор, память и видеокарту.",
                                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                            )
                            Spacer(Modifier.height(6.dp))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                DEVICES.forEach { d ->
                                    MaskChip(d.name, p.model == d.model && p.android == d.android) {
                                        p = p.copy(
                                            model = d.model, android = d.android, sw = d.sw, sh = d.sh,
                                            cores = d.cores, mem = d.mem, gpuV = d.gpuV, gpuR = d.gpuR
                                        )
                                        wText = d.sw.toString()
                                        hText = d.sh.toString()
                                    }
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedTextField(
                                    value = p.model,
                                    onValueChange = { v -> p = p.copy(model = v.filter { it.isLetterOrDigit() || it == ' ' || it == '-' || it == '_' || it == '.' }.take(32)) },
                                    label = { Text("Модель") }, singleLine = true,
                                    modifier = Modifier.weight(2f)
                                )
                                OutlinedTextField(
                                    value = p.android.toString(),
                                    onValueChange = { v -> v.filter { it.isDigit() }.take(2).toIntOrNull()?.let { if (it in 5..20) p = p.copy(android = it) } },
                                    label = { Text("Android") }, singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        // ── Процессор и память ──
                        MaskSection(
                            4, Icons.Rounded.Memory, "Процессор и память",
                            if (isOn(MASK_HW)) "${p.cores} ядер · ${p.mem} ГБ" else "Не подменяется",
                            isOn(MASK_HW), { flip(MASK_HW) }
                        ) {
                            Text("Ядра процессора", style = MaterialTheme.typography.labelLarge, color = cs.onSurfaceVariant)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(2, 4, 6, 8, 12).forEach { n -> MaskChip("$n", p.cores == n) { p = p.copy(cores = n) } }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("Память, ГБ", style = MaterialTheme.typography.labelLarge, color = cs.onSurfaceVariant)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(2, 4, 8).forEach { n -> MaskChip("$n", p.mem == n) { p = p.copy(mem = n) } }
                            }
                        }

                        // ── Видеокарта ──
                        MaskSection(
                            5, Icons.Rounded.Texture, "Видеокарта",
                            if (isOn(MASK_GPU)) GPUS.firstOrNull { it.renderer == p.gpuR }?.name ?: "Своя" else "Не подменяется",
                            isOn(MASK_GPU), { flip(MASK_GPU) }
                        ) {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                GPUS.forEach { g -> MaskChip(g.name, p.gpuR == g.renderer) { p = p.copy(gpuV = g.vendor, gpuR = g.renderer) } }
                            }
                        }

                        // ── Батарея и сеть ──
                        MaskSection(
                            6, Icons.Rounded.BatteryFull, "Батарея и сеть",
                            if (isOn(MASK_NET)) "Скрыты заряд и тип подключения" else "Не скрываются",
                            isOn(MASK_NET), { flip(MASK_NET) }
                        ) {
                            Text(
                                "Сайты не увидят уровень заряда, скорость и тип сети (Wi-Fi или мобильная).",
                                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.height(110.dp))
                    }
                }
                Box(
                    Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(Color.Transparent, cs.surface)))
                        .navigationBarsPadding().padding(16.dp)
                ) {
                    Button(
                        onClick = {
                            haptics.confirm()
                            Security.saveMask(opts, p.copy(model = MaskProfile.clean(p.model)), hide)
                            VpnWatch.changeOffer(offerVpn)
                            if (first) Security.change(2)
                            onClose()
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp)
                    ) {
                        Text(if (first) "Включить маскировку" else "Готово", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
    if (zones) {
        ZonePickerDialog(
            current = p.tz,
            onPick = { id ->
                p = p.copy(tz = id)
                opts = opts or MASK_TZ
                zones = false
            },
            onDismiss = { zones = false }
        )
    }
}

@Composable
private fun ZonePickerDialog(current: String, onPick: (String) -> Unit, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    var q by remember { mutableStateOf("") }
    val all = remember {
        java.util.TimeZone.getAvailableIDs().filter {
            it.contains('/') && !it.startsWith("Etc/") && !it.startsWith("SystemV/") && !it.startsWith("US/") &&
                !it.startsWith("Brazil/") && !it.startsWith("Canada/") && !it.startsWith("Chile/") && !it.startsWith("Mexico/")
        }.sorted()
    }
    val list = remember(q) {
        val k = q.trim().lowercase().replace(' ', '_')
        if (k.isEmpty()) all else all.filter { it.lowercase().contains(k) }
    }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            shape = RoundedCornerShape(28.dp), color = cs.surfaceContainerHigh,
            modifier = Modifier.fillMaxWidth().padding(16.dp).heightIn(max = 560.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Часовой пояс", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = q, onValueChange = { q = it }, singleLine = true,
                    label = { Text("Поиск, например Warsaw") }, modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                LazyColumn(Modifier.weight(1f, fill = false)) {
                    items(list) { id ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
                                .clickable { onPick(id) }.padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                id.replace('_', ' '), modifier = Modifier.weight(1f),
                                color = if (id == current) cs.primary else cs.onSurface,
                                fontWeight = if (id == current) FontWeight.SemiBold else FontWeight.Normal
                            )
                            Text(zoneOffsetLabel(id), style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

/* ───────────────────────────── Проверка VPN ───────────────────────────── */

private val OkColor = Color(0xFF5BC98A)
private val WarnColor = Color(0xFFE8B24A)

private class IpInfo(
    val ip: String, val code: String, val country: String, val city: String,
    val tz: String, val isp: String, val asn: String
)

/** Сетевые замеры. Все функции блокирующие, вызывать только не с главного потока. */
private object NetProbe {
    private fun open(url: String, timeout: Int): HttpURLConnection {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = timeout
        c.readTimeout = timeout
        c.useCaches = false
        c.setRequestProperty("User-Agent", "Mozilla/5.0")
        return c
    }

    fun text(url: String, timeout: Int = 6000): String? = try {
        val c = open(url, timeout)
        try {
            if (c.responseCode != 200) null else c.inputStream.bufferedReader().use { it.readText() }
        } finally {
            c.disconnect()
        }
    } catch (_: Exception) {
        null
    }

    /** Данные об адресе. Пустой ip — свой текущий внешний адрес. */
    fun ipInfo(ip: String = ""): IpInfo? {
        val a = text("https://ipwho.is/" + ip)?.let { runCatching { JSONObject(it) }.getOrNull() }
        if (a != null && a.optBoolean("success", false)) {
            val conn = a.optJSONObject("connection")
            return IpInfo(
                a.optString("ip"), a.optString("country_code"), a.optString("country"), a.optString("city"),
                a.optJSONObject("timezone")?.optString("id").orEmpty(),
                conn?.optString("isp").orEmpty(),
                conn?.optInt("asn", 0)?.toString().orEmpty()
            )
        }
        if (ip.isEmpty()) {
            val b = text("https://ipapi.co/json/")?.let { runCatching { JSONObject(it) }.getOrNull() }
            if (b != null && !b.has("error") && b.optString("ip").isNotEmpty()) {
                return IpInfo(
                    b.optString("ip"), b.optString("country_code"), b.optString("country_name"), b.optString("city"),
                    b.optString("timezone"), b.optString("org"), b.optString("asn")
                )
            }
        }
        return null
    }

    /** Время ответа в миллисекундах, -1 если не ответил. */
    fun ping(): Int = try {
        val t = System.nanoTime()
        val c = open("https://www.cloudflare.com/cdn-cgi/trace", 3000)
        c.inputStream.use { it.readBytes() }
        ((System.nanoTime() - t) / 1_000_000L).toInt()
    } catch (_: Exception) {
        -1
    }

    /** Скорость скачивания в Мбит/с (до 6 секунд), null если не удалось. */
    fun speed(onProgress: (Float) -> Unit): Float? {
        val urls = listOf(
            "https://speed.cloudflare.com/__down?bytes=25000000",
            "https://proof.ovh.net/files/10Mb.dat"
        )
        for (u in urls) {
            try {
                val c = open(u, 8000)
                val start = System.nanoTime()
                var total = 0L
                c.inputStream.use { ins ->
                    val buf = ByteArray(64 * 1024)
                    while (true) {
                        val n = ins.read(buf)
                        if (n < 0) break
                        total += n
                        val sec = (System.nanoTime() - start) / 1e9
                        if (sec > 0.3) onProgress((total * 8 / 1e6 / sec).toFloat())
                        if (sec >= 6.0) break
                    }
                }
                val sec = (System.nanoTime() - start) / 1e9
                c.disconnect()
                if (total > 100_000L && sec > 0.2) return (total * 8 / 1e6 / sec).toFloat()
            } catch (_: Exception) {
            }
        }
        return null
    }

    /** Доступ к сайту: время ответа в мс или -1. Любой ответ сервера считается «доступен». */
    fun reach(host: String): Int = try {
        val t = System.nanoTime()
        val c = open("https://" + host, 6000)
        c.instanceFollowRedirects = false
        val code = c.responseCode
        c.disconnect()
        if (code in 100..599) ((System.nanoTime() - t) / 1_000_000L).toInt() else -1
    } catch (_: Exception) {
        -1
    }
}

private const val RTC_JS = """
(function(){
window.__rtc={ips:[]};
try{
var pc=new RTCPeerConnection({iceServers:[{urls:'stun:stun.l.google.com:19302'}]});
pc.createDataChannel('x');
pc.onicecandidate=function(e){
  if(!e.candidate)return;
  var p=e.candidate.candidate.split(' ');
  var t=(e.candidate.candidate.match(/ typ (\w+)/)||[])[1];
  window.__rtc.ips.push({a:p[4],t:t});
};
pc.createOffer().then(function(o){return pc.setLocalDescription(o);}).catch(function(){});
}catch(e){window.__rtc.err=String(e);}
})();
"""

private fun isPrivateV4(a: String): Boolean {
    val p = a.split('.').mapNotNull { it.toIntOrNull() }
    if (p.size != 4) return true
    return p[0] == 10 || p[0] == 127 || (p[0] == 172 && p[1] in 16..31) ||
        (p[0] == 192 && p[1] == 168) || (p[0] == 169 && p[1] == 254) || (p[0] == 100 && p[1] in 64..127)
}

private class SiteGroup(val name: String, val icon: ImageVector, val sites: List<Pair<String, String>>)

private val SITE_GROUPS = listOf(
    SiteGroup("Популярное", Icons.Rounded.Star, listOf(
        "www.google.com" to "Google", "www.youtube.com" to "YouTube", "web.telegram.org" to "Telegram",
        "web.whatsapp.com" to "WhatsApp", "www.instagram.com" to "Instagram", "chatgpt.com" to "ChatGPT",
        "github.com" to "GitHub", "x.com" to "X"
    )),
    SiteGroup("Нейросети", Icons.Rounded.AutoAwesome, listOf(
        "chatgpt.com" to "ChatGPT", "claude.ai" to "Claude", "gemini.google.com" to "Gemini",
        "copilot.microsoft.com" to "Copilot", "www.perplexity.ai" to "Perplexity", "grok.com" to "Grok",
        "chat.deepseek.com" to "DeepSeek", "www.midjourney.com" to "Midjourney",
        "chat.mistral.ai" to "Mistral", "huggingface.co" to "Hugging Face"
    )),
    SiteGroup("Соцсети", Icons.Rounded.Groups, listOf(
        "www.instagram.com" to "Instagram", "www.facebook.com" to "Facebook", "x.com" to "X",
        "www.tiktok.com" to "TikTok", "www.reddit.com" to "Reddit", "www.linkedin.com" to "LinkedIn",
        "www.pinterest.com" to "Pinterest", "www.threads.net" to "Threads", "www.snapchat.com" to "Snapchat",
        "vk.com" to "VK"
    )),
    SiteGroup("Игры", Icons.Rounded.SportsEsports, listOf(
        "www.riotgames.com" to "Riot Games", "www.roblox.com" to "Roblox", "store.steampowered.com" to "Steam",
        "store.epicgames.com" to "Epic Games", "www.battle.net" to "Battle.net", "www.ea.com" to "EA",
        "www.ubisoft.com" to "Ubisoft", "www.minecraft.net" to "Minecraft", "www.xbox.com" to "Xbox",
        "www.playstation.com" to "PlayStation", "www.hoyoverse.com" to "HoYoverse", "www.twitch.tv" to "Twitch"
    )),
    SiteGroup("Мессенджеры", Icons.Rounded.Chat, listOf(
        "web.telegram.org" to "Telegram", "web.whatsapp.com" to "WhatsApp", "discord.com" to "Discord",
        "signal.org" to "Signal", "www.viber.com" to "Viber", "zoom.us" to "Zoom", "meet.google.com" to "Google Meet",
        "www.messenger.com" to "Messenger"
    )),
    SiteGroup("Стриминг", Icons.Rounded.PlayCircle, listOf(
        "www.youtube.com" to "YouTube", "www.netflix.com" to "Netflix", "open.spotify.com" to "Spotify",
        "www.twitch.tv" to "Twitch", "www.disneyplus.com" to "Disney+", "soundcloud.com" to "SoundCloud",
        "music.apple.com" to "Apple Music", "www.primevideo.com" to "Prime Video"
    )),
    SiteGroup("Работа", Icons.Rounded.Work, listOf(
        "github.com" to "GitHub", "gitlab.com" to "GitLab", "drive.google.com" to "Google Диск",
        "www.notion.so" to "Notion", "slack.com" to "Slack", "www.dropbox.com" to "Dropbox",
        "stackoverflow.com" to "Stack Overflow", "figma.com" to "Figma"
    )),
    SiteGroup("Магазины", Icons.Rounded.ShoppingCart, listOf(
        "www.amazon.com" to "Amazon", "www.ebay.com" to "eBay", "www.aliexpress.com" to "AliExpress",
        "www.etsy.com" to "Etsy", "www.temu.com" to "Temu", "www.apple.com" to "Apple"
    )),
    SiteGroup("Финансы", Icons.Rounded.AccountBalance, listOf(
        "www.paypal.com" to "PayPal", "stripe.com" to "Stripe", "wise.com" to "Wise",
        "www.binance.com" to "Binance", "www.coinbase.com" to "Coinbase", "www.revolut.com" to "Revolut"
    )),
    SiteGroup("Свои", Icons.Rounded.Add, emptyList())
)

private class VpnReport {
    var running by mutableStateOf(false)
    var stage by mutableStateOf("")
    var ip by mutableStateOf<IpInfo?>(null)
    var ipDone by mutableStateOf(false)
    val pings = mutableStateListOf<Int>()
    var speed by mutableStateOf<Float?>(null)
    var speedLive by mutableStateOf(0f)
    var speedRunning by mutableStateOf(false)
    var speedFailed by mutableStateOf(false)
    /** 0 проверяется, 1 чисто, 2 утечка, 3 не удалось проверить */
    var rtc by mutableIntStateOf(0)
    var rtcIp by mutableStateOf("")
    /** 0 проверяется, 1 нет IPv6, 2 идёт через VPN, 3 возможна утечка */
    var v6 by mutableIntStateOf(0)
    var v6Ip by mutableStateOf("")
    /** Сайты, которые добавил пользователь (вкладка «Свои»). */
    val custom = mutableStateListOf<String>()
    /** -2 проверяется, -1 недоступен, иначе время в мс */
    val sites = mutableStateMapOf<String, Int>()

    fun reset() {
        stage = ""
        ip = null
        ipDone = false
        pings.clear()
        rtc = 0
        rtcIp = ""
        v6 = 0
        v6Ip = ""
        sites.clear()
    }

    private fun okPings(): List<Int> = pings.filter { it >= 0 }

    fun ping(): Int? {
        val l = okPings().sorted()
        return if (l.isEmpty()) null else l[l.size / 2]
    }

    fun jitter(): Int? {
        val l = okPings().drop(1)
        if (l.size < 2) return null
        var sum = 0
        for (i in 1 until l.size) sum += Math.abs(l[i] - l[i - 1])
        return sum / (l.size - 1)
    }

    fun loss(): Int = if (pings.isEmpty()) 0 else pings.count { it < 0 } * 100 / pings.size
}

private fun sameZone(a: String, b: String): Boolean = try {
    val now = java.time.Instant.now()
    java.time.ZoneId.of(a).rules.getOffset(now) == java.time.ZoneId.of(b).rules.getOffset(now)
} catch (_: Exception) {
    a == b
}

/** Какой часовой пояс увидят сайты. */
private fun seenZone(): String =
    if (Security.masking && Security.has(MASK_TZ)) Security.eff().tz else java.util.TimeZone.getDefault().id

private fun flagOf(code: String): String {
    if (code.length != 2) return ""
    val a = Character.toChars(0x1F1E6 + (code[0].uppercaseChar() - 'A'))
    val b = Character.toChars(0x1F1E6 + (code[1].uppercaseChar() - 'A'))
    return String(a) + String(b)
}

private fun maskIp(ip: String): String {
    if (ip.contains('.')) {
        val p = ip.split('.')
        if (p.size == 4) return p[0] + "." + "•".repeat(p[1].length) + ".•••.•••"
    }
    return ip.take(9) + ":••••:••••"
}

/** Общая оценка 0–100. null — VPN не включён или нет данных. */
private fun vpnScore(r: VpnReport, vpn: Boolean): Int? {
    if (!vpn || r.ip == null) return null
    var s = 100
    val guarded = Security.masking && Security.hideVpn
    if (r.rtc == 2 && !guarded) s -= 35
    if (r.v6 == 3) s -= 25
    val tz = r.ip?.tz.orEmpty()
    if (tz.isNotBlank() && !sameZone(seenZone(), tz)) s -= 10
    val p = r.ping()
    if (p == null) s -= 30 else if (p > 600) s -= 20 else if (p > 300) s -= 10
    val lo = r.loss()
    if (lo >= 20) s -= 25 else if (lo > 0) s -= 8
    val j = r.jitter()
    if (j != null && j > 80) s -= 5
    r.speed?.let { sp -> if (sp < 2f) s -= 15 else if (sp < 10f) s -= 5 }
    return s.coerceIn(0, 100)
}

/** Ищет утечку WebRTC во временном WebView без защиты Sivo. */
private suspend fun rtcProbe(context: Context, exitIp: String): Pair<Int, String> = withContext(Dispatchers.Main) {
    val wv = WebView(context)
    try {
        wv.settings.javaScriptEnabled = true
        wv.loadDataWithBaseURL("https://sivo.check/", "<html><body></body></html>", "text/html", "utf-8", null)
        delay(500)
        wv.evaluateJavascript(RTC_JS, null)
        delay(4200)
        val d = CompletableDeferred<String?>()
        wv.evaluateJavascript("JSON.stringify(window.__rtc||{})") { d.complete(it) }
        val raw = d.await()
        val str = if (raw == null || raw == "null") null else JSONTokener(raw).nextValue() as? String
        val arr = str?.let { JSONObject(it).optJSONArray("ips") }
        if (arr == null) return@withContext 3 to ""
        var leak = ""
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val a = o.optString("a")
            val t = o.optString("t")
            if (a.count { it == '.' } != 3) continue
            val pub = t == "srflx" || (t == "host" && !isPrivateV4(a))
            if (pub && a != exitIp) leak = a
        }
        (if (leak.isEmpty()) 1 else 2) to leak
    } catch (_: Exception) {
        3 to ""
    } finally {
        wv.destroy()
    }
}

private suspend fun runVpnChecks(context: Context, r: VpnReport, scope: CoroutineScope) {
    r.running = true
    r.reset()
    r.stage = "Определяю адрес…"
    val info = withContext(Dispatchers.IO) { NetProbe.ipInfo() }
    r.ip = info
    r.ipDone = true
    SITE_GROUPS[0].sites.forEach { (h, _) ->
        r.sites[h] = -2
        scope.launch { r.sites[h] = withContext(Dispatchers.IO) { NetProbe.reach(h) } }
    }
    r.stage = "Замеряю задержку…"
    withContext(Dispatchers.IO) {
        repeat(12) { r.pings.add(NetProbe.ping()) }
    }
    r.stage = "Ищу утечки…"
    val exit = info?.ip.orEmpty()
    val rr = rtcProbe(context, exit)
    r.rtc = rr.first
    r.rtcIp = rr.second
    withContext(Dispatchers.IO) {
        val v6 = NetProbe.text("https://api64.ipify.org", 5000)?.trim().orEmpty()
        if (v6.isEmpty() || !v6.contains(':')) {
            r.v6 = 1
        } else {
            val i6 = NetProbe.ipInfo(v6)
            val same = i6 != null && info != null &&
                ((i6.asn.isNotEmpty() && i6.asn != "0" && i6.asn == info.asn) || (i6.isp.isNotEmpty() && i6.isp == info.isp))
            r.v6Ip = v6
            r.v6 = if (same) 2 else 3
        }
    }
    r.stage = ""
    r.running = false
    // скорость меряем при каждом открытии проверки
    r.speedRunning = true
    r.speedFailed = false
    r.speedLive = 0f
    try {
        val v = withContext(Dispatchers.IO) { NetProbe.speed { x -> r.speedLive = x } }
        r.speed = v
        r.speedFailed = v == null
    } finally {
        r.speedRunning = false
    }
    val sc = vpnScore(r, VpnWatch.active)
    if (sc != null) Extras.addHist(sc, r.ping() ?: -1, r.speed ?: 0f)
}

private fun vpnReportText(r: VpnReport, vpn: Boolean): String {
    val sb = StringBuilder("Sivo · проверка VPN\n")
    sb.append("VPN: ").append(if (vpn) "включён" else "не обнаружен").append('\n')
    r.ip?.let {
        sb.append("Адрес: ").append(it.ip).append(" · ").append(it.country).append(", ").append(it.city).append('\n')
        if (it.isp.isNotBlank()) sb.append("Провайдер: ").append(it.isp).append('\n')
    }
    r.ping()?.let { sb.append("Задержка: ").append(it).append(" мс") }
    r.jitter()?.let { sb.append(", джиттер ").append(it).append(" мс") }
    if (r.pings.isNotEmpty()) sb.append(", потери ").append(r.loss()).append("%\n")
    r.speed?.let { sb.append("Скорость: ").append(String.format(Locale.US, "%.1f", it)).append(" Мбит/с\n") }
    if (vpn) {
        sb.append("WebRTC: ").append(
            when (r.rtc) { 1 -> "без утечки"; 2 -> "утечка"; 3 -> "не проверено"; else -> "…" }
        ).append('\n')
        sb.append("IPv6: ").append(
            when (r.v6) { 1 -> "нет"; 2 -> "через VPN"; 3 -> "возможна утечка"; else -> "…" }
        ).append('\n')
    }
    vpnScore(r, vpn)?.let { sb.append("Оценка: ").append(it).append("/100\n") }
    return sb.toString().trim()
}

@Composable
private fun CheckRow(status: Int, title: String, detail: String, action: (@Composable () -> Unit)? = null) {
    val cs = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.Top) {
        Box(Modifier.padding(top = 2.dp).size(24.dp), contentAlignment = Alignment.Center) {
            when (status) {
                0 -> CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                1 -> Icon(Icons.Rounded.CheckCircle, null, tint = OkColor, modifier = Modifier.size(22.dp))
                2 -> Icon(Icons.Rounded.Warning, null, tint = WarnColor, modifier = Modifier.size(22.dp))
                3 -> Icon(Icons.Rounded.Error, null, tint = cs.error, modifier = Modifier.size(22.dp))
                else -> Icon(Icons.Rounded.Public, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(22.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text(detail, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
            if (action != null) action()
        }
    }
}

@Composable
private fun VpnCard(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    val cs = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(28.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp).animateContentSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = cs.primary, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun StatTile(label: String, value: String, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    Column(
        modifier.clip(RoundedCornerShape(20.dp)).background(cs.surfaceContainerHigh).padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
    }
}

@Composable
private fun SiteTile(label: String, ms: Int?, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val dot = when {
        ms == null || ms == -2 -> cs.onSurfaceVariant.copy(alpha = 0.4f)
        ms < 0 -> cs.error
        ms > 1500 -> WarnColor
        else -> OkColor
    }
    Row(
        modifier.clip(RoundedCornerShape(16.dp)).background(cs.surfaceContainerHigh)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(9.dp).clip(CircleShape).background(dot))
        Spacer(Modifier.width(10.dp))
        Text(
            label, style = MaterialTheme.typography.bodyMedium,
            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f)
        )
        Text(
            when {
                ms == null || ms == -2 -> "…"
                ms < 0 -> "нет"
                else -> "$ms мс"
            },
            style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant
        )
    }
}

@Composable
private fun VpnCheckScreen(onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val haptics = LocalHaptics.current
    val scope = rememberCoroutineScope()
    val r = remember { VpnReport() }
    var runKey by remember { mutableIntStateOf(0) }
    var showIp by remember { mutableStateOf(false) }
    var custom by remember { mutableStateOf("") }
    var group by remember { mutableIntStateOf(0) }
    var geoBusy by remember { mutableStateOf(false) }
    var geoNote by remember { mutableStateOf("") }
    val vpn = VpnWatch.active

    fun checkSites(hosts: List<String>, force: Boolean) {
        hosts.forEach { h ->
            if (force || !r.sites.containsKey(h)) {
                r.sites[h] = -2
                scope.launch { r.sites[h] = withContext(Dispatchers.IO) { NetProbe.reach(h) } }
            }
        }
    }

    LaunchedEffect(runKey) { runVpnChecks(context, r, scope) }

    val score = if (r.running) null else vpnScore(r, vpn)
    val animScore by animateFloatAsState((score ?: 0) / 100f, tween(900, easing = FastOutSlowInEasing), label = "vs")
    val ringColor = when {
        score == null -> cs.primary
        score >= 85 -> OkColor
        score >= 60 -> WarnColor
        else -> cs.error
    }
    val guarded = Security.masking && Security.hideVpn

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Column(Modifier.fillMaxSize().statusBarsPadding()) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Закрыть") }
                    Column(Modifier.weight(1f)) {
                        Text("Проверка VPN", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text(
                            if (r.running) r.stage.ifEmpty { "Проверяю…" } else if (vpn) "VPN включён" else "VPN не обнаружен",
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = {
                        haptics.tick()
                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        cm.setPrimaryClip(ClipData.newPlainText("vpn", vpnReportText(r, vpn)))
                        Toast.makeText(context, "Отчёт скопирован", Toast.LENGTH_SHORT).show()
                    }) { Icon(Icons.Rounded.ContentCopy, "Копировать отчёт") }
                    IconButton(enabled = !r.running, onClick = { haptics.tick(); runKey++ }) {
                        Icon(Icons.Rounded.Refresh, "Проверить заново")
                    }
                }
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // ── Итог ──
                    Box(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp))
                            .background(Brush.linearGradient(listOf(cs.primaryContainer, lerp(cs.primaryContainer, cs.tertiaryContainer, 0.7f))))
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(Modifier.size(168.dp), contentAlignment = Alignment.Center) {
                                if (r.running || (vpn && score == null && !r.ipDone)) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.fillMaxSize(), strokeWidth = 12.dp,
                                        color = cs.onPrimaryContainer, strokeCap = StrokeCap.Round
                                    )
                                } else {
                                    CircularProgressIndicator(
                                        progress = { if (score == null) 1f else animScore },
                                        modifier = Modifier.fillMaxSize(), strokeWidth = 12.dp,
                                        color = if (score == null) cs.onPrimaryContainer.copy(alpha = 0.35f) else ringColor,
                                        trackColor = cs.onPrimaryContainer.copy(alpha = 0.12f),
                                        strokeCap = StrokeCap.Round
                                    )
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        if (r.running) "…" else score?.toString() ?: "—",
                                        style = MaterialTheme.typography.displayMedium,
                                        fontWeight = FontWeight.Bold, color = cs.onPrimaryContainer
                                    )
                                    Text(
                                        if (score != null) "из 100" else if (vpn) "" else "без VPN",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = cs.onPrimaryContainer.copy(alpha = 0.7f)
                                    )
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                when {
                                    r.running -> "Проверяю соединение"
                                    !vpn -> "Прямое соединение"
                                    r.ip == null -> "Нет связи"
                                    score == null -> "Нет данных"
                                    score >= 85 -> "Надёжное соединение"
                                    score >= 60 -> "Есть замечания"
                                    else -> "Есть риски"
                                },
                                style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold,
                                color = cs.onPrimaryContainer
                            )
                            Text(
                                when {
                                    r.running -> r.stage
                                    !vpn -> "VPN не включён. Вот как вас видят сайты без него."
                                    r.ip == null -> "Не удалось определить адрес. Проверьте интернет."
                                    else -> "Оценка учитывает утечки, задержку, потери и скорость."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.onPrimaryContainer.copy(alpha = 0.75f),
                                textAlign = TextAlign.Center
                            )
                            r.ip?.let { ip ->
                                Spacer(Modifier.height(14.dp))
                                Row(
                                    Modifier.clip(CircleShape).background(cs.onPrimaryContainer.copy(alpha = 0.1f))
                                        .clickable { haptics.tick(); showIp = !showIp }
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(flagOf(ip.code) + " " + ip.country + if (ip.city.isNotBlank()) ", " + ip.city else "",
                                        style = MaterialTheme.typography.labelLarge, color = cs.onPrimaryContainer)
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        if (showIp) ip.ip else maskIp(ip.ip),
                                        style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace,
                                        color = cs.onPrimaryContainer.copy(alpha = 0.8f)
                                    )
                                }
                                if (ip.isp.isNotBlank()) {
                                    Text(
                                        ip.isp, style = MaterialTheme.typography.labelSmall,
                                        color = cs.onPrimaryContainer.copy(alpha = 0.6f),
                                        modifier = Modifier.padding(top = 6.dp), maxLines = 1, overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }

                    // ── Автоподбор ──
                    VpnCard("Автоподбор под VPN", Icons.Rounded.VpnKey) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("Подбирать страну автоматически", style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    "При включении VPN часовой пояс и язык станут как в его стране, без вопросов.",
                                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Switch(checked = Extras.autoVpn, onCheckedChange = { haptics.tick(); Extras.changeAutoVpn(it) })
                        }
                        Spacer(Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("Скрывать VPN от сайтов", style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    "Защита от утечки адреса через WebRTC.",
                                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Switch(checked = Security.hideVpn, onCheckedChange = { on ->
                                haptics.tick()
                                Security.saveMask(Security.opts, Security.profile, on)
                                if (on && Security.mode < 2) Security.change(2)
                            })
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(
                            enabled = vpn && !geoBusy,
                            onClick = {
                                haptics.tick()
                                geoBusy = true
                                geoNote = ""
                                VpnWatch.lookup { g ->
                                    geoBusy = false
                                    geoNote = if (g == null) "Не удалось определить страну. Проверьте интернет." else Security.applyGeo(g)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (geoBusy) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = cs.onPrimary)
                                Spacer(Modifier.width(10.dp))
                                Text("Определяю страну…")
                            } else {
                                Icon(Icons.Rounded.Public, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Подобрать данные сейчас")
                            }
                        }
                        Text(
                            when {
                                geoNote.isNotEmpty() -> "Готово: " + geoNote
                                !vpn -> "Включите VPN, и здесь можно будет подобрать данные под его страну."
                                Security.masking -> "Сейчас сайты видят: " + seenZone() + " · " + langName(Security.eff().lang)
                                else -> "Нажатие включит режим «Маскировка» с данными страны VPN."
                            },
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }

                    // ── Советы ──
                    if (!r.running && r.ip != null) {
                        val advice = ArrayList<String>()
                        if (!vpn) {
                            advice.add("VPN не обнаружен: сайты видят ваш настоящий адрес.")
                        } else {
                            val pg = r.ping()
                            val sp = r.speed
                            val ipTz = r.ip?.tz.orEmpty()
                            if (r.rtc == 2 && !guarded) advice.add("Включите «Скрывать VPN от сайтов»: сейчас WebRTC может выдать настоящий адрес.")
                            if (r.v6 == 3) advice.add("Есть утечка IPv6. Отключите IPv6 в настройках VPN или выберите другой сервер.")
                            if (ipTz.isNotBlank() && !sameZone(seenZone(), ipTz)) advice.add("Часовой пояс не совпадает со страной VPN. Нажмите «Подобрать данные сейчас».")
                            if (pg != null && pg > 250) advice.add("Большая задержка ($pg мс). Выберите сервер ближе к вам.")
                            if (r.loss() > 0) advice.add("Теряются запросы (${r.loss()}%). Попробуйте другой сервер или протокол.")
                            if (sp != null && sp < 5f) advice.add("Низкая скорость. Другой сервер часто даёт заметно больше.")
                        }
                        if (advice.isEmpty()) advice.add("Всё в порядке: утечек нет, соединение стабильное.")
                        VpnCard("Советы", Icons.Rounded.Shield) {
                            advice.forEach { a ->
                                Text(
                                    "• " + a, style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(vertical = 3.dp)
                                )
                            }
                        }
                    }

                    // ── Соединение ──
                    VpnCard("Соединение", Icons.Rounded.NetworkCheck) {
                        val p = r.ping()
                        val j = r.jitter()
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            StatTile("задержка", if (p != null) "$p мс" else if (r.pings.size >= 12) "—" else "…", Modifier.weight(1f))
                            StatTile("джиттер", if (j != null) "$j мс" else "…", Modifier.weight(1f))
                            StatTile("потери", if (r.pings.isEmpty()) "…" else r.loss().toString() + "%", Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(
                            Modifier.fillMaxWidth().height(56.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom
                        ) {
                            val shown = r.pings.toList()
                            for (k in 0 until 12) {
                                val v = shown.getOrNull(k)
                                val h = when {
                                    v == null -> 6f
                                    v < 0 -> 56f
                                    else -> (8f + (v.coerceAtMost(600) / 600f) * 48f)
                                }
                                val c = when {
                                    v == null -> cs.onSurfaceVariant.copy(alpha = 0.18f)
                                    v < 0 -> cs.error
                                    v > 400 -> cs.error
                                    v > 200 -> WarnColor
                                    else -> OkColor
                                }
                                val hh by animateFloatAsState(h, tween(350), label = "pb")
                                Box(Modifier.weight(1f).height(hh.dp).clip(RoundedCornerShape(5.dp)).background(c))
                            }
                        }
                        Text(
                            "12 замеров до Cloudflare. Красный столбик на полную высоту — потерянный запрос.",
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }

                    // ── Скорость ──
                    VpnCard("Скорость", Icons.Rounded.Speed) {
                        val sp = if (r.speedRunning) r.speedLive else r.speed
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                if (sp != null) String.format(Locale.US, "%.1f", sp) else "—",
                                style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Мбит/с", style = MaterialTheme.typography.titleSmall,
                                color = cs.onSurfaceVariant, modifier = Modifier.padding(bottom = 6.dp)
                            )
                            Spacer(Modifier.weight(1f))
                            val sv = r.speed
                            if (!r.speedRunning && sv != null) {
                                Text(
                                    when {
                                        sv < 2f -> "медленно"
                                        sv < 10f -> "обычно"
                                        sv < 50f -> "быстро"
                                        else -> "очень быстро"
                                    },
                                    style = MaterialTheme.typography.labelLarge, color = cs.primary,
                                    modifier = Modifier.padding(bottom = 6.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Button(
                            enabled = !r.speedRunning,
                            onClick = {
                                haptics.tick()
                                r.speedRunning = true
                                r.speedFailed = false
                                r.speedLive = 0f
                                scope.launch {
                                    val v = withContext(Dispatchers.IO) { NetProbe.speed { x -> r.speedLive = x } }
                                    r.speed = v
                                    r.speedFailed = v == null
                                    r.speedRunning = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (r.speedRunning) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = cs.onPrimary)
                                Spacer(Modifier.width(10.dp))
                                Text("Измеряю…")
                            } else {
                                Text(if (r.speed == null) "Измерить скорость" else "Измерить ещё раз")
                            }
                        }
                        Text(
                            if (r.speedFailed) "Не удалось измерить. Проверьте интернет."
                            else "Скачивается до 25 МБ, не дольше 6 секунд. Замер идёт при каждом открытии проверки.",
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }

                    // ── Утечки ──
                    VpnCard("Утечки и совпадения", Icons.Rounded.Shield) {
                        if (!vpn) {
                            Text(
                                "Включите VPN, и здесь появится проверка утечек WebRTC и IPv6, а также совпадение часового пояса.",
                                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant
                            )
                        } else {
                            // WebRTC
                            when {
                                r.rtc == 0 -> CheckRow(0, "WebRTC", "Проверяю…")
                                r.rtc == 1 -> CheckRow(1, "WebRTC", "Настоящий адрес не утекает")
                                r.rtc == 2 && guarded -> CheckRow(
                                    1, "WebRTC защищён Sivo",
                                    "Обычный браузер показал бы сайтам адрес " + r.rtcIp + ", Sivo это блокирует."
                                )
                                r.rtc == 2 -> CheckRow(
                                    3, "Утечка WebRTC",
                                    "Сайты могут увидеть ваш настоящий адрес " + r.rtcIp + ".",
                                    action = {
                                        TextButton(onClick = {
                                            haptics.confirm()
                                            Security.saveMask(Security.opts, Security.profile, true)
                                            if (Security.mode < 2) Security.change(2)
                                            Toast.makeText(context, "Защита включена", Toast.LENGTH_SHORT).show()
                                        }, contentPadding = PaddingValues(horizontal = 0.dp)) { Text("Включить защиту Sivo") }
                                    }
                                )
                                else -> CheckRow(4, "WebRTC", "Проверить не удалось")
                            }
                            // IPv6
                            when (r.v6) {
                                0 -> CheckRow(0, "IPv6", "Проверяю…")
                                1 -> CheckRow(1, "IPv6", "Не используется, утечки нет")
                                2 -> CheckRow(1, "IPv6", "Идёт через VPN")
                                else -> CheckRow(
                                    3, "Возможна утечка IPv6",
                                    "Адрес " + r.v6Ip + " принадлежит другому провайдеру. Отключите IPv6 или включите его защиту в приложении VPN."
                                )
                            }
                            // Часовой пояс
                            val exitTz = r.ip?.tz.orEmpty()
                            val seen = seenZone()
                            when {
                                r.ip == null || exitTz.isBlank() -> CheckRow(4, "Часовой пояс", "Не удалось сравнить")
                                sameZone(seen, exitTz) -> CheckRow(1, "Часовой пояс", "Совпадает с адресом VPN ($exitTz)")
                                else -> CheckRow(
                                    2, "Часовой пояс не совпадает",
                                    "Сайты видят $seen, а адрес из пояса $exitTz. Так VPN легко заметить.",
                                    action = {
                                        TextButton(onClick = {
                                            haptics.confirm()
                                            r.ip?.let { ip ->
                                                val info = Security.applyGeo(VpnWatch.Geo(ip.code, ip.country, ip.city, ip.tz))
                                                Toast.makeText(context, "Подобрано: " + info, Toast.LENGTH_LONG).show()
                                            }
                                        }, contentPadding = PaddingValues(horizontal = 0.dp)) { Text("Подобрать данные под VPN") }
                                    }
                                )
                            }
                        }
                    }

                    // ── История ──
                    if (Extras.hist.isNotEmpty()) {
                        VpnCard("История проверок", Icons.Rounded.Restore) {
                            val fmt = remember { SimpleDateFormat("d MMM, HH:mm", Locale.getDefault()) }
                            Extras.hist.forEach { h ->
                                Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        fmt.format(Date(h.t)), style = MaterialTheme.typography.bodyMedium,
                                        color = cs.onSurfaceVariant, modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        (if (h.ping >= 0) h.ping.toString() + " мс · " else "") +
                                            String.format(Locale.US, "%.0f", h.speed) + " Мбит/с",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Text(
                                        h.score.toString(), style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (h.score >= 85) OkColor else if (h.score >= 60) WarnColor else cs.error
                                    )
                                }
                            }
                            Row(Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        haptics.tick()
                                        val i = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, vpnReportText(r, vpn))
                                        }
                                        context.startActivity(Intent.createChooser(i, "Поделиться отчётом"))
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.Share, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Отчёт")
                                }
                                OutlinedButton(
                                    onClick = { haptics.tick(); Extras.clearHist() },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.Delete, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Очистить")
                                }
                            }
                        }
                    }

                    // ── Доступ к сайтам ──
                    VpnCard("Доступ к сайтам", Icons.Rounded.Public) {
                        val customTab = group == SITE_GROUPS.lastIndex
                        val hosts: List<Pair<String, String>> =
                            if (customTab) r.custom.map { it to it } else SITE_GROUPS[group].sites
                        Row(
                            Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SITE_GROUPS.forEachIndexed { i, g ->
                                FilterChip(
                                    selected = group == i,
                                    onClick = {
                                        haptics.tick()
                                        group = i
                                        if (i != SITE_GROUPS.lastIndex) checkSites(g.sites.map { it.first }, false)
                                    },
                                    label = { Text(g.name) },
                                    leadingIcon = { Icon(g.icon, null, modifier = Modifier.size(18.dp)) }
                                )
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        val ok = hosts.count { (r.sites[it.first] ?: -2) >= 0 }
                        val bad = hosts.count { r.sites[it.first] == -1 }
                        val wait = hosts.count { (r.sites[it.first] ?: -2) == -2 && r.sites.containsKey(it.first) }
                        if (hosts.isNotEmpty()) {
                            Row(
                                Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
                                    .background(cs.onSurfaceVariant.copy(alpha = 0.15f))
                            ) {
                                if (ok > 0) Box(Modifier.weight(ok.toFloat()).height(6.dp).background(OkColor))
                                if (bad > 0) Box(Modifier.weight(bad.toFloat()).height(6.dp).background(cs.error))
                                val rest = hosts.size - ok - bad
                                if (rest > 0) Spacer(Modifier.weight(rest.toFloat()))
                            }
                            Row(
                                Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    when {
                                        wait > 0 -> "Проверяю… $ok из ${hosts.size}"
                                        bad == 0 && ok == hosts.size -> "Всё доступно: $ok из ${hosts.size}"
                                        else -> "Доступно $ok из ${hosts.size}, недоступно $bad"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (bad > 0 && wait == 0) cs.error else cs.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    onClick = { haptics.tick(); checkSites(hosts.map { it.first }, true) },
                                    contentPadding = PaddingValues(horizontal = 8.dp)
                                ) {
                                    Icon(Icons.Rounded.Refresh, null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Заново")
                                }
                            }
                        } else if (customTab) {
                            Text(
                                "Добавьте сайт, который хотите проверить, например example.com.",
                                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 10.dp)
                            )
                        }
                        hosts.chunked(2).forEach { pair ->
                            Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                pair.forEach { (h, name) -> SiteTile(name, r.sites[h], Modifier.weight(1f)) }
                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                        if (customTab) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = custom, onValueChange = { custom = it },
                                    label = { Text("Сайт, например example.com") }, singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(Modifier.width(8.dp))
                                Button(onClick = {
                                    haptics.tick()
                                    val h = custom.trim().removePrefix("https://").removePrefix("http://")
                                        .substringBefore('/').lowercase()
                                    if (h.contains('.') && h.length < 100) {
                                        if (!r.custom.contains(h)) r.custom.add(h)
                                        custom = ""
                                        checkSites(listOf(h), true)
                                    }
                                }) { Text("Проверить") }
                            }
                        }
                        Text(
                            "Зелёная точка: сайт отвечает. Красная: недоступен или блокируется.",
                            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    Spacer(Modifier.navigationBarsPadding().height(24.dp))
                }
            }
        }
    }
}

/** Тихая ссылка над чипом режима защиты: открывает проверку VPN. */
@Composable
private fun VpnLink(onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Row(
        Modifier.clip(CircleShape).background(cs.surfaceContainerHigh.copy(alpha = 0.6f))
            .clickable { haptics.tick(); onClick() }
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Rounded.NetworkCheck, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(6.dp))
        Text("Проверка VPN", style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
        if (VpnWatch.active) {
            Spacer(Modifier.width(6.dp))
            Box(Modifier.size(6.dp).clip(CircleShape).background(OkColor))
        }
    }
}

/* ───────────────────────────── Режимы защиты ───────────────────────────── */

/** Скрипт режима «Маскировка»: ваши значения вместо настоящих. Запускается до скриптов страницы.
 *  %OPTS% — какие пункты включены, %PROF% — выбранные значения. */
private const val MASK_JS = """
(function(){
if(window.__sivoMask)return;
try{Object.defineProperty(window,'__sivoMask',{value:1});}catch(e){}
var O=%OPTS%;
var P=%PROF%;
var OD=Date,ODTF=Intl.DateTimeFormat;
function def(o,k,v){try{Object.defineProperty(o,k,{get:function(){return v;},configurable:true});}catch(e){}}
var LD=O.lang?P.lang:undefined;
try{
var N=Navigator.prototype;
if(O.lang){def(N,'language',P.lang);def(N,'languages',Object.freeze(P.langs.slice()));}
if(O.hw){def(N,'hardwareConcurrency',P.cores);def(N,'deviceMemory',P.mem);}
if(O.dev){def(N,'platform','Linux armv8l');}
if(O.net){def(N,'getBattery',undefined);def(N,'connection',undefined);}
}catch(e){}
try{
if(O.screen){
var S=Screen.prototype;
def(S,'width',P.sw);def(S,'height',P.sh);def(S,'availWidth',P.sw);def(S,'availHeight',P.sh);
def(S,'colorDepth',24);def(S,'pixelDepth',24);
}
}catch(e){}
var tzOk=false,off=null,fmt=null,nameFmt=null;
try{
if(O.tz){
  fmt=new ODTF('en-US',{timeZone:P.tz,hourCycle:'h23',year:'numeric',month:'numeric',day:'numeric',hour:'numeric',minute:'numeric',second:'numeric'});
  nameFmt=new ODTF('en-US',{timeZone:P.tz,timeZoneName:'long'});
  var cache={};
  off=function(t){
    var k=Math.floor(t/900000);
    if(cache[k]!==undefined)return cache[k];
    var ps=fmt.formatToParts(new OD(t)),v={};
    for(var i=0;i<ps.length;i++)v[ps[i].type]=parseInt(ps[i].value,10);
    var asUtc=OD.UTC(v.year,v.month-1,v.day,v.hour===24?0:v.hour,v.minute,v.second);
    var o=Math.round((asUtc-Math.floor(t/1000)*1000)/60000);
    cache[k]=o;return o;
  };
  off(OD.now());
  tzOk=true;
}
}catch(e){tzOk=false;}
try{
var D=OD.prototype;
if(tzOk){
  var DN=['Sun','Mon','Tue','Wed','Thu','Fri','Sat'];
  var MN=['Jan','Feb','Mar','Apr','May','Jun','Jul','Aug','Sep','Oct','Nov','Dec'];
  var pad=function(n,l){n=String(n);while(n.length<(l||2))n='0'+n;return n;};
  ['FullYear','Month','Date','Day','Hours','Minutes','Seconds','Milliseconds'].forEach(function(n){
    var u=D['getUTC'+n];
    Object.defineProperty(D,'get'+n,{value:function(){
      var t=this.getTime();if(t!==t)return NaN;
      return u.call(new OD(t+off(t)*60000));
    },writable:true,configurable:true});
  });
  ['FullYear','Month','Date','Hours','Minutes','Seconds','Milliseconds'].forEach(function(n){
    var u=D['setUTC'+n];
    Object.defineProperty(D,'set'+n,{value:function(){
      var t=this.getTime();if(t!==t)return NaN;
      var o=off(t)*60000,d=new OD(t+o);
      u.apply(d,arguments);
      var l=d.getTime();if(l!==l){this.setTime(NaN);return NaN;}
      var nt=l-off(l-o)*60000;
      this.setTime(nt);return nt;
    },writable:true,configurable:true});
  });
  D.getTimezoneOffset=function(){var t=this.getTime();if(t!==t)return NaN;return -off(t);};
  var tzName=function(t){
    var ps=nameFmt.formatToParts(new OD(t));
    for(var i=0;i<ps.length;i++)if(ps[i].type==='timeZoneName')return ps[i].value;
    return P.tz;
  };
  var gmt=function(t){var o=off(t),a=Math.abs(o);return 'GMT'+(o<0?'-':'+')+pad(Math.floor(a/60))+pad(a%60);};
  var dstr=function(t){var d=new OD(t+off(t)*60000);return DN[d.getUTCDay()]+' '+MN[d.getUTCMonth()]+' '+pad(d.getUTCDate())+' '+pad(d.getUTCFullYear(),4);};
  var tstr=function(t){var d=new OD(t+off(t)*60000);return pad(d.getUTCHours())+':'+pad(d.getUTCMinutes())+':'+pad(d.getUTCSeconds())+' '+gmt(t)+' ('+tzName(t)+')';};
  D.toString=function(){var t=this.getTime();return t!==t?'Invalid Date':dstr(t)+' '+tstr(t);};
  D.toDateString=function(){var t=this.getTime();return t!==t?'Invalid Date':dstr(t);};
  D.toTimeString=function(){var t=this.getTime();return t!==t?'Invalid Date':tstr(t);};
  var FD=function(y,m,d,h,mi,s,ms){
    if(!(this instanceof FD))return new OD().toString();
    var a=arguments.length;
    if(a>=2){
      var u=OD.UTC(y,m,a>2?d:1,a>3?h:0,a>4?mi:0,a>5?s:0,a>6?ms:0);
      var t=u-off(u)*60000;t=u-off(t)*60000;
      return new OD(t);
    }
    if(a===1)return new OD(y);
    return new OD();
  };
  FD.prototype=D;FD.now=OD.now;FD.parse=OD.parse;FD.UTC=OD.UTC;
  Object.defineProperty(D,'constructor',{value:FD,writable:true,configurable:true});
  try{Object.defineProperty(window,'Date',{value:FD,writable:true,configurable:true});}catch(e){}
}
if(tzOk||O.lang){
  ['toLocaleString','toLocaleDateString','toLocaleTimeString'].forEach(function(n){
    var f=D[n];
    D[n]=function(l,o){o=Object.assign({},o||{});if(tzOk&&!o.timeZone)o.timeZone=P.tz;return f.call(this,l||LD,o);};
  });
  ['DateTimeFormat','NumberFormat','Collator','PluralRules','RelativeTimeFormat','ListFormat'].forEach(function(n){
    var I=Intl[n];if(!I)return;
    if(n!=='DateTimeFormat'&&!O.lang)return;
    var F=function(l,o){
      if(n==='DateTimeFormat'&&tzOk){o=Object.assign({},o||{});if(!o.timeZone)o.timeZone=P.tz;}
      return new I(l||LD,o);
    };
    F.prototype=I.prototype;F.supportedLocalesOf=I.supportedLocalesOf;
    try{Object.defineProperty(Intl,n,{value:F,writable:true,configurable:true});}catch(e){}
  });
}
if(O.lang){
  var nf=Number.prototype.toLocaleString;
  Number.prototype.toLocaleString=function(l,o){return nf.call(this,l||LD,o);};
}
}catch(e){}
try{
if(O.dev&&navigator.userAgentData){
  var U=Object.getPrototypeOf(navigator.userAgentData);
  var hv=U.getHighEntropyValues;
  U.getHighEntropyValues=function(h){
    return hv.call(this,h).then(function(r){
      r.model=(P.model==='K'?'':P.model);r.platformVersion=P.av+'.0.0';r.architecture='';r.bitness='';r.wow64=false;return r;
    });
  };
}
}catch(e){}
try{
if(O.gpu){
[window.WebGLRenderingContext,window.WebGL2RenderingContext].forEach(function(C){
  if(!C)return;
  var gp=C.prototype.getParameter;
  C.prototype.getParameter=function(p){
    if(p===37445)return P.gv;
    if(p===37446)return P.gr;
    return gp.call(this,p);
  };
});
}
}catch(e){}
try{
if(P.rtc){
['RTCPeerConnection','webkitRTCPeerConnection'].forEach(function(n){
  var R=window[n];if(!R)return;
  var F=function(c,o){c=Object.assign({},c||{});c.iceTransportPolicy='relay';return new R(c,o);};
  F.prototype=R.prototype;F.generateCertificate=R.generateCertificate;
  try{Object.defineProperty(window,n,{value:F,writable:true,configurable:true});}catch(e){}
});
}
}catch(e){}
})();
"""

/** Что именно подменяет режим «Маскировка». Каждый пункт можно включить или выключить. */
private const val MASK_TZ = 1
private const val MASK_LANG = 2
private const val MASK_SCREEN = 4
private const val MASK_HW = 8
private const val MASK_DEV = 16
private const val MASK_GPU = 32
private const val MASK_NET = 64
private const val MASK_ALL = 127

/** Ваши значения для «Маскировки». */
private data class MaskProfile(
    val tz: String = "UTC",
    val lang: String = "en-US",
    val sw: Int = 412,
    val sh: Int = 915,
    val model: String = "K",
    val android: Int = 10,
    val cores: Int = 4,
    val mem: Int = 4,
    val gpuV: String = "Google Inc.",
    val gpuR: String = "ANGLE"
) {
    private fun base(): String = lang.substringBefore('-')

    /** Список языков браузера: основной, общий и английский. */
    fun langList(): List<String> {
        val l = ArrayList<String>()
        l.add(lang)
        if (base() != lang) l.add(base())
        if (base() != "en") l.add("en")
        return l
    }

    fun acceptLanguage(): String {
        val parts = ArrayList<String>()
        parts.add(lang)
        if (base() != lang) parts.add(base() + ";q=0.9")
        if (base() != "en") parts.add("en;q=0.8")
        return parts.joinToString(",")
    }

    fun toJson(): String = JSONObject()
        .put("tz", tz).put("lang", lang).put("sw", sw).put("sh", sh)
        .put("model", model).put("android", android).put("cores", cores).put("mem", mem)
        .put("gpuV", gpuV).put("gpuR", gpuR).toString()

    companion object {
        fun clean(s: String): String =
            s.filter { it.isLetterOrDigit() || it == ' ' || it == '-' || it == '_' || it == '.' }.trim().take(32).ifEmpty { "K" }

        fun parse(s: String?): MaskProfile {
            if (s.isNullOrBlank()) return MaskProfile()
            return try {
                val o = JSONObject(s)
                val d = MaskProfile()
                MaskProfile(
                    tz = o.optString("tz", d.tz).ifBlank { d.tz },
                    lang = o.optString("lang", d.lang).ifBlank { d.lang },
                    sw = o.optInt("sw", d.sw).coerceIn(200, 4000),
                    sh = o.optInt("sh", d.sh).coerceIn(200, 4000),
                    model = clean(o.optString("model", d.model)),
                    android = o.optInt("android", d.android).coerceIn(5, 20),
                    cores = o.optInt("cores", d.cores).coerceIn(1, 32),
                    mem = o.optInt("mem", d.mem).coerceIn(1, 8),
                    gpuV = o.optString("gpuV", d.gpuV),
                    gpuR = o.optString("gpuR", d.gpuR)
                )
            } catch (_: Exception) {
                MaskProfile()
            }
        }
    }
}

private class DevicePreset(
    val name: String, val model: String, val android: Int, val sw: Int, val sh: Int,
    val cores: Int, val mem: Int, val gpuV: String, val gpuR: String
)

private val DEVICES = listOf(
    DevicePreset("Общий Android", "K", 10, 412, 915, 4, 4, "Google Inc.", "ANGLE"),
    DevicePreset("Pixel 8", "Pixel 8", 14, 412, 915, 8, 8, "Google Inc. (ARM)", "ANGLE (ARM, Mali-G715, OpenGL ES 3.2)"),
    DevicePreset("Galaxy S23", "SM-S911B", 14, 360, 780, 8, 8, "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 740, OpenGL ES 3.2)"),
    DevicePreset("Xiaomi 13", "2211133G", 13, 393, 873, 8, 8, "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 740, OpenGL ES 3.2)"),
    DevicePreset("Redmi Note 12", "23021RAAEG", 13, 393, 851, 8, 4, "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 619, OpenGL ES 3.2)")
)

private class GpuPreset(val name: String, val vendor: String, val renderer: String)

private val GPUS = listOf(
    GpuPreset("Общая", "Google Inc.", "ANGLE"),
    GpuPreset("Mali-G715", "Google Inc. (ARM)", "ANGLE (ARM, Mali-G715, OpenGL ES 3.2)"),
    GpuPreset("Adreno 740", "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 740, OpenGL ES 3.2)"),
    GpuPreset("Adreno 650", "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 650, OpenGL ES 3.2)"),
    GpuPreset("Adreno 619", "Google Inc. (Qualcomm)", "ANGLE (Qualcomm, Adreno (TM) 619, OpenGL ES 3.2)")
)

private val SCREEN_PRESETS = listOf(
    360 to 800, 393 to 873, 412 to 915, 414 to 896, 430 to 932, 768 to 1024
)

private val POPULAR_ZONES = listOf(
    "UTC" to "UTC", "Europe/Moscow" to "Москва", "Europe/Kyiv" to "Киев", "Europe/Warsaw" to "Варшава",
    "Europe/Berlin" to "Берлин", "Europe/London" to "Лондон", "Europe/Paris" to "Париж",
    "Europe/Istanbul" to "Стамбул", "Asia/Dubai" to "Дубай", "Asia/Almaty" to "Алматы",
    "America/New_York" to "Нью-Йорк", "America/Los_Angeles" to "Лос-Анджелес",
    "Asia/Tokyo" to "Токио", "Asia/Shanghai" to "Шанхай", "Australia/Sydney" to "Сидней",
    "America/Sao_Paulo" to "Сан-Паулу"
)

private val MASK_LANGS = listOf(
    "en-US" to "English (US)", "en-GB" to "English (UK)", "ru-RU" to "Русский", "uk-UA" to "Українська",
    "pl-PL" to "Polski", "de-DE" to "Deutsch", "fr-FR" to "Français", "es-ES" to "Español",
    "it-IT" to "Italiano", "pt-BR" to "Português (BR)", "pt-PT" to "Português", "nl-NL" to "Nederlands",
    "sv-SE" to "Svenska", "nb-NO" to "Norsk", "da-DK" to "Dansk", "fi-FI" to "Suomi",
    "cs-CZ" to "Čeština", "sk-SK" to "Slovenčina", "hu-HU" to "Magyar", "ro-RO" to "Română",
    "bg-BG" to "Български", "el-GR" to "Ελληνικά", "tr-TR" to "Türkçe", "he-IL" to "עברית",
    "ar-AE" to "العربية", "ja-JP" to "日本語", "ko-KR" to "한국어", "zh-CN" to "中文",
    "hi-IN" to "हिन्दी", "ka-GE" to "ქართული", "lt-LT" to "Lietuvių", "lv-LV" to "Latviešu",
    "et-EE" to "Eesti", "sr-RS" to "Српски", "hr-HR" to "Hrvatski"
)

private class Country(val code: String, val ru: String, val tag: String, val tz: String)

private val COUNTRIES: Map<String, Country> = listOf(
    Country("PL", "Польша", "pl-PL", "Europe/Warsaw"), Country("DE", "Германия", "de-DE", "Europe/Berlin"),
    Country("FR", "Франция", "fr-FR", "Europe/Paris"), Country("GB", "Великобритания", "en-GB", "Europe/London"),
    Country("US", "США", "en-US", "America/New_York"), Country("NL", "Нидерланды", "nl-NL", "Europe/Amsterdam"),
    Country("SE", "Швеция", "sv-SE", "Europe/Stockholm"), Country("NO", "Норвегия", "nb-NO", "Europe/Oslo"),
    Country("FI", "Финляндия", "fi-FI", "Europe/Helsinki"), Country("DK", "Дания", "da-DK", "Europe/Copenhagen"),
    Country("CH", "Швейцария", "de-CH", "Europe/Zurich"), Country("AT", "Австрия", "de-AT", "Europe/Vienna"),
    Country("ES", "Испания", "es-ES", "Europe/Madrid"), Country("IT", "Италия", "it-IT", "Europe/Rome"),
    Country("PT", "Португалия", "pt-PT", "Europe/Lisbon"), Country("CZ", "Чехия", "cs-CZ", "Europe/Prague"),
    Country("SK", "Словакия", "sk-SK", "Europe/Bratislava"), Country("RO", "Румыния", "ro-RO", "Europe/Bucharest"),
    Country("HU", "Венгрия", "hu-HU", "Europe/Budapest"), Country("BG", "Болгария", "bg-BG", "Europe/Sofia"),
    Country("GR", "Греция", "el-GR", "Europe/Athens"), Country("TR", "Турция", "tr-TR", "Europe/Istanbul"),
    Country("UA", "Украина", "uk-UA", "Europe/Kyiv"), Country("RU", "Россия", "ru-RU", "Europe/Moscow"),
    Country("KZ", "Казахстан", "ru-KZ", "Asia/Almaty"), Country("LT", "Литва", "lt-LT", "Europe/Vilnius"),
    Country("LV", "Латвия", "lv-LV", "Europe/Riga"), Country("EE", "Эстония", "et-EE", "Europe/Tallinn"),
    Country("IE", "Ирландия", "en-IE", "Europe/Dublin"), Country("BE", "Бельгия", "nl-BE", "Europe/Brussels"),
    Country("LU", "Люксембург", "fr-LU", "Europe/Luxembourg"), Country("CA", "Канада", "en-CA", "America/Toronto"),
    Country("BR", "Бразилия", "pt-BR", "America/Sao_Paulo"), Country("MX", "Мексика", "es-MX", "America/Mexico_City"),
    Country("AR", "Аргентина", "es-AR", "America/Argentina/Buenos_Aires"), Country("JP", "Япония", "ja-JP", "Asia/Tokyo"),
    Country("KR", "Южная Корея", "ko-KR", "Asia/Seoul"), Country("CN", "Китай", "zh-CN", "Asia/Shanghai"),
    Country("HK", "Гонконг", "zh-HK", "Asia/Hong_Kong"), Country("SG", "Сингапур", "en-SG", "Asia/Singapore"),
    Country("IN", "Индия", "en-IN", "Asia/Kolkata"), Country("AU", "Австралия", "en-AU", "Australia/Sydney"),
    Country("NZ", "Новая Зеландия", "en-NZ", "Pacific/Auckland"), Country("AE", "ОАЭ", "ar-AE", "Asia/Dubai"),
    Country("IL", "Израиль", "he-IL", "Asia/Jerusalem"), Country("ZA", "ЮАР", "en-ZA", "Africa/Johannesburg"),
    Country("GE", "Грузия", "ka-GE", "Asia/Tbilisi"), Country("AM", "Армения", "hy-AM", "Asia/Yerevan"),
    Country("MD", "Молдова", "ro-MD", "Europe/Chisinau"), Country("RS", "Сербия", "sr-RS", "Europe/Belgrade"),
    Country("HR", "Хорватия", "hr-HR", "Europe/Zagreb"), Country("SI", "Словения", "sl-SI", "Europe/Ljubljana"),
    Country("IS", "Исландия", "is-IS", "Atlantic/Reykjavik")
).associateBy { it.code }

private fun langName(tag: String): String =
    MASK_LANGS.firstOrNull { it.first == tag }?.second
        ?: Locale.forLanguageTag(tag).getDisplayLanguage(Locale.forLanguageTag("ru")).ifBlank { tag }

private fun zoneOffsetLabel(id: String): String = try {
    val o = java.time.ZoneId.of(id).rules.getOffset(java.time.Instant.now()).totalSeconds
    String.format(Locale.US, "UTC%+03d:%02d", o / 3600, Math.abs(o % 3600) / 60)
} catch (_: Exception) {
    ""
}

private fun zoneNow(id: String): String = try {
    java.time.ZonedDateTime.now(java.time.ZoneId.of(id)).format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))
} catch (_: Exception) {
    "--:--"
}

private fun zoneTitle(id: String): String =
    POPULAR_ZONES.firstOrNull { it.first == id }?.second ?: id.substringAfterLast('/').replace('_', ' ')


private class SecLevel(val title: String, val short: String, val details: String, val icon: ImageVector)

private val SEC_LEVELS = listOf(
    SecLevel(
        "Обычный", "Всё работает",
        "Сайтам доступны все функции. Разрешения на камеру, микрофон и геолокацию запоминаются до закрытия браузера.",
        Icons.Rounded.LockOpen
    ),
    SecLevel(
        "Средний", "Меньше слежки",
        "Сторонние cookie и небезопасное содержимое на защищённых страницах блокируются. Разрешения спрашиваются каждый раз.",
        Icons.Rounded.Shield
    ),
    SecLevel(
        "Маскировка", "Скрывает данные о вас",
        "Всё из среднего, а ещё сайтам показываются ваши значения вместо настоящих. Часовой пояс, язык, экран, устройство, процессор, память и видеокарту можно выбрать самому. Если включён VPN, можно скрыть его от сайтов и подобрать данные под страну VPN. Настройка открывается кнопкой с тремя точками.",
        Icons.Rounded.VisibilityOff
    ),
    SecLevel(
        "Высокий", "Только HTTPS",
        "Всё из режима «Маскировка», а ещё: страницы открываются только по HTTPS, сайтам закрыта геолокация, пароли не подставляются сами.",
        Icons.Rounded.VerifiedUser
    ),
    SecLevel(
        "Локдаун", "Только при необходимости",
        "Выключены JavaScript, cookie, загрузки, выбор файлов, камера, микрофон и геолокация. Многие сайты перестанут работать.",
        Icons.Rounded.Lock
    )
)

/** 0 обычный, 1 средний, 2 маскировка, 3 высокий, 4 локдаун. Чем выше, тем меньше функций у сайтов. */
private object Security {
    var mode by mutableIntStateOf(0)
        private set
    /** Набор включённых пунктов «Маскировки» (биты MASK_*). */
    var opts by mutableIntStateOf(MASK_ALL)
        private set
    /** Прошёл ли пользователь первую настройку «Маскировки». */
    var setup by mutableStateOf(false)
        private set
    /** Ваши значения: часовой пояс, язык, экран, устройство. */
    var profile by mutableStateOf(MaskProfile())
        private set
    /** Скрывать ли VPN от сайтов (защита от утечки адреса через WebRTC). */
    var hideVpn by mutableStateOf(true)
        private set
    /** Растёт при любом изменении настроек маскировки, по нему вкладки применяют новые значения. */
    var rev by mutableIntStateOf(0)
        private set
    private var prefs: SharedPreferences? = null

    /** Страна, выбранная правилом для текущего сайта. null — общий профиль. */
    var siteCode: String? = null
        private set

    private val anyMask: Boolean get() = opts != 0 || siteCode != null

    /** Ваш профиль с учётом правила для сайта. */
    fun eff(): MaskProfile {
        val c = siteCode?.let { COUNTRIES[it] } ?: return profile
        return profile.copy(tz = c.tz, lang = c.tag)
    }

    fun setSite(code: String?, wv: WebView) {
        siteCode = code
        runCatching { handlers.remove(wv)?.remove() }
        if (mode >= 2 && anyMask && docStart) {
            runCatching { handlers[wv] = WebViewCompat.addDocumentStartJavaScript(wv, maskJs(), setOf("*")) }
        }
    }

    fun has(bit: Int): Boolean =
        (opts and bit) != 0 || (siteCode != null && (bit == MASK_TZ || bit == MASK_LANG))

    fun bump() {
        rev++
    }

    fun saveMask(o: Int, pr: MaskProfile, hide: Boolean) {
        opts = o.coerceIn(0, MASK_ALL)
        profile = pr
        hideVpn = hide
        setup = true
        prefs?.edit()
            ?.putInt("mask_opts", opts)
            ?.putString("mask_profile", pr.toJson())
            ?.putBoolean("mask_hide_vpn", hide)
            ?.putBoolean("mask_setup", true)
            ?.apply()
        rev++
    }

    /** Подставляет часовой пояс и язык страны, в которой сейчас выход VPN. */
    fun applyGeo(g: VpnWatch.Geo): String {
        val c = COUNTRIES[g.code.uppercase()]
        val zoneOk = g.tz.isNotBlank() && runCatching { java.time.ZoneId.of(g.tz) }.isSuccess
        val tz = if (zoneOk) g.tz else (c?.tz ?: profile.tz)
        val lang = c?.tag ?: profile.lang
        saveMask(opts or MASK_TZ or MASK_LANG, profile.copy(tz = tz, lang = lang), hideVpn)
        if (mode < 2) change(2)
        val name = c?.ru ?: g.country
        return name + " · " + tz + " · " + langName(lang)
    }

    /** Нужна ли защита от утечки адреса: VPN включён и пользователь хочет его скрывать. */
    val rtc: Boolean get() = hideVpn && VpnWatch.active

    fun init(p: SharedPreferences) {
        prefs = p
        opts = p.getInt("mask_opts", MASK_ALL).coerceIn(0, MASK_ALL)
        setup = p.getBoolean("mask_setup", false)
        profile = MaskProfile.parse(p.getString("mask_profile", null))
        hideVpn = p.getBoolean("mask_hide_vpn", true)
        mode = if (p.contains("security_v2")) p.getInt("security_v2", 0).coerceIn(0, 4)
        else {
            // раньше было 4 режима: высокий и локдаун сдвинулись на одну позицию
            val old = p.getInt("security", 0).coerceIn(0, 3)
            val migrated = if (old >= 2) old + 1 else old
            p.edit().putInt("security_v2", migrated).apply()
            migrated
        }
    }

    fun change(m: Int) {
        mode = m.coerceIn(0, 4)
        prefs?.edit()?.putInt("security_v2", mode)?.apply()
        SitePerms.forget()
    }

    val name: String get() = SEC_LEVELS[mode].title

    /** Запоминать ли разрешения сайтов до закрытия браузера. */
    val rememberPerms: Boolean get() = mode == 0

    /** Запрещено ли сайтам просить это разрешение. */
    fun blocks(kind: String): Boolean = mode >= 4 || (mode >= 3 && kind == "geo")

    /** В высоком режиме и выше http превращается в https. */
    fun upgrade(url: String): String =
        if (mode >= 3 && url.startsWith("http://")) "https://" + url.removePrefix("http://") else url

    /** Маскировка и выше: подставляем общие данные вместо настоящих. */
    val masking: Boolean get() = mode >= 2

    /** Подменять ли язык в запросах страниц. */
    val maskLang: Boolean get() = masking && has(MASK_LANG)

    /** Скрипт маскировки с учётом выбранных пунктов и значений. */
    fun maskJs(): String {
        fun f(bit: Int) = if (has(bit)) 1 else 0
        val o = "{tz:${f(MASK_TZ)},lang:${f(MASK_LANG)},screen:${f(MASK_SCREEN)},hw:${f(MASK_HW)}," +
            "dev:${f(MASK_DEV)},gpu:${f(MASK_GPU)},net:${f(MASK_NET)}}"
        val pr = eff()
        val j = JSONObject()
            .put("tz", pr.tz).put("lang", pr.lang).put("langs", JSONArray(pr.langList()))
            .put("sw", pr.sw).put("sh", pr.sh).put("cores", pr.cores).put("mem", pr.mem)
            .put("model", pr.model).put("av", pr.android).put("gv", pr.gpuV).put("gr", pr.gpuR)
            .put("rtc", rtc)
        return MASK_JS.replace("%OPTS%", o).replace("%PROF%", j.toString())
    }

    /** Заголовок языка для запросов страниц. */
    val headers: Map<String, String> get() = mapOf("Accept-Language" to eff().acceptLanguage())

    private val handlers = java.util.WeakHashMap<WebView, androidx.webkit.ScriptHandler>()

    val docStart: Boolean
        get() = runCatching { WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT) }.getOrDefault(false)

    /** Скрипт маскировки для гостевой вкладки: все пункты включены, значения свои. */
    fun maskJsFor(pr: MaskProfile): String {
        val o = "{tz:1,lang:1,screen:1,hw:1,dev:1,gpu:1,net:1}"
        val j = JSONObject()
            .put("tz", pr.tz).put("lang", pr.lang).put("langs", JSONArray(pr.langList()))
            .put("sw", pr.sw).put("sh", pr.sh).put("cores", pr.cores).put("mem", pr.mem)
            .put("model", pr.model).put("av", pr.android).put("gv", pr.gpuV).put("gr", pr.gpuR)
            .put("rtc", rtc)
        return MASK_JS.replace("%OPTS%", o).replace("%PROF%", j.toString())
    }

    /** User-Agent гостевой вкладки. */
    fun guestUa(ctx: Context, pr: MaskProfile): String? {
        val def = runCatching { android.webkit.WebSettings.getDefaultUserAgent(ctx) }.getOrNull() ?: return null
        return def.replace(
            Regex("\\(Linux; Android [^;)]+;[^)]*\\)"),
            "(Linux; Android " + pr.android + "; " + pr.model + ")"
        )
    }

    /** Обобщённый User-Agent без модели телефона. null — стандартный. */
    fun baseUa(ctx: Context): String? {
        if (!(masking && has(MASK_DEV))) return null
        val def = runCatching { android.webkit.WebSettings.getDefaultUserAgent(ctx) }.getOrNull() ?: return null
        return def.replace(
            Regex("\\(Linux; Android [^;)]+;[^)]*\\)"),
            "(Linux; Android " + profile.android + "; " + profile.model + ")"
        )
    }

    /** Загрузка страницы с учётом режима (HTTPS и язык запроса). */
    fun load(wv: WebView, url: String) {
        val u = upgrade(Extras.clean(url))
        Extras.prepareSite(wv, u)
        val gp = Extras.guest[wv]
        if (gp != null) wv.loadUrl(u, mapOf("Accept-Language" to gp.acceptLanguage()))
        else if (maskLang) wv.loadUrl(u, headers) else wv.loadUrl(u)
    }

    /** Запасной вариант, если WebView не умеет скрипты на старте страницы. */
    fun injectFallback(wv: WebView) {
        if (masking && anyMask && !docStart) wv.evaluateJavascript(maskJs(), null)
    }

    fun apply(wv: WebView, incognito: Boolean) {
        val m = mode
        val s = wv.settings
        s.javaScriptEnabled = m < 4
        s.javaScriptCanOpenWindowsAutomatically = false
        s.allowFileAccess = false
        s.allowContentAccess = false
        s.allowFileAccessFromFileURLs = false
        s.allowUniversalAccessFromFileURLs = false
        s.setGeolocationEnabled(m < 3)
        val gp = Extras.guest[wv]
        if (s.userAgentString != DESKTOP_UA) s.userAgentString = if (gp != null) guestUa(wv.context, gp) else baseUa(wv.context)
        runCatching { handlers.remove(wv)?.remove() }
        if (gp != null) {
            if (docStart) runCatching { handlers[wv] = WebViewCompat.addDocumentStartJavaScript(wv, maskJsFor(gp), setOf("*")) }
        } else if (m >= 2 && anyMask && docStart) {
            runCatching { handlers[wv] = WebViewCompat.addDocumentStartJavaScript(wv, maskJs(), setOf("*")) }
        }
        s.mixedContentMode = if (m == 0) android.webkit.WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
        else android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW
        runCatching { s.safeBrowsingEnabled = true }
        val cm = if (incognito) Incognito.cookies() else CookieManager.getInstance()
        runCatching {
            cm.setAcceptCookie(m < 4)
            cm.setAcceptThirdPartyCookies(wv, m == 0)
        }
    }
}

@Composable
private fun SecurityPicker() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var confirmLock by remember { mutableStateOf(false) }
    var maskDlg by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SEC_LEVELS.forEachIndexed { i, l ->
            val sel = Security.mode == i
            val bg by animateColorAsState(if (sel) cs.primaryContainer else cs.surfaceContainerHigh, tween(260), label = "secbg")
            val iconBg by animateColorAsState(if (sel) cs.primary else cs.surfaceContainerHighest, tween(260), label = "secib")
            val fg = if (sel) cs.onPrimaryContainer else cs.onSurface
            val src = remember { MutableInteractionSource() }
            val pressed by src.collectIsPressedAsState()
            val scale by animateFloatAsState(
                if (pressed) 0.97f else 1f,
                spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "secs"
            )
            Column(
                Modifier.fillMaxWidth().scale(scale).clip(RoundedCornerShape(24.dp)).background(bg)
                    .clickable(interactionSource = src, indication = LocalIndication.current) {
                        haptics.tick()
                        if (i == 4 && !sel) confirmLock = true
                        else if (i == 2 && !sel && !Security.setup) maskDlg = 1
                        else Security.change(i)
                    }
                    .animateContentSize(spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow))
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(44.dp).clip(uiShape(i)).background(iconBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            l.icon, null, modifier = Modifier.size(22.dp),
                            tint = if (sel) cs.onPrimary else if (i == 4) cs.error else cs.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(l.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = fg)
                        Text(l.short, style = MaterialTheme.typography.bodyMedium, color = fg.copy(alpha = 0.7f))
                    }
                    SecMeter(i, sel)
                    if (i == 2 && Security.setup) {
                        IconButton(onClick = { haptics.tick(); maskDlg = 2 }, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Rounded.MoreVert, "Настроить маскировку", tint = fg)
                        }
                    }
                }
                if (sel) {
                    Spacer(Modifier.height(10.dp))
                    Text(l.details, style = MaterialTheme.typography.bodyMedium, color = fg.copy(alpha = 0.85f))
                }
            }
        }
    }
    if (maskDlg != 0) MaskStudio(first = maskDlg == 1, onClose = { maskDlg = 0 })
    if (confirmLock) {
        AlertDialog(
            onDismissRequest = { confirmLock = false },
            shape = RoundedCornerShape(28.dp),
            icon = { Icon(Icons.Rounded.Lock, null, tint = cs.error) },
            title = { Text("Включить локдаун?", textAlign = TextAlign.Center) },
            text = {
                Text(
                    "Включайте, только если это действительно нужно. Без JavaScript и cookie большинство сайтов, входы и оплата работать не будут.",
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                TextButton(onClick = { haptics.confirm(); confirmLock = false; Security.change(4) }) {
                    Text("Включить", color = cs.error)
                }
            },
            dismissButton = { TextButton(onClick = { confirmLock = false }) { Text("Отмена") } }
        )
    }
}

/** Пять полосок: сколько защиты. */
@Composable
private fun SecMeter(level: Int, selected: Boolean) {
    val cs = MaterialTheme.colorScheme
    Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.Bottom) {
        for (k in 0..4) {
            val on = k <= level
            val c by animateColorAsState(
                when {
                    !on -> cs.onSurface.copy(alpha = 0.12f)
                    level == 4 -> cs.error
                    selected -> cs.primary
                    else -> cs.onSurfaceVariant
                }, tween(260), label = "secm"
            )
            Box(Modifier.width(5.dp).height((8 + k * 4).dp).clip(CircleShape).background(c))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SecuritySheet(onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            Text(
                "Режим защиты", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
            Text(
                "Чем выше защита, тем меньше функций у сайтов",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                modifier = Modifier.padding(start = 8.dp, bottom = 14.dp)
            )
            SecurityPicker()
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun SecurityStep(onNext: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(
        Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.5f))
        Reveal(0) { StepIcon(Icons.Rounded.Shield, 2) }
        Spacer(Modifier.height(18.dp))
        Reveal(80) {
            Text(
                "Насколько строго защищать?", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))
        Reveal(160) {
            Text(
                "Чем выше защита, тем меньше функций у сайтов. Режим меняется в Настройках и в меню.",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(20.dp))
        Reveal(240, Modifier.weight(3f, fill = false).fillMaxWidth()) {
            Column(Modifier.verticalScroll(rememberScrollState())) { SecurityPicker() }
        }
        Spacer(Modifier.height(16.dp))
        Reveal(320, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.confirm(); onNext() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) { Text("Продолжить", style = MaterialTheme.typography.titleMedium) }
        }
        Spacer(Modifier.weight(0.4f))
        SkipText(onNext)
        Spacer(Modifier.height(8.dp))
    }
}

/* ───────────────────────────── Первая настройка: оформление ───────────────────────────── */

/** Мягкие цветные пятна, которые медленно плывут за шагами. */
@Composable
private fun OnboardingBackdrop(step: Int) {
    val cs = MaterialTheme.colorScheme
    val t = rememberInfiniteTransition(label = "obg")
    val a by t.animateFloat(
        0f, (2 * Math.PI).toFloat(),
        infiniteRepeatable(tween(20000, easing = LinearEasing)), label = "obga"
    )
    val shift by animateFloatAsState(step.toFloat(), spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessVeryLow), label = "obgs")
    val c1 by animateColorAsState(cs.primaryContainer, tween(600), label = "obc1")
    val c2 by animateColorAsState(cs.tertiaryContainer, tween(600), label = "obc2")
    val c3 by animateColorAsState(cs.secondaryContainer, tween(600), label = "obc3")
    Canvas(Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun blob(color: Color, cx: Float, cy: Float, r: Float) {
            val c = Offset(cx, cy)
            drawCircle(
                Brush.radialGradient(listOf(color.copy(alpha = 0.8f), color.copy(alpha = 0f)), center = c, radius = r),
                radius = r, center = c
            )
        }
        val sx = (shift % 3f) / 3f
        blob(c1, w * (0.15f + 0.15f * sin(a) + 0.2f * sx), h * (0.12f + 0.05f * cos(a)), w * 0.8f)
        blob(c2, w * (0.9f + 0.1f * cos(a * 1.3f) - 0.15f * sx), h * (0.4f + 0.08f * sin(a) + 0.05f * sx), w * 0.6f)
        blob(c3, w * (0.4f + 0.2f * sin(a * 0.7f + 1f)), h * (0.92f + 0.04f * cos(a)), w * 0.85f)
    }
}

/** Точки прогресса сверху: текущая вытянута в капсулу. */
@Composable
private fun StepDots(step: Int, total: Int, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        for (i in 1 until total) {
            val w by animateDpAsState(
                if (i == step) 26.dp else 8.dp,
                spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMediumLow), label = "dotw"
            )
            val c by animateColorAsState(
                if (i <= step) cs.primary else cs.onSurface.copy(alpha = 0.15f), tween(300), label = "dotc"
            )
            Box(Modifier.height(8.dp).width(w).clip(CircleShape).background(c))
        }
    }
}

@Composable
private fun WelcomeStep(onNext: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val t = rememberInfiniteTransition(label = "wl")
    val rot by t.animateFloat(0f, 360f, infiniteRepeatable(tween(24000, easing = LinearEasing)), label = "wlr")
    val bob by t.animateFloat(
        -7f, 7f, infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "wlb"
    )
    val glow by t.animateFloat(
        0.85f, 1.08f, infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "wlg"
    )
    Column(
        Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Reveal(0) {
            Box(Modifier.size(190.dp).graphicsLayer { translationY = bob.dp.toPx() }, contentAlignment = Alignment.Center) {
                Box(
                    Modifier.size(190.dp).graphicsLayer { scaleX = glow; scaleY = glow; alpha = 0.35f }
                        .clip(CircleShape).background(cs.primary.copy(alpha = 0.35f))
                )
                Box(
                    Modifier.size(150.dp).graphicsLayer { rotationZ = rot }.clip(uiShape(3))
                        .background(Brush.linearGradient(listOf(cs.primary, cs.tertiary)))
                )
                Icon(
                    painterResource(R.drawable.ic_launcher_monochrome), null,
                    tint = cs.onPrimary, modifier = Modifier.size(150.dp)
                )
            }
        }
        Spacer(Modifier.height(36.dp))
        Reveal(140) {
            Text(
                "Добро пожаловать в Sivo", style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(10.dp))
        Reveal(240) {
            Text(
                "Быстрый и бережный к вашим данным браузер. Настроим всё за минуту.",
                style = MaterialTheme.typography.bodyLarge, color = cs.onSurfaceVariant, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.weight(1.2f))
        Reveal(380, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.confirm(); onNext() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) { Text("Начать", style = MaterialTheme.typography.titleMedium) }
        }
        Spacer(Modifier.height(28.dp))
    }
}

/* ───────────────────────────── Меню: оживление ───────────────────────────── */

/** Пружинное появление с лёгким поворотом. */
@Composable
private fun PopIn(delayMs: Long, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val p = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(delayMs)
        p.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = 380f))
    }
    Box(
        modifier.graphicsLayer {
            val v = p.value
            alpha = v.coerceIn(0f, 1f)
            val sc = 0.6f + 0.4f * v
            scaleX = sc
            scaleY = sc
            translationY = (1f - v) * 48f
            rotationZ = (1f - v) * -14f
        }
    ) { content() }
}

@Composable
private fun SecurityChip(onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val t = rememberInfiniteTransition(label = "chip")
    val pulse by t.animateFloat(
        0.35f, 1f, infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "chipp"
    )
    val m = Security.mode
    val dot = if (m == 4) cs.error else cs.primary
    Row(
        Modifier.clip(CircleShape).background(cs.surfaceContainerHigh)
            .clickable { haptics.tick(); onClick() }
            .padding(start = 12.dp, end = 14.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(8.dp).graphicsLayer { alpha = pulse; scaleX = 0.7f + 0.3f * pulse; scaleY = 0.7f + 0.3f * pulse }
            .clip(CircleShape).background(dot))
        Spacer(Modifier.width(8.dp))
        Icon(SEC_LEVELS[m].icon, null, tint = if (m == 4) cs.error else cs.onSurface, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        AnimatedContent(
            targetState = SEC_LEVELS[m].title,
            transitionSpec = {
                (fadeIn(tween(200)) + slideInVertically { it / 2 }) togetherWith (fadeOut(tween(150)) + slideOutVertically { -it / 2 })
            },
            label = "chipt"
        ) { Text(it, style = MaterialTheme.typography.labelLarge) }
    }
}

/** Откуда взять файл для сайта. */
enum class FileSource { PHOTO, VIDEO, GALLERY, FILES }

/** Мост между WebView и системным выбором файлов (<input type="file">). */
private object FileChooser {
    var launcher: ((Intent) -> Unit)? = null
    var context: Context? = null
    private var pending: ValueCallback<Array<Uri>>? = null
    private var params: WebChromeClient.FileChooserParams? = null
    private var mode = 0 // 0 файлы, 1 галерея, 2 камера
    private var captureFile: File? = null
    private var captureUri: Uri? = null

    /** Варианты для окна выбора. null: окно скрыто. */
    var choice by mutableStateOf<List<FileSource>?>(null)
        private set

    private class Kinds(val img: Boolean, val vid: Boolean, val other: Boolean, val any: Boolean)

    private fun kindsOf(types: Array<String>?): Kinds {
        val t = types.orEmpty().flatMap { it.split(',') }.map { it.trim().lowercase() }.filter { it.isNotEmpty() }
        val imgExt = setOf(".jpg", ".jpeg", ".png", ".webp", ".gif", ".heic", ".heif", ".bmp", ".avif")
        val vidExt = setOf(".mp4", ".mov", ".webm", ".3gp", ".mkv")
        var img = false
        var vid = false
        var other = false
        var any = t.isEmpty()
        for (x in t) {
            when {
                x == "*/*" || x == "*" -> any = true
                x.startsWith("image/") || x in imgExt -> img = true
                x.startsWith("video/") || x in vidExt -> vid = true
                else -> other = true
            }
        }
        return Kinds(img, vid, other, any)
    }

    private fun mediaType(k: Kinds): ActivityResultContracts.PickVisualMedia.VisualMediaType = when {
        k.img && !k.vid -> ActivityResultContracts.PickVisualMedia.ImageOnly
        k.vid && !k.img -> ActivityResultContracts.PickVisualMedia.VideoOnly
        else -> ActivityResultContracts.PickVisualMedia.ImageAndVideo
    }

    fun open(cb: ValueCallback<Array<Uri>>, p: WebChromeClient.FileChooserParams): Boolean {
        if (launcher == null) {
            cb.onReceiveValue(null)
            return true
        }
        if (Security.mode >= 4) {
            context?.let { Toast.makeText(it, "Выбор файлов отключён в режиме «Локдаун»", Toast.LENGTH_SHORT).show() }
            cb.onReceiveValue(null)
            return true
        }
        cancel()
        pending = cb
        params = p
        val k = kindsOf(p.acceptTypes)
        val media = (k.img || k.vid) && !k.other && !k.any
        when {
            // Сайт просит снять прямо сейчас (capture)
            media && p.isCaptureEnabled -> startCamera(if (k.img) FileSource.PHOTO else FileSource.VIDEO)
            // Только фото или видео: камера, галерея или файлы
            media -> choice = buildList {
                if (k.img) add(FileSource.PHOTO)
                if (k.vid) add(FileSource.VIDEO)
                add(FileSource.GALLERY)
                add(FileSource.FILES)
            }
            // Только документы: сразу файлы
            !k.img && !k.vid && !k.any -> startFiles()
            // Смешанное или непонятное: спросить
            else -> choice = listOf(FileSource.GALLERY, FileSource.FILES)
        }
        return true
    }

    fun choose(src: FileSource) {
        choice = null
        when (src) {
            FileSource.PHOTO, FileSource.VIDEO -> startCamera(src)
            FileSource.GALLERY -> startGallery()
            FileSource.FILES -> startFiles()
        }
    }

    /** Окно выбора закрыли без выбора. */
    fun dismissChoice() {
        if (choice != null) cancel()
    }

    private fun startCamera(src: FileSource) {
        val ctx = context ?: return cancel()
        Perms.request(arrayOf(Manifest.permission.CAMERA)) { r ->
            if (pending == null) return@request
            if (r[Manifest.permission.CAMERA] != true) {
                Toast.makeText(ctx, "Нет доступа к камере. Разрешите его для Sivo в настройках телефона", Toast.LENGTH_LONG).show()
                startGallery()
                return@request
            }
            val photo = src != FileSource.VIDEO
            val dir = File(ctx.cacheDir, "captures").apply { mkdirs() }
            val old = System.currentTimeMillis() - 24 * 3600_000L
            dir.listFiles()?.forEach { if (it.lastModified() < old) it.delete() }
            val file = File(dir, (if (photo) "IMG_" else "VID_") + System.currentTimeMillis() + (if (photo) ".jpg" else ".mp4"))
            val uri = runCatching { FileProvider.getUriForFile(ctx, ctx.packageName + ".files", file) }.getOrNull()
            val l = launcher
            if (uri == null || l == null) {
                startGallery()
                return@request
            }
            val intent = Intent(if (photo) MediaStore.ACTION_IMAGE_CAPTURE else MediaStore.ACTION_VIDEO_CAPTURE).apply {
                putExtra(MediaStore.EXTRA_OUTPUT, uri)
                clipData = ClipData.newRawUri("", uri)
                addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            captureFile = file
            captureUri = uri
            mode = 2
            if (runCatching { l(intent) }.isFailure) {
                captureFile = null
                captureUri = null
                Toast.makeText(ctx, "Не удалось открыть камеру", Toast.LENGTH_SHORT).show()
                startGallery()
            }
        }
    }

    private fun startGallery() {
        val ctx = context
        val l = launcher
        val p = params
        if (ctx == null || l == null || p == null) return cancel()
        val k = kindsOf(p.acceptTypes)
        // Системный выбор фото (там же Google Фото)
        if (ActivityResultContracts.PickVisualMedia.isPhotoPickerAvailable(ctx)) {
            val req = PickVisualMediaRequest.Builder().setMediaType(mediaType(k)).build()
            val intent = runCatching {
                if (p.mode == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE) {
                    ActivityResultContracts.PickMultipleVisualMedia(20).createIntent(ctx, req)
                } else {
                    ActivityResultContracts.PickVisualMedia().createIntent(ctx, req)
                }
            }.getOrNull()
            if (intent != null && runCatching { l(intent) }.isSuccess) {
                mode = 1
                return
            }
        }
        val mimes = when {
            k.img && !k.vid -> arrayOf("image/*")
            k.vid && !k.img -> arrayOf("video/*")
            else -> arrayOf("image/*", "video/*")
        }
        startFiles(mimes)
    }

    private fun startFiles(mimes: Array<String>? = null) {
        val l = launcher
        val p = params
        if (l == null || p == null) return cancel()
        mode = 0
        val src = p.createIntent()
        val direct = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            if (mimes != null) {
                type = if (mimes.size == 1) mimes[0] else "*/*"
                if (mimes.size > 1) putExtra(Intent.EXTRA_MIME_TYPES, mimes)
            } else {
                type = src.type ?: "*/*"
                src.getStringArrayExtra(Intent.EXTRA_MIME_TYPES)?.let { putExtra(Intent.EXTRA_MIME_TYPES, it) }
            }
            if (p.mode == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE) {
                putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
            }
        }
        val ok = runCatching { l(direct) }.isSuccess || runCatching { l(src) }.isSuccess
        if (!ok) cancel()
    }

    fun onResult(resultCode: Int, data: Intent?) {
        val cb = pending ?: return
        pending = null
        params = null
        val m = mode
        mode = 0
        when (m) {
            2 -> {
                val f = captureFile
                val u = captureUri
                captureFile = null
                captureUri = null
                val res: Array<Uri>? = when {
                    resultCode != Activity.RESULT_OK -> null
                    f != null && u != null && f.length() > 0 -> arrayOf(u)
                    else -> data?.data?.let { arrayOf(it) }
                }
                if (res == null || res[0] != u) f?.delete()
                cb.onReceiveValue(res)
            }
            1 -> {
                val uris = ArrayList<Uri>()
                if (resultCode == Activity.RESULT_OK && data != null) {
                    val clip = data.clipData
                    if (clip != null) {
                        for (i in 0 until clip.itemCount) clip.getItemAt(i).uri?.let { uris.add(it) }
                    } else {
                        data.data?.let { uris.add(it) }
                    }
                }
                cb.onReceiveValue(if (uris.isEmpty()) null else uris.toTypedArray())
            }
            else -> cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, data))
        }
    }

    fun cancel() {
        choice = null
        pending?.onReceiveValue(null)
        pending = null
        params = null
    }
}

/** Системные разрешения по запросу (камера, микрофон, геолокация). Лаунчер подключает BrowserApp. */
private object Perms {
    var launcher: ((Array<String>) -> Unit)? = null
    var context: Context? = null
    private var pending: ((Map<String, Boolean>) -> Unit)? = null

    fun has(ctx: Context, p: String): Boolean =
        ContextCompat.checkSelfPermission(ctx, p) == PackageManager.PERMISSION_GRANTED

    fun request(perms: Array<String>, done: (Map<String, Boolean>) -> Unit) {
        val ctx = context
        val l = launcher
        if (ctx == null || l == null) {
            done(perms.associateWith { false })
            return
        }
        val missing = perms.filter { !has(ctx, it) }
        if (missing.isEmpty()) {
            done(perms.associateWith { true })
            return
        }
        onResult(emptyMap())
        pending = { r -> done(perms.associateWith { p -> r[p] == true || has(ctx, p) }) }
        if (runCatching { l(missing.toTypedArray()) }.isFailure) onResult(emptyMap())
    }

    fun onResult(r: Map<String, Boolean>) {
        val p = pending
        pending = null
        p?.invoke(r)
    }
}

/** Вопрос «Разрешить сайту?». */
class SiteAsk(val host: String, val kind: String, val what: String, val remember: Boolean, val answer: (Boolean) -> Unit)

/** Разрешения сайтов: спрашиваем сами, помним до закрытия браузера (в инкогнито не помним). */
private object SitePerms {
    var ask by mutableStateOf<SiteAsk?>(null)
        private set
    private val queue = ArrayDeque<SiteAsk>()
    private val allowed = HashSet<String>()

    fun request(host: String, kind: String, what: String, incognito: Boolean, done: (Boolean) -> Unit) {
        if (Security.blocks(kind)) {
            Perms.context?.let {
                Toast.makeText(it, "Заблокировано режимом защиты «${Security.name}»", Toast.LENGTH_SHORT).show()
            }
            done(false)
            return
        }
        val remember = !incognito && Security.rememberPerms
        val key = "$host|$kind"
        if (remember && key in allowed) {
            done(true)
            return
        }
        val a = SiteAsk(host, kind, what, remember) { ok ->
            if (ok && remember) allowed.add(key)
            done(ok)
        }
        if (ask == null) ask = a else queue.addLast(a)
    }

    fun answer(ok: Boolean) {
        val a = ask ?: return
        ask = queue.removeFirstOrNull()
        a.answer(ok)
    }

    fun clear() {
        while (ask != null) answer(false)
        allowed.clear()
    }

    fun forget() = allowed.clear()
}


private fun setDarkPages(wv: WebView, on: Boolean) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        wv.settings.setAlgorithmicDarkeningAllowed(on)
    }
}

/** Режим инкогнито: отдельный профиль WebView со своими куки, кэшем и хранилищем. Живёт, пока открыта хотя бы одна такая вкладка. */
private object Incognito {
    private const val PROFILE = "aurora_incognito"

    /** Открыта ли сейчас вкладка инкогнито (для тёмной темы). */
    var active by mutableStateOf(false)

    val supported: Boolean
        get() = runCatching { WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE) }.getOrDefault(false)

    /** Вызывать сразу после создания WebView, до первой загрузки. */
    fun apply(wv: WebView) {
        if (supported) runCatching { WebViewCompat.setProfile(wv, PROFILE) }
    }

    fun cookies(): CookieManager =
        if (supported) runCatching { ProfileStore.getInstance().getOrCreateProfile(PROFILE).cookieManager }
            .getOrDefault(CookieManager.getInstance())
        else CookieManager.getInstance()

    /** Стирает всё, что накопил профиль инкогнито. */
    fun wipe() {
        if (!supported) return
        runCatching {
            val store = ProfileStore.getInstance()
            store.getProfile(PROFILE)?.let {
                it.cookieManager.removeAllCookies(null)
                it.webStorage.deleteAllData()
            }
            store.deleteProfile(PROFILE)
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
private fun newTab(context: Context, darkPages: Boolean, incognito: Boolean = false, guest: MaskProfile? = null): BrowserTab {
    val wv = WebView(context)
    if (guest != null) Extras.guest[wv] = guest
    if (incognito) Incognito.apply(wv)
    val tab = BrowserTab(wv, incognito)
    val pageHost = AtomicReference("")
    if (incognito) wv.settings.cacheMode = android.webkit.WebSettings.LOAD_NO_CACHE
    wv.settings.javaScriptEnabled = true
    wv.settings.domStorageEnabled = true
    wv.settings.useWideViewPort = true
    wv.settings.loadWithOverviewMode = true
    wv.settings.setSupportZoom(true)
    wv.settings.builtInZoomControls = true
    wv.settings.displayZoomControls = false
    setDarkPages(wv, darkPages)
    Security.apply(wv, incognito)
    if (!incognito) {
        val bridge = PasswordBridge(wv)
        var ok = false
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER)) {
            ok = runCatching {
                // сообщение принимается только из основного окна и только от того же источника (схема, сайт, порт), что открыт во вкладке
                WebViewCompat.addWebMessageListener(wv, "AuroraPw", setOf("*")) { view, message, sourceOrigin, isMainFrame, _ ->
                    if (isMainFrame && UrlSafety.sameOrigin(sourceOrigin.toString(), view.url)) {
                        runCatching {
                            val j = JSONObject(message.data ?: "")
                            bridge.accept(j.optString("u"), j.optString("p"))
                        }
                    }
                }
            }.isSuccess
        }
        if (!ok) wv.addJavascriptInterface(bridge, "AuroraPw")
    }

    wv.webViewClient = object : WebViewClient() {
        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
            val u = request.url
            val sc = u.scheme.orEmpty()
            if (sc.startsWith("sivo-")) {
                // внутренние ссылки принимаются только с ключом, который знает приложение
                if (u.getQueryParameter("t") != Extras.token) return true
                when (sc) {
                    "sivo-retry" -> u.getQueryParameter("u")?.let { Security.load(view, it) }
                    "sivo-allow" -> u.getQueryParameter("u")?.let { t ->
                        Extras.allow(Uri.parse(t).host.orEmpty())
                        Security.load(view, t)
                    }
                    "sivo-back" -> if (view.canGoBack()) view.goBack() else tab.isHome = true
                    "sivo-vpn" -> Extras.openVpn?.invoke()
                }
                return true
            }
            if (request.isForMainFrame && request.method == "GET" && !request.isRedirect &&
                (u.scheme == "http" || u.scheme == "https")
            ) {
                val cleaned = Extras.clean(u.toString())
                if (cleaned != u.toString()) {
                    Toast.makeText(context, "Ссылка очищена от трекеров", Toast.LENGTH_SHORT).show()
                    Security.load(view, cleaned)
                    return true
                }
                Extras.prepareSite(view, u.toString())
            }
            if (Security.mode >= 3 && u.scheme == "http" && request.isForMainFrame) {
                Security.load(view, u.buildUpon().scheme("https").build().toString())
                return true
            }
            if ((Security.maskLang || Extras.guest.containsKey(view)) && request.isForMainFrame && request.method == "GET" &&
                request.hasGesture() && !request.isRedirect && u.scheme == "https"
            ) {
                // чтобы и в запросе ушёл общий язык, а не системный
                view.loadUrl(u.toString(), Extras.guest[view]?.let { mapOf("Accept-Language" to it.acceptLanguage()) } ?: Security.headers)
                return true
            }
            if (u.scheme == "http" || u.scheme == "https") return false
            when (sc) {
                "file", "content", "javascript", "data", "blob", "about" -> return true
            }
            // внешнее приложение открываем только после действия пользователя, а не из скрипта или редиректа
            if (request.hasGesture()) runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, u)) }
            return true
        }

        override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse? {
            if (request.isForMainFrame) {
                val uri = request.url
                // и для POST тоже: иначе форма с чужой страницы открывала бы подделку без предупреждения
                if (uri.scheme == "http" || uri.scheme == "https") {
                    Extras.guard(uri)?.let { return it }
                }
                return null
            }
            val host = request.url.host ?: return null
            if (!AdBlock.shouldBlock(host, pageHost.get())) {
                tab.reqHosts.add(host.lowercase())
                return null
            }
            view.post {
                tab.blocked += 1
                AdBlock.counted()
            }
            return AdBlock.empty()
        }

        override fun onPageCommitVisible(view: WebView, url: String) {
            if (AdBlock.activeFor(Uri.parse(url).host.orEmpty())) view.evaluateJavascript(ADHIDE_JS, null)
        }

        override fun onPageStarted(view: WebView, url: String, favicon: android.graphics.Bitmap?) {
            pageHost.set(Uri.parse(url).host.orEmpty())
            PageTranslator.reset(tab)
            Security.injectFallback(view)
            if (tab.desktop && !Security.docStart) view.evaluateJavascript(Extras.DESKTOP_JS, null)
            tab.reader = false
            tab.blocked = 0
            tab.reqHosts.clear()
            tab.loading = true
            tab.progress = 0
            tab.url = url
        }

        override fun onPageFinished(view: WebView, url: String) {
            if (!tab.reader && AdBlock.activeFor(Uri.parse(url).host.orEmpty())) view.evaluateJavascript(ADHIDE_JS, null)
            AdBlock.flush()
            if (tab.desktop && !Security.docStart) view.evaluateJavascript(Extras.DESKTOP_JS, null)
            tab.loading = false
            tab.url = url
            val ours = view.title.orEmpty() in Extras.PAGE_TITLES
            if (!incognito && !ours) {
                HistoryStore.addVisit(view.title.orEmpty(), url)
                if (Security.mode < 3) PasswordStore.inject(view, url)
            }
            tab.canBack = view.canGoBack()
            tab.canForward = view.canGoForward()
            if (!ours) {
                PageTranslator.detect(tab, view, url)
                if (url.startsWith("http")) VpnWatch.onSite()
            }
        }

        override fun onReceivedError(view: WebView, request: WebResourceRequest, error: android.webkit.WebResourceError) {
            if (!request.isForMainFrame) return
            val url = request.url.toString()
            val desc = error.description?.toString().orEmpty()
            if (!url.startsWith("http")) return
            if (desc.contains("ERR_ABORTED") || desc.contains("UNKNOWN_URL_SCHEME") || error.errorCode == -10) return
            val html = Extras.errorPage(url, error.errorCode, desc)
            view.loadDataWithBaseURL(url, html, "text/html", "utf-8", url)
        }

        override fun doUpdateVisitedHistory(view: WebView, url: String, isReload: Boolean) {
            tab.url = url
            tab.canBack = view.canGoBack()
            tab.canForward = view.canGoForward()
        }
    }
    wv.webChromeClient = object : WebChromeClient() {
        override fun onProgressChanged(view: WebView, newProgress: Int) {
            tab.progress = newProgress
        }

        override fun onReceivedTitle(view: WebView, title: String?) {
            tab.title = title.orEmpty()
        }

        override fun onShowFileChooser(
            webView: WebView,
            filePathCallback: ValueCallback<Array<Uri>>,
            fileChooserParams: FileChooserParams
        ): Boolean = FileChooser.open(filePathCallback, fileChooserParams)

        // Микрофон и камера для сайтов (голосовые сообщения, видеозвонки)
        override fun onPermissionRequest(request: PermissionRequest) {
            val res = request.resources.toList()
            val cam = PermissionRequest.RESOURCE_VIDEO_CAPTURE in res
            val mic = PermissionRequest.RESOURCE_AUDIO_CAPTURE in res
            if (!cam && !mic) {
                request.deny()
                return
            }
            val host = request.origin?.host ?: "Сайт"
            val kind = if (cam && mic) "cammic" else if (cam) "cam" else "mic"
            val what = when {
                cam && mic -> "хочет использовать камеру и микрофон"
                cam -> "хочет использовать камеру"
                else -> "хочет использовать микрофон"
            }
            SitePerms.request(host, kind, what, incognito) { ok ->
                if (!ok) {
                    runCatching { request.deny() }
                } else {
                    val need = ArrayList<String>()
                    if (cam) need.add(Manifest.permission.CAMERA)
                    if (mic) need.add(Manifest.permission.RECORD_AUDIO)
                    Perms.request(need.toTypedArray()) { r ->
                        val grant = ArrayList<String>()
                        if (cam && r[Manifest.permission.CAMERA] == true) grant.add(PermissionRequest.RESOURCE_VIDEO_CAPTURE)
                        if (mic && r[Manifest.permission.RECORD_AUDIO] == true) grant.add(PermissionRequest.RESOURCE_AUDIO_CAPTURE)
                        if (grant.isEmpty()) {
                            Toast.makeText(context, "Нет доступа. Разрешите его для Sivo в настройках телефона", Toast.LENGTH_LONG).show()
                            runCatching { request.deny() }
                        } else {
                            runCatching { request.grant(grant.toTypedArray()) }
                        }
                    }
                }
            }
        }

        // Геолокация для сайтов (карты, доставка)
        override fun onGeolocationPermissionsShowPrompt(origin: String, callback: GeolocationPermissions.Callback) {
            val host = Uri.parse(origin).host ?: origin
            SitePerms.request(host, "geo", "хочет узнать ваше местоположение", incognito) { ok ->
                if (!ok) {
                    callback.invoke(origin, false, false)
                } else {
                    Perms.request(
                        arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                    ) { r ->
                        val g = r[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                            r[Manifest.permission.ACCESS_COARSE_LOCATION] == true
                        if (!g) Toast.makeText(context, "Нет доступа к местоположению. Разрешите его для Sivo в настройках телефона", Toast.LENGTH_LONG).show()
                        callback.invoke(origin, g, false)
                    }
                }
            }
        }
    }
    wv.setFindListener { active, total, _ ->
        tab.findActive = active
        tab.findTotal = total
    }
    wv.setDownloadListener { url, ua, disposition, mime, length ->
        if (Security.mode >= 4) {
            Toast.makeText(context, "Загрузки отключены в режиме «Локдаун»", Toast.LENGTH_SHORT).show()
            return@setDownloadListener
        }
        runCatching {
            val name = URLUtil.guessFileName(url, disposition, mime)
            if (url.startsWith("http")) {
                val ck = (if (incognito) Incognito.cookies() else CookieManager.getInstance()).getCookie(url).orEmpty()
                Dl.start(context, url, ua.orEmpty(), ck, name, mime.orEmpty(), length)
                return@setDownloadListener
            }
            val req = DownloadManager.Request(Uri.parse(url))
            req.setMimeType(mime)
            req.addRequestHeader("User-Agent", ua)
            (if (incognito) Incognito.cookies() else CookieManager.getInstance()).getCookie(url)
                ?.let { req.addRequestHeader("Cookie", it) }
            req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name)
            val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val id = dm.enqueue(req)
            DownloadStore.start(id, name, mime.orEmpty(), length)
        }.onFailure {
            Toast.makeText(context, "Не удалось начать скачивание", Toast.LENGTH_SHORT).show()
        }
    }
    return tab
}

/* ───────────────────────────── Browser root ───────────────────────────── */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowserApp(startUrl: String?, accent: Int, onAccent: (Int) -> Unit) {
    val context = LocalContext.current
    val focus = LocalFocusManager.current
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme

    remember { Incognito.wipe() } // остатки прошлого сеанса инкогнито
    val prefs = remember { context.getSharedPreferences("aurora", Context.MODE_PRIVATE) }
    remember(prefs) { HistoryStore.init(prefs) }
    remember(prefs) { DownloadStore.init(prefs) }
    remember(prefs) { HomeStore.init(prefs) }
    remember(prefs) { WeatherStore.init(prefs) }
    remember(prefs) { PasswordStore.init(prefs) }
    remember(prefs) { WalletStore.init(prefs) }
    remember(prefs) { AiSettings.init(prefs) }

    val fileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        FileChooser.onResult(r.resultCode, r.data)
    }
    DisposableEffect(Unit) {
        FileChooser.launcher = { fileLauncher.launch(it) }
        FileChooser.context = context
        onDispose {
            FileChooser.launcher = null
            FileChooser.context = null
            FileChooser.cancel()
        }
    }
    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { r ->
        Perms.onResult(r)
    }
    DisposableEffect(Unit) {
        Perms.launcher = { permLauncher.launch(it) }
        Perms.context = context
        onDispose {
            Perms.launcher = null
            Perms.context = null
            Perms.onResult(emptyMap())
            SitePerms.clear()
        }
    }
    val authLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK) Auth.granted() else Auth.denied()
    }
    DisposableEffect(Unit) {
        Auth.launcher = { authLauncher.launch(it) }
        onDispose { Auth.launcher = null }
    }
    var setupDone by remember { mutableStateOf(prefs.getBoolean("onboarded", false)) }
    var darkPages by remember { mutableStateOf(prefs.getBoolean("dark_pages", false)) }

    val tabs = remember { mutableStateListOf(newTab(context, prefs.getBoolean("dark_pages", false))) }
    var current by remember { mutableIntStateOf(0) }
    val tab = tabs[current.coerceIn(0, tabs.lastIndex)]
    SideEffect { Incognito.active = tab.incognito }

    // Переключение вкладок: старая страница уезжает, новая выезжает с другой стороны
    var oldSnap by remember { mutableStateOf<ImageBitmap?>(null) }
    var oldIndex by remember { mutableIntStateOf(0) }
    var switchDir by remember { mutableIntStateOf(1) }
    val switchP = remember { Animatable(1f) }
    var firstTab by remember { mutableStateOf(true) }
    LaunchedEffect(current) {
        if (firstTab) {
            firstTab = false
            return@LaunchedEffect
        }
        switchDir = if (current >= oldIndex) 1 else -1
        switchP.snapTo(0f)
        switchP.animateTo(1f, spring(dampingRatio = 0.9f, stiffness = 260f))
        oldSnap = null
    }
    val bookmarks = remember { mutableStateListOf<Bookmark>().apply { addAll(loadBookmarks(prefs)) } }

    var showTabs by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }
    var showBookmarks by remember { mutableStateOf(false) }
    var showHistory by remember { mutableStateOf(false) }
    var showGrid by remember { mutableStateOf(false) }
    var showSecurity by remember { mutableStateOf(false) }
    var showVpnCheck by remember { mutableStateOf(false) }
    var showPrivacy by remember { mutableStateOf(false) }
    var welcome by remember { mutableStateOf(!prefs.getBoolean("acct_asked", false)) }
    var showAccounts by remember { mutableIntStateOf(-1) }
    var showSeen by remember { mutableStateOf(false) }
    var showShare by remember { mutableStateOf(false) }
    var shot by remember { mutableStateOf<Pair<Bitmap, Boolean>?>(null) }
    val rcs = MaterialTheme.colorScheme
    SideEffect {
        Extras.setColors(
            rcs.primary.toArgb(), rcs.onPrimary.toArgb(), rcs.surface.toArgb(), rcs.onSurface.toArgb(),
            rcs.surfaceContainerHigh.toArgb(), rcs.onSurfaceVariant.toArgb(), rcs.error.toArgb(), rcs.onError.toArgb()
        )
        Extras.openVpn = { showVpnCheck = true }
    }
    var showDownloads by remember { mutableStateOf(false) }
    var showPasswords by remember { mutableStateOf(false) }
    var showWallet by remember { mutableStateOf(false) }
    var shownPending by remember { mutableStateOf<PendingLogin?>(null) }
    LaunchedEffect(PasswordStore.pending) { PasswordStore.pending?.let { shownPending = it } }
    var showSettings by remember { mutableStateOf(false) }
    var finding by remember { mutableStateOf(false) }
    var findQuery by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf(false) }
    var addressField by remember { mutableStateOf(TextFieldValue("")) }
    val barDensity = LocalDensity.current
    var barW by remember { mutableStateOf(0.dp) }
    var homeField by remember { mutableStateOf(TextFieldValue("")) }

    // Погода: у каждой плашки свои данные внутри WeatherStore. Плашка 0 — «Мой регион».
    val scope = rememberCoroutineScope()
    val locLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        scope.launch { WeatherStore.slot(0).data = loadLocalWeather(context, granted) ?: failedWeather("Мой регион") }
    }
    LaunchedEffect(WeatherStore.version) {
        for (s in WeatherStore.slots) {
            if (s.id == 0) continue
            val spec = s.spec
            s.data = null
            if (spec != null) launch { s.data = loadCityWeather(spec.name, spec.lat, spec.lon) ?: failedWeather(spec.name) }
        }
    }
    LaunchedEffect(setupDone, WeatherStore.version) {
        if (!setupDone) return@LaunchedEffect
        val region = WeatherStore.slot(0)
        region.data = null
        val spec0 = region.spec
        if (spec0 != null) {
            region.data = loadCityWeather(spec0.name, spec0.lat, spec0.lon) ?: failedWeather(spec0.name)
            return@LaunchedEffect
        }
        val savedName = prefs.getString("city_name", null)
        val savedLat = prefs.getString("city_lat", null)?.toDoubleOrNull()
        val savedLon = prefs.getString("city_lon", null)?.toDoubleOrNull()
        if (savedName != null && savedLat != null && savedLon != null) {
            region.data = loadCityWeather(savedName, savedLat, savedLon) ?: failedWeather(savedName)
        } else {
            val has = ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
            if (has) region.data = loadLocalWeather(context, true) ?: failedWeather("Мой регион")
            else locLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }

    // Следим за загрузками: прогресс, готово, ошибка
    LaunchedEffect(Unit) {
        val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        while (true) {
            DownloadStore.sync(dm)
            delay(if (DownloadStore.items.any { it.status == 0 }) 350L else 1000L)
        }
    }
    // Плашка пропадает через 4 секунды, если к ней не прикасались
    LaunchedEffect(
        DownloadStore.bannerVisible, DownloadStore.bannerState,
        DownloadStore.bannerId, DownloadStore.touch
    ) {
        if (DownloadStore.bannerVisible) {
            delay(4000)
            DownloadStore.bannerVisible = false
        }
    }

    DisposableEffect(Unit) { onDispose { tabs.forEach { it.webView.destroy() } } }
    LaunchedEffect(Unit) {
        startUrl?.let {
            tabs[0].isHome = false
            Security.load(tabs[0].webView, it)
        }
    }

    fun go(input: String) {
        if (input.isBlank()) return
        if (!tab.incognito && isSearchQuery(input.trim())) HistoryStore.addSearch(input.trim())
        focus.clearFocus()
        editing = false
        tab.isHome = false
        Security.load(tab.webView, resolveInput(input))
    }

    fun openReader() {
        if (Security.mode >= 4) {
            Toast.makeText(context, "Режим чтения не работает в режиме «Локдаун»", Toast.LENGTH_SHORT).show()
            return
        }
        val t = tab
        t.webView.evaluateJavascript(readerJs(rcs.surface, rcs.onSurface, rcs.primary, rcs.onSurfaceVariant)) { r ->
            if (r?.trim('"') == "ok") t.reader = true
            else Toast.makeText(context, "Не нашли на странице статью", Toast.LENGTH_SHORT).show()
        }
    }

    fun snapOld() {
        oldIndex = current
        oldSnap = if (tab.isHome) null else snapView(tab.webView)
    }

    fun newTabAction() {
        snapOld()
        tabs.add(newTab(context, darkPages))
        current = tabs.lastIndex
        finding = false
        editing = false
    }

    LaunchedEffect(Launch.url) {
        val u = Launch.url ?: return@LaunchedEffect
        Launch.url = null
        newTabAction()
        val t = tabs.last()
        t.isHome = false
        Security.load(t.webView, u)
    }
    LaunchedEffect(Launch.search) {
        if (Launch.search && !tabs[current.coerceIn(0, tabs.lastIndex)].isHome) newTabAction()
    }
    val wx0 = WeatherStore.slot(0).data
    LaunchedEffect(wx0) { wx0?.let { SivoWidget.saveWeather(context, it) } }

    fun takeShot() {
        val r = captureFullPage(tab.webView)
        if (r == null) Toast.makeText(context, "Не удалось сделать скриншот", Toast.LENGTH_SHORT).show()
        else shot = r
    }

    fun newIncognitoAction() {
        snapOld()
        if (!Incognito.supported) {
            Toast.makeText(
                context, "Этот системный WebView не умеет изолировать данные: куки общие. Обновите Android System WebView.",
                Toast.LENGTH_LONG
            ).show()
        }
        tabs.add(newTab(context, darkPages, incognito = true))
        current = tabs.lastIndex
        finding = false
        editing = false
    }

    fun newGuestAction() {
        snapOld()
        val c = QUICK_COUNTRIES.mapNotNull { COUNTRIES[it] }.random()
        tabs.add(newTab(context, darkPages, incognito = true, guest = Extras.guestProfile(c)))
        current = tabs.lastIndex
        finding = false
        editing = false
        Toast.makeText(context, "Гость: " + c.ru + ". Без истории и следов", Toast.LENGTH_LONG).show()
    }

    fun closeTab(i: Int) {
        oldSnap = null
        val t = tabs.removeAt(i)
        if (t.incognito) {
            t.webView.clearCache(true)
            t.webView.clearHistory()
            t.webView.clearFormData()
        }
        t.webView.destroy()
        if (t.incognito && tabs.none { it.incognito }) Incognito.wipe()
        if (tabs.isEmpty()) tabs.add(newTab(context, darkPages))
        if (i < current) current -= 1
        current = current.coerceIn(0, tabs.lastIndex)
    }

    fun toggleBookmark() {
        if (tab.url.isBlank()) return
        val i = bookmarks.indexOfFirst { it.url == tab.url }
        if (i >= 0) bookmarks.removeAt(i)
        else bookmarks.add(0, Bookmark(tab.title.ifBlank { hostOf(tab.url) }, tab.url))
        saveBookmarks(prefs, bookmarks)
        Toast.makeText(
            context, if (i >= 0) "Удалено из закладок" else "Добавлено в закладки", Toast.LENGTH_SHORT
        ).show()
    }

    fun setDesktop(on: Boolean) {
        tab.desktop = on
        Extras.applyDesktop(tab.webView, on)
        tab.webView.reload()
    }

    fun setDark(on: Boolean) {
        darkPages = on
        prefs.edit().putBoolean("dark_pages", on).apply()
        tabs.forEach { setDarkPages(it.webView, on) }
    }

    fun setHaptics(on: Boolean) {
        haptics.enabled = on
        prefs.edit().putBoolean("haptics", on).apply()
        if (on) haptics.confirm()
    }

    BackHandler(enabled = showTabs || finding || !tab.isHome || tabs.size > 1) {
        when {
            showTabs -> showTabs = false
            finding -> {
                tab.webView.clearMatches()
                finding = false
                findQuery = ""
            }
            !tab.isHome -> if (tab.webView.canGoBack()) tab.webView.goBack() else tab.isHome = true
            tabs.size > 1 -> closeTab(current)
        }
    }

    val isBookmarked = bookmarks.any { it.url == tab.url }
    // Оттягивание страницы вниз на самом верху: круглая кнопка обновления
    var pull by remember { mutableFloatStateOf(0f) }
    var touching by remember { mutableStateOf(false) }
    var refreshHold by remember { mutableStateOf(false) }
    val pullGesture = remember { floatArrayOf(0f, 0f) } // [0] прошлый Y, [1] 1 — идёт оттягивание
    val pullThreshold = with(barDensity) { 72.dp.toPx() }
    LaunchedEffect(refreshHold) {
        if (refreshHold) {
            delay(1200)
            while (tab.loading) delay(200)
            refreshHold = false
        }
    }
    val shownPull by animateFloatAsState(
        if (touching) pull else if (refreshHold) pullThreshold * 0.9f else 0f,
        if (touching) tween(0) else spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessMediumLow),
        label = "pull"
    )
    val addrItems = rememberSuggestions(addressField.text, editing && !tab.isHome && addressField.text != tab.url)

    Box(Modifier.fillMaxSize().background(cs.surface)) {
        Vis(
            visible = tab.isHome,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(tween(350)) + scaleIn(initialScale = 1.04f, animationSpec = tween(350)),
            exit = fadeOut(tween(250)) + scaleOut(targetScale = 1.04f, animationSpec = tween(250))
        ) {
            HomeScreen(
                incognito = tab.incognito,
                onSettings = { showSettings = true },
                value = homeField,
                onValueChange = { homeField = it },
                onGo = { go(homeField.text); homeField = TextFieldValue("") },
                onOpen = { go(it) }
            )
        }

        Column(Modifier.fillMaxSize()) {

            // ── Верхняя панель в стиле Chrome: домой · адрес · вкладки · меню ──
            Column(Modifier.statusBarsPadding().padding(horizontal = 8.dp, vertical = 6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Vis(
                        visible = tab.isHome,
                        enter = fadeIn(tween(250)) + expandHorizontally(),
                        exit = fadeOut(tween(150)) + shrinkHorizontally()
                    ) {
                        TopIcon(Icons.Rounded.History, "История") {
                            finding = false
                            showHistory = true
                        }
                    }
                    TopIcon(Icons.Rounded.Home, "Домой", selected = tab.isHome) {
                        tab.isHome = true
                        finding = false
                    }
                    Box(
                        Modifier.weight(1f).padding(horizontal = 4.dp)
                            .onGloballyPositioned { barW = with(barDensity) { it.size.width.toDp() } }
                    ) {
                        Vis(
                            visible = !tab.isHome,
                            enter = fadeIn(tween(250)) + expandHorizontally(),
                            exit = fadeOut(tween(150)) + shrinkHorizontally()
                        ) {
                            val shown = if (editing) addressField else TextFieldValue(hostOf(tab.url))
                            AddressField(
                                value = shown,
                                onValueChange = { addressField = it },
                                onGo = { go(addressField.text) },
                                placeholder = "Поиск или адрес",
                                modifier = Modifier.fillMaxWidth(),
                                onFocus = { f ->
                                    editing = f
                                    if (f) addressField = TextFieldValue(tab.url, TextRange(0, tab.url.length))
                                },
                                leading = {
                                    val secure = tab.url.startsWith("https")
                                    val tint by animateColorAsState(
                                        if (secure) cs.primary else cs.error, tween(300), label = "lock"
                                    )
                                    Icon(
                                        if (secure) Icons.Rounded.Lock else Icons.Rounded.LockOpen,
                                        contentDescription = null, tint = tint
                                    )
                                },
                                trailing = {
                                    IconButton(onClick = {
                                        haptics.tick()
                                        if (tab.loading) tab.webView.stopLoading() else tab.webView.reload()
                                    }) {
                                        AnimatedContent(
                                            targetState = tab.loading,
                                            transitionSpec = {
                                                (fadeIn(tween(160)) + scaleIn(initialScale = 0.5f)) togetherWith
                                                    (fadeOut(tween(100)) + scaleOut(targetScale = 0.5f))
                                            },
                                            label = "reload"
                                        ) { l ->
                                            Icon(
                                                if (l) Icons.Rounded.Close else Icons.Rounded.Refresh,
                                                contentDescription = if (l) "Остановить" else "Обновить"
                                            )
                                        }
                                    }
                                }
                            )
                        }
                    }
                    TabCounter(tabs.size) { showTabs = true }
                    TopIcon(Icons.Rounded.MoreVert, "Меню") { showMenu = true }
                    Vis(visible = tab.isHome, enter = fadeIn() + scaleIn(), exit = fadeOut() + scaleOut()) {
                        AvatarPill { showAccounts = 0 }
                    }
                }
                val animated by animateFloatAsState(tab.progress / 100f, tween(220), label = "progress")
                Vis(visible = tab.loading && !tab.isHome, enter = fadeIn(), exit = fadeOut(tween(400))) {
                    LinearProgressIndicator(
                        progress = { animated },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp)
                            .height(3.dp).clip(CircleShape)
                    )
                }
            }

            // ── Страница ──
            Box(Modifier.weight(1f).fillMaxWidth().clipToBounds()) {
                val webAlpha by animateFloatAsState(if (tab.isHome) 0f else 1f, tween(300), label = "web")
                AndroidView(
                    factory = { FrameLayout(it) },
                    modifier = Modifier.fillMaxSize().alpha(webAlpha).graphicsLayer {
                        val p = switchP.value
                        translationX = switchDir * (1f - p) * size.width * 0.22f
                        alpha = minOf(1f, 0.15f + p * 1.2f)
                        val sc = 0.94f + 0.06f * p
                        scaleX = sc
                        scaleY = sc
                    },
                    update = { frame ->
                        val wv = tab.webView
                        if (wv.parent !== frame) {
                            (wv.parent as? ViewGroup)?.removeView(wv)
                            frame.removeAllViews()
                            frame.addView(
                                wv,
                                ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
                                )
                            )
                        }
                        frame.visibility = if (tab.isHome && webAlpha < 0.01f) View.INVISIBLE else View.VISIBLE
                        wv.setOnTouchListener { _, e ->
                            when (e.actionMasked) {
                                MotionEvent.ACTION_DOWN -> {
                                    pullGesture[0] = e.rawY
                                    pullGesture[1] = 0f
                                    false
                                }
                                MotionEvent.ACTION_MOVE -> {
                                    val dy = e.rawY - pullGesture[0]
                                    pullGesture[0] = e.rawY
                                    if (pullGesture[1] == 1f) {
                                        pull = (pull + dy * 0.5f).coerceIn(0f, pullThreshold * 1.6f)
                                        if (pull <= 0f) {
                                            pullGesture[1] = 0f
                                            touching = false
                                        }
                                        true
                                    } else if (!tab.isHome && !refreshHold && dy > 0f && wv.scrollY == 0) {
                                        pullGesture[1] = 1f
                                        touching = true
                                        pull = dy * 0.5f
                                        // страница получает «отмену», чтобы не открылась ссылка под пальцем
                                        val c = MotionEvent.obtain(e)
                                        c.action = MotionEvent.ACTION_CANCEL
                                        wv.onTouchEvent(c)
                                        c.recycle()
                                        true
                                    } else false
                                }
                                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                                    if (pullGesture[1] == 1f) {
                                        if (e.actionMasked == MotionEvent.ACTION_UP && pull >= pullThreshold) {
                                            refreshHold = true
                                            tab.webView.reload()
                                        }
                                        touching = false
                                        pullGesture[1] = 0f
                                        true
                                    } else false
                                }
                                else -> pullGesture[1] == 1f
                            }
                        }
                    }
                )

                // Плашка «Файл загружается»: только поверх страницы, не заходит на верхнюю панель
                Vis(
                    visible = DownloadStore.bannerVisible,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp, start = 16.dp, end = 16.dp),
                    enter = slideInVertically(spring(dampingRatio = 0.75f, stiffness = Spring.StiffnessMediumLow)) { -it * 2 } + fadeIn(),
                    exit = slideOutVertically(tween(260)) { -it * 2 } + fadeOut(tween(200))
                ) {
                    DownloadBanner { showDownloads = true }
                }

                // Плашка VPN: предлагает подобрать данные под страну VPN
                var vpnBusy by remember { mutableStateOf(false) }
                LaunchedEffect(VpnWatch.offer) {
                    if (VpnWatch.offer) {
                        delay(20000)
                        if (!vpnBusy) VpnWatch.offer = false
                    }
                }
                Vis(
                    visible = VpnWatch.offer && !showSettings,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 14.dp, start = 16.dp, end = 16.dp),
                    enter = slideInVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)) { it * 2 } + fadeIn(),
                    exit = slideOutVertically(tween(240)) { it * 2 } + fadeOut(tween(180))
                ) {
                    VpnBanner(
                        busy = vpnBusy,
                        onAccept = {
                            haptics.tick()
                            vpnBusy = true
                            VpnWatch.lookup { g ->
                                vpnBusy = false
                                VpnWatch.offer = false
                                if (g == null) {
                                    Toast.makeText(context, "Не удалось определить страну VPN", Toast.LENGTH_LONG).show()
                                } else {
                                    val info = Security.applyGeo(g)
                                    Toast.makeText(context, "Подобрано: " + info, Toast.LENGTH_LONG).show()
                                }
                            }
                        },
                        onDismiss = { haptics.tick(); VpnWatch.offer = false }
                    )
                }

                // Плашка перевода: маленькая, внизу, пропадает сама
                LaunchedEffect(tab.trState, tab.url) {
                    if (tab.trState == 1) {
                        delay(9000)
                        if (tab.trState == 1) tab.trState = 0
                    } else if (tab.trState == 3) {
                        delay(4000)
                        if (tab.trState == 3) tab.trState = 0
                    }
                }
                Vis(
                    visible = tab.trState != 0 && !tab.isHome && !tab.reader,
                    modifier = Modifier.align(Alignment.BottomCenter)
                        .padding(bottom = if (VpnWatch.offer) 70.dp else 14.dp, start = 16.dp, end = 16.dp),
                    enter = slideInVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)) { it * 2 } + fadeIn(),
                    exit = slideOutVertically(tween(240)) { it * 2 } + fadeOut(tween(180))
                ) {
                    TranslateBanner(
                        tab,
                        onTranslate = { haptics.tick(); PageTranslator.translate(context, tab) },
                        onOriginal = { haptics.tick(); PageTranslator.restore(tab) },
                        onDismiss = {
                            haptics.tick()
                            PageTranslator.skipHost(hostOf(tab.url))
                            tab.trState = 0
                        }
                    )
                }

                val snapImg = oldSnap
                if (snapImg != null && switchP.value < 1f) {
                    Image(
                        bitmap = snapImg, contentDescription = null, contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize().graphicsLayer {
                            val p = switchP.value
                            translationX = -switchDir * p * size.width * 0.22f
                            alpha = (1f - p * 1.3f).coerceAtLeast(0f)
                            val sc = 1f - 0.06f * p
                            scaleX = sc
                            scaleY = sc
                        }
                    )
                }

                Vis(
                    visible = PasswordStore.pending != null,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(12.dp),
                    enter = fadeIn(tween(180)) + slideInVertically(spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)) { it },
                    exit = fadeOut(tween(120)) + slideOutVertically { it }
                ) {
                    shownPending?.let { SavePasswordCard(it) }
                }

                if (shownPull > 1f) {
                    PullIndicator(
                        pullPx = shownPull,
                        threshold = pullThreshold,
                        spinning = refreshHold && !touching,
                        modifier = Modifier.align(Alignment.TopCenter)
                    )
                }

                // Подсказки адресной строки: отдельный слой под верхней панелью, поверх страницы
                SuggestionsPanel(
                    items = addrItems,
                    onPick = { text ->
                        focus.clearFocus()
                        go(text)
                    },
                    onFill = { text -> addressField = TextFieldValue(text, TextRange(text.length)) },
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 4.dp, start = 8.dp, end = 8.dp)
                )
            }

            // ── Нижняя панель / поиск по странице ──
            Box(Modifier.navigationBarsPadding().padding(horizontal = 16.dp, vertical = 10.dp)) {
                AnimatedContent(
                    targetState = finding,
                    modifier = Modifier.fillMaxWidth(),
                    transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                    label = "bottom"
                ) { f ->
                    if (f) {
                        FindBar(
                            query = findQuery,
                            onQuery = {
                                findQuery = it
                                if (it.isEmpty()) tab.webView.clearMatches() else tab.webView.findAllAsync(it)
                            },
                            tab = tab,
                            onClose = {
                                tab.webView.clearMatches()
                                finding = false
                                findQuery = ""
                            }
                        )
                    } else {
                        Surface(
                            shape = RoundedCornerShape(32.dp),
                            color = cs.surfaceContainerHigh,
                            tonalElevation = 3.dp,
                            shadowElevation = 10.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                NavIcon(Icons.AutoMirrored.Rounded.ArrowBack, "Назад", enabled = !tab.isHome) {
                                    if (tab.webView.canGoBack()) tab.webView.goBack() else tab.isHome = true
                                }
                                NavIcon(
                                    Icons.AutoMirrored.Rounded.ArrowForward, "Вперёд",
                                    enabled = (tab.isHome && tab.url.isNotEmpty()) || (!tab.isHome && tab.canForward)
                                ) {
                                    if (tab.isHome) tab.isHome = false else tab.webView.goForward()
                                }
                                NavIcon(
                                    if (isBookmarked) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                    "Закладка", enabled = !tab.isHome && tab.url.isNotEmpty(),
                                    selected = isBookmarked
                                ) { toggleBookmark() }
                                NavIcon(Icons.Rounded.Share, "Поделиться", enabled = !tab.isHome && tab.url.isNotEmpty()) {
                                    val send = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, tab.url)
                                    }
                                    context.startActivity(Intent.createChooser(send, null))
                                }
                                NavIcon(Icons.Rounded.Menu, "Меню") { showGrid = true }
                            }
                        }
                    }
                }
            }
        }

        // ── Переключатель вкладок ──
        Vis(
            visible = showTabs,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(tween(250)) + scaleIn(initialScale = 0.94f, animationSpec = tween(300)),
            exit = fadeOut(tween(200)) + scaleOut(targetScale = 0.94f, animationSpec = tween(200))
        ) {
            TabSwitcher(
                tabs = tabs,
                current = current,
                onSelect = { i ->
                    if (i != current) snapOld()
                    current = i
                    finding = false
                    editing = false
                    showTabs = false
                },
                onClose = { i -> closeTab(i) },
                onNew = { newTabAction(); showTabs = false },
                onNewIncognito = { newIncognitoAction(); showTabs = false },
                onDismiss = { showTabs = false }
            )
        }

        // ── Настройки ──
        Vis(
            visible = showSettings,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(tween(250)) + slideInHorizontally(tween(350)) { it / 4 },
            exit = fadeOut(tween(200)) + slideOutHorizontally(tween(300)) { it / 4 }
        ) {
            SettingsScreen(accent, onAccent) { showSettings = false }
        }

        // ── Меню «три точки» (как в Chrome) ──
        PopupMenu(visible = showMenu, onDismiss = { showMenu = false }) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MenuCircle(Icons.AutoMirrored.Rounded.ArrowBack, "Назад", enabled = !tab.isHome) {
                    showMenu = false
                    if (tab.webView.canGoBack()) tab.webView.goBack() else tab.isHome = true
                }
                MenuCircle(
                    Icons.AutoMirrored.Rounded.ArrowForward, "Вперёд",
                    enabled = (tab.isHome && tab.url.isNotEmpty()) || (!tab.isHome && tab.canForward)
                ) {
                    showMenu = false
                    if (tab.isHome) tab.isHome = false else tab.webView.goForward()
                }
                MenuCircle(Icons.Rounded.FileDownload, "Загрузки") {
                    showMenu = false
                    showDownloads = true
                }
                MenuCircle(Icons.Rounded.Refresh, "Обновить", enabled = !tab.isHome) {
                    showMenu = false
                    tab.webView.reload()
                }
            }
            Spacer(Modifier.height(4.dp))
            PopupRow(0, "Копировать ссылку") {
                showMenu = false
                if (tab.url.isBlank()) {
                    Toast.makeText(context, "Пока нечего копировать", Toast.LENGTH_SHORT).show()
                } else {
                    (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                        .setPrimaryClip(ClipData.newPlainText("url", Extras.clean(tab.url)))
                    Toast.makeText(context, "Ссылка скопирована", Toast.LENGTH_SHORT).show()
                }
            }
            PopupRow(1, "Новая вкладка") { showMenu = false; newTabAction() }
            PopupRow(2, "Закладки") { showMenu = false; showBookmarks = true }
            PopupRow(3, "История") { showMenu = false; showHistory = true }
            PopupRow(4, "Найти на странице", enabled = !tab.isHome) { showMenu = false; finding = true }
            PopupRow(4, if (tab.reader) "Выйти из режима чтения" else "Режим чтения", enabled = !tab.isHome) {
                showMenu = false
                if (tab.reader) tab.webView.reload() else openReader()
            }
            PopupRow(
                4, if (tab.trDone) "Показать оригинал" else "Перевести страницу",
                enabled = !tab.isHome && !tab.reader && PageTranslator.target != null && tab.trState != 2
            ) {
                showMenu = false
                if (tab.trDone) PageTranslator.restore(tab) else PageTranslator.manual(context, tab)
            }
            PopupRow(
                5, if (tab.blocked > 0) "Блокировать рекламу (${tab.blocked})" else "Блокировать рекламу",
                enabled = !tab.isHome && AdBlock.enabled,
                checked = AdBlock.enabled && !tab.isHome && !AdBlock.isAllowed(hostOf(tab.url))
            ) {
                AdBlock.toggleSite(hostOf(tab.url))
                tab.webView.reload()
            }
            HorizontalDivider(Modifier.padding(horizontal = 24.dp, vertical = 6.dp))
            PopupRow(5, "Версия для компьютера", checked = tab.desktop) { setDesktop(!tab.desktop) }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                PopupRow(6, "Тёмные сайты", checked = darkPages) { setDark(!darkPages) }
            }
            PopupRow(7, "Вибрация при нажатиях", checked = haptics.enabled) { setHaptics(!haptics.enabled) }
            PopupRow(8, "Предлагать перевод", checked = PageTranslator.offerEnabled) {
                PageTranslator.setOffer(!PageTranslator.offerEnabled)
            }
            PopupRow(8, "Сохранять историю", checked = HistoryStore.enabled) {
                HistoryStore.updateEnabled(!HistoryStore.enabled)
            }
            HorizontalDivider(Modifier.padding(horizontal = 24.dp, vertical = 6.dp))
            PopupRow(9, "QR-код и отправка", enabled = !tab.isHome) { showMenu = false; showShare = true }
            PopupRow(9, "Скриншот страницы", enabled = !tab.isHome) { showMenu = false; takeShot() }
            if (AutoClear.enabled && !tab.incognito) {
                PopupRow(
                    9, "Не очищать этот сайт", enabled = !tab.isHome,
                    checked = !tab.isHome && AutoClear.isKept(hostOf(tab.url))
                ) { AutoClear.toggleKeep(hostOf(tab.url)) }
            }
            HorizontalDivider(Modifier.padding(horizontal = 24.dp, vertical = 6.dp))
            PopupRow(9, "Очистить данные сайтов") {
                CookieManager.getInstance().removeAllCookies(null)
                WebStorage.getInstance().deleteAllData()
                tab.webView.clearCache(true)
                Toast.makeText(context, "Данные очищены", Toast.LENGTH_SHORT).show()
                showMenu = false
            }
        }

        Vis(
            visible = !setupDone,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(450)) + scaleOut(targetScale = 1.06f, animationSpec = tween(450))
        ) {
            Onboarding(accent, onAccent) { city ->
                val e = prefs.edit().putBoolean("onboarded", true)
                if (city != null) {
                    e.putString("city_name", city.first)
                        .putString("city_lat", city.second.toString())
                        .putString("city_lon", city.third.toString())
                }
                e.apply()
                setupDone = true
            }
        }

        ModeSwitchOverlay(incognito = tab.incognito)
    }

    // ── Сетка меню (≡ внизу справа) ──
    if (showGrid) {
        MenuGridSheet(
            onDismiss = { showGrid = false },
            onPick = { i ->
                if (i != 10 && i != 11) showGrid = false
                when (i) {
                    0 -> newTabAction()
                    1 -> newIncognitoAction()
                    2 -> Auth.require(context) { showPasswords = true }
                    3 -> Auth.require(context) { showWallet = true }
                    4 -> showDownloads = true
                    5 -> showBookmarks = true
                    6 -> showHistory = true
                    7 -> showSettings = true
                    8 -> if (tab.isHome) {
                        Toast.makeText(context, "Сначала откройте сайт", Toast.LENGTH_SHORT).show()
                    } else {
                        showPrivacy = true
                    }
                    9 -> showSeen = true
                    10 -> Extras.setClean(!Extras.cleanLinks)
                    11 -> Extras.setPhish(!Extras.antiPhish)
                    12 -> newGuestAction()
                    13 -> if (tab.isHome) {
                        Toast.makeText(context, "Сначала откройте сайт", Toast.LENGTH_SHORT).show()
                    } else {
                        val ok = Extras.pinSite(context, tab.url, tab.title, tab.webView.favicon)
                        Toast.makeText(
                            context,
                            if (ok) "Подтвердите добавление ярлыка" else "Ваш лаунчер не поддерживает ярлыки сайтов",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    100 -> showSecurity = true
                    101 -> showVpnCheck = true
                }
            }
        )
    }

    // ── Кошелёк ──
    if (showWallet) {
        WalletSheet(
            onDismiss = { showWallet = false; Auth.reset() },
            onFill = { card ->
                Auth.require(context) {
                    val number = WalletStore.number(card)
                    val https = Uri.parse(tab.webView.url ?: "").scheme == "https"
                    when {
                        number == null -> Toast.makeText(context, "Не удалось прочитать карту", Toast.LENGTH_SHORT).show()
                        tab.isHome || !https ->
                            Toast.makeText(context, "Откройте страницу оплаты (https) и повторите", Toast.LENGTH_LONG).show()
                        else -> {
                            val mm = card.exp.substringBefore("/")
                            val yy = card.exp.substringAfter("/")
                            tab.webView.evaluateJavascript(
                                CARD_FILL_JS + "(" + JSONObject.quote(number) + "," + JSONObject.quote(card.holder) + "," +
                                    JSONObject.quote(mm) + "," + JSONObject.quote(yy) + ");"
                            ) { r ->
                                if (r == "0" || r == "null") {
                                    Toast.makeText(context, "Поля карты на странице не найдены", Toast.LENGTH_LONG).show()
                                }
                            }
                            showWallet = false
                            Auth.reset()
                        }
                    }
                }
            }
        )
    }

    // ── Пароли ──
    if (showPasswords) {
        PasswordsSheet(
            onDismiss = { showPasswords = false; Auth.reset() },
            onOpen = { showPasswords = false; Auth.reset(); go(it) }
        )
    }

    // ── Режим защиты ──
    if (showSecurity) SecuritySheet { showSecurity = false }
    if (showVpnCheck) VpnCheckScreen { showVpnCheck = false }
    if (showSeen) SeenByScreen { showSeen = false }
    if (welcome && showAccounts < 0) {
        WelcomeDialog(
            onCreate = { welcome = false; showAccounts = 1 },
            onLogin = { welcome = false; showAccounts = 2 },
            onSkip = { welcome = false; prefs.edit().putBoolean("acct_asked", true).apply() }
        )
    }
    if (AppLock.locked) LockScreen()
    if (showAccounts >= 0) {
        AccountsScreen(showAccounts) {
            showAccounts = -1
            prefs.edit().putBoolean("acct_asked", true).apply()
        }
    }
    if (showPrivacy && !tab.isHome) SitePrivacySheet(tab) { showPrivacy = false }

    // ── QR-код и скриншот ──
    if (showShare) {
        ShareSheet(
            url = tab.url, title = tab.title,
            onShot = { showShare = false; takeShot() },
            onDismiss = { showShare = false }
        )
    }
    shot?.let { (b, cut) -> ShotSheet(b, cut) { shot = null } }
    var lastSec by remember { mutableIntStateOf(Security.mode) }
    var lastRev by remember { mutableIntStateOf(Security.rev) }
    LaunchedEffect(Security.mode) {
        if (lastSec != Security.mode) {
            lastSec = Security.mode
            lastRev = Security.rev
            tabs.forEach { Security.apply(it.webView, it.incognito) }
            val t = tabs[current.coerceIn(0, tabs.lastIndex)]
            if (!t.isHome) t.webView.reload()
        }
    }
    LaunchedEffect(Security.rev) {
        if (lastRev != Security.rev) {
            lastRev = Security.rev
            tabs.forEach { Security.apply(it.webView, it.incognito) }
            val t = tabs[current.coerceIn(0, tabs.lastIndex)]
            if (Security.masking && !t.isHome) t.webView.reload()
        }
    }

    // ── Откуда взять файл ──
    FileChooser.choice?.let { FilePickSheet(it) }

    // ── Разрешения сайтов ──
    SitePerms.ask?.let { SitePermDialog(it) }

    // ── Загрузки ──
    if (showDownloads) {
        DownloadsSheet(onDismiss = { showDownloads = false })
    }

    // ── История ──
    if (showHistory) {
        HistorySheet(
            onDismiss = { showHistory = false },
            onOpen = { showHistory = false; go(it) }
        )
    }

    // ── Закладки ──
    if (showBookmarks) {
        ModalBottomSheet(
            onDismissRequest = { showBookmarks = false },
            containerColor = cs.surfaceContainerLow,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
        ) {
            Text(
                "Закладки", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )
            if (bookmarks.isEmpty()) {
                Text(
                    "Закладок пока нет. Нажмите звезду на нижней панели, чтобы сохранить страницу.",
                    color = cs.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
                )
            }
            Column(Modifier.verticalScroll(rememberScrollState())) {
                bookmarks.toList().forEach { b ->
                    ListItem(
                        headlineContent = { Text(b.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        supportingContent = { Text(hostOf(b.url), maxLines = 1) },
                        leadingContent = { Icon(Icons.Rounded.Star, null) },
                        trailingContent = {
                            IconButton(onClick = {
                                haptics.tick()
                                bookmarks.remove(b)
                                saveBookmarks(prefs, bookmarks)
                            }) { Icon(Icons.Rounded.Close, "Удалить") }
                        },
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                        modifier = Modifier.padding(horizontal = 8.dp).clip(RoundedCornerShape(20.dp))
                            .clickable { haptics.tick(); showBookmarks = false; go(b.url) }
                    )
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun TopIcon(icon: ImageVector, desc: String, selected: Boolean = false, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val bg by animateColorAsState(
        if (selected) cs.secondaryContainer else Color.Transparent, tween(280), label = "tbg"
    )
    val tint by animateColorAsState(
        if (selected) cs.onSecondaryContainer else cs.onSurfaceVariant, tween(250), label = "ttint"
    )
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.82f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "tpress"
    )
    Box(
        Modifier.size(44.dp).scale(scale).clip(CircleShape).background(bg)
            .clickable(
                interactionSource = src, indication = LocalIndication.current,
                onClick = { haptics.tick(); onClick() }
            ),
        contentAlignment = Alignment.Center
    ) { Icon(icon, desc, tint = tint) }
}

@Composable
private fun TabCounter(count: Int, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.82f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "cpress"
    )
    Box(
        Modifier.size(44.dp).scale(scale).clip(CircleShape)
            .clickable(
                interactionSource = src, indication = LocalIndication.current,
                onClick = { haptics.tick(); onClick() }
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.size(26.dp).border(2.dp, cs.onSurfaceVariant, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = count,
                transitionSpec = {
                    (slideInVertically { -it } + fadeIn()) togetherWith (slideOutVertically { it } + fadeOut())
                },
                label = "count"
            ) { n ->
                Text(
                    if (n > 99) ":)" else n.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold, color = cs.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TabSwitcher(
    tabs: List<BrowserTab>,
    current: Int,
    onSelect: (Int) -> Unit,
    onClose: (Int) -> Unit,
    onNew: () -> Unit,
    onNewIncognito: () -> Unit,
    onDismiss: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var filter by remember { mutableIntStateOf(0) }
    val active = if (TabGroups.byId(filter) != null) filter else 0
    var moving by remember { mutableStateOf<BrowserTab?>(null) }
    var editGroup by remember { mutableStateOf<TabGroup?>(null) }
    var creating by remember { mutableStateOf(false) }
    var newFor by remember { mutableStateOf<BrowserTab?>(null) }
    var groupMenu by remember { mutableStateOf<TabGroup?>(null) }
    Box(
        Modifier.fillMaxSize().background(cs.surface)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
    ) {
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            Row(
                Modifier.fillMaxWidth().padding(start = 20.dp, end = 8.dp, top = 10.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Вкладки", style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f)
                )
                Text(tabs.size.toString(), style = MaterialTheme.typography.titleMedium, color = cs.onSurfaceVariant)
                Spacer(Modifier.width(8.dp))
                TopIcon(Icons.Rounded.Close, "Закрыть") { onDismiss() }
            }
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 2.dp, bottom = 4.dp)
            ) {
                item { GroupChip("Все", null, tabs.size, active == 0, { filter = 0 }) }
                items(TabGroups.list.size) { gi ->
                    val g = TabGroups.list[gi]
                    GroupChip(
                        g.name, g.tint, tabs.count { it.group == g.id }, active == g.id,
                        { filter = g.id }, { groupMenu = g }
                    )
                }
                item { GroupChip("+ Группа", null, 0, false, { newFor = null; creating = true }) }
            }
            val shown = tabs.indices.filter { active == 0 || tabs[it].group == active }
            if (shown.isEmpty()) {
                Box(Modifier.weight(1f).fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text(
                        "В группе пока пусто. Удерживайте вкладку, чтобы перенести её сюда, или откройте новую.",
                        style = MaterialTheme.typography.bodyLarge, color = cs.onSurfaceVariant, textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(shown.size) { k ->
                        val i = shown[k]
                        val t = tabs[i]
                        TabCard(t, i == current, { onSelect(i) }, { onClose(i) }, { moving = t })
                    }
                }
            }
        }
        Row(
            Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    haptics.confirm()
                    val g = active
                    onNew()
                    if (g != 0) tabs.lastOrNull()?.group = g
                },
                modifier = Modifier.height(56.dp)
            ) {
                Icon(Icons.Rounded.Add, null)
                Spacer(Modifier.width(8.dp))
                Text("Новая вкладка", style = MaterialTheme.typography.titleMedium)
            }
            FilledTonalButton(
                onClick = { haptics.confirm(); onNewIncognito() },
                modifier = Modifier.height(56.dp)
            ) {
                Icon(Icons.Rounded.VisibilityOff, null)
                Spacer(Modifier.width(8.dp))
                Text("Инкогнито", style = MaterialTheme.typography.titleMedium)
            }
        }
    }

    moving?.let { t ->
        MoveToGroupSheet(t, onNewGroup = { newFor = t; moving = null; creating = true }, onDismiss = { moving = null })
    }
    if (creating) {
        GroupDialog(null, { creating = false; newFor = null }) { name, color ->
            val g = TabGroups.create(name, color)
            newFor?.group = g.id
            newFor = null
            creating = false
            filter = g.id
        }
    }
    editGroup?.let { g ->
        GroupDialog(g, { editGroup = null }) { name, color ->
            if (name.isNotBlank()) g.name = name
            g.color = color
            editGroup = null
        }
    }
    groupMenu?.let { g ->
        GroupActionsSheet(
            g,
            onRename = { groupMenu = null; editGroup = g },
            onUngroup = {
                tabs.forEach { if (it.group == g.id) it.group = 0 }
                TabGroups.list.remove(g)
                groupMenu = null
                filter = 0
            },
            onCloseAll = {
                val idx = tabs.indices.filter { tabs[it].group == g.id }.sortedDescending()
                TabGroups.list.remove(g)
                groupMenu = null
                filter = 0
                idx.forEach { onClose(it) }
            },
            onDismiss = { groupMenu = null }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TabCard(tab: BrowserTab, selected: Boolean, onClick: () -> Unit, onClose: () -> Unit, onLong: () -> Unit) {
    val grp = TabGroups.byId(tab.group)
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val bg by animateColorAsState(
        if (selected) cs.primaryContainer else cs.surfaceContainerHigh, tween(250), label = "tcbg"
    )
    val fg = if (selected) cs.onPrimaryContainer else cs.onSurface
    val host = if (tab.isHome || tab.url.isBlank()) "Главная" else hostOf(tab.url)
    val title = if (tab.isHome) (if (tab.incognito) "Инкогнито" else "Sivo") else tab.title.ifBlank { host }
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.94f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "tcs"
    )
    Column(
        Modifier.fillMaxWidth().height(170.dp).scale(scale).clip(RoundedCornerShape(24.dp)).background(bg)
            .then(if (grp != null) Modifier.border(2.dp, grp.tint, RoundedCornerShape(24.dp)) else Modifier)
            .combinedClickable(
                interactionSource = src, indication = LocalIndication.current,
                onClick = { haptics.tick(); onClick() },
                onLongClick = { haptics.confirm(); onLong() }
            )
            .padding(start = 14.dp, top = 6.dp, end = 4.dp, bottom = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                title, style = MaterialTheme.typography.labelLarge, color = fg, maxLines = 1,
                overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f)
            )
            IconButton(onClick = { haptics.tick(); onClose() }, modifier = Modifier.size(36.dp)) {
                Icon(Icons.Rounded.Close, "Закрыть вкладку", tint = fg, modifier = Modifier.size(18.dp))
            }
        }
        if (grp != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(8.dp).clip(CircleShape).background(grp.tint))
                Spacer(Modifier.width(6.dp))
                Text(
                    grp.name, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.8f),
                    maxLines = 1, overflow = TextOverflow.Ellipsis
                )
            }
        }
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                Modifier.size(68.dp)
                    .clip(uiShape(if (tab.incognito) 1 else if (tab.isHome) 2 else (host.hashCode() and 0x7fffffff) % 6))
                    .background(fg.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                when {
                    tab.incognito -> Icon(Icons.Rounded.VisibilityOff, null, tint = fg, modifier = Modifier.size(30.dp))
                    tab.isHome -> Icon(Icons.Rounded.AutoAwesome, null, tint = fg, modifier = Modifier.size(30.dp))
                    else -> Text(
                        host.take(1).uppercase(), fontSize = 28.sp,
                        fontWeight = FontWeight.Bold, color = fg
                    )
                }
            }
        }
        Text(
            host, style = MaterialTheme.typography.labelMedium, color = fg.copy(alpha = 0.7f),
            maxLines = 1, overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun FindBar(query: String, onQuery: (String) -> Unit, tab: BrowserTab, onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val fr = remember { FocusRequester() }
    LaunchedEffect(Unit) { fr.requestFocus() }
    Surface(
        shape = RoundedCornerShape(32.dp),
        color = cs.surfaceContainerHigh,
        tonalElevation = 3.dp,
        shadowElevation = 10.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(horizontal = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = query,
                onValueChange = onQuery,
                singleLine = true,
                placeholder = { Text("Найти на странице") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { tab.webView.findNext(true) }),
                modifier = Modifier.weight(1f).focusRequester(fr)
            )
            Text(
                if (query.isEmpty()) "" else "${if (tab.findTotal > 0) tab.findActive + 1 else 0}/${tab.findTotal}",
                style = MaterialTheme.typography.labelLarge, color = cs.onSurfaceVariant
            )
            IconButton(onClick = { haptics.tick(); tab.webView.findNext(false) }) {
                Icon(Icons.Rounded.KeyboardArrowUp, "Предыдущее")
            }
            IconButton(onClick = { haptics.tick(); tab.webView.findNext(true) }) {
                Icon(Icons.Rounded.KeyboardArrowDown, "Следующее")
            }
            IconButton(onClick = { haptics.tick(); onClose() }) { Icon(Icons.Rounded.Close, "Закрыть") }
        }
    }
}

/* ───────────────────────────── Home screen ───────────────────────────── */

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    incognito: Boolean,
    onSettings: () -> Unit,
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onGo: () -> Unit,
    onOpen: (String) -> Unit
) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    val ctx = LocalContext.current
    val density = LocalDensity.current
    val t = rememberInfiniteTransition(label = "blobs")
    val a by t.animateFloat(
        0f, 1f, infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Reverse), label = "a"
    )
    val b by t.animateFloat(
        0f, 1f, infiniteRepeatable(tween(13000, easing = LinearEasing), RepeatMode.Reverse), label = "b"
    )
    val primary = cs.primary
    val tertiary = cs.tertiary
    val hour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val greeting = when (hour) {
        in 5..11 -> "Доброе утро"
        in 12..17 -> "Добрый день"
        in 18..22 -> "Добрый вечер"
        else -> "Доброй ночи"
    }

    // ── факты по нажатию на приветствие ──
    val hapt = LocalHaptics.current
    var fact by remember { mutableStateOf<String?>(null) }
    var taps by remember { mutableIntStateOf(0) }
    var shownFact by remember { mutableStateOf("") }
    LaunchedEffect(fact) { fact?.let { shownFact = it } }
    LaunchedEffect(taps) {
        if (taps > 0) {
            delay(9000)
            fact = null
        }
    }

    // ── режим редактирования ──
    var editing by remember { mutableStateOf(false) }
    val bounds = remember { mutableStateMapOf<String, Rect>() }
    var origin by remember { mutableStateOf(Offset.Zero) }
    var drag by remember { mutableStateOf<DragState?>(null) }
    var addDialog by remember { mutableStateOf(false) }
    var editDialog by remember { mutableStateOf<Shortcut?>(null) }
    var weatherDialog by remember { mutableStateOf(false) }
    var firstRun by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) { delay(1500); firstRun = false }
    BackHandler(enabled = editing) { editing = false }
    val wiggle = rememberInfiniteTransition(label = "wig").animateFloat(
        -1f, 1f, infiniteRepeatable(tween(130, easing = LinearEasing), RepeatMode.Reverse), label = "wigv"
    )
    val onB: (String, Rect) -> Unit = { k, r -> bounds[k] = r }

    fun toast(msg: String) = Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()

    fun canChip(k: String): Boolean = when (k) {
        "shortcut" -> HomeStore.shortcuts.size < MAX_SHORTCUTS
        "weather" -> HomeBlock.WEATHER !in HomeStore.blocks
        else -> HomeBlock.SEARCH !in HomeStore.blocks
    }

    fun blockIndexFor(block: HomeBlock, y: Float): Int {
        val cap = with(density) { 90.dp.toPx() }
        return HomeStore.blocks.filter { it != block }.count { o ->
            val r = bounds["block:${o.code}"]
            r != null && y > r.top + minOf(r.height / 2f, cap)
        }
    }

    fun hit(p: Offset): DragState? {
        val tray = bounds["tray"]
        if (tray != null && tray.contains(p)) {
            for (k in listOf("shortcut", "weather", "search")) {
                val r = bounds["chip:$k"] ?: continue
                if (r.contains(p)) {
                    if (!canChip(k)) {
                        toast(
                            when (k) {
                                "shortcut" -> "Уже 8 ярлыков. Удалите один"
                                "weather" -> "Погода уже на экране"
                                else -> "Поиск уже на экране"
                            }
                        )
                        return null
                    }
                    return DragState(2, k, r.size, p - r.topLeft)
                }
            }
            return null
        }
        for (blk in HomeStore.blocks) {
            val h = bounds["handle:${blk.code}"] ?: continue
            val br = bounds["block:${blk.code}"] ?: continue
            if (h.contains(p)) return DragState(1, blk.code, br.size, p - br.topLeft)
        }
        for (sc in HomeStore.shortcuts) {
            val r = bounds["tile:${sc.id}"] ?: continue
            if (r.contains(p)) return DragState(0, sc.id.toString(), r.size, p - r.topLeft)
        }
        if (HomeBlock.WEATHER in HomeStore.blocks && WeatherStore.slots.count { it.visible } >= 2) {
            for (s in WeatherStore.slots) {
                if (!s.visible) continue
                val r = bounds["wx:${s.id}"] ?: continue
                if (r.contains(p)) return DragState(3, s.id.toString(), r.size, p - r.topLeft)
            }
        }
        for (blk in listOf(HomeBlock.SEARCH, HomeBlock.WEATHER)) {
            if (blk !in HomeStore.blocks) continue
            val r = bounds["block:${blk.code}"] ?: continue
            if (r.contains(p)) return DragState(1, blk.code, r.size, p - r.topLeft)
        }
        return null
    }

    fun update(d: DragState) {
        when (d.kind) {
            0 -> {
                val id = d.key.toLong()
                val h = d.hover
                if (h != null) {
                    val hr = bounds["tile:$h"]
                    if (hr == null || !hr.contains(d.pointer)) d.hover = null
                }
                if (d.hover == null) {
                    val target = HomeStore.shortcuts.firstOrNull {
                        it.id != id && bounds["tile:${it.id}"]?.contains(d.pointer) == true
                    }
                    if (target != null) {
                        HomeStore.swapShortcuts(id, target.id)
                        d.hover = target.id.toString()
                        haptics.tick()
                    }
                }
            }
            3 -> {
                val id = d.key.toInt()
                val h = d.hover
                if (h != null) {
                    val hr = bounds["wx:$h"]
                    if (hr == null || !hr.contains(d.pointer)) d.hover = null
                }
                if (d.hover == null) {
                    val target = WeatherStore.slots.firstOrNull {
                        it.id != id && it.visible && bounds["wx:${it.id}"]?.contains(d.pointer) == true
                    }
                    if (target != null) {
                        WeatherStore.swap(id, target.id)
                        d.hover = target.id.toString()
                        haptics.tick()
                    }
                }
            }
            1 -> {
                val blk = HomeBlock.values().first { it.code == d.key }
                val idx = blockIndexFor(blk, d.pointer.y)
                if (idx != HomeStore.blocks.indexOf(blk)) {
                    HomeStore.moveBlock(blk, idx)
                    haptics.tick()
                }
            }
        }
    }

    fun finish(d: DragState) {
        if (d.kind == 2) {
            val inTray = bounds["tray"]?.contains(d.pointer) == true
            if (!inTray) {
                when (d.key) {
                    "shortcut" -> if (HomeStore.shortcuts.size < MAX_SHORTCUTS) addDialog = true
                    "weather" -> HomeStore.addBlock(HomeBlock.WEATHER, blockIndexFor(HomeBlock.WEATHER, d.pointer.y))
                    "search" -> HomeStore.addBlock(HomeBlock.SEARCH, blockIndexFor(HomeBlock.SEARCH, d.pointer.y))
                }
                haptics.confirm()
            }
        }
    }

    Box(
        Modifier.fillMaxSize().background(cs.surface).drawBehind {
            val r = size.width * 0.9f
            drawRect(
                Brush.radialGradient(
                    listOf(primary.copy(alpha = 0.30f), Color.Transparent),
                    center = Offset(size.width * (0.1f + 0.6f * a), size.height * (0.12f + 0.12f * b)),
                    radius = r
                )
            )
            drawRect(
                Brush.radialGradient(
                    listOf(tertiary.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(size.width * (0.9f - 0.6f * b), size.height * (0.55f + 0.15f * a)),
                    radius = r
                )
            )
        }
            .onGloballyPositioned { origin = it.positionInRoot() }
            .pointerInput(editing) {
                if (editing) {
                    detectDragGesturesAfterLongPress(
                        onDragStart = { off ->
                            val d = hit(origin + off)
                            if (d != null) {
                                d.pointer = origin + off
                                drag = d
                                haptics.confirm()
                            }
                        },
                        onDrag = { change, delta ->
                            change.consume()
                            drag?.let { d ->
                                d.pointer = d.pointer + delta
                                update(d)
                            }
                        },
                        onDragEnd = {
                            drag?.let { finish(it) }
                            drag = null
                        },
                        onDragCancel = { drag = null }
                    )
                }
            }
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val extra = (maxHeight - 760.dp).coerceAtLeast(0.dp)
            val tileW = (maxWidth - 40.dp) / 4 - 0.5.dp
            Column(
                Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())
                    .statusBarsPadding().navigationBarsPadding()
                    .padding(start = 20.dp, end = 20.dp, bottom = 96.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(88.dp + extra * 0.3f))
                Reveal(0) {
                    Text(
                        "Sivo",
                        style = MaterialTheme.typography.displayMedium.copy(
                            brush = Brush.linearGradient(listOf(cs.primary, cs.tertiary)),
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Reveal(90) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            if (incognito) "Инкогнито: история не сохраняется" else greeting,
                            style = MaterialTheme.typography.titleMedium,
                            color = cs.onSurfaceVariant,
                            modifier = Modifier.clip(RoundedCornerShape(12.dp))
                                .clickable(enabled = !incognito && !editing) {
                                    hapt.tick()
                                    taps += 1
                                    fact = nextFact(taps == 1, fact)
                                }
                                .padding(end = 8.dp, top = 2.dp, bottom = 2.dp)
                        )
                        Vis(
                            visible = fact != null,
                            enter = fadeIn(tween(200)) + expandVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)),
                            exit = fadeOut(tween(160)) + shrinkVertically(tween(200))
                        ) {
                            Box(
                                Modifier.padding(top = 8.dp).widthIn(max = 340.dp).clip(RoundedCornerShape(20.dp))
                                    .background(cs.secondaryContainer)
                                    .clickable {
                                        hapt.tick()
                                        taps += 1
                                        fact = nextFact(false, fact)
                                    }
                                    .padding(horizontal = 14.dp, vertical = 10.dp)
                            ) {
                                AnimatedContent(
                                    targetState = shownFact,
                                    transitionSpec = {
                                        (fadeIn(tween(260, delayMillis = 90)) + slideInVertically(tween(300)) { it / 3 }) togetherWith
                                            (fadeOut(tween(170)) + slideOutVertically(tween(220)) { -it / 3 }) using
                                            SizeTransform(clip = false) { _, _ ->
                                                spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)
                                            }
                                    },
                                    label = "fact"
                                ) { text ->
                                    Text(
                                        text, color = cs.onSecondaryContainer, textAlign = TextAlign.Center,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }
                Vis(
                    visible = AdBlock.enabled && AdBlock.today > 0 && !incognito && !editing,
                    enter = fadeIn(tween(250)) + expandVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)),
                    exit = fadeOut(tween(150)) + shrinkVertically(tween(200))
                ) {
                    val n by animateIntAsState(AdBlock.today, tween(700), label = "abh")
                    Row(
                        Modifier.padding(top = 10.dp).clip(CircleShape).background(cs.surfaceContainerHigh)
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Shield, null, tint = cs.primary, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Сегодня заблокировано: $n", style = MaterialTheme.typography.labelLarge,
                            color = cs.onSurfaceVariant
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Vis(
                    visible = editing,
                    modifier = Modifier.fillMaxWidth(),
                    enter = expandVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                    exit = shrinkVertically(tween(220)) + fadeOut(tween(150))
                ) {
                    EditTray(
                        dragKey = drag?.takeIf { it.kind == 2 }?.key,
                        canShortcut = canChip("shortcut"),
                        canWeather = canChip("weather"),
                        canSearch = canChip("search"),
                        onDone = { editing = false },
                        onBounds = onB
                    )
                }
                Spacer(Modifier.height(10.dp))
                HomeStore.blocks.toList().forEach { blk ->
                    key(blk) {
                        val dragging = drag?.let { it.kind == 1 && it.key == blk.code } == true
                        when (blk) {
                            HomeBlock.SEARCH -> BlockHost(
                                "S", editing, dragging, onB,
                                listOf<Pair<String, () -> Unit>>(
                                    "Удалить" to { HomeStore.removeBlock(HomeBlock.SEARCH) }
                                )
                            ) {
                                Reveal(180, Modifier.fillMaxWidth()) {
                                    SearchBlock(value, onValueChange, onGo, onOpen, editing)
                                }
                            }
                            HomeBlock.WEATHER -> BlockHost(
                                "W", editing, dragging, onB,
                                listOf<Pair<String, () -> Unit>>(
                                    "Настроить" to { weatherDialog = true },
                                    "Удалить" to { HomeStore.removeBlock(HomeBlock.WEATHER) }
                                )
                            ) {
                                Reveal(240, Modifier.fillMaxWidth()) {
                                    WeatherBlock(
                                        editing = editing,
                                        draggingId = drag?.takeIf { it.kind == 3 }?.key,
                                        onOpen = onOpen,
                                        onBounds = onB
                                    )
                                }
                            }
                            HomeBlock.SHORTCUTS -> BlockHost("T", editing, dragging, onB, null) {
                                ShortcutsBlock(
                                    tileW = tileW,
                                    editing = editing,
                                    draggingId = drag?.takeIf { it.kind == 0 }?.key,
                                    wiggle = { wiggle.value },
                                    firstRun = firstRun,
                                    onOpen = onOpen,
                                    onEdit = { editDialog = it },
                                    onAdd = { addDialog = true },
                                    onBounds = onB
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
        }
        Reveal(200, Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(top = 62.dp, end = 12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
                EditToggle(editing) { editing = !editing }
                SettingsPill(onSettings)
            }
        }

        drag?.let { DragGhost(it, origin) }

        if (addDialog) {
            ShortcutDialog(null, onDismiss = { addDialog = false }) { name, url ->
                if (HomeStore.shortcuts.size < MAX_SHORTCUTS) HomeStore.addShortcut(name, url)
                haptics.confirm()
                addDialog = false
            }
        }
        editDialog?.let { sc ->
            ShortcutDialog(sc, onDismiss = { editDialog = null }) { name, url ->
                HomeStore.updateShortcut(sc.id, name, url)
                haptics.confirm()
                editDialog = null
            }
        }
        if (weatherDialog) WeatherConfigDialog { weatherDialog = false }
    }
}

@Composable
private fun SettingsPill(onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.88f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "sp"
    )
    val spin by rememberInfiniteTransition(label = "gear").animateFloat(
        0f, 360f, infiniteRepeatable(tween(18000, easing = LinearEasing)), label = "gearspin"
    )
    Box(
        Modifier.size(48.dp).scale(scale).clip(CircleShape)
            .clickable(interactionSource = src, indication = null) {
                haptics.tick()
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.fillMaxSize().graphicsLayer { rotationZ = spin }
                .clip(uiShape(2)).background(cs.primary)
        )
        Icon(Icons.Rounded.Settings, "Настройки", tint = cs.onPrimary, modifier = Modifier.size(24.dp))
    }
}

/* ───────────────────────────── Components ───────────────────────────── */

/** Плавное появление: fade + пружинный подъём + лёгкий scale, с задержкой. */
@Composable
private fun Reveal(delayMs: Long, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(delayMs); shown = true }
    Vis(
        visible = shown,
        modifier = modifier,
        enter = fadeIn(tween(420)) +
            slideInVertically(spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessLow)) { it / 2 } +
            scaleIn(initialScale = 0.9f, animationSpec = spring(0.75f, Spring.StiffnessLow))
    ) { content() }
}

@Composable
private fun AddressField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onGo: () -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    onFocus: (Boolean) -> Unit = {},
    leading: @Composable () -> Unit,
    trailing: (@Composable () -> Unit)? = null
) {
    val cs = MaterialTheme.colorScheme
    TextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        placeholder = { Text(placeholder) },
        leadingIcon = leading,
        trailingIcon = trailing,
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = cs.surfaceContainerHigh,
            unfocusedContainerColor = cs.surfaceContainerHigh,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go, keyboardType = KeyboardType.Uri),
        keyboardActions = KeyboardActions(onGo = { onGo() }),
        modifier = modifier.onFocusChanged { onFocus(it.isFocused) }
    )
}

@Composable
private fun NavIcon(
    icon: ImageVector,
    desc: String,
    enabled: Boolean = true,
    selected: Boolean = false,
    onClick: () -> Unit
) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    val bg by animateColorAsState(
        if (selected) cs.secondaryContainer else Color.Transparent, tween(280), label = "bg"
    )
    val tint by animateColorAsState(
        when {
            !enabled -> cs.onSurface.copy(alpha = 0.32f)
            selected -> cs.onSecondaryContainer
            else -> cs.onSurfaceVariant
        },
        tween(250), label = "tint"
    )
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.85f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "press"
    )
    val width by animateFloatAsState(
        if (selected) 72f else 56f, spring(Spring.DampingRatioLowBouncy), label = "w"
    )
    Box(
        Modifier.size(width = width.dp, height = 44.dp).scale(scale)
            .clip(RoundedCornerShape(22.dp)).background(bg)
            .clickable(
                enabled = enabled, interactionSource = src,
                indication = LocalIndication.current, onClick = { haptics.tick(); onClick() }
            ),
        contentAlignment = Alignment.Center
    ) { Icon(icon, desc, tint = tint) }
}

@Composable
private fun MenuItem(
    icon: ImageVector,
    title: String,
    trailing: (@Composable () -> Unit)? = null,
    onClick: () -> Unit
) {
    val haptics = LocalHaptics.current
    ListItem(
        headlineContent = { Text(title) },
        leadingContent = { Icon(icon, null) },
        trailingContent = trailing,
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        modifier = Modifier.padding(horizontal = 8.dp).clip(RoundedCornerShape(20.dp))
            .clickable { haptics.tick(); onClick() }
    )
}

/** Обёртка над AnimatedVisibility без конфликта перегрузок внутри Column/Box. */
@Composable
private fun Vis(
    visible: Boolean,
    modifier: Modifier = Modifier,
    enter: EnterTransition = fadeIn(),
    exit: ExitTransition = fadeOut(),
    content: @Composable AnimatedVisibilityScope.() -> Unit
) {
    AnimVis(visible = visible, modifier = modifier, enter = enter, exit = exit, content = content)
}

/** Кнопка «Режим ИИ»: открывает Google AI Mode. */
@Composable
private fun AiModeButton(onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.92f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "ai"
    )
    Row(
        Modifier.scale(scale).shadow(4.dp, CircleShape).clip(CircleShape)
            .background(cs.surfaceContainerHigh)
            .clickable(interactionSource = src, indication = LocalIndication.current, onClick = onClick)
            .padding(start = 22.dp, end = 28.dp, top = 16.dp, bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_ai_mode),
            contentDescription = null, tint = cs.onSurface, modifier = Modifier.size(26.dp)
        )
        Spacer(Modifier.width(12.dp))
        Text("Режим ИИ", style = MaterialTheme.typography.titleMedium, color = cs.onSurface)
    }
}

/* ───────────────────────────── Weather ───────────────────────────── */

data class CityWeather(val name: String, val temp: Int, val code: Int)

private fun weatherIcon(code: Int): ImageVector = when (code) {
    0 -> Icons.Rounded.WbSunny
    1, 2 -> Icons.Rounded.CloudQueue
    3 -> Icons.Rounded.Cloud
    45, 48 -> Icons.Rounded.Dehaze
    in 51..57 -> Icons.Rounded.Grain
    in 61..67, in 80..82 -> Icons.Rounded.Umbrella
    in 71..77, 85, 86 -> Icons.Rounded.AcUnit
    in 95..99 -> Icons.Rounded.Thunderstorm
    else -> Icons.Rounded.Thermostat
}

private val netScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

/**
 * Запускает несколько источников и возвращает первый удачный ответ. Если какой-то сайт
 * заблокирован или не отвечает, срабатывает следующий — VPN не нужен.
 */
private suspend fun <T : Any> raceFirst(timeoutMs: Long, providers: List<() -> T?>, stagger: Long = 0L): T? {
    val result = CompletableDeferred<T?>()
    val left = AtomicInteger(providers.size)
    val jobs = providers.mapIndexed { i, p ->
        netScope.launch {
            if (i > 0 && stagger > 0) delay(i * stagger)
            val r = runCatching { p() }.getOrNull()
            if (r != null) result.complete(r)
            else if (left.decrementAndGet() == 0) result.complete(null)
        }
    }
    result.invokeOnCompletion { jobs.forEach { it.cancel() } }
    return withTimeoutOrNull(timeoutMs) { result.await() }
}

private const val BROWSER_UA =
    "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"

private fun httpGet(url: String, ua: String? = null, timeoutMs: Int = 6000): String {
    val c = URL(url).openConnection() as HttpURLConnection
    c.connectTimeout = timeoutMs
    c.readTimeout = timeoutMs
    if (ua != null) c.setRequestProperty("User-Agent", ua)
    val cs = Regex("charset=([\\w-]+)", RegexOption.IGNORE_CASE).find(c.contentType.orEmpty())?.groupValues?.get(1)
    val charset = runCatching { java.nio.charset.Charset.forName(cs ?: "UTF-8") }.getOrDefault(Charsets.UTF_8)
    return c.inputStream.bufferedReader(charset).use { it.readText() }
}

/* ── погода: Open-Meteo, MET Norway, wttr.in и Google как запасной вариант ── */

private fun metCode(sym: String): Int {
    val s = sym.lowercase()
    return when {
        "thunder" in s -> 95
        "snow" in s || "sleet" in s -> 71
        "rain" in s || "shower" in s -> if ("light" in s) 51 else 61
        "fog" in s -> 45
        s.startsWith("clearsky") -> 0
        s.startsWith("fair") -> 1
        s.startsWith("partlycloudy") -> 2
        else -> 3
    }
}

private fun wwoCode(c: Int): Int = when (c) {
    113 -> 0
    116 -> 2
    119, 122 -> 3
    143, 248, 260 -> 45
    176, 263, 266, 293, 296, 353 -> 51
    299, 302, 305, 308, 311, 314, 356, 359, 185, 284 -> 61
    200, 386, 389, 392, 395 -> 95
    179, 182, 227, 230, 281, 317, 320, 323, 326, 329, 332, 335, 338, 350, 362, 365, 368, 371, 374, 377 -> 71
    else -> 3
}

private fun ruCondCode(text: String): Int {
    val s = text.lowercase()
    return when {
        "гроз" in s -> 95
        "снег" in s || "метел" in s -> 71
        "дожд" in s || "ливн" in s -> 61
        "морос" in s -> 51
        "туман" in s || "дымк" in s -> 45
        "ясно" in s || "солнечно" in s -> 0
        "переменная" in s || "малооблачно" in s -> 2
        else -> 3
    }
}

private fun weatherOpenMeteo(lat: Double, lon: Double): Triple<Int, Int, String>? {
    val root = JSONObject(
        httpGet(
            "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                "&current=temperature_2m,weather_code&timezone=auto"
        )
    )
    val cur = root.getJSONObject("current")
    return Triple(
        Math.round(cur.getDouble("temperature_2m")).toInt(), cur.getInt("weather_code"), root.optString("timezone")
    )
}

private fun weatherMetNo(lat: Double, lon: Double): Triple<Int, Int, String>? {
    val url = "https://api.met.no/weatherapi/locationforecast/2.0/compact?lat=" +
        "%.4f".format(Locale.US, lat) + "&lon=" + "%.4f".format(Locale.US, lon)
    val data = JSONObject(httpGet(url, ua = "Sivo/1.0 (Android browser)"))
        .getJSONObject("properties").getJSONArray("timeseries").getJSONObject(0).getJSONObject("data")
    val temp = data.getJSONObject("instant").getJSONObject("details").getDouble("air_temperature")
    val sym = data.optJSONObject("next_1_hours")?.optJSONObject("summary")?.optString("symbol_code")
        ?: data.optJSONObject("next_6_hours")?.optJSONObject("summary")?.optString("symbol_code")
        ?: ""
    return Triple(Math.round(temp).toInt(), metCode(sym), "")
}

private fun weatherWttr(lat: Double, lon: Double): Triple<Int, Int, String>? {
    val cur = JSONObject(httpGet("https://wttr.in/$lat,$lon?format=j1", ua = "curl/8.0"))
        .getJSONArray("current_condition").getJSONObject(0)
    return Triple(cur.getString("temp_C").toInt(), wwoCode(cur.getString("weatherCode").toInt()), "")
}

private fun weatherGoogle(name: String): Triple<Int, Int, String>? {
    if (name.isBlank()) return null
    val html = httpGet("https://www.google.com/search?hl=ru&gl=ru&q=" + Uri.encode("погода $name"), ua = BROWSER_UA)
    val temp = Regex("id=\"wob_tm\"[^>]*>([-−]?\\d+)<").find(html)?.groupValues?.get(1)
        ?.replace('−', '-')?.toIntOrNull() ?: return null
    val cond = Regex("id=\"wob_dc\"[^>]*>([^<]+)<").find(html)?.groupValues?.get(1).orEmpty()
    return Triple(temp, ruCondCode(cond), "")
}

private suspend fun fetchCurrent(lat: Double, lon: Double, name: String = ""): Triple<Int, Int, String>? =
    when (WeatherStore.source) {
        1 -> raceFirst(12_000L, listOf({ weatherOpenMeteo(lat, lon) }))
        2 -> raceFirst(12_000L, listOf({ weatherMetNo(lat, lon) }))
        3 -> raceFirst(12_000L, listOf({ weatherWttr(lat, lon) }))
        4 -> raceFirst(12_000L, listOf({ weatherGoogle(name) }))
        else -> raceFirst(
            12_000L,
            listOf(
                { weatherOpenMeteo(lat, lon) },
                { weatherMetNo(lat, lon) },
                { weatherWttr(lat, lon) },
                { weatherGoogle(name) }
            ),
            stagger = 500L
        )
    }

/** Если выбранный источник не ответил, на плашке показываем «нет данных», а не вечную загрузку. */
private fun failedWeather(name: String) = CityWeather(name, Int.MIN_VALUE, -1)

private suspend fun loadCityWeather(name: String, lat: Double, lon: Double): CityWeather? =
    fetchCurrent(lat, lon, name)?.let { (t, c, _) -> CityWeather(name, t, c) }

/* ── регион по IP: три сервиса ── */

private fun ipWhoIs(): Triple<Double, Double, String>? {
    val j = JSONObject(httpGet("https://ipwho.is/?lang=ru"))
    if (!j.optBoolean("success", true)) return null
    return Triple(j.getDouble("latitude"), j.getDouble("longitude"), j.optString("city"))
}

private fun ipApiCo(): Triple<Double, Double, String>? {
    val j = JSONObject(httpGet("https://ipapi.co/json/", ua = "Mozilla/5.0"))
    return Triple(j.getDouble("latitude"), j.getDouble("longitude"), j.optString("city"))
}

/** Регион пользователя: по приблизительной геолокации, а если её нет, то по IP. */
@SuppressLint("MissingPermission")
private suspend fun loadLocalWeather(ctx: Context, granted: Boolean): CityWeather? =
    withContext(Dispatchers.IO) {
        var lat: Double? = null
        var lon: Double? = null
        var name: String? = null
        if (granted) {
            runCatching {
                val lm = ctx.getSystemService(Context.LOCATION_SERVICE) as LocationManager
                val loc = lm.getProviders(true)
                    .mapNotNull { runCatching { lm.getLastKnownLocation(it) }.getOrNull() }
                    .maxByOrNull { it.time }
                if (loc != null) {
                    lat = loc.latitude
                    lon = loc.longitude
                    name = runCatching {
                        @Suppress("DEPRECATION")
                        Geocoder(ctx, Locale.getDefault())
                            .getFromLocation(loc.latitude, loc.longitude, 1)
                            ?.firstOrNull()
                            ?.let { it.locality ?: it.subAdminArea ?: it.adminArea }
                    }.getOrNull()
                }
            }
        }
        if (lat == null || lon == null) {
            val ip = raceFirst(
                9000L,
                listOf({ ipWhoIs() }, { ipApiCo() }),
                stagger = 500L
            )
            if (ip != null) {
                lat = ip.first
                lon = ip.second
                name = ip.third
            }
        }
        val la = lat
        val lo = lon
        if (la == null || lo == null) null
        else fetchCurrent(la, lo, name.orEmpty())?.let { (t, c, tz) ->
            val fromZone = tz.substringAfterLast('/').replace('_', ' ')
            CityWeather(name?.takeIf { it.isNotBlank() } ?: fromZone.ifBlank { "Мой регион" }, t, c)
        }
    }

@Composable
private fun WeatherCard(
    w: CityWeather?,
    fallbackName: String,
    tone: Int,
    modifier: Modifier,
    onClick: (String) -> Unit
) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    val (bg, fg) = accentTone(cs, tone)
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.93f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "wx"
    )
    Column(
        modifier.scale(scale).clip(RoundedCornerShape(24.dp)).background(bg)
            .clickable(
                interactionSource = src, indication = LocalIndication.current, enabled = w != null
            ) {
                haptics.tick()
                onClick(w?.name ?: fallbackName)
            }
            .padding(14.dp)
    ) {
        Crossfade(targetState = w, animationSpec = tween(500), label = "wxc") { cur ->
            Column {
                Box(
                    Modifier.size(46.dp).clip(uiShape(tone)).background(fg.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    if (cur == null) {
                        CircularProgressIndicator(Modifier.size(22.dp), color = fg, strokeWidth = 2.5.dp)
                    } else if (cur.temp == Int.MIN_VALUE) {
                        Icon(Icons.Rounded.CloudOff, "Нет данных", tint = fg, modifier = Modifier.size(26.dp))
                    } else {
                        Icon(weatherIcon(cur.code), null, tint = fg, modifier = Modifier.size(26.dp))
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    if (cur == null || cur.temp == Int.MIN_VALUE) "–" else "${cur.temp}°",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold, color = fg
                )
            }
        }
        Text(
            w?.name ?: fallbackName, style = MaterialTheme.typography.labelMedium,
            color = fg.copy(alpha = 0.8f), maxLines = 1, overflow = TextOverflow.Ellipsis
        )
    }
}

/* ───────────────────── Выбор цвета и первая настройка ───────────────────── */

@Composable
private fun AccentSwatch(a: Accent, selected: Int, size: Dp, onSelect: (Int) -> Unit) {
    Swatch(
        a.color ?: hsl(a.hue.toFloat(), 0.60f, 0.46f), a.shape, selected == a.hue, size,
        outline = a.color != null
    ) { onSelect(a.hue) }
}

@Composable
private fun AccentGrid(selected: Int, onSelect: (Int) -> Unit) {
    val ctx = LocalContext.current
    val dark = LocalDark.current
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var showCustom by remember { mutableStateOf(false) }
    val isCustom = selected >= CUSTOM_BASE
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        ACCENTS.take(6).chunked(3).forEachIndexed { r, rowItems ->
            if (r > 0) Spacer(Modifier.height(22.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(26.dp)) {
                rowItems.forEach { a -> AccentSwatch(a, selected, 76.dp, onSelect) }
            }
        }
        Spacer(Modifier.height(22.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(26.dp)) {
            ACCENTS.drop(6).forEach { a -> AccentSwatch(a, selected, 76.dp, onSelect) }
            Swatch(
                color = if (isCustom) Color(0xFF000000.toInt() or (selected - CUSTOM_BASE)) else Color.Gray,
                shapeIndex = 2, selected = isCustom, size = 76.dp,
                brush = if (isCustom) null else Brush.sweepGradient(
                    listOf(
                        Color(0xFFE53935), Color(0xFFFDD835), Color(0xFF43A047), Color(0xFF00ACC1),
                        Color(0xFF3949AB), Color(0xFF8E24AA), Color(0xFFE53935)
                    )
                ),
                icon = if (isCustom) null else Icons.Rounded.Palette
            ) { showCustom = true }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Spacer(Modifier.height(26.dp))
            val dyn = if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
            val sel = selected == -1
            val bg by animateColorAsState(
                if (sel) cs.primaryContainer else cs.surfaceContainerHigh, tween(250), label = "dynbg"
            )
            Row(
                Modifier.clip(CircleShape).background(bg)
                    .clickable { haptics.tick(); onSelect(-1) }
                    .padding(start = 8.dp, end = 22.dp, top = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Swatch(dyn.primary, 6, sel, 44.dp) { onSelect(-1) }
                Spacer(Modifier.width(12.dp))
                Text(
                    "Цвета из обоев", style = MaterialTheme.typography.labelLarge,
                    color = if (sel) cs.onPrimaryContainer else cs.onSurface
                )
            }
        }
        Spacer(Modifier.height(24.dp))
        PalettePicker()
        Spacer(Modifier.height(14.dp))
        ThemeModePicker()
    }
    if (showCustom) {
        CustomColorDialog(
            initial = if (isCustom) selected - CUSTOM_BASE else null,
            onDismiss = { showCustom = false }
        ) { rgb ->
            onSelect(CUSTOM_BASE + rgb)
            showCustom = false
        }
    }
}

@Composable
private fun CustomColorDialog(initial: Int?, onDismiss: () -> Unit, onApply: (Int) -> Unit) {
    val start = remember {
        FloatArray(3).also { android.graphics.Color.colorToHSV(0xFF000000.toInt() or (initial ?: 0x6750A4), it) }
    }
    var h by remember { mutableFloatStateOf(start[0]) }
    var sat by remember { mutableFloatStateOf(start[1]) }
    var v by remember { mutableFloatStateOf(start[2]) }
    val argb = android.graphics.Color.HSVToColor(floatArrayOf(h, sat, v))
    val color = Color(argb)
    val hex = String.format("#%06X", argb and 0xFFFFFF)
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        title = { Text("Свой цвет") },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(88.dp).clip(pixelShape(0)).background(color))
                Spacer(Modifier.height(8.dp))
                Text(hex, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Оттенок", style = MaterialTheme.typography.labelMedium, modifier = Modifier.fillMaxWidth())
                Slider(
                    value = h, onValueChange = { h = it }, valueRange = 0f..360f,
                    colors = SliderDefaults.colors(thumbColor = color, activeTrackColor = color)
                )
                Text("Насыщенность", style = MaterialTheme.typography.labelMedium, modifier = Modifier.fillMaxWidth())
                Slider(
                    value = sat, onValueChange = { sat = it }, valueRange = 0f..1f,
                    colors = SliderDefaults.colors(thumbColor = color, activeTrackColor = color)
                )
                Text("Яркость", style = MaterialTheme.typography.labelMedium, modifier = Modifier.fillMaxWidth())
                Slider(
                    value = v, onValueChange = { v = it }, valueRange = 0.15f..1f,
                    colors = SliderDefaults.colors(thumbColor = color, activeTrackColor = color)
                )
            }
        },
        confirmButton = { TextButton(onClick = { onApply(argb and 0xFFFFFF) }) { Text("Применить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}

@Composable
private fun PalettePicker() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val options = listOf(
        Triple(true, "Разноцветная", Icons.Rounded.Palette),
        Triple(false, "Однотонная", Icons.Rounded.Circle)
    )
    Row(Modifier.clip(CircleShape).background(cs.surfaceContainerHigh).padding(4.dp)) {
        options.forEach { (m, label, icon) ->
            val sel = PaletteSettings.multi == m
            val bg by animateColorAsState(
                if (sel) cs.primaryContainer else Color.Transparent, tween(250), label = "pmbg"
            )
            val fg by animateColorAsState(
                if (sel) cs.onPrimaryContainer else cs.onSurfaceVariant, tween(250), label = "pmfg"
            )
            Row(
                Modifier.clip(CircleShape).background(bg)
                    .clickable { haptics.tick(); PaletteSettings.choose(m) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, null, tint = fg, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(label, color = fg, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

/** Круглая кнопка обновления: форма и цвет берутся из акцента, форма «расцветает» по мере оттягивания. */
@Composable
private fun PullIndicator(pullPx: Float, threshold: Float, spinning: Boolean, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val dark = LocalDark.current
    val p = (pullPx / threshold).coerceIn(0f, 1.2f)
    val full = minOf(p, 1f)
    val bg = if (dark) cs.primaryContainer else cs.onPrimaryContainer
    val fg = if (dark) cs.onPrimaryContainer else cs.primaryContainer
    val spin by rememberInfiniteTransition(label = "pspin").animateFloat(
        0f, 360f, infiniteRepeatable(tween(900, easing = LinearEasing)), label = "pspinv"
    )
    val size = 48.dp
    val shape = uiShape(0, 1f - full)
    Box(
        modifier
            .offset { IntOffset(0, pullPx.roundToInt() - size.roundToPx()) }
            .size(size)
            .graphicsLayer {
                val s = 0.4f + 0.6f * full
                scaleX = s
                scaleY = s
                alpha = minOf(1f, p * 1.5f)
            }
            .shadow(6.dp, shape)
            .background(bg, shape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Rounded.Refresh, "Обновить", tint = fg,
            modifier = Modifier.size(26.dp).graphicsLayer { rotationZ = if (spinning) spin else full * 270f }
        )
    }
}

@Composable
private fun ThemeModePicker() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val options = listOf(
        Triple(0, "Авто", Icons.Rounded.BrightnessAuto),
        Triple(1, "Светлая", Icons.Rounded.LightMode),
        Triple(2, "Тёмная", Icons.Rounded.DarkMode)
    )
    Row(Modifier.clip(CircleShape).background(cs.surfaceContainerHigh).padding(4.dp)) {
        options.forEach { (m, label, icon) ->
            val sel = ThemeSettings.mode == m
            val bg by animateColorAsState(
                if (sel) cs.primaryContainer else Color.Transparent, tween(250), label = "tmbg"
            )
            val fg by animateColorAsState(
                if (sel) cs.onPrimaryContainer else cs.onSurfaceVariant, tween(250), label = "tmfg"
            )
            Row(
                Modifier.clip(CircleShape).background(bg)
                    .clickable { haptics.tick(); ThemeSettings.choose(m) }
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, null, tint = fg, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(label, color = fg, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun Swatch(
    color: Color,
    shapeIndex: Int,
    selected: Boolean,
    size: Dp,
    brush: Brush? = null,
    icon: ImageVector? = null,
    outline: Boolean = false,
    onClick: () -> Unit
) {
    val haptics = LocalHaptics.current
    val calm by animateFloatAsState(
        if (selected) 1f else 0f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "calm"
    )
    val grow by animateFloatAsState(
        if (selected) 1.08f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "grow"
    )
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val press by animateFloatAsState(
        if (pressed) 0.9f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "swp"
    )
    val mark = if (brush == null && color.luminance() > 0.7f) Color.Black else Color.White
    Box(
        Modifier.size(size).scale(grow * press)
            .then(
                if (outline) Modifier.border(1.5.dp, Color.Gray.copy(alpha = 0.6f), pixelShape(shapeIndex, calm))
                else Modifier
            )
            .clip(pixelShape(shapeIndex, calm))
            .then(if (brush != null) Modifier.background(brush) else Modifier.background(color))
            .clickable(interactionSource = src, indication = null) { haptics.tick(); onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (icon != null && !selected) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(size * 0.4f))
        }
        Vis(
            visible = selected,
            enter = scaleIn(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            Icon(Icons.Rounded.Check, null, tint = mark, modifier = Modifier.size(size * 0.45f))
        }
    }
}

private fun geoOpenMeteo(q: String): Triple<String, Double, Double>? {
    val txt = httpGet(
        "https://geocoding-api.open-meteo.com/v1/search?name=" + Uri.encode(q) + "&count=1&language=ru&format=json"
    )
    val r = JSONObject(txt).optJSONArray("results")?.getJSONObject(0) ?: return null
    return Triple(r.getString("name"), r.getDouble("latitude"), r.getDouble("longitude"))
}

private fun geoNominatim(q: String): Triple<String, Double, Double>? {
    val txt = httpGet(
        "https://nominatim.openstreetmap.org/search?format=json&limit=1&accept-language=ru&q=" + Uri.encode(q),
        ua = "Sivo/1.0 (Android browser)"
    )
    val arr = JSONArray(txt)
    if (arr.length() == 0) return null
    val o = arr.getJSONObject(0)
    val name = o.optString("name").ifBlank { o.optString("display_name").substringBefore(",") }
    return Triple(name, o.getString("lat").toDouble(), o.getString("lon").toDouble())
}

private suspend fun geocodeCity(query: String): Triple<String, Double, Double>? =
    raceFirst(9000L, listOf({ geoOpenMeteo(query) }, { geoNominatim(query) }), stagger = 600L)

@Composable
private fun Onboarding(
    accent: Int,
    onAccent: (Int) -> Unit,
    onDone: (Triple<String, Double, Double>?) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    var step by remember { mutableIntStateOf(0) }
    var city by remember { mutableStateOf<Triple<String, Double, Double>?>(null) }
    BackHandler(enabled = step > 0) { step-- }

    Box(
        Modifier.fillMaxSize().background(cs.surface)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
    ) {
        OnboardingBackdrop(step)
        AnimatedContent(
            targetState = step,
            transitionSpec = {
                val d = if (targetState > initialState) 1 else -1
                (fadeIn(tween(380, delayMillis = 80)) +
                    slideInHorizontally(spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessLow)) { d * it / 3 } +
                    scaleIn(initialScale = 0.94f, animationSpec = tween(420))) togetherWith
                    (fadeOut(tween(200)) +
                        slideOutHorizontally(tween(380)) { -d * it / 3 } +
                        scaleOut(targetScale = 0.94f, animationSpec = tween(300)))
            },
            label = "onboarding"
        ) { st ->
            when (st) {
                0 -> WelcomeStep(onNext = { step = 1 })
                1 -> RegionStep(onNext = { c -> city = c; step = 2 })
                2 -> WeatherStep(onNext = { step = 3 })
                3 -> AiStep(onNext = { step = 4 })
                4 -> SecurityStep(onNext = { step = 5 })
                else -> ColorStep(accent, onAccent, onDone = { onDone(city) })
            }
        }
        Vis(
            visible = step > 0,
            modifier = Modifier.align(Alignment.TopCenter).statusBarsPadding().padding(top = 14.dp),
            enter = fadeIn(tween(300)) + slideInVertically { -it },
            exit = fadeOut(tween(200))
        ) { StepDots(step, 6) }
    }
}

@Composable
private fun StepIcon(icon: ImageVector, shape: Int) {
    val cs = MaterialTheme.colorScheme
    val t = rememberInfiniteTransition(label = "si")
    val rot by t.animateFloat(0f, 360f, infiniteRepeatable(tween(30000, easing = LinearEasing)), label = "sir")
    val bob by t.animateFloat(
        -4f, 4f, infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "sib"
    )
    Box(Modifier.size(96.dp).graphicsLayer { translationY = bob.dp.toPx() }, contentAlignment = Alignment.Center) {
        Box(Modifier.matchParentSize().graphicsLayer { rotationZ = rot }.clip(uiShape(shape)).background(cs.primaryContainer))
        Icon(icon, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(42.dp))
    }
}

@Composable
private fun SkipText(onClick: () -> Unit) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    Text(
        "Пропустить", style = MaterialTheme.typography.labelLarge,
        color = cs.onSurface.copy(alpha = 0.28f),
        modifier = Modifier.clip(CircleShape).clickable { haptics.tick(); onClick() }
            .padding(horizontal = 24.dp, vertical = 14.dp)
    )
}

@Composable
private fun RegionStep(onNext: (Triple<String, Double, Double>?) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val scope = rememberCoroutineScope()
    val focus = LocalFocusManager.current
    val haptics = LocalHaptics.current
    var field by remember { mutableStateOf(TextFieldValue("")) }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf(false) }

    fun submit() {
        val q = field.text.trim()
        if (q.isEmpty() || busy) return
        focus.clearFocus()
        busy = true
        error = false
        scope.launch {
            val r = geocodeCity(q)
            busy = false
            if (r == null) {
                error = true
                haptics.reject()
            } else {
                haptics.confirm()
                onNext(r)
            }
        }
    }

    Column(
        Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().imePadding()
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Reveal(0) { StepIcon(Icons.Rounded.Place, 0) }
        Spacer(Modifier.height(22.dp))
        Reveal(80) {
            Text(
                "Какой у вас регион?", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))
        Reveal(160) {
            Text(
                "Покажем погоду для вашего города", style = MaterialTheme.typography.bodyLarge,
                color = cs.onSurfaceVariant, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(28.dp))
        Reveal(240, Modifier.fillMaxWidth()) {
            AddressField(
                value = field,
                onValueChange = { field = it; error = false },
                onGo = { submit() },
                placeholder = "Например, Казань",
                modifier = Modifier.fillMaxWidth().shadow(6.dp, CircleShape),
                leading = { Icon(Icons.Rounded.Search, null, tint = cs.primary) }
            )
        }
        Vis(visible = error) {
            Text(
                "Не нашли такой город. Попробуйте иначе.",
                style = MaterialTheme.typography.bodyMedium, color = cs.error,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
        Spacer(Modifier.height(16.dp))
        Reveal(320, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.tick(); submit() },
                enabled = field.text.isNotBlank() && !busy,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                if (busy) CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.5.dp)
                else Text("Продолжить", style = MaterialTheme.typography.titleMedium)
            }
        }
        Spacer(Modifier.weight(1.3f))
        SkipText { onNext(null) }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ColorStep(accent: Int, onAccent: (Int) -> Unit, onDone: () -> Unit) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    BoxWithConstraints(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
            .padding(horizontal = 28.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Reveal(0) { StepIcon(Icons.Rounded.Palette, 1) }
        Spacer(Modifier.height(22.dp))
        Reveal(80) {
            Text(
                "Выберите цвет", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))
        Reveal(160) {
            Text(
                "Приложение подстроится под него сразу", style = MaterialTheme.typography.bodyLarge,
                color = cs.onSurfaceVariant, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(32.dp))
        Reveal(240, Modifier.fillMaxWidth()) { AccentGrid(accent, onAccent) }
        Spacer(Modifier.height(32.dp))
        Reveal(320, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.confirm(); onDone() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Готово", style = MaterialTheme.typography.titleMedium)
            }
        }
        Spacer(Modifier.height(20.dp))
        SkipText(onDone)
        Spacer(Modifier.height(8.dp))
    }
    }
}

/* ───────────────────────────── Вибрация ───────────────────────────── */

private class Haptics(ctx: Context?, initial: Boolean) {
    var enabled by mutableStateOf(initial)

    @Suppress("DEPRECATION")
    private val vib: Vibrator? = ctx?.let {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            (it.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
        } else {
            it.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }

    private fun play(effect: Int, fallbackMs: Long) {
        if (!enabled) return
        val v = vib ?: return
        if (!v.hasVibrator()) return
        runCatching {
            v.vibrate(
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) VibrationEffect.createPredefined(effect)
                else VibrationEffect.createOneShot(fallbackMs, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        }
    }

    /** Лёгкий «тик» для обычных нажатий. */
    fun tick() = play(VibrationEffect.EFFECT_TICK, 12)

    /** Подтверждение: «Продолжить», «Готово», включение вибрации. */
    fun confirm() = play(VibrationEffect.EFFECT_CLICK, 25)

    /** Отказ: например, город не найден. */
    fun reject() = play(VibrationEffect.EFFECT_DOUBLE_CLICK, 40)
}

private val LocalHaptics = staticCompositionLocalOf { Haptics(null, false) }

/* ───────────────────────────── История ───────────────────────────── */

private fun formatTime(t: Long): String =
    SimpleDateFormat("d MMM, HH:mm", Locale.getDefault()).format(Date(t))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HistorySheet(onDismiss: () -> Unit, onOpen: (String) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var page by remember { mutableIntStateOf(0) }
    val isSearch = page == 1
    val list = (if (isSearch) HistoryStore.searches else HistoryStore.visits).toList().take(100)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "История", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                )
                TextButton(
                    onClick = { haptics.confirm(); HistoryStore.clear(isSearch) },
                    enabled = list.isNotEmpty()
                ) { Text("Очистить") }
            }
            Spacer(Modifier.height(6.dp))
            Row(Modifier.fillMaxWidth().clip(CircleShape).background(cs.surfaceContainerHigh).padding(4.dp)) {
                listOf("Сайты", "Поиск").forEachIndexed { i, label ->
                    val sel = page == i
                    val bg by animateColorAsState(
                        if (sel) cs.secondaryContainer else Color.Transparent, tween(250), label = "seg"
                    )
                    val fg by animateColorAsState(
                        if (sel) cs.onSecondaryContainer else cs.onSurfaceVariant, tween(250), label = "segfg"
                    )
                    Box(
                        Modifier.weight(1f).clip(CircleShape).background(bg)
                            .clickable { haptics.tick(); page = i }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) { Text(label, color = fg, style = MaterialTheme.typography.labelLarge) }
                }
            }
            Spacer(Modifier.height(8.dp))
            if (list.isEmpty()) {
                Box(Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                    Text(
                        if (isSearch) "Поисковых запросов пока нет" else "Посещённых сайтов пока нет",
                        color = cs.onSurfaceVariant
                    )
                }
            } else {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    list.forEach { h ->
                        HistoryRow(
                            item = h, isSearch = isSearch,
                            onClick = { onOpen(if (isSearch) h.title else h.url) },
                            onDelete = { HistoryStore.remove(h, isSearch) }
                        )
                    }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun HistoryRow(item: HistoryItem, isSearch: Boolean, onClick: () -> Unit, onDelete: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .clickable { haptics.tick(); onClick() }
            .padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).clip(CircleShape).background(cs.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                if (isSearch) Icons.Rounded.Search else Icons.Rounded.Public, null,
                tint = cs.onSecondaryContainer, modifier = Modifier.size(22.dp)
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                item.title.ifBlank { hostOf(item.url) }, maxLines = 1, overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                if (isSearch) formatTime(item.time) else hostOf(item.url) + " · " + formatTime(item.time),
                maxLines = 1, overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
            )
        }
        IconButton(onClick = { haptics.tick(); onDelete() }) {
            Icon(Icons.Rounded.Close, "Удалить", tint = cs.onSurfaceVariant)
        }
    }
}

/* ───────────────────────────── Загрузки ───────────────────────────── */

private data class DownloadItem(
    val id: Long, val name: String, val mime: String, val time: Long, val status: Int, val size: Long
)

/** status: 0 идёт · 1 готово · 2 ошибка. Список хранится на устройстве. */
private object DownloadStore {
    private var prefs: SharedPreferences? = null
    val items = mutableStateListOf<DownloadItem>()
    var bannerId by mutableLongStateOf(-1L)
    var bannerState by mutableIntStateOf(0)
    var bannerVisible by mutableStateOf(false)
    var touch by mutableIntStateOf(0)
    var progress by mutableFloatStateOf(-1f)

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        runCatching {
            val arr = JSONArray(p.getString("downloads", "[]"))
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                items.add(
                    DownloadItem(
                        o.getLong("i"), o.getString("n"), o.getString("m"),
                        o.getLong("t"), o.getInt("s"), o.getLong("z")
                    )
                )
            }
        }
        Dl.init(p)
        // загрузки, прерванные закрытием браузера, становятся «на паузе» и умеют докачиваться
        for (i in items.indices) {
            if (items[i].id < 0 && items[i].status == 0) items[i] = items[i].copy(status = 3)
        }
    }

    fun setStatus(id: Long, status: Int, total: Long) {
        val idx = items.indexOfFirst { it.id == id }
        if (idx < 0) return
        val old = items[idx]
        items[idx] = old.copy(status = status, size = if (total > 0) total else old.size)
        if (id == bannerId) {
            if (status == 1) { bannerState = 2; bannerVisible = true }
            if (status == 2) { bannerState = 3; bannerVisible = true }
        }
        persist()
    }

    private fun persist() {
        val p = prefs ?: return
        val arr = JSONArray()
        items.forEach {
            arr.put(
                JSONObject().put("i", it.id).put("n", it.name).put("m", it.mime)
                    .put("t", it.time).put("s", it.status).put("z", it.size)
            )
        }
        p.edit().putString("downloads", arr.toString()).apply()
    }

    fun start(id: Long, name: String, mime: String, size: Long) {
        items.add(0, DownloadItem(id, name, mime, System.currentTimeMillis(), 0, size))
        while (items.size > 200) items.removeAt(items.lastIndex)
        bannerId = id
        bannerState = 1
        bannerVisible = true
        progress = -1f
        persist()
    }

    fun remove(item: DownloadItem) {
        items.remove(item)
        persist()
    }

    /** Отменяет загрузку или удаляет скачанный файл и убирает запись из списка. */
    fun delete(ctx: Context, item: DownloadItem, message: String) {
        if (item.id < 0) {
            Dl.cancel(ctx, item.id)
        } else {
            runCatching {
                (ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager).remove(item.id)
            }
        }
        if (item.id == bannerId) bannerVisible = false
        items.remove(item)
        persist()
        Toast.makeText(ctx, message, Toast.LENGTH_SHORT).show()
    }

    fun clear() {
        items.clear()
        persist()
    }

    suspend fun sync(dm: DownloadManager) {
        val ids = items.filter { it.status == 0 && it.id > 0 }.map { it.id }.toLongArray()
        if (ids.isEmpty()) return
        val rows = withContext(Dispatchers.IO) {
            val out = ArrayList<LongArray>()
            runCatching {
                dm.query(DownloadManager.Query().setFilterById(*ids))?.use { c ->
                    val iId = c.getColumnIndex(DownloadManager.COLUMN_ID)
                    val iSt = c.getColumnIndex(DownloadManager.COLUMN_STATUS)
                    val iGot = c.getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR)
                    val iTot = c.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES)
                    while (c.moveToNext()) {
                        out.add(longArrayOf(c.getLong(iId), c.getLong(iSt), c.getLong(iGot), c.getLong(iTot)))
                    }
                }
            }
            out
        }
        var changed = false
        ids.forEach { id ->
            val idx = items.indexOfFirst { it.id == id }
            if (idx < 0) return@forEach
            val row = rows.firstOrNull { it[0] == id }
            val old = items[idx]
            val status = when {
                row == null -> 2
                row[1] == DownloadManager.STATUS_SUCCESSFUL.toLong() -> 1
                row[1] == DownloadManager.STATUS_FAILED.toLong() -> 2
                else -> 0
            }
            val total = if (row != null && row[3] > 0) row[3] else old.size
            if (id == bannerId) {
                progress = if (row != null && row[3] > 0) {
                    (row[2].toFloat() / row[3].toFloat()).coerceIn(0f, 1f)
                } else -1f
                if (status == 1) { bannerState = 2; bannerVisible = true }
                if (status == 2) { bannerState = 3; bannerVisible = true }
            }
            if (status != old.status || total != old.size) {
                items[idx] = old.copy(status = status, size = total)
                changed = true
            }
        }
        if (changed) persist()
    }
}

/** Открыть скачанный файл: система сама предлагает, в каком приложении. */
private fun openDownload(ctx: Context, item: DownloadItem) {
    val dm = ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
    val uri = if (item.id < 0) Dl.uriOf(item.id) else runCatching { dm.getUriForDownloadedFile(item.id) }.getOrNull()
    if (uri == null) {
        Toast.makeText(ctx, "Файл не найден. Возможно, его удалили", Toast.LENGTH_SHORT).show()
        return
    }
    val mime = (if (item.id < 0) null else runCatching { dm.getMimeTypeForDownloadedFile(item.id) }.getOrNull())
        ?: item.mime.ifBlank { "*/*" }
    val view = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(uri, mime)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    runCatching { ctx.startActivity(Intent.createChooser(view, "Открыть в приложении")) }
        .onFailure { Toast.makeText(ctx, "Нет приложения для этого файла", Toast.LENGTH_SHORT).show() }
}

private fun fileIcon(name: String, mime: String): ImageVector {
    val n = name.lowercase()
    return when {
        mime.startsWith("image/") -> Icons.Rounded.RImage
        mime.startsWith("video/") -> Icons.Rounded.Movie
        mime.startsWith("audio/") -> Icons.Rounded.AudioFile
        mime == "application/pdf" || n.endsWith(".pdf") -> Icons.Rounded.PictureAsPdf
        n.endsWith(".zip") || n.endsWith(".rar") || n.endsWith(".7z") || n.endsWith(".gz") || n.endsWith(".tar") ->
            Icons.Rounded.FolderZip
        n.endsWith(".apk") -> Icons.Rounded.Android
        else -> Icons.Rounded.Description
    }
}

@Composable
private fun DownloadBanner(onDetails: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val state = DownloadStore.bannerState.coerceAtLeast(1)
    val name = DownloadStore.items.firstOrNull { it.id == DownloadStore.bannerId }?.name.orEmpty()

    Surface(
        shape = RoundedCornerShape(28.dp),
        color = cs.primary,
        contentColor = cs.onPrimary,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth().pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val e = awaitPointerEvent(PointerEventPass.Initial)
                    if (e.changes.any { it.pressed }) DownloadStore.touch++
                }
            }
        }
    ) {
        Column {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(46.dp).clip(uiShape(2)).background(cs.onPrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedContent(
                        targetState = state,
                        transitionSpec = {
                            (fadeIn(tween(200)) + scaleIn(initialScale = 0.5f)) togetherWith
                                (fadeOut(tween(120)) + scaleOut(targetScale = 0.5f))
                        },
                        label = "dlicon"
                    ) { st ->
                        when (st) {
                            1 -> CircularProgressIndicator(
                                Modifier.size(22.dp), color = cs.onPrimary, strokeWidth = 2.5.dp
                            )
                            2 -> Icon(Icons.Rounded.Check, null, tint = cs.onPrimary)
                            else -> Icon(Icons.Rounded.ErrorOutline, null, tint = cs.onPrimary)
                        }
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        when (state) {
                            1 -> "Файл загружается"
                            2 -> "Файл загружен"
                            else -> "Не удалось скачать"
                        },
                        style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold,
                        color = cs.onPrimary
                    )
                    Text(
                        name, style = MaterialTheme.typography.bodySmall, maxLines = 1,
                        overflow = TextOverflow.Ellipsis, color = cs.onPrimary.copy(alpha = 0.8f)
                    )
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { haptics.tick(); onDetails() },
                    colors = ButtonDefaults.buttonColors(containerColor = cs.onPrimary, contentColor = cs.primary),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.height(40.dp)
                ) { Text("Подробнее") }
            }
            if (state == 1) {
                val pr = DownloadStore.progress
                val bar = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, bottom = 12.dp)
                    .height(3.dp).clip(CircleShape)
                if (pr >= 0f) {
                    LinearProgressIndicator(
                        progress = { pr }, modifier = bar,
                        color = cs.onPrimary, trackColor = cs.onPrimary.copy(alpha = 0.25f)
                    )
                } else {
                    LinearProgressIndicator(
                        modifier = bar, color = cs.onPrimary, trackColor = cs.onPrimary.copy(alpha = 0.25f)
                    )
                }
            }
        }
    }
}

private fun shareDownload(ctx: Context, item: DownloadItem) {
    val dm = ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
    val uri = if (item.id < 0) Dl.uriOf(item.id) else runCatching { dm.getUriForDownloadedFile(item.id) }.getOrNull()
    if (uri == null) {
        Toast.makeText(ctx, "Файл не найден. Возможно, его удалили", Toast.LENGTH_SHORT).show()
        return
    }
    val mime = (if (item.id < 0) null else runCatching { dm.getMimeTypeForDownloadedFile(item.id) }.getOrNull())
        ?: item.mime.ifBlank { "*/*" }
    val send = Intent(Intent.ACTION_SEND).apply {
        type = mime
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    runCatching { ctx.startActivity(Intent.createChooser(send, "Поделиться файлом")) }
        .onFailure { Toast.makeText(ctx, "Не удалось поделиться", Toast.LENGTH_SHORT).show() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DownloadsSheet(onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val list = DownloadStore.items.toList().take(100)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Загрузки", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                )
                TextButton(
                    onClick = { haptics.confirm(); DownloadStore.clear() },
                    enabled = list.isNotEmpty()
                ) { Text("Очистить список") }
            }
            Spacer(Modifier.height(8.dp))
            if (list.isEmpty()) {
                Box(Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                    Text("Скачанных файлов пока нет", color = cs.onSurfaceVariant)
                }
            } else {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    list.forEach { d -> DownloadRow(d) }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun DownloadRow(d: DownloadItem) {
    val cs = MaterialTheme.colorScheme
    val ctx = LocalContext.current
    val haptics = LocalHaptics.current
    val shape = (d.name.hashCode() and 0x7fffffff) % 6
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .clickable {
                haptics.tick()
                when (d.status) {
                    1 -> openDownload(ctx, d)
                    0 -> Toast.makeText(ctx, "Файл ещё загружается", Toast.LENGTH_SHORT).show()
                    3 -> Toast.makeText(ctx, "Загрузка на паузе. Нажмите ▶, чтобы продолжить", Toast.LENGTH_SHORT).show()
                    else -> Toast.makeText(ctx, "Этот файл не скачался", Toast.LENGTH_SHORT).show()
                }
            }
            .padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(48.dp).clip(uiShape(shape)).background(cs.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(fileIcon(d.name, d.mime), null, tint = cs.onSecondaryContainer, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(d.name, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyLarge)
            val got = Dl.got[d.id] ?: 0L
            val pct = if (d.size > 0 && got > 0) " · " + (got * 100 / d.size) + "%" else ""
            Text(
                when (d.status) {
                    0 -> if (d.id < 0) "Загружается" + pct + (Dl.speed[d.id]?.let { String.format(Locale.US, " · %.1f МБ/с", it) } ?: "") else "Загружается…"
                    3 -> "Приостановлено" + pct
                    1 -> (if (d.size > 0) Formatter.formatShortFileSize(ctx, d.size) + " · " else "") +
                        formatTime(d.time)
                    else -> "Не удалось скачать"
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (d.status == 2) cs.error else cs.onSurfaceVariant
            )
            if (d.status == 0 || d.status == 3) {
                val gotB = Dl.got[d.id]
                val bar = Modifier.fillMaxWidth().padding(top = 6.dp).height(3.dp).clip(CircleShape)
                if (d.id < 0 && d.size > 0 && gotB != null) {
                    LinearProgressIndicator(progress = { (gotB.toFloat() / d.size.toFloat()).coerceIn(0f, 1f) }, modifier = bar)
                } else if (d.status == 0) {
                    LinearProgressIndicator(bar)
                }
            }
        }
        if (d.status == 0 || d.status == 3) {
            if (d.id < 0) {
                IconButton(onClick = {
                    haptics.tick()
                    if (d.status == 0) Dl.pause(d.id) else Dl.resume(ctx, d.id)
                }) {
                    Icon(
                        if (d.status == 0) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        if (d.status == 0) "Пауза" else "Продолжить", tint = cs.primary
                    )
                }
            }
            IconButton(onClick = {
                haptics.confirm()
                DownloadStore.delete(ctx, d, "Загрузка отменена, файл удалён")
            }) {
                Icon(Icons.Rounded.Close, "Отменить загрузку", tint = cs.onSurfaceVariant)
            }
        } else {
            var menu by remember { mutableStateOf(false) }
            Box {
                IconButton(onClick = { haptics.tick(); menu = true }) {
                    Icon(Icons.Rounded.MoreVert, "Ещё", tint = cs.onSurfaceVariant)
                }
                PopupMenu(visible = menu, onDismiss = { menu = false }, anchored = true) {
                    PopupRow(0, "Поделиться", enabled = d.status == 1) {
                        menu = false
                        shareDownload(ctx, d)
                    }
                    PopupRow(1, "Удалить и убрать из загрузок") {
                        menu = false
                        DownloadStore.delete(ctx, d, "Файл удалён")
                    }
                }
            }
        }
    }
}

/* ───────────────────── Меню «три точки» в стиле Chrome ───────────────────── */

/** Позиция под кнопкой (или над ней, если не помещается), прижато к правому краю кнопки. */
private class BelowAnchorProvider(private val gapPx: Int) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect, windowSize: IntSize, layoutDirection: LayoutDirection, popupContentSize: IntSize
    ): IntOffset {
        val x = (anchorBounds.right - popupContentSize.width).coerceIn(0, maxOf(0, windowSize.width - popupContentSize.width))
        var y = anchorBounds.bottom + gapPx
        if (y + popupContentSize.height > windowSize.height) {
            y = (anchorBounds.top - popupContentSize.height - gapPx).coerceAtLeast(0)
        }
        return IntOffset(x, y)
    }
}

@Composable
private fun PopupMenu(
    visible: Boolean,
    onDismiss: () -> Unit,
    anchored: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val state = remember { MutableTransitionState(false) }
    LaunchedEffect(visible) { state.targetState = visible }
    if (state.currentState || state.targetState) {
        val density = LocalDensity.current
        val maxH = minOf(640, LocalConfiguration.current.screenHeightDp - 96).dp
        val panel: @Composable () -> Unit = {
            AnimVis(
                visibleState = state,
                enter = fadeIn(tween(160)) + scaleIn(
                    animationSpec = spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow),
                    initialScale = 0.6f, transformOrigin = TransformOrigin(1f, 0f)
                ),
                exit = fadeOut(tween(120)) + scaleOut(
                    animationSpec = tween(140), targetScale = 0.8f, transformOrigin = TransformOrigin(1f, 0f)
                )
            ) {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = cs.surfaceContainer,
                    tonalElevation = 6.dp,
                    modifier = Modifier.widthIn(min = if (anchored) 260.dp else 280.dp, max = 320.dp)
                        .heightIn(max = maxH)
                ) {
                    Column(Modifier.verticalScroll(rememberScrollState()).padding(vertical = 10.dp), content = content)
                }
            }
        }
        if (anchored) {
            val provider = remember(density) { BelowAnchorProvider(with(density) { 4.dp.roundToPx() }) }
            Popup(
                popupPositionProvider = provider,
                onDismissRequest = onDismiss,
                properties = PopupProperties(focusable = true)
            ) { panel() }
        } else {
            val top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
            val offset = with(density) { IntOffset((-12).dp.roundToPx(), (top + 6.dp).roundToPx()) }
            Popup(
                alignment = Alignment.TopEnd,
                offset = offset,
                onDismissRequest = onDismiss,
                properties = PopupProperties(focusable = true)
            ) { panel() }
        }
    }
}

/** Появление без изменения размеров: плавно проявляется и чуть поднимается. */
@Composable
private fun Stagger(delayMs: Long, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(delayMs); shown = true }
    val a by animateFloatAsState(if (shown) 1f else 0f, tween(280), label = "stagger")
    Box(modifier.graphicsLayer { alpha = a; translationY = (1f - a) * 28f }) { content() }
}

@Composable
private fun PopupRow(
    index: Int,
    title: String,
    enabled: Boolean = true,
    checked: Boolean? = null,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Stagger(index * 16L, Modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().height(52.dp)
                .clickable(enabled = enabled) { haptics.tick(); onClick() }
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                title, style = MaterialTheme.typography.bodyLarge,
                color = if (enabled) cs.onSurface else cs.onSurface.copy(alpha = 0.38f),
                modifier = Modifier.weight(1f)
            )
            if (checked != null) Checkbox(checked = checked, onCheckedChange = null)
        }
    }
}

@Composable
private fun MenuCircle(icon: ImageVector, desc: String, enabled: Boolean = true, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.86f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "mc"
    )
    Box(
        Modifier.size(56.dp).scale(scale).clip(CircleShape)
            .background(cs.surfaceContainerHighest.copy(alpha = if (enabled) 1f else 0.5f))
            .clickable(enabled = enabled, interactionSource = src, indication = LocalIndication.current) {
                haptics.tick()
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, desc, tint = if (enabled) cs.onSurface else cs.onSurface.copy(alpha = 0.32f))
    }
}

/* ───────────────────────── Сетка меню (≡ внизу справа) ───────────────────────── */

private class GridEntry(val icon: ImageVector, val label: String, val on: Boolean? = null)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun MenuGridSheet(onDismiss: () -> Unit, onPick: (Int) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val entries = listOf(
        GridEntry(Icons.Outlined.OAddBox, "Новая\nвкладка"),
        GridEntry(Icons.Outlined.OVisibilityOff, "Инкогнито\nвкладка"),
        GridEntry(Icons.Outlined.OKey, "Пароли"),
        GridEntry(Icons.Outlined.OWallet, "Кошелёк\nи карты"),
        GridEntry(Icons.Outlined.OFileDownload, "Загрузки"),
        GridEntry(Icons.Outlined.OBookmarks, "Закладки"),
        GridEntry(Icons.Outlined.OHistory, "История"),
        GridEntry(Icons.Outlined.OSettings, "Настройки")
    )
    val tools = listOf(
        Triple(Icons.Rounded.Shield, "Приватность", 8),
        Triple(Icons.Rounded.Visibility, "Как вас видят", 9),
        Triple(Icons.Rounded.Person, "Гость", 12),
        Triple(Icons.Rounded.AddHome, "Ярлык", 13),
        Triple(Icons.Rounded.Link, "Чистка ссылок", 10),
        Triple(Icons.Rounded.GppMaybe, "Антифишинг", 11)
    )
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
            Stagger(0L, Modifier.fillMaxWidth()) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 8.dp, end = 4.dp, bottom = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val hour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
                    val date = remember {
                        SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date())
                            .replaceFirstChar { it.uppercase() }
                    }
                    Column(Modifier.weight(1f)) {
                        Text(
                            when (hour) {
                                in 5..11 -> "Доброе утро"
                                in 12..17 -> "Добрый день"
                                in 18..22 -> "Добрый вечер"
                                else -> "Доброй ночи"
                            },
                            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold
                        )
                        Text(date, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        VpnLink { onPick(101) }
                        Spacer(Modifier.height(6.dp))
                        SecurityChip { onPick(100) }
                    }
                }
            }
            Column(Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState())) {
                entries.chunked(4).forEachIndexed { r, rowEntries ->
                    Row(Modifier.fillMaxWidth()) {
                        rowEntries.forEachIndexed { c, e ->
                            val index = r * 4 + c
                            PopIn(80L + index * 45L, Modifier.weight(1f)) {
                                GridTile(e, index) { onPick(index) }
                            }
                        }
                        // пустые ячейки в последней строке, чтобы плитки не растягивались
                        repeat(4 - rowEntries.size) { Spacer(Modifier.weight(1f)) }
                    }
                    Spacer(Modifier.height(18.dp))
                }
                Text(
                    "Инструменты", style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp, bottom = 6.dp)
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tools.forEach { (icon, label, code) ->
                        val sel = when (code) {
                            10 -> Extras.cleanLinks
                            11 -> Extras.antiPhish
                            else -> false
                        }
                        FilterChip(
                            selected = sel, onClick = { onPick(code) }, label = { Text(label) },
                            leadingIcon = { Icon(icon, null, modifier = Modifier.size(18.dp)) }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            Spacer(Modifier.navigationBarsPadding().height(8.dp))
        }
    }
}

@Composable
private fun GridTile(e: GridEntry, index: Int, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.88f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "gt"
    )
    Column(
        Modifier.fillMaxWidth().scale(scale)
            .clickable(interactionSource = src, indication = null) { haptics.tick(); onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val turn by animateFloatAsState(
            if (pressed) 20f else 0f,
            spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessMediumLow), label = "gtr"
        )
        val (bg, fg) = when (index % 3) {
            0 -> cs.primaryContainer to cs.onPrimaryContainer
            1 -> cs.secondaryContainer to cs.onSecondaryContainer
            else -> cs.tertiaryContainer to cs.onTertiaryContainer
        }
        Box(Modifier.size(74.dp), contentAlignment = Alignment.Center) {
            Box(
                Modifier.matchParentSize().graphicsLayer { rotationZ = turn }.clip(uiShape(index))
                    .background(if (e.on == false) bg.copy(alpha = 0.45f) else bg)
            )
            Icon(
                e.icon, null, tint = if (e.on == false) fg.copy(alpha = 0.55f) else fg,
                modifier = Modifier.size(32.dp).graphicsLayer { rotationZ = -turn * 0.6f }
            )
            if (e.on == true) {
                Box(
                    Modifier.align(Alignment.TopEnd).size(22.dp).clip(CircleShape).background(cs.primary),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Check, null, tint = cs.onPrimary, modifier = Modifier.size(14.dp)) }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            e.label, style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center,
            color = cs.onSurface, maxLines = 2, minLines = 2
        )
    }
}

/* ───────────────────────────── Настройки ───────────────────────────── */

private fun accentName(accent: Int): String =
    ACCENTS.firstOrNull { it.hue == accent }?.name ?: when {
        accent == -1 -> "Цвета из обоев"
        accent >= CUSTOM_BASE -> "Свой цвет"
        else -> "Свой оттенок"
    }

@Composable
private fun SettingsScreen(accent: Int, onAccent: (Int) -> Unit, onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var page by remember { mutableIntStateOf(0) }
    var showAcct by remember { mutableStateOf(false) }
    BackHandler { if (page != 0) page = 0 else onClose() }
    if (showAcct) AccountsScreen(0) { showAcct = false }

    Box(
        Modifier.fillMaxSize().background(cs.surface)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
    ) {
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            Row(
                Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp, top = 10.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TopIcon(Icons.AutoMirrored.Rounded.ArrowBack, "Назад") {
                    if (page != 0) page = 0 else onClose()
                }
                Spacer(Modifier.width(8.dp))
                AnimatedContent(
                    targetState = page,
                    transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(120)) },
                    label = "stitle"
                ) { pg ->
                    Text(
                        when (pg) {
                            0 -> "Настройки"
                            1 -> "Акцентный цвет"
                            2 -> "Источник погоды"
                            3 -> "Режим ИИ"
                            4 -> "Режим защиты"
                            5 -> "Блокировщик рекламы"
                            7 -> "Защита приложения"
                            else -> "Автоочистка"
                        },
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.weight(1f))
                if (page == 0) AvatarPill { showAcct = true }
            }
            AnimatedContent(
                targetState = page,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                transitionSpec = {
                    if (targetState > initialState) {
                        (slideInHorizontally(tween(350)) { it / 3 } + fadeIn(tween(300))) togetherWith
                            (slideOutHorizontally(tween(350)) { -it / 3 } + fadeOut(tween(200)))
                    } else {
                        (slideInHorizontally(tween(350)) { -it / 3 } + fadeIn(tween(300))) togetherWith
                            (slideOutHorizontally(tween(350)) { it / 3 } + fadeOut(tween(200)))
                    }
                },
                label = "spage"
            ) { pg ->
                when (pg) {
                    0 -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SettingsRow(
                            title = "Выбрать акцентный цвет",
                            subtitle = accentName(accent),
                            accent = accent
                        ) { haptics.tick(); page = 1 }
                        SettingsInfoRow(
                            Icons.Rounded.WbSunny, "Источник погоды",
                            weatherSourceName(WeatherStore.source), 2
                        ) { haptics.tick(); page = 2 }
                        SettingsInfoRow(
                            Icons.Rounded.AutoAwesome, "Режим ИИ",
                            if (AiSettings.enabled) AiSettings.provider.name else "Выключен", 1
                        ) { haptics.tick(); page = 3 }
                        SettingsInfoRow(
                            SEC_LEVELS[Security.mode].icon, "Режим защиты",
                            Security.name, 3
                        ) { haptics.tick(); page = 4 }
                        SettingsInfoRow(
                            Icons.Rounded.Shield, "Блокировщик рекламы",
                            if (AdBlock.enabled) "Включён · сегодня ${AdBlock.today}" else "Выключен", 5
                        ) { haptics.tick(); page = 5 }
                        SettingsInfoRow(
                            Icons.Rounded.AutoDelete, "Автоочистка",
                            if (AutoClear.enabled) "Очищать при закрытии" else "Выключена", 4
                        ) { haptics.tick(); page = 6 }
                        SettingsInfoRow(
                            Icons.Rounded.Lock, "Защита приложения", AppLock.summary, 6
                        ) { haptics.tick(); page = 7 }
                    }
                    1 -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Цвета приложения подстроятся сразу", color = cs.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(32.dp))
                        AccentGrid(accent, onAccent)
                    }
                    2 -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)
                    ) {
                        Text(
                            "Если погода не грузится, выберите другой сервис. Изменения применяются сразу.",
                            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(Modifier.height(20.dp))
                        WeatherSourceList()
                    }
                    4 -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)
                    ) {
                        Text(
                            "Чем выше защита, тем меньше функций у сайтов. Открытые страницы перезагрузятся.",
                            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(Modifier.height(20.dp))
                        SecurityPicker()
                    }
                    5 -> AdBlockPage()
                    6 -> AutoClearPage()
                    7 -> AppProtectPage()
                    else -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)
                    ) {
                        Text(
                            "Выберите, какой сайт открывает кнопка «ИИ» в строке поиска, или отключите её.",
                            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(Modifier.height(20.dp))
                        AiProviderList()
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsRow(title: String, subtitle: String, accent: Int, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.97f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "sr"
    )
    val acc = ACCENTS.firstOrNull { it.hue == accent }
    val accColor = acc?.color
    val shapeIdx = acc?.shape ?: if (accent >= CUSTOM_BASE) 2 else 6
    val color = when {
        accent == -1 -> cs.primary
        accColor != null -> accColor
        accent >= CUSTOM_BASE -> Color(0xFF000000.toInt() or (accent - CUSTOM_BASE))
        else -> hsl(accent.toFloat(), 0.60f, 0.46f)
    }
    Row(
        Modifier.fillMaxWidth().scale(scale).clip(RoundedCornerShape(28.dp))
            .background(cs.surfaceContainerHigh)
            .clickable(interactionSource = src, indication = LocalIndication.current, onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(52.dp).clip(pixelShape(shapeIdx)).background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Rounded.Palette, null,
                tint = if (color.luminance() > 0.7f) Color.Black else Color.White,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
        }
        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = cs.onSurfaceVariant)
    }
}

/* ───────────────────── Конструктор главного экрана: данные ───────────────────── */

private const val MAX_SHORTCUTS = 8

private enum class HomeBlock(val code: String) { SEARCH("S"), WEATHER("W"), SHORTCUTS("T") }

/** builtin >= 0 — встроенный значок, иначе иконка сайта (favicon). */
private class Shortcut(val id: Long, val name: String, val url: String, val builtin: Int = -1)

private class CitySpec(val name: String, val lat: Double, val lon: Double)

private fun builtinIcon(i: Int): ImageVector = when (i) {
    0 -> Icons.Rounded.Search
    1 -> Icons.Rounded.PlayArrow
    2 -> Icons.Rounded.Code
    3 -> Icons.Rounded.Email
    else -> Icons.Rounded.Public
}

private object HomeStore {
    private var prefs: SharedPreferences? = null
    val shortcuts = mutableStateListOf<Shortcut>()
    val blocks = mutableStateListOf<HomeBlock>()
    private var nextId = 100L

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        runCatching {
            val arr = JSONArray(p.getString("home_shortcuts", null) ?: error("none"))
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                shortcuts.add(Shortcut(o.getLong("i"), o.getString("n"), o.getString("u"), o.optInt("b", -1)))
            }
        }
        if (shortcuts.isEmpty()) {
            shortcuts.add(Shortcut(1, "Google", "https://www.google.com", 0))
            shortcuts.add(Shortcut(2, "YouTube", "https://m.youtube.com", 1))
            shortcuts.add(Shortcut(3, "GitHub", "https://github.com", 2))
            shortcuts.add(Shortcut(4, "Почта", "https://mail.google.com", 3))
        }
        nextId = (shortcuts.maxOfOrNull { it.id } ?: 0L) + 1
        val parsed = p.getString("home_blocks", null)?.split(",")
            ?.mapNotNull { c -> HomeBlock.values().firstOrNull { it.code == c } }
            ?.distinct().orEmpty()
        blocks.addAll(
            if (parsed.isNotEmpty() && HomeBlock.SHORTCUTS in parsed) parsed
            else listOf(HomeBlock.SEARCH, HomeBlock.WEATHER, HomeBlock.SHORTCUTS)
        )
    }

    private fun persist() {
        val p = prefs ?: return
        val arr = JSONArray()
        shortcuts.forEach {
            arr.put(JSONObject().put("i", it.id).put("n", it.name).put("u", it.url).put("b", it.builtin))
        }
        p.edit().putString("home_shortcuts", arr.toString())
            .putString("home_blocks", blocks.joinToString(",") { it.code }).apply()
    }

    fun addShortcut(name: String, url: String) {
        if (shortcuts.size >= MAX_SHORTCUTS) return
        shortcuts.add(Shortcut(nextId++, name, url))
        persist()
    }

    fun updateShortcut(id: Long, name: String, url: String) {
        val i = shortcuts.indexOfFirst { it.id == id }
        if (i < 0) return
        val old = shortcuts[i]
        shortcuts[i] = Shortcut(id, name, url, if (old.url == url) old.builtin else -1)
        persist()
    }

    fun removeShortcut(id: Long) {
        shortcuts.removeAll { it.id == id }
        persist()
    }

    fun swapShortcuts(a: Long, b: Long) {
        val i = shortcuts.indexOfFirst { it.id == a }
        val j = shortcuts.indexOfFirst { it.id == b }
        if (i < 0 || j < 0 || i == j) return
        val t = shortcuts[i]
        shortcuts[i] = shortcuts[j]
        shortcuts[j] = t
        persist()
    }

    fun moveShortcut(id: Long, toIndex: Int) {
        val from = shortcuts.indexOfFirst { it.id == id }
        if (from < 0) return
        val item = shortcuts.removeAt(from)
        shortcuts.add(toIndex.coerceIn(0, shortcuts.size), item)
        persist()
    }

    fun addBlock(b: HomeBlock, index: Int) {
        if (b in blocks) return
        blocks.add(index.coerceIn(0, blocks.size), b)
        persist()
    }

    fun removeBlock(b: HomeBlock) {
        if (b == HomeBlock.SHORTCUTS) return
        blocks.remove(b)
        persist()
    }

    fun moveBlock(b: HomeBlock, index: Int) {
        val from = blocks.indexOf(b)
        if (from < 0) return
        blocks.removeAt(from)
        blocks.add(index.coerceIn(0, blocks.size), b)
        persist()
    }
}

/** Одна плашка погоды: свой город (или регион пользователя) и свои данные. */
private class WxSlot(val id: Int, initial: CitySpec?) {
    /** Для плашки с id 0 null означает «Мой регион». Для остальных null означает, что плашка скрыта. */
    var spec by mutableStateOf(initial)
    var data by mutableStateOf<CityWeather?>(null)
    val visible: Boolean get() = id == 0 || spec != null
    val label: String get() = spec?.name ?: "Мой регион"
}

/** Плашки погоды в порядке показа. Каждая живёт сама по себе и может меняться местами с другой. */
private object WeatherStore {
    private var prefs: SharedPreferences? = null
    val slots = mutableStateListOf(
        WxSlot(0, null),
        WxSlot(1, CitySpec("Москва", 55.7558, 37.6173)),
        WxSlot(2, CitySpec("Лондон", 51.5072, -0.1276))
    )
    var version by mutableIntStateOf(0)

    /** 0 — авто (несколько сервисов), 1 Open-Meteo, 2 MET Norway, 3 wttr.in, 4 Google. */
    var source by mutableIntStateOf(0)

    fun slot(id: Int): WxSlot = slots.first { it.id == id }

    fun chooseSource(m: Int) {
        source = m
        prefs?.edit()?.putInt("wx_source", m)?.apply()
        version++
    }

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        source = p.getInt("wx_source", 0)
        runCatching {
            val arr = JSONArray(p.getString("wx_specs", null) ?: error("none"))
            for (i in 0 until minOf(3, arr.length())) {
                val o = arr.optJSONObject(i)
                slot(i).spec = if (o == null) null else CitySpec(o.getString("n"), o.getDouble("a"), o.getDouble("o"))
            }
        }
        runCatching {
            val order = (p.getString("wx_order", null) ?: error("none")).split(",")
                .mapNotNull { it.toIntOrNull() }.distinct().filter { it in 0..2 }
            if (order.size == 3) {
                val sorted = order.map { slot(it) }
                slots.clear()
                slots.addAll(sorted)
            }
        }
    }

    /** list идёт в порядке плашек на экране. */
    fun save(list: List<CitySpec?>) {
        slots.forEachIndexed { i, s -> s.spec = list.getOrNull(i) }
        val arr = JSONArray()
        for (id in 0 until 3) {
            val s = slot(id).spec
            arr.put(if (s == null) JSONObject.NULL else JSONObject().put("n", s.name).put("a", s.lat).put("o", s.lon))
        }
        prefs?.edit()?.putString("wx_specs", arr.toString())?.apply()
        version++
    }

    /** Меняет две плашки местами. Погоду заново не грузит. */
    fun swap(a: Int, b: Int) {
        val i = slots.indexOfFirst { it.id == a }
        val j = slots.indexOfFirst { it.id == b }
        if (i < 0 || j < 0 || i == j) return
        val t = slots[i]
        slots[i] = slots[j]
        slots[j] = t
        prefs?.edit()?.putString("wx_order", slots.joinToString(",") { it.id.toString() })?.apply()
    }
}

private class DragState(val kind: Int, val key: String, val size: Size, val grab: Offset) {
    var pointer by mutableStateOf(Offset.Zero)
    var hover by mutableStateOf<String?>(null)
}

/** Иконки сайтов: берутся прямо с самого сайта, без сторонних сервисов. */
private object Favicons {
    private val mem = java.util.concurrent.ConcurrentHashMap<String, ImageBitmap>()

    fun peek(host: String): ImageBitmap? = mem[host]

    suspend fun load(ctx: Context, pageUrl: String): ImageBitmap? = withContext(Dispatchers.IO) {
        val host = hostOf(pageUrl)
        mem[host]?.let { return@withContext it }
        val file = File(ctx.filesDir, "fav_" + host.hashCode() + ".png")
        if (file.exists()) {
            val cached = runCatching { BitmapFactory.decodeFile(file.path) }.getOrNull()
            if (cached != null) {
                val img = cached.asImageBitmap()
                mem[host] = img
                return@withContext img
            }
        }
        val fetched = fetch(pageUrl) ?: return@withContext null
        val bmp = if (fetched.width > 192) Bitmap.createScaledBitmap(fetched, 128, 128, true) else fetched
        runCatching { file.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) } }
        val img = bmp.asImageBitmap()
        mem[host] = img
        img
    }

    private fun bytes(url: String, limit: Int): ByteArray? = runCatching {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 6000
        c.readTimeout = 6000
        c.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/124 Mobile Safari/537.36")
        if (c.responseCode !in 200..299) return@runCatching null
        c.inputStream.use { ins ->
            val out = ByteArrayOutputStream()
            val buf = ByteArray(8192)
            var total = 0
            while (total < limit) {
                val n = ins.read(buf)
                if (n <= 0) break
                out.write(buf, 0, n)
                total += n
            }
            out.toByteArray()
        }
    }.getOrNull()

    private fun decode(b: ByteArray?): Bitmap? =
        if (b == null || b.isEmpty()) null
        else runCatching { BitmapFactory.decodeByteArray(b, 0, b.size) }.getOrNull()

    private fun fetch(pageUrl: String): Bitmap? {
        val base = runCatching { URL(pageUrl) }.getOrNull() ?: return null
        val root = base.protocol + "://" + base.host
        decode(bytes("$root/favicon.ico", 400_000))?.let { return it }
        val html = bytes("$root/", 150_000)?.toString(Charsets.UTF_8) ?: return null
        val relIcon = Regex("rel=[\"'][^\"']*icon[^\"']*[\"']", RegexOption.IGNORE_CASE)
        val hrefRe = Regex("href=[\"']([^\"']+)[\"']", RegexOption.IGNORE_CASE)
        val links = Regex("<link[^>]+>", RegexOption.IGNORE_CASE).findAll(html).map { it.value }
            .filter { relIcon.containsMatchIn(it) }.toList()
            .sortedByDescending { it.contains("apple-touch-icon", ignoreCase = true) }
        for (l in links) {
            val href = hrefRe.find(l)?.groupValues?.get(1) ?: continue
            val abs = runCatching { URL(URL("$root/"), href).toString() }.getOrNull() ?: continue
            decode(bytes(abs, 600_000))?.let { return it }
        }
        return null
    }
}

private fun normalizeUrl(input: String): String? {
    val t = input.trim()
    if (t.isEmpty() || t.contains(" ")) return null
    val u = if (t.startsWith("http://") || t.startsWith("https://")) t else "https://$t"
    val host = runCatching { Uri.parse(u).host }.getOrNull() ?: return null
    return if (host.contains(".")) u else null
}

/** Плавно переезжает на новое место, когда порядок элементов меняется. */
private fun Modifier.animatePlacement(): Modifier = composed {
    val scope = rememberCoroutineScope()
    var targetOffset by remember { mutableStateOf(IntOffset.Zero) }
    var animatable by remember { mutableStateOf<Animatable<IntOffset, AnimationVector2D>?>(null) }
    this
        .onPlaced { targetOffset = it.positionInParent().round() }
        .offset {
            val anim = animatable ?: Animatable(targetOffset, IntOffset.VectorConverter).also { animatable = it }
            if (anim.targetValue != targetOffset) {
                scope.launch { anim.animateTo(targetOffset, spring(stiffness = Spring.StiffnessMediumLow)) }
            }
            anim.value - targetOffset
        }
}

/* ───────────────────── Конструктор главного экрана: вид ───────────────────── */

@Composable
private fun ShortcutIcon(s: Shortcut, fg: Color) {
    if (s.builtin >= 0) {
        Icon(builtinIcon(s.builtin), s.name, tint = fg, modifier = Modifier.size(28.dp))
    } else {
        val ctx = LocalContext.current
        val host = remember(s.url) { hostOf(s.url) }
        var bmp by remember(host) { mutableStateOf(Favicons.peek(host)) }
        LaunchedEffect(host) { if (bmp == null) bmp = Favicons.load(ctx, s.url) }
        Crossfade(targetState = bmp, animationSpec = tween(350), label = "fav") { b ->
            if (b != null) {
                Box(
                    Modifier.size(40.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.92f)),
                    contentAlignment = Alignment.Center
                ) { Image(bitmap = b, contentDescription = s.name, modifier = Modifier.size(26.dp)) }
            } else {
                Text(
                    s.name.take(1).uppercase().ifBlank { "?" }, color = fg,
                    fontSize = 24.sp, fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun EditDots(items: List<Pair<String, () -> Unit>>, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        Box(
            Modifier.size(30.dp).shadow(3.dp, CircleShape).clip(CircleShape)
                .background(cs.surfaceContainerHighest)
                .clickable { haptics.tick(); open = true },
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Rounded.MoreVert, "Ещё", tint = cs.onSurface, modifier = Modifier.size(18.dp)) }
        PopupMenu(visible = open, onDismiss = { open = false }, anchored = true) {
            items.forEachIndexed { i, item ->
                PopupRow(i, item.first) {
                    open = false
                    item.second()
                }
            }
        }
    }
}

@Composable
private fun BlockHost(
    code: String,
    editing: Boolean,
    dragging: Boolean,
    onBounds: (String, Rect) -> Unit,
    menu: List<Pair<String, () -> Unit>>?,
    content: @Composable () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val ba by animateFloatAsState(if (editing) 0.55f else 0f, tween(300), label = "ba")
    val pad by animateDpAsState(if (editing) 8.dp else 0.dp, tween(300), label = "bp")
    Box(
        Modifier.fillMaxWidth().padding(vertical = 6.dp).animatePlacement()
            .onGloballyPositioned { onBounds("block:$code", it.boundsInRoot()) }
            .graphicsLayer { alpha = if (dragging) 0.3f else 1f }
            .border(1.5.dp, cs.primary.copy(alpha = ba), RoundedCornerShape(30.dp))
            .padding(pad)
    ) {
        content()
        Vis(
            visible = editing,
            modifier = Modifier.align(Alignment.TopStart).offset(x = 10.dp, y = (-16).dp),
            enter = scaleIn(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            Box(
                Modifier.size(width = 48.dp, height = 28.dp).shadow(3.dp, CircleShape).clip(CircleShape)
                    .background(cs.surfaceContainerHighest)
                    .onGloballyPositioned { onBounds("handle:$code", it.boundsInRoot()) },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.DragHandle, "Переместить", tint = cs.onSurfaceVariant, modifier = Modifier.size(20.dp))
            }
        }
        if (menu != null) {
            Vis(
                visible = editing,
                modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-16).dp),
                enter = scaleIn(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(),
                exit = scaleOut() + fadeOut()
            ) { EditDots(menu) }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SearchBlock(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    onGo: () -> Unit,
    onOpen: (String) -> Unit,
    editing: Boolean
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val focus = LocalFocusManager.current
    var focused by remember { mutableStateOf(false) }
    val items = rememberSuggestions(value.text, focused && !editing)
    val searchFr = remember { FocusRequester() }
    LaunchedEffect(Launch.search) {
        if (Launch.search) {
            delay(400)
            runCatching { searchFr.requestFocus() }
            Launch.search = false
        }
    }
    val bring = remember { BringIntoViewRequester() }
    // Когда строка в фокусе или появились подсказки, прокручиваем экран так, чтобы всё было видно над клавиатурой
    LaunchedEffect(focused, items.isNotEmpty()) {
        if (focused) {
            delay(320)
            bring.bringIntoView()
        }
    }
    Box {
        Column(Modifier.fillMaxWidth().bringIntoViewRequester(bring)) {
            AddressField(
                value = value,
                onValueChange = onValueChange,
                onGo = onGo,
                placeholder = "Искать в интернете",
                modifier = Modifier.fillMaxWidth().shadow(8.dp, CircleShape).focusRequester(searchFr),
                onFocus = { focused = it },
                leading = { Icon(Icons.Rounded.Search, null, tint = cs.primary) },
                trailing = if (AiSettings.enabled) {
                    {
                        Row(
                            Modifier.padding(end = 6.dp).height(44.dp).clip(CircleShape)
                                .background(cs.primaryContainer)
                                .clickable { haptics.tick(); onOpen(AiSettings.provider.url) }
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_ai_mode),
                                contentDescription = AiSettings.provider.name,
                                tint = cs.onPrimaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "ИИ", color = cs.onPrimaryContainer, fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                } else null
            )
            SuggestionsPanel(
                items = items,
                onPick = { text ->
                    focus.clearFocus()
                    onValueChange(TextFieldValue(""))
                    onOpen(text)
                },
                onFill = { text -> onValueChange(TextFieldValue(text, TextRange(text.length))) },
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        if (editing) {
            Box(
                Modifier.matchParentSize()
                    .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
            )
        }
    }
}

@Composable
private fun WeatherBlock(
    editing: Boolean,
    draggingId: String?,
    onOpen: (String) -> Unit,
    onBounds: (String, Rect) -> Unit
) {
    val shown = WeatherStore.slots.filter { it.visible }
    Box {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            shown.forEach { s ->
                key(s.id) {
                    WeatherCard(
                        w = s.data,
                        fallbackName = s.label,
                        tone = s.id,
                        modifier = Modifier.weight(1f).animatePlacement()
                            .onGloballyPositioned { onBounds("wx:${s.id}", it.boundsInRoot()) }
                            .graphicsLayer { alpha = if (draggingId == s.id.toString()) 0.25f else 1f }
                    ) { name ->
                        onOpen("https://www.google.com/search?q=" + Uri.encode("погода $name"))
                    }
                }
            }
        }
        if (editing) {
            Box(
                Modifier.matchParentSize()
                    .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {}
            )
        }
    }
}

@Composable
private fun ShortcutsBlock(
    tileW: Dp,
    editing: Boolean,
    draggingId: String?,
    wiggle: () -> Float,
    firstRun: Boolean,
    onOpen: (String) -> Unit,
    onEdit: (Shortcut) -> Unit,
    onAdd: () -> Unit,
    onBounds: (String, Rect) -> Unit
) {
    val density = LocalDensity.current
    val rowH = 116.dp
    val hasAdd = HomeStore.shortcuts.size < MAX_SHORTCUTS
    val count = HomeStore.shortcuts.size + (if (hasAdd) 1 else 0)
    val rows = (count + 3) / 4
    // Ячейки считаем сами: каждый ярлык плавно едет на своё место, поэтому обмен местами виден сразу
    BoxWithConstraints(Modifier.fillMaxWidth().height(rowH * rows)) {
        val cw = maxWidth
        fun slot(i: Int): IntOffset {
            val row = i / 4
            val inRow = minOf(4, count - row * 4)
            val x = (cw - tileW * inRow) / 2 + tileW * (i % 4)
            return with(density) { IntOffset(x.roundToPx(), (rowH * row).roundToPx()) }
        }
        HomeStore.shortcuts.forEachIndexed { i, sc ->
            key(sc.id) {
                val off by animateIntOffsetAsState(
                    slot(i), spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow), label = "slot"
                )
                Box(Modifier.offset { off }) {
                    ShortcutTile(
                        s = sc, index = i, tileW = tileW, editing = editing,
                        dragging = draggingId == sc.id.toString(), wiggle = wiggle, firstRun = firstRun,
                        onOpen = { onOpen(sc.url) },
                        onEdit = { onEdit(sc) },
                        onDelete = { HomeStore.removeShortcut(sc.id) },
                        onBounds = onBounds
                    )
                }
            }
        }
        if (hasAdd) {
            key("add") {
                val off by animateIntOffsetAsState(
                    slot(HomeStore.shortcuts.size),
                    spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow), label = "slotAdd"
                )
                Box(Modifier.offset { off }) {
                    AddShortcutTile(tileW, HomeStore.shortcuts.size, firstRun, onAdd)
                }
            }
        }
    }
}

@Composable
private fun ShortcutTile(
    s: Shortcut,
    index: Int,
    tileW: Dp,
    editing: Boolean,
    dragging: Boolean,
    wiggle: () -> Float,
    firstRun: Boolean,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onBounds: (String, Rect) -> Unit
) {
    val haptics = LocalHaptics.current
    val cs = MaterialTheme.colorScheme
    val (bg, fg) = accentTone(cs, (s.id % 3).toInt())
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val press by animateFloatAsState(
        if (pressed) 0.86f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "press"
    )
    Reveal(
        if (firstRun) 250L + index * 50L else 0L,
        Modifier.width(tileW)
            .onGloballyPositioned { onBounds("tile:${s.id}", it.boundsInRoot()) }
    ) {
        Column(
            Modifier.fillMaxWidth()
                .graphicsLayer {
                    rotationZ = if (editing && !dragging) wiggle() * (if (index % 2 == 0) 1.4f else -1.4f) else 0f
                    alpha = if (dragging) 0.25f else 1f
                    scaleX = press
                    scaleY = press
                }
                .clickable(enabled = !editing, interactionSource = src, indication = null) {
                    haptics.tick()
                    onOpen()
                }
                .padding(top = 10.dp, bottom = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(Modifier.size(62.dp)) {
                Box(
                    Modifier.fillMaxSize().clip(uiShape((s.id % 6).toInt())).background(bg),
                    contentAlignment = Alignment.Center
                ) { ShortcutIcon(s, fg) }
                Vis(
                    visible = editing,
                    modifier = Modifier.align(Alignment.TopEnd).offset(x = 8.dp, y = (-8).dp),
                    enter = scaleIn(spring(Spring.DampingRatioMediumBouncy)) + fadeIn(),
                    exit = scaleOut() + fadeOut()
                ) {
                    EditDots(listOf<Pair<String, () -> Unit>>("Изменить" to onEdit, "Удалить" to onDelete))
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                s.name, style = MaterialTheme.typography.labelMedium, maxLines = 1,
                overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center, color = cs.onSurface
            )
        }
    }
}

@Composable
private fun AddShortcutTile(tileW: Dp, index: Int, firstRun: Boolean, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val press by animateFloatAsState(
        if (pressed) 0.86f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "addp"
    )
    Reveal(if (firstRun) 250L + index * 50L else 0L, Modifier.width(tileW)) {
        Column(
            Modifier.fillMaxWidth()
                .graphicsLayer { scaleX = press; scaleY = press }
                .clickable(interactionSource = src, indication = null) { haptics.tick(); onClick() }
                .padding(top = 10.dp, bottom = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier.size(62.dp).clip(uiShape(6)).background(cs.surfaceContainerHigh)
                    .border(1.5.dp, cs.primary.copy(alpha = 0.5f), uiShape(6)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Rounded.Add, null, tint = cs.primary, modifier = Modifier.size(28.dp)) }
            Spacer(Modifier.height(6.dp))
            Text(
                "Добавить ярлык", style = MaterialTheme.typography.labelMedium, maxLines = 2,
                textAlign = TextAlign.Center, color = cs.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun EditTray(
    dragKey: String?,
    canShortcut: Boolean,
    canWeather: Boolean,
    canSearch: Boolean,
    onDone: () -> Unit,
    onBounds: (String, Rect) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = cs.surfaceContainerHigh,
        tonalElevation = 2.dp,
        modifier = Modifier.fillMaxWidth().onGloballyPositioned { onBounds("tray", it.boundsInRoot()) }
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Редактирование", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "Удерживайте и перетащите на экран", style = MaterialTheme.typography.bodySmall,
                        color = cs.onSurfaceVariant
                    )
                }
                Button(
                    onClick = { haptics.confirm(); onDone() },
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.height(36.dp)
                ) { Text("Готово") }
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TrayChip("shortcut", "Закладка", Icons.Rounded.Bookmark, canShortcut, dragKey == "shortcut", Modifier.weight(1f), onBounds)
                TrayChip("weather", "Погода", Icons.Rounded.WbSunny, canWeather, dragKey == "weather", Modifier.weight(1f), onBounds)
                TrayChip("search", "Поиск", Icons.Rounded.Search, canSearch, dragKey == "search", Modifier.weight(1f), onBounds)
            }
        }
    }
}

@Composable
private fun TrayChip(
    key: String,
    label: String,
    icon: ImageVector,
    enabled: Boolean,
    dragging: Boolean,
    modifier: Modifier,
    onBounds: (String, Rect) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val a by animateFloatAsState(if (dragging) 0.3f else if (enabled) 1f else 0.45f, tween(200), label = "chip")
    Row(
        modifier.graphicsLayer { alpha = a }.clip(CircleShape)
            .background(if (enabled) cs.primaryContainer else cs.surfaceContainerHighest)
            .onGloballyPositioned { onBounds("chip:$key", it.boundsInRoot()) }
            .padding(horizontal = 8.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon, null, modifier = Modifier.size(18.dp),
            tint = if (enabled) cs.onPrimaryContainer else cs.onSurfaceVariant
        )
        Spacer(Modifier.width(6.dp))
        Text(
            label, style = MaterialTheme.typography.labelLarge, maxLines = 1,
            color = if (enabled) cs.onPrimaryContainer else cs.onSurfaceVariant
        )
    }
}

@Composable
private fun EditToggle(editing: Boolean, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.88f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "et"
    )
    val calm by animateFloatAsState(
        if (editing) 1f else 0f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "etcalm"
    )
    val bg by animateColorAsState(
        if (editing) cs.primary else cs.secondaryContainer, tween(300), label = "etbg"
    )
    Box(
        Modifier.size(48.dp).scale(scale).clickable(interactionSource = src, indication = null) {
            haptics.tick()
            onClick()
        },
        contentAlignment = Alignment.Center
    ) {
        Box(Modifier.size(40.dp).clip(uiShape(1, calm)).background(bg))
        AnimatedContent(
            targetState = editing,
            transitionSpec = {
                (fadeIn(tween(180)) + scaleIn(initialScale = 0.5f)) togetherWith
                    (fadeOut(tween(100)) + scaleOut(targetScale = 0.5f))
            },
            label = "eticon"
        ) { e ->
            Icon(
                if (e) Icons.Rounded.Check else Icons.Rounded.Edit,
                if (e) "Готово" else "Редактировать",
                tint = if (e) cs.onPrimary else cs.onSecondaryContainer,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun DragGhost(d: DragState, origin: Offset) {
    val cs = MaterialTheme.colorScheme
    val density = LocalDensity.current
    var lifted by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { lifted = true }
    val sc by animateFloatAsState(
        if (lifted) 1.08f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "lift"
    )
    val w = with(density) { d.size.width.toDp() }
    val h = with(density) { d.size.height.toDp() }
    Box(
        Modifier.offset {
            IntOffset(
                (d.pointer.x - origin.x - d.grab.x).roundToInt(),
                (d.pointer.y - origin.y - d.grab.y).roundToInt()
            )
        }
            .size(w, h)
            .graphicsLayer { scaleX = sc; scaleY = sc }
            .shadow(14.dp, RoundedCornerShape(26.dp))
            .clip(RoundedCornerShape(26.dp))
            .background(cs.primaryContainer.copy(alpha = 0.94f)),
        contentAlignment = Alignment.Center
    ) {
        when (d.kind) {
            0 -> HomeStore.shortcuts.firstOrNull { it.id.toString() == d.key }
                ?.let { ShortcutIcon(it, cs.onPrimaryContainer) }
            1 -> Text(
                when (d.key) {
                    "S" -> "Поиск"
                    "W" -> "Погода"
                    else -> "Закладки"
                },
                color = cs.onPrimaryContainer, fontWeight = FontWeight.Bold
            )
            3 -> Text(
                WeatherStore.slots.firstOrNull { it.id.toString() == d.key }?.label ?: "Погода",
                color = cs.onPrimaryContainer, fontWeight = FontWeight.Bold
            )
            else -> Text(
                when (d.key) {
                    "shortcut" -> "Закладка"
                    "weather" -> "Погода"
                    else -> "Поиск"
                },
                color = cs.onPrimaryContainer, fontWeight = FontWeight.Bold
            )
        }
    }
}

/** Общая красивая рамка для диалогов: мягкое появление, скруглённая карточка с лёгким градиентом. */
@Composable
private fun FancyDialog(onDismiss: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    val cs = MaterialTheme.colorScheme
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { shown = true }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.fillMaxWidth().padding(horizontal = 20.dp), contentAlignment = Alignment.Center) {
            Vis(
                visible = shown,
                enter = fadeIn(tween(180)) + scaleIn(initialScale = 0.9f, animationSpec = spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)),
                exit = fadeOut(tween(100))
            ) {
                Surface(
                    shape = RoundedCornerShape(32.dp),
                    color = cs.surfaceContainerHigh,
                    tonalElevation = 6.dp,
                    shadowElevation = 12.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(Modifier.background(Brush.verticalGradient(listOf(cs.primaryContainer.copy(alpha = 0.35f), Color.Transparent)))) {
                        Column(Modifier.verticalScroll(rememberScrollState()).padding(22.dp), content = content)
                    }
                }
            }
        }
    }
}

/** Поле ввода с иконкой, подписью и подсветкой рамки при фокусе. */
@Composable
private fun PrettyField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false
) {
    val cs = MaterialTheme.colorScheme
    var focused by remember { mutableStateOf(false) }
    val border by animateColorAsState(
        if (isError) cs.error else if (focused) cs.primary else Color.Transparent, tween(200), label = "pfb"
    )
    val shape = RoundedCornerShape(22.dp)
    Row(
        modifier.fillMaxWidth().clip(shape).background(cs.surfaceContainerHighest)
            .border(2.dp, border, shape).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = if (focused) cs.primary else cs.onSurfaceVariant, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = if (isError) cs.error else cs.onSurfaceVariant)
            CardField(
                value = value, onChange = onChange, placeholder = placeholder, color = cs.onSurface,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.fillMaxWidth().onFocusChanged { focused = it.isFocused },
                keyboardOptions = keyboardOptions
            )
        }
    }
}

@Composable
private fun ShortcutDialog(initial: Shortcut?, onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var url by remember {
        mutableStateOf(initial?.url?.removePrefix("https://")?.removePrefix("http://") ?: "")
    }
    var error by remember { mutableStateOf(false) }
    val letter = (name.trim().ifBlank { url.trim().removePrefix("www.") }).firstOrNull()?.uppercase() ?: ""
    FancyDialog(onDismiss) {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                Modifier.size(84.dp).clip(uiShape(2)).background(cs.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = letter,
                    transitionSpec = {
                        (fadeIn(tween(180)) + scaleIn(initialScale = 0.6f, animationSpec = spring(dampingRatio = 0.6f))) togetherWith
                            (fadeOut(tween(120)) + scaleOut(targetScale = 0.6f))
                    },
                    label = "sl"
                ) { l ->
                    if (l.isEmpty()) {
                        Icon(Icons.Rounded.Language, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(40.dp))
                    } else {
                        Text(l, color = cs.onPrimaryContainer, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.displaySmall)
                    }
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        Text(
            if (initial == null) "Новый ярлык" else "Изменить ярлык",
            Modifier.fillMaxWidth(), textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(18.dp))
        PrettyField(
            label = "Название", value = name, onChange = { name = it }, placeholder = "Например, Почта",
            icon = Icons.Rounded.Edit,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)
        )
        Spacer(Modifier.height(10.dp))
        PrettyField(
            label = "Ссылка сайта", value = url, onChange = { url = it; error = false }, placeholder = "example.com",
            icon = Icons.Rounded.Language, isError = error,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri)
        )
        Vis(
            visible = error,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Text(
                "Введите адрес, например example.com", color = cs.error,
                style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(start = 16.dp, top = 6.dp)
            )
        }
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = { haptics.tick(); onDismiss() }) { Text("Отмена") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                val u = normalizeUrl(url)
                if (u == null) {
                    error = true
                    haptics.reject()
                } else {
                    haptics.confirm()
                    onSave(name.trim().ifBlank { hostOf(u) }, u)
                }
            }) { Text(if (initial == null) "Добавить" else "Сохранить") }
        }
    }
}

private class CityHit(val name: String, val sub: String, val lat: Double, val lon: Double)

/** Подсказки городов по мере набора. */
private suspend fun searchCities(q: String): List<CityHit> = withContext(Dispatchers.IO) {
    runCatching {
        val txt = httpGet(
            "https://geocoding-api.open-meteo.com/v1/search?name=" + Uri.encode(q) + "&count=8&language=ru&format=json",
            timeoutMs = 5000
        )
        val arr = JSONObject(txt).optJSONArray("results") ?: return@runCatching emptyList<CityHit>()
        val out = ArrayList<CityHit>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val sub = listOf(o.optString("admin1"), o.optString("country")).filter { it.isNotBlank() }.joinToString(", ")
            val hit = CityHit(o.getString("name"), sub, o.getDouble("latitude"), o.getDouble("longitude"))
            if (out.none { it.name == hit.name && it.sub == hit.sub }) out.add(hit)
        }
        out.take(5)
    }.getOrDefault(emptyList())
}

@Composable
private fun CitySlot(
    index: Int,
    label: String,
    value: String,
    placeholder: String,
    focused: Boolean,
    hits: List<CityHit>,
    onFocus: (Boolean) -> Unit,
    onChange: (String) -> Unit,
    onPick: (CityHit) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val (bg, fg) = accentTone(cs, index)
    val shape = RoundedCornerShape(26.dp)
    val border by animateColorAsState(if (focused) fg.copy(alpha = 0.7f) else Color.Transparent, tween(200), label = "csb")
    Column(
        Modifier.fillMaxWidth().clip(shape).background(bg.copy(alpha = 0.6f)).border(2.dp, border, shape).animateContentSize()
    ) {
        Row(Modifier.padding(start = 12.dp, end = 8.dp, top = 10.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(46.dp).clip(uiShape(index)).background(bg), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Place, null, tint = fg, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.labelMedium, color = fg.copy(alpha = 0.7f))
                CardField(
                    value = value, onChange = onChange, placeholder = placeholder, color = fg,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().onFocusChanged { onFocus(it.isFocused) },
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
                )
            }
            if (value.isNotEmpty()) {
                IconButton(onClick = { haptics.tick(); onChange("") }) {
                    Icon(Icons.Rounded.Close, "Очистить", tint = fg.copy(alpha = 0.7f))
                }
            }
        }
        if (focused) {
            hits.forEach { h ->
                Row(
                    Modifier.fillMaxWidth().clickable { haptics.tick(); onPick(h) }
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Search, null, tint = fg.copy(alpha = 0.6f), modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(h.name, color = fg, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                        if (h.sub.isNotBlank()) {
                            Text(h.sub, color = fg.copy(alpha = 0.7f), style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeatherConfigDialog(onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val scope = rememberCoroutineScope()
    val haptics = LocalHaptics.current
    val texts = remember { mutableStateListOf(*Array(3) { WeatherStore.slots[it].spec?.name ?: "" }) }
    val picked = remember { mutableStateListOf<CitySpec?>(*Array(3) { WeatherStore.slots[it].spec }) }
    var focused by remember { mutableIntStateOf(-1) }
    var hits by remember { mutableStateOf<List<CityHit>>(emptyList()) }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    // Подсказки городов для поля, в котором сейчас курсор
    LaunchedEffect(focused, if (focused >= 0) texts[focused] else "") {
        hits = emptyList()
        if (focused < 0) return@LaunchedEffect
        val q = texts[focused].trim()
        if (q.length < 2 || picked[focused]?.name == q) return@LaunchedEffect
        delay(250)
        hits = searchCities(q)
    }

    FancyDialog({ if (!busy) onDismiss() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).clip(uiShape(1)).background(cs.primaryContainer), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Cloud, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(28.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text("Погода", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(
                    "Начните вводить город и выберите из списка",
                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        for (i in 0 until 3) {
            CitySlot(
                index = i,
                label = "Плашка " + (i + 1),
                value = texts[i],
                placeholder = if (WeatherStore.slots[i].id == 0) "Мой регион" else "Скрыта",
                focused = focused == i,
                hits = if (focused == i) hits else emptyList(),
                onFocus = { f -> if (f) focused = i else if (focused == i) focused = -1 },
                onChange = { t ->
                    texts[i] = t
                    if (picked[i]?.name != t) picked[i] = null
                    error = null
                },
                onPick = { h ->
                    texts[i] = h.name
                    picked[i] = CitySpec(h.name, h.lat, h.lon)
                    hits = emptyList()
                }
            )
            Spacer(Modifier.height(10.dp))
        }
        Text(
            "Пустая плашка с подсказкой «Мой регион» показывает ваш регион, остальные пустые скрываются.",
            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 6.dp)
        )
        val e = error
        if (e != null) {
            Text(e, color = cs.error, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(start = 6.dp, top = 6.dp))
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
            TextButton(enabled = !busy, onClick = { haptics.tick(); onDismiss() }) { Text("Отмена") }
            Spacer(Modifier.width(8.dp))
            Button(
                enabled = !busy,
                onClick = {
                    scope.launch {
                        busy = true
                        error = null
                        val result = ArrayList<CitySpec?>()
                        for (i in 0 until 3) {
                            val text = texts[i].trim()
                            val old = WeatherStore.slots[i].spec
                            val p = picked[i]
                            when {
                                text.isEmpty() -> result.add(null)
                                p != null && p.name == text -> result.add(p)
                                old != null && old.name.equals(text, ignoreCase = true) -> result.add(old)
                                else -> {
                                    val g = geocodeCity(text)
                                    if (g == null) {
                                        error = "Не нашли город «$text»"
                                        busy = false
                                        haptics.reject()
                                        return@launch
                                    }
                                    result.add(CitySpec(g.first, g.second, g.third))
                                }
                            }
                        }
                        WeatherStore.save(result)
                        busy = false
                        haptics.confirm()
                        onDismiss()
                    }
                }
            ) { Text(if (busy) "Ищем…" else "Сохранить") }
        }
    }
}

/* ───────────────────────── Подсказки поиска ───────────────────────── */

private fun parseSuggest(txt: String): List<String>? {
    val arr = JSONArray(txt).optJSONArray(1) ?: return null
    val out = ArrayList<String>()
    for (i in 0 until arr.length()) {
        val t = arr.optString(i)
        if (t.isNotBlank()) out.add(t)
    }
    return out.takeIf { it.isNotEmpty() }
}

private fun suggestGoogle(q: String): List<String>? =
    parseSuggest(httpGet("https://suggestqueries.google.com/complete/search?client=firefox&hl=ru&q=" + Uri.encode(q), timeoutMs = 4000))

private fun suggestYandex(q: String): List<String>? =
    parseSuggest(httpGet("https://suggest.yandex.ru/suggest-ff.cgi?part=" + Uri.encode(q) + "&uil=ru&n=7", timeoutMs = 4000))

private fun suggestDdg(q: String): List<String>? =
    parseSuggest(httpGet("https://duckduckgo.com/ac/?type=list&q=" + Uri.encode(q), timeoutMs = 4000))

private suspend fun fetchSuggestions(q: String): List<String> =
    raceFirst(4500L, listOf({ suggestGoogle(q) }, { suggestYandex(q) }, { suggestDdg(q) }), stagger = 250L)
        ?: emptyList()

/** Подсказки для текста в строке: пусто, если строка неактивна или текст пустой. */
@Composable
private fun rememberSuggestions(query: String, active: Boolean): List<String> {
    var items by remember { mutableStateOf<List<String>>(emptyList()) }
    LaunchedEffect(query, active) {
        if (!active || query.isBlank()) {
            items = emptyList()
            return@LaunchedEffect
        }
        delay(200)
        items = fetchSuggestions(query.trim())
    }
    return if (active && query.isNotBlank()) items else emptyList()
}

/** Подсказки как часть экрана (без всплывающего окна), поэтому клавиатура не закрывается. */
@Composable
private fun SuggestionsPanel(
    items: List<String>,
    onPick: (String) -> Unit,
    onFill: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    var last by remember { mutableStateOf(items) }
    LaunchedEffect(items) { if (items.isNotEmpty()) last = items }
    Vis(
        visible = items.isNotEmpty(),
        modifier = modifier,
        enter = fadeIn(tween(160)) + expandVertically(spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)),
        exit = fadeOut(tween(100)) + shrinkVertically(tween(120))
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = cs.surfaceContainer,
            tonalElevation = 6.dp,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(vertical = 6.dp)) {
                (if (items.isNotEmpty()) items else last).take(6).forEach { text ->
                    SuggestionRow(text, onPick, onFill)
                }
            }
        }
    }
}

@Composable
private fun SuggestionRow(text: String, onPick: (String) -> Unit, onFill: (String) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Row(
        Modifier.fillMaxWidth().clickable { haptics.tick(); onPick(text) }.padding(start = 18.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Rounded.Search, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(14.dp))
        Text(
            text, maxLines = 1, overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f).padding(vertical = 14.dp)
        )
        IconButton(onClick = { haptics.tick(); onFill(text) }) {
            Icon(Icons.Rounded.NorthWest, "Подставить в строку", tint = cs.onSurfaceVariant, modifier = Modifier.size(20.dp))
        }
    }
}

/* ─────────────────────── Выбор источника погоды ─────────────────────── */

private class WxSource(val id: Int, val title: String, val hint: String)

private val WX_SOURCES = listOf(
    WxSource(0, "Авто", "Пробует сразу несколько сервисов, работает без VPN"),
    WxSource(1, "Open-Meteo", "Международный сервис прогнозов"),
    WxSource(2, "MET Norway", "Метеослужба Норвегии"),
    WxSource(3, "wttr.in", "Лёгкий сервис прогноза"),
    WxSource(4, "Google", "Погода из поиска Google")
)

private fun weatherSourceName(id: Int): String = WX_SOURCES.firstOrNull { it.id == id }?.title ?: "Авто"

@Composable
private fun WeatherSourceList() {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        WX_SOURCES.forEachIndexed { i, src ->
            val sel = WeatherStore.source == src.id
            val bg by animateColorAsState(
                if (sel) cs.primaryContainer else cs.surfaceContainerHigh, tween(250), label = "wxbg"
            )
            val calm by animateFloatAsState(
                if (sel) 1f else 0f,
                spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "wxcalm"
            )
            val interaction = remember { MutableInteractionSource() }
            val pressed by interaction.collectIsPressedAsState()
            val sc by animateFloatAsState(
                if (pressed) 0.97f else 1f,
                spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "wxsc"
            )
            Row(
                Modifier.fillMaxWidth().scale(sc).clip(RoundedCornerShape(24.dp)).background(bg)
                    .clickable(interactionSource = interaction, indication = null) {
                        haptics.tick()
                        WeatherStore.chooseSource(src.id)
                    }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(46.dp).clip(uiShape(i % 6, calm))
                        .background(if (sel) cs.primary else cs.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        if (sel) Icons.Rounded.Check else Icons.Rounded.WbSunny, null,
                        tint = if (sel) cs.onPrimary else cs.onSecondaryContainer,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        src.title, style = MaterialTheme.typography.titleMedium,
                        color = if (sel) cs.onPrimaryContainer else cs.onSurface
                    )
                    Text(
                        src.hint, style = MaterialTheme.typography.bodySmall,
                        color = if (sel) cs.onPrimaryContainer.copy(alpha = 0.8f) else cs.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun WeatherStep(onNext: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(
        Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.5f))
        Reveal(0) { StepIcon(Icons.Rounded.WbSunny, 2) }
        Spacer(Modifier.height(18.dp))
        Reveal(80) {
            Text(
                "Откуда брать погоду?", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))
        Reveal(160) {
            Text(
                "Если один сервис не работает, выберите другой. Это можно изменить в Настройках.",
                style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(20.dp))
        Reveal(240, Modifier.weight(3f, fill = false).fillMaxWidth()) {
            Column(Modifier.verticalScroll(rememberScrollState())) { WeatherSourceList() }
        }
        Spacer(Modifier.height(16.dp))
        Reveal(320, Modifier.fillMaxWidth()) {
            Button(
                onClick = { haptics.confirm(); onNext() },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) { Text("Продолжить", style = MaterialTheme.typography.titleMedium) }
        }
        Spacer(Modifier.weight(0.4f))
        SkipText(onNext)
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun SettingsInfoRow(icon: ImageVector, title: String, subtitle: String, shape: Int, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.97f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "sir"
    )
    Row(
        Modifier.fillMaxWidth().scale(scale).clip(RoundedCornerShape(28.dp))
            .background(cs.surfaceContainerHigh)
            .clickable(interactionSource = src, indication = LocalIndication.current, onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(52.dp).clip(uiShape(shape)).background(cs.primary),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = cs.onPrimary, modifier = Modifier.size(26.dp)) }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
        }
        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = cs.onSurfaceVariant)
    }
}

/* ───────────────────────── Выбор файла и разрешения сайтов ───────────────────────── */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilePickSheet(options: List<FileSource>) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    ModalBottomSheet(
        onDismissRequest = { FileChooser.dismissChoice() },
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Text(
                "Откуда взять файл", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
            )
            options.forEachIndexed { i, src ->
                val (icon, title, sub) = when (src) {
                    FileSource.PHOTO -> Triple(Icons.Rounded.PhotoCamera, "Камера", "Сделать фото")
                    FileSource.VIDEO -> Triple(Icons.Rounded.Videocam, "Видеокамера", "Снять видео")
                    FileSource.GALLERY -> Triple(Icons.Rounded.PhotoLibrary, "Галерея", "Фото и видео, в том числе из Google Фото")
                    FileSource.FILES -> Triple(Icons.Rounded.Folder, "Файлы", "Документы, загрузки и память телефона")
                }
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .clickable { haptics.tick(); FileChooser.choose(src) }
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier.size(48.dp).clip(uiShape(i)).background(cs.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) { Icon(icon, null, tint = cs.onPrimaryContainer) }
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                        Text(sub, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                    }
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
private fun SitePermDialog(a: SiteAsk) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    val icon = when (a.kind) {
        "geo" -> Icons.Rounded.Place
        "mic" -> Icons.Rounded.Mic
        else -> Icons.Rounded.Videocam
    }
    AlertDialog(
        onDismissRequest = { SitePerms.answer(false) },
        shape = RoundedCornerShape(28.dp),
        icon = {
            Box(
                Modifier.size(56.dp).clip(uiShape(0)).background(cs.primaryContainer),
                contentAlignment = Alignment.Center
            ) { Icon(icon, null, tint = cs.onPrimaryContainer) }
        },
        title = { Text(a.host, textAlign = TextAlign.Center, maxLines = 2, overflow = TextOverflow.Ellipsis) },
        text = {
            Text(
                "Сайт ${a.what}. " + if (a.remember) "Разрешение действует до закрытия браузера." else "Спросим снова в следующий раз.",
                textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = { TextButton(onClick = { haptics.tick(); SitePerms.answer(true) }) { Text("Разрешить") } },
        dismissButton = { TextButton(onClick = { haptics.tick(); SitePerms.answer(false) }) { Text("Запретить") } }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GroupActionsSheet(
    g: TabGroup,
    onRename: () -> Unit,
    onUngroup: () -> Unit,
    onCloseAll: () -> Unit,
    onDismiss: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Row(Modifier.padding(start = 8.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(14.dp).clip(CircleShape).background(g.tint))
                Spacer(Modifier.width(10.dp))
                Text(g.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            listOf(
                Triple(Icons.Rounded.Edit, "Переименовать и цвет", onRename),
                Triple(Icons.Rounded.Close, "Распустить группу", onUngroup),
                Triple(Icons.Rounded.Delete, "Закрыть все вкладки группы", onCloseAll)
            ).forEachIndexed { i, (icon, label, action) ->
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .clickable { haptics.tick(); action() }
                        .padding(horizontal = 12.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(icon, null, tint = if (i == 2) cs.error else cs.onSurfaceVariant)
                    Spacer(Modifier.width(16.dp))
                    Text(label, style = MaterialTheme.typography.bodyLarge, color = if (i == 2) cs.error else cs.onSurface)
                }
            }
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

/* ───────────── Дополнения: профили стран, чистка ссылок, фишинг, страницы ошибок ───────────── */

private class VpnHist(val t: Long, val score: Int, val ping: Int, val speed: Float)

private object Extras {
    var cleanLinks by mutableStateOf(true)
        private set
    var antiPhish by mutableStateOf(true)
        private set
    var autoVpn by mutableStateOf(false)
        private set
    /** Правила для сайтов: хост → код страны. */
    val rules = mutableStateMapOf<String, String>()
    var openVpn: (() -> Unit)? = null
    /** Гостевые вкладки: у каждой свой профиль маскировки. */
    val guest = java.util.WeakHashMap<WebView, MaskProfile>()
    private val deskHandlers = java.util.WeakHashMap<WebView, androidx.webkit.ScriptHandler>()

    const val DESKTOP_JS = """(function(){try{
function def(o,k,v){try{Object.defineProperty(o,k,{get:function(){return v;},configurable:true});}catch(e){}}
def(navigator,'platform','Linux x86_64');
def(navigator,'userAgentData',{mobile:false,platform:'Linux',brands:[{brand:'Chromium',version:'124'},{brand:'Not-A.Brand',version:'99'}],
getHighEntropyValues:function(){return Promise.resolve({platform:'Linux',mobile:false,architecture:'x86',bitness:'64',model:'',platformVersion:'6.5.0',uaFullVersion:'124.0.0.0'});},
toJSON:function(){return {mobile:false,platform:'Linux'};}});
def(screen,'width',1920);def(screen,'height',1080);def(screen,'availWidth',1920);def(screen,'availHeight',1040);
function fix(){var m=document.querySelector('meta[name=viewport]');
if(!m){var h=document.head||document.documentElement;if(!h)return;m=document.createElement('meta');m.name='viewport';h.appendChild(m);}
if(m.getAttribute('content')!=='width=1024')m.setAttribute('content','width=1024');}
fix();document.addEventListener('DOMContentLoaded',fix);
new MutationObserver(fix).observe(document,{childList:true,subtree:true,attributes:true,attributeFilter:['content']});
}catch(e){}})();"""

    /** Версия для компьютера по-настоящему: UA, платформа, ширина страницы 1024. */
    fun applyDesktop(wv: WebView, on: Boolean) {
        val s = wv.settings
        s.userAgentString = if (on) DESKTOP_UA else (guest[wv]?.let { Security.guestUa(wv.context, it) } ?: Security.baseUa(wv.context))
        s.useWideViewPort = true
        s.loadWithOverviewMode = true
        runCatching { deskHandlers.remove(wv)?.remove() }
        if (on && Security.docStart) {
            runCatching { deskHandlers[wv] = WebViewCompat.addDocumentStartJavaScript(wv, DESKTOP_JS, setOf("*")) }
        }
    }

    fun guestProfile(c: Country): MaskProfile {
        val sizes = listOf(360 to 800, 393 to 851, 412 to 915, 390 to 844)
        val sz = sizes.random()
        return MaskProfile(tz = c.tz, lang = c.tag, sw = sz.first, sh = sz.second, cores = listOf(4, 8).random(), mem = listOf(4, 6, 8).random())
    }

    private fun siteIcon(host: String, fav: android.graphics.Bitmap?): android.graphics.Bitmap {
        val size = 432
        val bmp = android.graphics.Bitmap.createBitmap(size, size, android.graphics.Bitmap.Config.ARGB_8888)
        val c = android.graphics.Canvas(bmp)
        if (fav != null && fav.width >= 24) {
            c.drawColor(0xFFFFFFFF.toInt())
            val d = 216
            val r = android.graphics.Rect((size - d) / 2, (size - d) / 2, (size + d) / 2, (size + d) / 2)
            c.drawBitmap(fav, null, r, android.graphics.Paint(android.graphics.Paint.FILTER_BITMAP_FLAG))
        } else {
            val hue = ((host.hashCode() and 0x7fffffff) % 360).toFloat()
            c.drawColor(android.graphics.Color.HSVToColor(floatArrayOf(hue, 0.55f, 0.72f)))
            val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG)
            paint.color = 0xFFFFFFFF.toInt()
            paint.textSize = 190f
            paint.textAlign = android.graphics.Paint.Align.CENTER
            paint.typeface = android.graphics.Typeface.DEFAULT_BOLD
            val letter = host.removePrefix("www.").firstOrNull()?.uppercaseChar()?.toString() ?: "S"
            c.drawText(letter, size / 2f, size / 2f + 66f, paint)
        }
        return bmp
    }

    /** Ярлык сайта на главном экране. false — лаунчер не поддерживает. */
    fun pinSite(ctx: Context, url: String, title: String, fav: android.graphics.Bitmap?): Boolean {
        if (!androidx.core.content.pm.ShortcutManagerCompat.isRequestPinShortcutSupported(ctx)) return false
        val host = hostOf(url)
        val label = title.ifBlank { host }.take(24)
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).setClass(ctx, MainActivity::class.java)
        val info = androidx.core.content.pm.ShortcutInfoCompat.Builder(ctx, "site_" + url.hashCode())
            .setShortLabel(label)
            .setLongLabel(label)
            .setIcon(androidx.core.graphics.drawable.IconCompat.createWithAdaptiveBitmap(siteIcon(host, fav)))
            .setIntent(intent)
            .build()
        return androidx.core.content.pm.ShortcutManagerCompat.requestPinShortcut(ctx, info, null)
    }
    /** История проверок VPN (последние 8). */
    val hist = mutableStateListOf<VpnHist>()
    private var prefs: SharedPreferences? = null
    private val allowed: MutableSet<String> = java.util.Collections.synchronizedSet(HashSet<String>())

    @Volatile private var cPrimary = 0xFF6750A4.toInt()
    @Volatile private var cOnPrimary = 0xFFFFFFFF.toInt()
    @Volatile private var cSurface = 0xFFFEF7FF.toInt()
    @Volatile private var cOnSurface = 0xFF1D1B20.toInt()
    @Volatile private var cContainer = 0xFFECE6F0.toInt()
    @Volatile private var cVariant = 0xFF49454F.toInt()
    @Volatile private var cError = 0xFFB3261E.toInt()
    @Volatile private var cOnError = 0xFFFFFFFF.toInt()

    val PAGE_TITLES = setOf("Не удалось открыть страницу", "Подозрительный сайт")

    /** Случайный ключ на запуск: его знает только приложение, поэтому страницы сайтов не могут сами нажимать внутренние ссылки. */
    val token: String = java.util.UUID.randomUUID().toString()

    fun init(p: SharedPreferences) {
        prefs = p
        cleanLinks = p.getBoolean("clean_links", true)
        antiPhish = p.getBoolean("anti_phish", true)
        autoVpn = p.getBoolean("geo_auto_vpn", false)
        hist.clear()
        runCatching {
            val a = JSONArray(p.getString("vpn_hist", "[]") ?: "[]")
            for (i in 0 until a.length()) {
                val o = a.getJSONObject(i)
                hist.add(VpnHist(o.getLong("t"), o.getInt("s"), o.getInt("p"), o.getDouble("v").toFloat()))
            }
        }
        rules.clear()
        runCatching {
            val o = JSONObject(p.getString("geo_rules", "{}") ?: "{}")
            o.keys().forEach { k -> rules[k] = o.getString(k) }
        }
    }

    fun setColors(primary: Int, onPrimary: Int, surface: Int, onSurface: Int, container: Int, variant: Int, error: Int, onError: Int) {
        cPrimary = primary
        cOnPrimary = onPrimary
        cSurface = surface
        cOnSurface = onSurface
        cContainer = container
        cVariant = variant
        cError = error
        cOnError = onError
    }

    private fun saveHist() {
        val a = JSONArray()
        hist.forEach { a.put(JSONObject().put("t", it.t).put("s", it.score).put("p", it.ping).put("v", it.speed.toDouble())) }
        prefs?.edit()?.putString("vpn_hist", a.toString())?.apply()
    }

    fun addHist(score: Int, ping: Int, speed: Float) {
        hist.add(0, VpnHist(System.currentTimeMillis(), score, ping, speed))
        while (hist.size > 8) hist.removeAt(hist.size - 1)
        saveHist()
    }

    fun clearHist() {
        hist.clear()
        saveHist()
    }

    fun setClean(on: Boolean) {
        cleanLinks = on
        prefs?.edit()?.putBoolean("clean_links", on)?.apply()
    }

    fun setPhish(on: Boolean) {
        antiPhish = on
        prefs?.edit()?.putBoolean("anti_phish", on)?.apply()
    }

    fun changeAutoVpn(on: Boolean) {
        autoVpn = on
        prefs?.edit()?.putBoolean("geo_auto_vpn", on)?.apply()
    }

    private fun saveRules() {
        val o = JSONObject()
        rules.forEach { (k, v) -> o.put(k, v) }
        prefs?.edit()?.putString("geo_rules", o.toString())?.apply()
    }

    fun setRule(host: String, code: String) {
        rules[host] = code
        saveRules()
    }

    fun removeRule(host: String) {
        rules.remove(host)
        saveRules()
    }

    fun ruleFor(host: String): String? {
        if (rules.isEmpty()) return null
        val h = host.lowercase().removePrefix("www.")
        rules[h]?.let { return it }
        return rules.entries.firstOrNull { h.endsWith("." + it.key) }?.value
    }

    /** Выбирает профиль страны для сайта до того, как он начнёт загружаться. */
    fun prepareSite(wv: WebView, url: String) {
        if (guest.containsKey(wv)) return
        val h = runCatching { Uri.parse(url).host }.getOrNull().orEmpty()
        val code = if (Security.masking && h.isNotEmpty()) ruleFor(h) else null
        if (code != Security.siteCode) Security.setSite(code, wv)
    }

    /* ── Чистка ссылок ── */

    private val TRACK = setOf(
        "fbclid", "gclid", "gclsrc", "dclid", "gbraid", "wbraid", "msclkid", "yclid", "ysclid", "twclid", "ttclid",
        "li_fat_id", "igshid", "mc_cid", "mc_eid", "_hsenc", "_hsmi", "mkt_tok", "_openstat", "vero_id", "wickedid",
        "oly_enc_id", "oly_anon_id", "rb_clickid", "s_cid", "_gl", "_ga", "ref_src", "fb_action_ids", "fb_action_types",
        "fb_source"
    )

    fun clean(url: String): String {
        if (!cleanLinks) return url
        return try {
            val u = Uri.parse(url)
            if (u.scheme != "http" && u.scheme != "https") return url
            val names = u.queryParameterNames
            if (names.isEmpty()) return url
            val drop = names.filter { n -> val l = n.lowercase(); l.startsWith("utm_") || l in TRACK }
            if (drop.isEmpty()) return url
            val b = u.buildUpon().clearQuery()
            names.filter { it !in drop }.forEach { n ->
                u.getQueryParameters(n).forEach { v -> b.appendQueryParameter(n, v) }
            }
            b.build().toString()
        } catch (_: Exception) {
            url
        }
    }

    /* ── Защита от фишинга ── */

    fun regDomain(host: String): String = PhishCheck.regDomain(host)

    fun allow(host: String) {
        allowed.add(regDomain(host))
    }

    /** Причина, по которой адрес похож на подделку, или null. */
    fun check(uri: Uri): String? {
        val host = uri.host?.lowercase() ?: return null
        return PhishCheck.check(host, uri.userInfo, allowed)
    }

    fun guard(uri: Uri): WebResourceResponse? {
        if (!antiPhish) return null
        val why = check(uri) ?: return null
        val html = phishPage(uri.toString(), why)
        return WebResourceResponse(
            "text/html", "utf-8", 200, "OK", mapOf("Cache-Control" to "no-store"),
            ByteArrayInputStream(html.toByteArray(Charsets.UTF_8))
        )
    }

    /* ── Страницы ── */

    private fun hex(c: Int) = String.format("#%06X", c and 0xFFFFFF)

    private fun esc(s: String) = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;")

    private fun enc(s: String) = java.net.URLEncoder.encode(s, "UTF-8")

    private const val GLOBE_OFF =
        "<circle cx=\"12\" cy=\"12\" r=\"9\"/><path d=\"M3 12h18M12 3c3 3.5 3 14.5 0 18M12 3c-3 3.5-3 14.5 0 18\"/><path d=\"M4 4l16 16\" stroke-width=\"2.2\"/>"
    private const val SHIELD_WARN =
        "<path d=\"M12 3l8 3v5c0 5-3.5 8.5-8 10-4.5-1.5-8-5-8-10V6z\"/><path d=\"M12 8v5M12 16.5v.01\" stroke-width=\"2.2\"/>"

    private fun shell(
        danger: Boolean, glyph: String, title: String, text: String,
        tips: List<String>, buttons: String, tech: String
    ): String {
        val bg = hex(cSurface)
        val fg = hex(cOnSurface)
        val card = hex(cContainer)
        val sub = hex(cVariant)
        val ac = hex(if (danger) cError else cPrimary)
        val onAc = hex(if (danger) cOnError else cOnPrimary)
        val li = tips.joinToString("") { "<li>" + esc(it) + "</li>" }
        val tipsHtml = if (tips.isEmpty()) "" else "<div class=\"c\"><div class=\"h\">Что можно сделать</div><ul>$li</ul></div>"
        return """<!doctype html><html><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<meta name="color-scheme" content="light dark">
<title>${esc(title)}</title>
<style>
*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
html,body{margin:0;background:$bg;color:$fg;font-family:Roboto,system-ui,sans-serif}
.w{min-height:100vh;display:flex;flex-direction:column;justify-content:center;padding:28px 22px 36px;max-width:560px;margin:0 auto}
.i{width:88px;height:88px;border-radius:30px;background:${ac}22;display:flex;align-items:center;justify-content:center;margin-bottom:22px}
h1{font-size:27px;line-height:1.2;margin:0 0 10px;font-weight:700}
p{font-size:16px;line-height:1.5;margin:0 0 22px;color:$sub}
.c{background:$card;border-radius:26px;padding:18px 20px;margin-bottom:22px}
.h{font-size:13px;font-weight:600;letter-spacing:.3px;color:$sub;margin-bottom:8px;text-transform:uppercase}
ul{margin:0;padding-left:20px}li{font-size:15px;line-height:1.45;margin:6px 0}
.b{display:block;text-align:center;text-decoration:none;font-size:16px;font-weight:600;padding:16px 20px;border-radius:999px;margin-bottom:10px}
.p{background:$ac;color:$onAc}
.s{background:$card;color:$fg}
.o{border:2px solid ${ac}88;color:$ac}
.t{font-size:12px;color:$sub;margin-top:14px;word-break:break-all;opacity:.85;font-family:monospace}
</style></head><body><div class="w">
<div class="i"><svg viewBox="0 0 24 24" width="46" height="46" fill="none" stroke="$ac" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round">$glyph</svg></div>
<h1>${esc(title)}</h1>
<p>$text</p>
$tipsHtml
$buttons
<div class="t">$tech</div>
</div></body></html>"""
    }

    fun errorPage(url: String, code: Int, desc: String): String {
        val d = desc.uppercase()
        val host = esc(hostOf(url))
        val kind = when {
            d.contains("INTERNET_DISCONNECTED") || d.contains("NETWORK_CHANGED") || d.contains("ADDRESS_UNREACHABLE") ||
                d.contains("NETWORK_UNREACHABLE") -> 0
            code == -2 || d.contains("NAME_NOT_RESOLVED") -> 1
            code == -8 || d.contains("TIMED_OUT") -> 2
            code == -11 || d.contains("CERT") || d.contains("SSL") -> 3
            code == -9 || d.contains("TOO_MANY_REDIRECTS") -> 5
            d.contains("ABORTED") || d.contains("RESET") || d.contains("CLOSED") || d.contains("EMPTY_RESPONSE") ||
                code == -6 || code == -7 -> 4
            else -> 6
        }
        val texts = listOf(
            "Телефон не подключён к сети. Включите Wi-Fi или мобильные данные и повторите.",
            "Не получилось найти сервер «$host». Проверьте адрес на опечатки.",
            "Сервер «$host» не ответил вовремя. Возможно, он перегружен или связь слабая.",
            "Не удалось установить безопасное соединение с «$host». Проверьте дату и время на телефоне.",
            "Соединение с «$host» оборвалось. Так бывает при нестабильном VPN или если сайт не пускает такие подключения.",
            "Страница бесконечно перенаправляет с адреса на адрес. Обычно помогает очистка данных сайта.",
            "Что-то пошло не так при загрузке «$host»."
        )
        val heads = listOf(
            "Нет интернета", "Сайт не найден", "Сайт не отвечает", "Соединение не защищено",
            "Соединение прервано", "Слишком много перенаправлений", "Не удалось открыть страницу"
        )
        val tips = ArrayList<String>()
        val vpn = VpnWatch.active
        if (vpn && kind != 0) tips.add("VPN включён: попробуйте другой сервер или отключите его на минуту, чтобы понять, в нём ли дело.")
        when (kind) {
            0 -> tips.add("Проверьте, открываются ли другие сайты.")
            1 -> tips.add("Если адрес верный, смените DNS в настройках сети или повторите позже.")
            2 -> tips.add("Подождите немного и повторите. Если сайт открывается у других, дело в вашей сети.")
            3 -> tips.add("Не вводите пароли на этой странице, пока соединение не станет защищённым.")
            4 -> tips.add("Повторите загрузку: часто со второй попытки всё открывается.")
            5 -> tips.add("Меню ⋮ → «Очистить данные сайтов», затем повторите.")
            else -> tips.add("Повторите загрузку через пару секунд.")
        }
        val extra = if (vpn) "<a class=\"b s\" href=\"sivo-vpn://x?t=$token\">Проверка VPN</a>" else ""
        val buttons = "<a class=\"b p\" href=\"sivo-retry://go?u=${enc(url)}&t=$token\">Повторить</a>" +
            "<a class=\"b s\" href=\"sivo-back://x?t=$token\">Назад</a>" + extra
        val tech = esc(desc.ifBlank { "ERROR" }) + " · код " + code
        return shell(false, GLOBE_OFF, heads[kind], texts[kind], tips, buttons, tech)
    }

    private fun phishPage(url: String, why: String): String {
        val host = esc(hostOf(url))
        val buttons = "<a class=\"b p\" href=\"sivo-back://x?t=$token\">Вернуться</a>" +
            "<a class=\"b o\" href=\"sivo-allow://go?u=${enc(url)}&t=$token\">Всё равно открыть</a>"
        val tips = listOf(
            "Не вводите здесь пароли, коды из СМС и данные карт.",
            "Если ссылку прислали в сообщении, лучше открыть сайт через поиск."
        )
        return shell(
            true, SHIELD_WARN, "Подозрительный сайт",
            "Адрес «$host» похож на подделку. " + esc(why), tips, buttons, esc(url)
        )
    }
}

/* ───────────── Профили стран (карточка в «Маскировке») ───────────── */

private val QUICK_COUNTRIES = listOf("DE", "US", "GB", "FR", "NL", "TR", "JP", "KZ", "PL", "FI", "AE", "GE", "UA", "LT")

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GeoProfilesCard(onPick: (Country) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    var note by remember { mutableStateOf("") }
    var host by remember { mutableStateOf("") }
    var ruleCode by remember { mutableStateOf("DE") }
    val quick = remember { QUICK_COUNTRIES.mapNotNull { COUNTRIES[it] } }
    Surface(shape = RoundedCornerShape(28.dp), color = cs.surfaceContainerHigh) {
        Column(Modifier.fillMaxWidth().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(44.dp).clip(RoundedCornerShape(16.dp)).background(cs.primary.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Language, null, tint = cs.primary, modifier = Modifier.size(22.dp)) }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("Профили стран", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        "Один тап ставит часовой пояс и язык страны",
                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                quick.forEach { c ->
                    MaskChip(flagOf(c.code) + " " + c.ru, false) {
                        haptics.tick()
                        onPick(c)
                        note = c.ru + " · " + c.tz + " · " + langName(c.tag)
                    }
                }
            }
            if (note.isNotEmpty()) {
                Text(
                    "Выбрано: $note. Нажмите «Сохранить», чтобы применить.",
                    style = MaterialTheme.typography.bodySmall, color = cs.primary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Автоподбор по VPN", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "При включении VPN страна определяется сама, без вопросов.",
                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(checked = Extras.autoVpn, onCheckedChange = { Extras.changeAutoVpn(it) })
            }
            Spacer(Modifier.height(16.dp))
            Text("Для отдельных сайтов", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text(
                "Заходите на сайт, и профиль страны включится сам. Работает в режимах «Маскировка» и выше.",
                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
            )
            Extras.rules.entries.sortedBy { it.key }.forEach { e ->
                val c = COUNTRIES[e.value]
                Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        e.key, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f), maxLines = 1
                    )
                    Text(
                        if (c != null) flagOf(c.code) + " " + c.ru else e.value,
                        style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant
                    )
                    IconButton(onClick = { haptics.tick(); Extras.removeRule(e.key) }, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.Rounded.Close, "Убрать", tint = cs.onSurfaceVariant, modifier = Modifier.size(18.dp))
                    }
                }
            }
            OutlinedTextField(
                value = host, onValueChange = { host = it.take(60) },
                label = { Text("Сайт, например amazon.de") }, singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
            )
            Spacer(Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                quick.forEach { c -> MaskChip(flagOf(c.code) + " " + c.ru, ruleCode == c.code) { ruleCode = c.code } }
            }
            Spacer(Modifier.height(8.dp))
            val clean = host.trim().lowercase().removePrefix("https://").removePrefix("http://")
                .removePrefix("www.").substringBefore('/')
            Button(
                enabled = clean.contains('.') && clean.length >= 4,
                onClick = { haptics.tick(); Extras.setRule(clean, ruleCode); host = "" },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.Add, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Добавить правило")
            }
        }
    }
}

/* ───────────── «Как вас видят сайты» ───────────── */

private class SeenItem(val title: String, val seen: String, val real: String, val hidden: Boolean)

@Composable
private fun SeenByScreen(onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val items = remember(Security.rev, Security.mode, VpnWatch.active) {
        val m = Security.masking
        val p = Security.eff()
        val realTz = java.util.TimeZone.getDefault().id
        val realLang = Locale.getDefault().toLanguageTag()
        val cfg = context.resources.configuration
        val realScreen = cfg.screenWidthDp.toString() + "×" + cfg.screenHeightDp
        val realDev = Build.MANUFACTURER.replaceFirstChar { it.uppercase() } + " " + Build.MODEL
        val mem = android.app.ActivityManager.MemoryInfo()
        (context.getSystemService(Context.ACTIVITY_SERVICE) as? android.app.ActivityManager)?.getMemoryInfo(mem)
        val realMem = Math.max(1L, Math.round(mem.totalMem / 1073741824.0)).toString() + " ГБ"
        val list = ArrayList<SeenItem>()
        fun add(title: String, bit: Int, seen: String, real: String) {
            val on = m && Security.has(bit)
            list.add(SeenItem(title, if (on) seen else real, real, on && seen != real))
        }
        add("Часовой пояс", MASK_TZ, p.tz, realTz)
        add("Язык", MASK_LANG, p.lang, realLang)
        add("Экран", MASK_SCREEN, p.sw.toString() + "×" + p.sh, realScreen)
        add("Устройство", MASK_DEV, p.model, realDev)
        add("Версия Android", MASK_DEV, p.android.toString(), Build.VERSION.RELEASE)
        add("Ядра процессора", MASK_HW, p.cores.toString(), Runtime.getRuntime().availableProcessors().toString())
        add("Память", MASK_HW, p.mem.toString() + " ГБ", realMem)
        add("Видеокарта", MASK_GPU, p.gpuR, "настоящая")
        add("Сеть", MASK_NET, "обобщённая", "как есть")
        if (VpnWatch.active) {
            val guarded = Security.masking && Security.hideVpn
            list.add(
                SeenItem(
                    "Адрес через WebRTC", if (guarded) "скрыт" else "может показаться",
                    "может показаться", guarded
                )
            )
        }
        list
    }
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Column(Modifier.fillMaxSize().statusBarsPadding()) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Закрыть") }
                    Column(Modifier.weight(1f)) {
                        Text("Как вас видят сайты", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text(
                            "Режим защиты: " + Security.name, style = MaterialTheme.typography.bodySmall,
                            color = cs.onSurfaceVariant
                        )
                    }
                }
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (!Security.masking) {
                        Surface(shape = RoundedCornerShape(24.dp), color = cs.errorContainer) {
                            Text(
                                "Сейчас сайты видят настоящие данные. Выберите режим «Маскировка» или выше в настройках защиты.",
                                style = MaterialTheme.typography.bodyMedium, color = cs.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                    items.forEach { it0 ->
                        Surface(shape = RoundedCornerShape(22.dp), color = cs.surfaceContainerHigh) {
                            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(it0.title, style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
                                    Text(it0.seen, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                    if (it0.hidden) {
                                        Text(
                                            "На самом деле: " + it0.real, style = MaterialTheme.typography.bodySmall,
                                            color = cs.onSurfaceVariant
                                        )
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    if (it0.hidden) "Скрыто" else "Как есть",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (it0.hidden) OkColor else cs.onSurfaceVariant
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

/* ───────────── Приватность сайта ───────────── */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SitePrivacySheet(tab: BrowserTab, onDismiss: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val host = hostOf(tab.url)
    val https = tab.url.startsWith("https://")
    val cm = if (tab.incognito) Incognito.cookies() else CookieManager.getInstance()
    val cookies = remember(tab.url) {
        runCatching { cm.getCookie(tab.url)?.split(';')?.count { it.isNotBlank() } ?: 0 }.getOrDefault(0)
    }
    val mine = Extras.regDomain(host)
    val third = remember(tab.url, tab.loading) {
        tab.reqHosts.map { Extras.regDomain(it) }.filter { it != mine }.distinct().sorted()
    }
    var score = 100
    if (!https) score -= 35
    score -= Math.min(30, third.size * 2)
    if (cookies > 15) score -= 10 else if (cookies > 5) score -= 5
    if (Security.mode == 0) score -= 5
    score = score.coerceIn(0, 100)
    val color = when {
        score >= 80 -> OkColor
        score >= 55 -> WarnColor
        else -> cs.error
    }
    val verdict = when {
        score >= 80 -> "Хорошо"
        score >= 55 -> "Средне"
        else -> "Слабо"
    }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = cs.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 28.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(72.dp).clip(RoundedCornerShape(26.dp)).background(color.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(score.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = color)
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Приватность: $verdict", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(host, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant, maxLines = 1)
                }
            }
            Spacer(Modifier.height(18.dp))
            PrivRow(if (https) OkColor else cs.error, "Соединение", if (https) "Защищённое (HTTPS)" else "Не защищено (HTTP)")
            PrivRow(
                if (tab.blocked > 0) OkColor else cs.outline, "Заблокировано трекеров и рекламы",
                if (AdBlock.enabled) tab.blocked.toString() else "Блокировка выключена"
            )
            PrivRow(
                if (third.size <= 3) OkColor else if (third.size <= 10) WarnColor else cs.error,
                "Сторонние сайты на странице", third.size.toString()
            )
            if (third.isNotEmpty()) {
                Text(
                    third.take(6).joinToString(", ") + if (third.size > 6) " и ещё " + (third.size - 6) else "",
                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                    modifier = Modifier.padding(start = 26.dp, bottom = 6.dp)
                )
            }
            PrivRow(
                if (cookies <= 5) OkColor else if (cookies <= 15) WarnColor else cs.error,
                "Cookie этого сайта", cookies.toString()
            )
            PrivRow(if (Security.mode >= 2) OkColor else cs.outline, "Режим защиты", Security.name)
            Text(
                "Данные обновляются по мере загрузки страницы.",
                style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
    }
}

@Composable
private fun PrivRow(dot: Color, title: String, value: String) {
    val cs = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Rounded.Circle, null, tint = dot, modifier = Modifier.size(12.dp))
        Spacer(Modifier.width(14.dp))
        Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Spacer(Modifier.width(8.dp))
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = cs.onSurfaceVariant)
    }
}

/* ───────────── Свой загрузчик: пауза и докачка ───────────── */

private object Dl {
    private class Meta(val url: String, val ua: String, val cookie: String, val name: String, val mime: String) {
        var res: String = ""
    }

    private val main = Handler(Looper.getMainLooper())
    private val meta = HashMap<Long, Meta>()
    private val threads = HashMap<Long, Thread>()
    private val stop = java.util.concurrent.ConcurrentHashMap<Long, Boolean>()
    private var prefs: SharedPreferences? = null

    /** Сколько байт уже скачано и текущая скорость (МБ/с). */
    val got = mutableStateMapOf<Long, Long>()
    val speed = mutableStateMapOf<Long, Float>()

    fun init(p: SharedPreferences) {
        if (prefs != null) return
        prefs = p
        runCatching {
            val o = JSONObject(p.getString("dl_meta", "{}") ?: "{}")
            o.keys().forEach { k ->
                val j = o.getJSONObject(k)
                // cookie лежат зашифрованными ключом телефона; старые записи в открытом виде не читаем
                val m = Meta(j.getString("u"), j.optString("a"), Vault.decrypt(j.optString("c")).orEmpty(), j.getString("n"), j.optString("m"))
                m.res = j.optString("r")
                meta[k.toLong()] = m
            }
        }
    }

    private fun save() {
        val o = JSONObject()
        meta.forEach { (k, m) ->
            o.put(k.toString(), JSONObject().put("u", m.url).put("a", m.ua).put("c", if (m.cookie.isEmpty()) "" else Vault.encrypt(m.cookie).orEmpty()).put("n", m.name).put("m", m.mime).put("r", m.res))
        }
        prefs?.edit()?.putString("dl_meta", o.toString())?.apply()
    }

    private fun part(ctx: Context, id: Long): File {
        val dir = File(ctx.getExternalFilesDir(null) ?: ctx.filesDir, "dl")
        dir.mkdirs()
        return File(dir, (-id).toString() + ".part")
    }

    fun start(ctx: Context, url: String, ua: String, cookie: String, name: String, mime: String, length: Long) {
        val id = -System.currentTimeMillis()
        // имя файла приходит от сайта: оставляем только последнюю часть пути без точек в начале
        val safe = name.substringAfterLast('/').substringAfterLast('\\').trimStart('.').ifBlank { "file" }
        meta[id] = Meta(url, ua, cookie, safe, mime)
        save()
        DownloadStore.start(id, safe, mime, length)
        run(ctx.applicationContext, id)
    }

    fun pause(id: Long) {
        stop[id] = true
    }

    fun resume(ctx: Context, id: Long) {
        run(ctx.applicationContext, id)
    }

    fun cancel(ctx: Context, id: Long) {
        stop[id] = true
        val m = meta.remove(id)
        runCatching { part(ctx, id).delete() }
        if (m != null && m.res.isNotEmpty()) {
            runCatching { ctx.contentResolver.delete(Uri.parse(m.res), null, null) }
            runCatching {
                val u = Uri.parse(m.res)
                if (u.scheme == "file") File(u.path.orEmpty()).delete()
            }
        }
        got.remove(id)
        speed.remove(id)
        save()
    }

    fun uriOf(id: Long): Uri? {
        val r = meta[id]?.res.orEmpty()
        if (r.isEmpty()) return null
        val u = Uri.parse(r)
        return if (u.scheme == "content") u else null
    }

    private fun finish(ctx: Context, id: Long, f: File): Int {
        val m = meta[id] ?: return 2
        return try {
            if (Build.VERSION.SDK_INT >= 29) {
                val cv = android.content.ContentValues()
                cv.put(MediaStore.MediaColumns.DISPLAY_NAME, m.name)
                cv.put(MediaStore.MediaColumns.MIME_TYPE, m.mime.ifBlank { "application/octet-stream" })
                cv.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                val uri = ctx.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv) ?: return 2
                val out = ctx.contentResolver.openOutputStream(uri) ?: return 2
                out.use { o -> f.inputStream().use { it.copyTo(o) } }
                m.res = uri.toString()
            } else {
                val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                dir.mkdirs()
                val dest = File(dir, m.name)
                f.copyTo(dest, true)
                m.res = Uri.fromFile(dest).toString()
            }
            f.delete()
            save()
            1
        } catch (_: Exception) {
            2
        }
    }

    private fun run(ctx: Context, id: Long) {
        val m = meta[id] ?: return
        if (threads[id]?.isAlive == true) return
        stop.remove(id)
        DownloadStore.setStatus(id, 0, -1L)
        val t = Thread {
            var status = 3
            var total = -1L
            try {
                val f = part(ctx, id)
                var have = if (f.exists()) f.length() else 0L
                var target = URL(m.url)
                var withCookie = true
                var hops = 0
                var c = target.openConnection() as HttpURLConnection
                while (true) {
                    c = target.openConnection() as HttpURLConnection
                    c.connectTimeout = 15000
                    c.readTimeout = 20000
                    // перенаправления ведём сами: cookie не должны уйти на чужой сайт, а https не должен скатиться в http
                    c.instanceFollowRedirects = false
                    if (m.ua.isNotBlank()) c.setRequestProperty("User-Agent", m.ua)
                    if (withCookie && m.cookie.isNotBlank()) c.setRequestProperty("Cookie", m.cookie)
                    if (have > 0) c.setRequestProperty("Range", "bytes=" + have + "-")
                    val rc = c.responseCode
                    if (rc == 301 || rc == 302 || rc == 303 || rc == 307 || rc == 308) {
                        val loc = c.getHeaderField("Location")
                        c.disconnect()
                        hops++
                        if (loc == null || hops > 5) throw java.io.IOException("Слишком много перенаправлений")
                        val hop = UrlSafety.redirect(target, loc, withCookie)
                            ?: throw java.io.IOException("Перенаправление отклонено: недопустимый или незащищённый адрес")
                        withCookie = hop.withCookie
                        target = hop.url
                        continue
                    }
                    break
                }
                val code = c.responseCode
                if (code == 416) {
                    status = finish(ctx, id, f)
                } else if (code == 200 || code == 206) {
                    if (code == 200) have = 0L
                    val len = c.contentLengthLong
                    total = if (len > 0) len + have else -1L
                    c.getHeaderField("Content-Range")?.substringAfter('/')?.toLongOrNull()?.let { total = it }
                    var done = have
                    var finished = false
                    var lastT = System.currentTimeMillis()
                    var lastB = done
                    c.inputStream.use { ins ->
                        java.io.FileOutputStream(f, have > 0).use { out ->
                            val buf = ByteArray(64 * 1024)
                            while (true) {
                                if (stop[id] == true) break
                                val n = ins.read(buf)
                                if (n < 0) {
                                    finished = true
                                    break
                                }
                                out.write(buf, 0, n)
                                done += n
                                val now = System.currentTimeMillis()
                                if (now - lastT >= 300) {
                                    val sp = (done - lastB) / 1048576f / ((now - lastT) / 1000f)
                                    val d = done
                                    val tt = total
                                    lastT = now
                                    lastB = done
                                    main.post {
                                        got[id] = d
                                        speed[id] = sp
                                        if (id == DownloadStore.bannerId && tt > 0) {
                                            DownloadStore.progress = (d.toFloat() / tt.toFloat()).coerceIn(0f, 1f)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    status = if (finished) finish(ctx, id, f) else 3
                } else {
                    status = 2
                }
                c.disconnect()
            } catch (_: Exception) {
                status = 3
            }
            val st = status
            val tot = total
            main.post {
                speed.remove(id)
                if (meta.containsKey(id)) DownloadStore.setStatus(id, st, tot)
            }
        }
        threads[id] = t
        t.start()
    }
}

/* ───────────── Аккаунты: зашифрованный файл с данными ───────────── */

private class Acct(val name: String, val uri: String, val salt: String, val keyEnc: String)

private object Accounts {
    private const val MAGIC = "SIVO1"
    private val SKIP = setOf("pw_logins", "wallet_cards", "dl_meta", "downloads", "app_lock", "app_secure")
    private val main = Handler(Looper.getMainLooper())
    private var prefs: SharedPreferences? = null

    val list = mutableStateListOf<Acct>()
    var active by mutableStateOf("")
        private set
    var lastSaved by mutableStateOf(0L)
        private set
    var lastError by mutableStateOf("")
        private set

    /** Пока данные заменяются (вход, переключение, чистый лист), ничего не сохраняем, чтобы не испортить аккаунт. */
    @Volatile var frozen = false
    private var appCtx: Context? = null
    private val lock = Any()
    private val NOISY = listOf("acct_", "wx_", "city_", "widget_", "adblock", "dl_", "downloads")

    private val saver = Runnable {
        val c = appCtx
        if (c != null && active.isNotEmpty() && !frozen) Thread { saveNow(c) }.start()
    }

    /** Любое изменение данных запускает сохранение через несколько секунд, не дожидаясь закрытия браузера. */
    private val prefListener = SharedPreferences.OnSharedPreferenceChangeListener { _, k ->
        if (k != null && NOISY.none { k.startsWith(it) }) dirty()
    }

    fun attach(ctx: Context) {
        appCtx = ctx
    }

    fun dirty() {
        if (active.isEmpty() || frozen) return
        main.removeCallbacks(saver)
        main.postDelayed(saver, 5000)
    }

    fun init(p: SharedPreferences) {
        prefs = p
        p.registerOnSharedPreferenceChangeListener(prefListener)
        list.clear()
        runCatching {
            val a = JSONArray(p.getString("acct_list", "[]") ?: "[]")
            for (i in 0 until a.length()) {
                val o = a.getJSONObject(i)
                list.add(Acct(o.getString("n"), o.getString("u"), o.getString("s"), o.getString("k")))
            }
        }
        active = p.getString("acct_active", "") ?: ""
    }

    private fun persist(items: List<Acct>, act: String): Boolean {
        val a = JSONArray()
        items.forEach { a.put(JSONObject().put("n", it.name).put("u", it.uri).put("s", it.salt).put("k", it.keyEnc)) }
        return prefs?.edit()?.putString("acct_list", a.toString())?.putString("acct_active", act)
            ?.putBoolean("acct_asked", true)?.commit() ?: false
    }

    private fun b64(b: ByteArray): String = android.util.Base64.encodeToString(b, android.util.Base64.NO_WRAP)
    private fun b64d(s: String): ByteArray = android.util.Base64.decode(s, android.util.Base64.NO_WRAP)

    private fun derive(pass: String, salt: ByteArray): ByteArray = AccountCrypto.deriveKey(pass, salt)

    private fun seal(key: ByteArray, salt: ByteArray, plain: ByteArray): ByteArray = AccountCrypto.seal(key, salt, plain)

    private fun unseal(key: ByteArray, data: ByteArray): ByteArray? = AccountCrypto.unseal(key, data)

    private fun isSivo(d: ByteArray): Boolean = AccountCrypto.isSivo(d)

    private fun davOf(loc: String): Pair<Dav.Cfg, String>? {
        val raw = Vault.decrypt(loc.removePrefix("dav:")) ?: return null
        val j = JSONObject(raw)
        return Pair(Dav.Cfg(j.getString("b"), j.getString("u"), j.getString("p")), j.getString("n"))
    }

    /** Адрес хранения в облаке: данные для входа шифруются ключом телефона. */
    fun davLoc(base: String, user: String, pass: String, fileName: String): String? {
        val enc = Vault.encrypt(
            JSONObject().put("b", base).put("u", user).put("p", pass).put("n", fileName).toString()
        ) ?: return null
        return "dav:" + enc
    }

    fun davCfgOf(base: String, user: String, pass: String) = Dav.Cfg(base.trim(), user.trim(), pass)

    /** Данные для входа на сервер выводятся из пароля отдельно от ключа шифрования, сервер пароль не видит. */
    fun authSecret(user: String, pass: String): String = AccountCrypto.authSecret(user, pass)

    fun srvLoc(user: String, secret: String): String? {
        val enc = Vault.encrypt(
            JSONObject().put("u", Srv.url).put("k", Srv.key).put("n", user).put("a", secret).toString()
        ) ?: return null
        return "srv:" + enc
    }

    private fun srvOf(loc: String): Srv.Cfg? {
        val raw = Vault.decrypt(loc.removePrefix("srv:")) ?: return null
        val j = JSONObject(raw)
        return Srv.Cfg(j.getString("u"), j.getString("k"), j.getString("n"), j.getString("a"))
    }

    /** Регистрация на сервере Sivo и первый аккаунт на нём. */
    fun createServer(ctx: Context, user: String, pass: String): String? {
        if (!Srv.configured) return "Сначала укажите адрес и ключ сервера"
        val u = user.trim().lowercase()
        val loc = srvLoc(u, authSecret(u, pass)) ?: return "Не удалось защитить данные входа"
        try {
            Srv.register(srvOf(loc) ?: return "Не удалось защитить данные входа")
        } catch (e: Exception) {
            return e.message ?: "Нет связи с сервером"
        }
        return create(ctx, u, pass, loc)
    }

    /** Вход на новом телефоне по имени и паролю. null — успех, затем перезапуск. */
    fun loginServer(ctx: Context, user: String, pass: String): String? {
        if (!Srv.configured) return "Сначала укажите адрес и ключ сервера"
        val u = user.trim().lowercase()
        val loc = srvLoc(u, authSecret(u, pass)) ?: return "Не удалось защитить данные входа"
        return login(ctx, loc, pass)
    }

    private fun write(ctx: Context, loc: String, bytes: ByteArray) {
        if (loc.startsWith("srv:")) {
            Srv.save(srvOf(loc) ?: throw java.io.IOException("Нет доступа к данным входа"), bytes)
            return
        }
        if (loc.startsWith("dav:")) {
            val d = davOf(loc) ?: throw java.io.IOException("Нет доступа к данным облака")
            Dav.put(d.first, d.second, bytes)
            return
        }
        val o = ctx.contentResolver.openOutputStream(Uri.parse(loc), "wt") ?: throw java.io.IOException("no stream")
        o.use { it.write(bytes) }
    }

    private fun read(ctx: Context, loc: String): ByteArray {
        if (loc.startsWith("srv:")) {
            return Srv.load(srvOf(loc) ?: throw java.io.IOException("Нет доступа к данным входа"))
        }
        if (loc.startsWith("dav:")) {
            val d = davOf(loc) ?: throw java.io.IOException("Нет доступа к данным облака")
            return Dav.get(d.first, d.second)
        }
        val i = ctx.contentResolver.openInputStream(Uri.parse(loc)) ?: throw java.io.IOException("no stream")
        return i.use { it.readBytes() }
    }

    @Suppress("UNCHECKED_CAST")
    private fun putAny(ed: SharedPreferences.Editor, k: String, v: Any?) {
        when (v) {
            is String -> ed.putString(k, v)
            is Boolean -> ed.putBoolean(k, v)
            is Int -> ed.putInt(k, v)
            is Long -> ed.putLong(k, v)
            is Float -> ed.putFloat(k, v)
            is Set<*> -> ed.putStringSet(k, v as Set<String>)
        }
    }

    /** Все данные браузера одним документом. Пароли и карточки расшифровываются ключом телефона. */
    private fun build(p: SharedPreferences, name: String): ByteArray {
        val root = JSONObject()
        root.put("v", 1).put("name", name).put("time", System.currentTimeMillis())
        val pj = JSONObject()
        for ((k, v) in p.all) {
            if (k.startsWith("acct_") || k in SKIP) continue
            val o = JSONObject()
            when (v) {
                is String -> o.put("t", "s").put("v", v)
                is Boolean -> o.put("t", "b").put("v", v)
                is Int -> o.put("t", "i").put("v", v)
                is Long -> o.put("t", "l").put("v", v)
                is Float -> o.put("t", "f").put("v", v.toDouble())
                is Set<*> -> o.put("t", "x").put("v", JSONArray(v.map { it.toString() }))
                else -> continue
            }
            pj.put(k, o)
        }
        root.put("prefs", pj)
        val lg = JSONArray()
        PasswordStore.items.toList().forEach {
            val pw = Vault.decrypt(it.enc) ?: return@forEach
            lg.put(JSONObject().put("i", it.id).put("h", it.host).put("u", it.user).put("p", pw))
        }
        root.put("logins", lg)
        val cd = JSONArray()
        WalletStore.items.toList().forEach {
            val num = Vault.decrypt(it.enc) ?: return@forEach
            cd.put(
                JSONObject().put("i", it.id).put("b", it.brand).put("l", it.last4).put("x", it.exp)
                    .put("h", it.holder).put("n", num)
            )
        }
        root.put("cards", cd)
        return root.toString().toByteArray(Charsets.UTF_8)
    }

    /** Заменяет данные на телефоне данными из файла. Данные самих аккаунтов остаются. */
    private fun apply(p: SharedPreferences, root: JSONObject): Boolean {
        val keep = p.all.filterKeys { it.startsWith("acct_") }
        val ed = p.edit()
        ed.clear()
        keep.forEach { (k, v) -> putAny(ed, k, v) }
        val pj = root.getJSONObject("prefs")
        pj.keys().forEach { k ->
            val o = pj.getJSONObject(k)
            when (o.getString("t")) {
                "s" -> ed.putString(k, o.getString("v"))
                "b" -> ed.putBoolean(k, o.getBoolean("v"))
                "i" -> ed.putInt(k, o.getInt("v"))
                "l" -> ed.putLong(k, o.getLong("v"))
                "f" -> ed.putFloat(k, o.getDouble("v").toFloat())
                "x" -> {
                    val a = o.getJSONArray("v")
                    val s = HashSet<String>()
                    for (i in 0 until a.length()) s.add(a.getString(i))
                    ed.putStringSet(k, s)
                }
            }
        }
        val lg = JSONArray()
        val la = root.optJSONArray("logins")
        if (la != null) {
            for (i in 0 until la.length()) {
                val o = la.getJSONObject(i)
                val e = Vault.encrypt(o.getString("p")) ?: continue
                lg.put(JSONObject().put("i", o.getLong("i")).put("h", o.getString("h")).put("u", o.getString("u")).put("e", e))
            }
        }
        ed.putString("pw_logins", lg.toString())
        val cd = JSONArray()
        val ca = root.optJSONArray("cards")
        if (ca != null) {
            for (i in 0 until ca.length()) {
                val o = ca.getJSONObject(i)
                val e = Vault.encrypt(o.getString("n")) ?: continue
                cd.put(
                    JSONObject().put("i", o.getLong("i")).put("b", o.getString("b")).put("l", o.getString("l"))
                        .put("x", o.getString("x")).put("h", o.getString("h")).put("e", e)
                )
            }
        }
        ed.putString("wallet_cards", cd.toString())
        return ed.commit()
    }

    /** Создаёт аккаунт из текущих данных телефона. Выполнять не на главном потоке. */
    fun create(ctx: Context, name: String, pass: String, loc: String): String? {
        val p = prefs ?: return "Нет доступа к данным"
        if (name.isBlank()) return "Введите имя"
        if (list.any { it.name.equals(name, true) }) return "Такой аккаунт уже есть"
        return try {
            val salt = ByteArray(16)
            java.security.SecureRandom().nextBytes(salt)
            val key = derive(pass, salt)
            val keyEnc = Vault.encrypt(b64(key)) ?: return "Не удалось защитить ключ на телефоне"
            write(ctx, loc, seal(key, salt, build(p, name)))
            val a = Acct(name, loc, b64(salt), keyEnc)
            main.post {
                list.add(a)
                active = name
                lastSaved = System.currentTimeMillis()
                persist(list.toList(), name)
            }
            null
        } catch (e: Exception) {
            "Не удалось сохранить: " + (e.message ?: "")
        }
    }

    /** Новый аккаунт с хранением в облаке (WebDAV). */
    fun createCloud(ctx: Context, name: String, pass: String, base: String, user: String, pw: String): String? {
        val loc = davLoc(base.trim(), user.trim(), pw, "Sivo-" + name + ".sivo") ?: return "Не удалось защитить пароль облака"
        try {
            Dav.check(davCfgOf(base, user, pw))
        } catch (e: Exception) {
            return e.message ?: "Нет связи с облаком"
        }
        return create(ctx, name, pass, loc)
    }

    fun saveNow(ctx: Context): Boolean {
        if (frozen) return false
        val p = prefs ?: return false
        val a = list.firstOrNull { it.name == active } ?: return false
        synchronized(lock) {
            return try {
                val key = b64d(Vault.decrypt(a.keyEnc) ?: return false)
                write(ctx, a.uri, seal(key, b64d(a.salt), build(p, a.name)))
                main.post {
                    lastSaved = System.currentTimeMillis()
                    lastError = ""
                }
                true
            } catch (e: Exception) {
                val m = e.message ?: "нет связи"
                main.post { lastError = m }
                false
            }
        }
    }

    fun saveAsync(ctx: Context) {
        if (active.isNotEmpty() && !frozen) Thread { saveNow(ctx) }.start()
    }

    /** Вход по файлу. null — успех, после него нужно перезапустить приложение. */
    fun login(ctx: Context, loc: String, pass: String): String? {
        val p = prefs ?: return "Нет доступа к данным"
        return try {
            val data = read(ctx, loc)
            if (!isSivo(data)) return "Это не файл аккаунта Sivo"
            val salt = data.copyOfRange(MAGIC.length, MAGIC.length + 16)
            val key = derive(pass, salt)
            val plain = unseal(key, data) ?: return "Неверный пароль"
            val root = JSONObject(String(plain, Charsets.UTF_8))
            val name = root.optString("name", "Аккаунт")
            val keyEnc = Vault.encrypt(b64(key)) ?: return "Не удалось защитить ключ на телефоне"
            frozen = true
            if (!apply(p, root)) {
                frozen = false
                return "Не удалось сохранить данные"
            }
            val items = list.filter { it.name != name } + Acct(name, loc, b64(salt), keyEnc)
            persist(items, name)
            null
        } catch (e: Exception) {
            "Не удалось прочитать: " + (e.message ?: "")
        }
    }

    /** Переключение на другой аккаунт этого телефона. null — успех, затем перезапуск. */
    fun switchTo(ctx: Context, name: String): String? {
        val p = prefs ?: return "Нет доступа к данным"
        val a = list.firstOrNull { it.name == name } ?: return "Аккаунт не найден"
        if (active.isNotEmpty()) saveNow(ctx)
        return try {
            val key = b64d(Vault.decrypt(a.keyEnc) ?: return "Ключ утерян. Войдите через файл")
            val data = read(ctx, a.uri)
            val plain = unseal(key, data) ?: return "Файл изменён или повреждён. Войдите через файл"
            val root = JSONObject(String(plain, Charsets.UTF_8))
            frozen = true
            if (!apply(p, root)) {
                frozen = false
                return "Не удалось сохранить данные"
            }
            persist(list.toList(), name)
            null
        } catch (_: Exception) {
            "Файл недоступен. Войдите через файл"
        }
    }

    fun signOut() {
        active = ""
        persist(list.toList(), "")
    }

    fun forget(name: String) {
        list.removeAll { it.name == name }
        if (active == name) active = ""
        persist(list.toList(), active)
    }

    /** Чистый лист: все данные браузера стираются, аккаунты остаются в списке, вход снимается. */
    fun wipe(): Boolean {
        val p = prefs ?: return false
        val keep = p.all.filterKeys { it.startsWith("acct_") }
        val ed = p.edit()
        ed.clear()
        keep.forEach { (k, v) -> putAny(ed, k, v) }
        ed.putString("acct_active", "")
        frozen = true
        val ok = ed.commit()
        if (!ok) frozen = false
        return ok
    }

    fun restart(ctx: Context) {
        val i = ctx.packageManager.getLaunchIntentForPackage(ctx.packageName) ?: return
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        ctx.startActivity(i)
        Runtime.getRuntime().exit(0)
    }
}

@Composable
private fun AcctField(
    value: String, onChange: (String) -> Unit, label: String,
    secret: Boolean = false, icon: ImageVector? = null
) {
    var show by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = value, onValueChange = onChange, label = { Text(label) }, singleLine = true,
        shape = RoundedCornerShape(20.dp),
        leadingIcon = if (icon != null) ({ Icon(icon, null) }) else null,
        trailingIcon = if (secret) ({
            IconButton(onClick = { show = !show }) {
                Icon(if (show) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility, "Показать пароль")
            }
        }) else null,
        visualTransformation = if (secret && !show) androidx.compose.ui.text.input.PasswordVisualTransformation() else VisualTransformation.None,
        modifier = Modifier.fillMaxWidth()
    )
}

/** Круглая аватарка с буквой, цвет зависит от имени. */
@Composable
private fun AcctAvatar(name: String, size: Dp, index: Int = 0, shape: Shape? = null) {
    val hue = ((name.hashCode() and 0x7fffffff) % 360).toFloat()
    val bg = Color.hsv(hue, 0.45f, 0.82f)
    Box(Modifier.size(size).clip(shape ?: uiShape(index)).background(bg), contentAlignment = Alignment.Center) {
        Text(
            name.trim().firstOrNull()?.uppercaseChar()?.toString() ?: "S",
            color = Color(0xFF1B1B1F), fontWeight = FontWeight.Bold, fontSize = (size.value * 0.42f).sp
        )
    }
}

@Composable
private fun AcctPill(text: String, color: Color) {
    Surface(shape = CircleShape, color = color.copy(alpha = 0.16f)) {
        Text(
            text, color = color, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun AcctRow(icon: ImageVector, title: String, sub: String, tint: Color, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).clip(CircleShape).background(tint.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = tint, modifier = Modifier.size(20.dp)) }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text(sub, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
        }
    }
}

@Composable
private fun AcctTile(icon: ImageVector, title: String, sub: String, bg: Color, fg: Color, modifier: Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(28.dp)
    Column(
        modifier.clip(shape).background(bg).clickable(onClick = onClick).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(Modifier.size(44.dp).clip(CircleShape).background(fg.copy(alpha = 0.14f)), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = fg, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.height(8.dp))
        Text(title, color = fg, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(sub, color = fg.copy(alpha = 0.75f), style = MaterialTheme.typography.bodySmall)
    }
}

/** Индикатор надёжности пароля: 0..4. */
private fun passScore(p: String): Int {
    var n = 0
    if (p.length >= 8) n++
    if (p.length >= 12) n++
    if (p.any { it.isDigit() } && p.any { it.isLetter() }) n++
    if (p.any { it.isUpperCase() } && p.any { !it.isLetterOrDigit() }) n++
    return n
}

@Composable
private fun StrengthBar(pass: String) {
    val cs = MaterialTheme.colorScheme
    val sc = passScore(pass)
    val col = when {
        sc <= 1 -> cs.error
        sc == 2 -> WarnColor
        else -> OkColor
    }
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (i in 1..4) {
                Box(
                    Modifier.weight(1f).height(5.dp).clip(CircleShape)
                        .background(if (i <= sc && pass.isNotEmpty()) col else cs.surfaceContainerHighest)
                )
            }
        }
        Text(
            when {
                pass.isEmpty() -> "Придумайте надёжный пароль"
                sc <= 1 -> "Слабый пароль"
                sc == 2 -> "Нормальный пароль"
                sc == 3 -> "Хороший пароль"
                else -> "Отличный пароль"
            },
            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Composable
private fun WelcomeDialog(onCreate: () -> Unit, onLogin: () -> Unit, onSkip: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Dialog(
        onDismissRequest = onSkip,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(36.dp))
                    PopIn(0L) {
                        Box(
                            Modifier.size(132.dp).clip(uiShape(3))
                                .background(Brush.linearGradient(listOf(cs.primaryContainer, cs.tertiaryContainer))),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Rounded.Lock, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(60.dp)) }
                    }
                    Spacer(Modifier.height(28.dp))
                    PopIn(80L) {
                        Text(
                            "Ваши данные\nвсегда с вами", style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    PopIn(140L) {
                        Text(
                            "Аккаунт сохранит пароли, карточки, историю и закладки, чтобы они пережили переустановку Sivo.",
                            style = MaterialTheme.typography.bodyLarge, color = cs.onSurfaceVariant, textAlign = TextAlign.Center
                        )
                    }
                    Spacer(Modifier.height(28.dp))
                    val feats = listOf(
                        Triple(Icons.Rounded.Lock, "Зашифровано", "Файл защищён мастер-паролем, никто кроме вас его не откроет"),
                        Triple(Icons.Rounded.Save, "Ваше хранилище", "Регистрация на сервере, файл на телефоне или ваше облако"),
                        Triple(Icons.Rounded.Person, "Как удобно", "Несколько аккаунтов или вообще без него, выбор за вами")
                    )
                    feats.forEachIndexed { i, f ->
                        PopIn(200L + i * 70L) {
                            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    Modifier.size(48.dp).clip(uiShape(i + 1)).background(cs.secondaryContainer),
                                    contentAlignment = Alignment.Center
                                ) { Icon(f.first, null, tint = cs.onSecondaryContainer) }
                                Spacer(Modifier.width(16.dp))
                                Column {
                                    Text(f.second, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                    Text(f.third, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
                Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp)) {
                    Button(
                        onClick = onCreate, shape = RoundedCornerShape(28.dp),
                        modifier = Modifier.fillMaxWidth().height(56.dp)
                    ) { Text("Создать аккаунт", fontWeight = FontWeight.SemiBold) }
                    Spacer(Modifier.height(10.dp))
                    FilledTonalButton(
                        onClick = onLogin, shape = RoundedCornerShape(28.dp),
                        modifier = Modifier.fillMaxWidth().height(56.dp)
                    ) { Text("Войти в аккаунт", fontWeight = FontWeight.SemiBold) }
                    TextButton(onClick = onSkip, modifier = Modifier.fillMaxWidth()) { Text("Продолжить без аккаунта") }
                }
            }
        }
    }
}

@Composable
private fun AccountsScreen(startMode: Int, onClose: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val ctx = LocalContext.current
    val haptics = LocalHaptics.current
    val main = remember { Handler(Looper.getMainLooper()) }
    var mode by remember { mutableIntStateOf(startMode) }
    var name by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var picked by remember { mutableStateOf<Uri?>(null) }
    var pickAction by remember { mutableIntStateOf(0) }
    var confirmWipe by remember { mutableStateOf(false) }
    var cloud by remember { mutableStateOf(false) }
    var srv by remember { mutableStateOf(true) }
    var loginSrv by remember { mutableStateOf(true) }
    var moreStore by remember { mutableStateOf(false) }
    var moreLogin by remember { mutableStateOf(false) }
    var srvUrl by remember { mutableStateOf(Srv.url) }
    var srvKey by remember { mutableStateOf(Srv.key) }
    var loginCloud by remember { mutableStateOf(false) }
    var davUrl by remember { mutableStateOf("https://webdav.yandex.ru") }
    var davUser by remember { mutableStateOf("") }
    var davPass by remember { mutableStateOf("") }
    var found by remember { mutableStateOf<List<String>>(emptyList()) }
    var pickedCloud by remember { mutableStateOf<String?>(null) }
    var editNick by remember { mutableStateOf(false) }
    var nickText by remember { mutableStateOf("") }
    var confirmForget by remember { mutableStateOf<String?>(null) }
    val grant = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
        Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION

    val photoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            note = if (Avatar.set(ctx, uri)) "Аватарка обновлена" else "Не удалось загрузить фото"
        }
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        val uri = r.data?.data
        if (r.resultCode == Activity.RESULT_OK && uri != null) {
            runCatching {
                ctx.contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
            }
            if (pickAction == 1) {
                busy = true
                error = ""
                val n = name.trim()
                val pw = pass
                Thread {
                    val err = Accounts.create(ctx, n, pw, uri.toString())
                    main.post {
                        busy = false
                        if (err != null) {
                            error = err
                        } else {
                            note = "Аккаунт «" + n + "» создан. Данные сохраняются автоматически."
                            mode = 0
                            name = ""
                            pass = ""
                            pass2 = ""
                            if (startMode != 0) onClose()
                        }
                    }
                }.start()
            } else {
                picked = uri
                mode = 2
                error = ""
                pass = ""
            }
        }
    }

    fun pickCreate() {
        pickAction = 1
        launcher.launch(
            Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "application/octet-stream"
                putExtra(Intent.EXTRA_TITLE, "Sivo-" + name.trim() + ".sivo")
                addFlags(grant)
            }
        )
    }

    fun pickOpen() {
        pickAction = 2
        launcher.launch(
            Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
                addFlags(grant)
            }
        )
    }

    fun doCreateCloud() {
        busy = true
        error = ""
        val n = name.trim()
        val pw = pass
        val b = davUrl.trim()
        val u = davUser.trim()
        val dp = davPass
        Thread {
            val err = Accounts.createCloud(ctx, n, pw, b, u, dp)
            main.post {
                busy = false
                if (err != null) {
                    error = err
                } else {
                    note = "Аккаунт «" + n + "» создан в облаке. Данные сохраняются автоматически."
                    mode = 0
                    name = ""
                    pass = ""
                    pass2 = ""
                    davPass = ""
                    if (startMode != 0) onClose()
                }
            }
        }.start()
    }

    fun applySrvConfig() {
        if (srvUrl.isNotBlank() && srvKey.isNotBlank()) Srv.configure(srvUrl, srvKey)
    }

    fun doRegister() {
        val n = name.trim().lowercase()
        if (!Regex("^[a-z0-9_.-]{3,24}$").matches(n)) {
            error = "Имя: 3–24 символа, латиница, цифры, _ . -"
            return
        }
        applySrvConfig()
        busy = true
        error = ""
        val pw = pass
        Thread {
            val err = Accounts.createServer(ctx, n, pw)
            main.post {
                busy = false
                if (err != null) {
                    error = err
                } else {
                    note = "Вы зарегистрированы как «" + n + "». Данные хранятся на сервере."
                    mode = 0
                    name = ""
                    pass = ""
                    pass2 = ""
                    if (startMode != 0) onClose()
                }
            }
        }.start()
    }

    fun doLoginServer() {
        applySrvConfig()
        busy = true
        error = ""
        val n = name.trim()
        val pw = pass
        Thread {
            val err = Accounts.loginServer(ctx, n, pw)
            main.post {
                busy = false
                if (err != null) {
                    error = err
                } else {
                    Accounts.restart(ctx)
                }
            }
        }.start()
    }

    fun doFindCloud() {
        busy = true
        error = ""
        found = emptyList()
        pickedCloud = null
        val c = Accounts.davCfgOf(davUrl, davUser, davPass)
        Thread {
            var res: List<String> = emptyList()
            var err: String? = null
            try {
                Dav.check(c)
                res = Dav.list(c)
                if (res.isEmpty()) err = "В облаке нет аккаунтов Sivo"
            } catch (e: Exception) {
                err = e.message ?: "Нет связи с облаком"
            }
            main.post {
                busy = false
                found = res
                if (err != null) error = err
            }
        }.start()
    }

    fun doLogin() {
        val loc: String = if (loginCloud) {
            val f = pickedCloud ?: return
            Accounts.davLoc(davUrl.trim(), davUser.trim(), davPass, f) ?: return
        } else {
            (picked ?: return).toString()
        }
        busy = true
        error = ""
        val pw = pass
        Thread {
            val err = Accounts.login(ctx, loc, pw)
            main.post {
                busy = false
                if (err != null) {
                    error = err
                } else {
                    Accounts.restart(ctx)
                }
            }
        }.start()
    }

    fun doSwitch(n: String) {
        busy = true
        error = ""
        Thread {
            val err = Accounts.switchTo(ctx, n)
            main.post {
                busy = false
                if (err != null) {
                    error = err
                } else {
                    Accounts.restart(ctx)
                }
            }
        }.start()
    }

    val back: () -> Unit = {
        if (mode != 0 && startMode == 0) {
            mode = 0
            error = ""
        } else {
            onClose()
        }
    }
    Dialog(
        onDismissRequest = { if (!busy) back() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 8.dp, end = 16.dp, top = 6.dp, bottom = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = back) { Icon(Icons.Rounded.Close, "Закрыть") }
                    Text(
                        when (mode) {
                            1 -> "Новый аккаунт"
                            2 -> "Вход в аккаунт"
                            else -> "Аккаунт"
                        },
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold
                    )
                }
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (mode) {
                        1 -> {
                            Box(
                                Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp))
                                    .background(Brush.linearGradient(listOf(cs.primaryContainer, cs.tertiaryContainer)))
                                    .padding(20.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        Modifier.size(56.dp).clip(uiShape(2)).background(cs.surface.copy(alpha = 0.55f)),
                                        contentAlignment = Alignment.Center
                                    ) { Icon(Icons.Rounded.Lock, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(28.dp)) }
                                    Spacer(Modifier.width(16.dp))
                                    Text(
                                        "Все данные с этого телефона сохраним в зашифрованный аккаунт. В него можно войти с любого телефона по имени и паролю.",
                                        style = MaterialTheme.typography.bodyMedium, color = cs.onPrimaryContainer
                                    )
                                }
                            }
                            AcctField(name, { name = it.take(30) }, if (srv) "Имя пользователя" else "Имя аккаунта", icon = Icons.Rounded.Person)
                            if (moreStore) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(selected = !cloud && !srv, onClick = { cloud = false; srv = false }, label = { Text("Файл") })
                                FilterChip(selected = srv, onClick = { srv = true; cloud = false }, label = { Text("Сервер Sivo") })
                                FilterChip(selected = cloud, onClick = { cloud = true; srv = false }, label = { Text("WebDAV") })
                            }
                            } else {
                                TextButton(onClick = { moreStore = true }, modifier = Modifier.fillMaxWidth()) {
                                    Text("Другие способы хранения", color = cs.onSurfaceVariant)
                                }
                            }
                            if (srv) {
                                Surface(shape = RoundedCornerShape(20.dp), color = cs.surfaceContainerHigh) {
                                    Text(
                                        "Регистрация по имени и паролю. Пароль на сервер не отправляется, данные шифруются на телефоне. Имя: латиница, цифры, _ . -",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                                if (!Srv.configured) {
                                    AcctField(srvUrl, { srvUrl = it.take(120) }, "Адрес сервера (Project URL)", icon = Icons.Rounded.Link)
                                    AcctField(srvKey, { srvKey = it.take(400) }, "Публичный ключ (anon public)", icon = Icons.Rounded.Key)
                                }
                            }
                            if (cloud) {
                                AcctField(davUrl, { davUrl = it.take(120) }, "Адрес сервера", icon = Icons.Rounded.Link)
                                AcctField(davUser, { davUser = it.take(80) }, "Логин", icon = Icons.Rounded.Person)
                                AcctField(davPass, { davPass = it }, "Пароль приложения", secret = true, icon = Icons.Rounded.Key)
                                Surface(shape = RoundedCornerShape(20.dp), color = cs.surfaceContainerHigh) {
                                    Text(
                                        "Яндекс Диск: зайдите на id.yandex.ru → «Безопасность» → «Пароли приложений», создайте пароль для «Файлы WebDAV» и введите его здесь вместо обычного пароля. " +
                                            "Nextcloud и другие облака: укажите адрес WebDAV, логин и пароль приложения.",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                            AcctField(pass, { pass = it }, "Мастер-пароль", secret = true, icon = Icons.Rounded.Key)
                            StrengthBar(pass)
                            AcctField(pass2, { pass2 = it }, "Повторите пароль", secret = true, icon = Icons.Rounded.Key)
                            if (pass2.isNotEmpty() && pass != pass2) {
                                Text("Пароли не совпадают", color = cs.error, style = MaterialTheme.typography.bodySmall)
                            }
                            Surface(shape = RoundedCornerShape(20.dp), color = cs.surfaceContainerHigh) {
                                Text(
                                    "Забытый пароль восстановить нельзя: данные не расшифровать ни у кого, даже у нас. Пароль от 8 символов.",
                                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                            if (error.isNotEmpty()) Text(error, color = cs.error, style = MaterialTheme.typography.bodyMedium)
                            Button(
                                enabled = !busy && name.isNotBlank() && pass.length >= 8 && pass == pass2 &&
                                    (!cloud || (davUser.isNotBlank() && davPass.isNotBlank() && davUrl.trim().startsWith("https://"))) &&
                                    (!srv || Srv.configured || (srvUrl.trim().startsWith("https://") && srvKey.isNotBlank())),
                                onClick = { haptics.tick(); if (srv) doRegister() else if (cloud) doCreateCloud() else pickCreate() },
                                shape = RoundedCornerShape(28.dp),
                                modifier = Modifier.fillMaxWidth().height(56.dp)
                            ) {
                                Text(
                                    if (busy) "Создаю…" else if (srv) "Зарегистрироваться" else if (cloud) "Создать в облаке" else "Выбрать место и создать",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Spacer(Modifier.height(24.dp))
                        }
                        2 -> {
                            if (moreLogin) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(selected = !loginCloud && !loginSrv, onClick = { loginCloud = false; loginSrv = false; error = "" }, label = { Text("Файл") })
                                FilterChip(selected = loginSrv, onClick = { loginSrv = true; loginCloud = false; error = "" }, label = { Text("Сервер Sivo") })
                                FilterChip(selected = loginCloud, onClick = { loginCloud = true; loginSrv = false; error = "" }, label = { Text("WebDAV") })
                            }
                            } else {
                                TextButton(onClick = { moreLogin = true }, modifier = Modifier.fillMaxWidth()) {
                                    Text("Войти другим способом: файл или облако", color = cs.onSurfaceVariant)
                                }
                            }
                            if (!loginCloud && !loginSrv) {
                            val fileName = remember(picked) {
                                val u = picked
                                if (u == null) null else runCatching {
                                    ctx.contentResolver.query(u, null, null, null, null)?.use { c ->
                                        val i = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                                        if (c.moveToFirst() && i >= 0) c.getString(i) else null
                                    }
                                }.getOrNull()
                            }
                            if (picked == null) {
                                Column(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp))
                                        .background(cs.surfaceContainerHigh).clickable { haptics.tick(); pickOpen() }
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        Modifier.size(84.dp).clip(uiShape(4)).background(cs.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) { Icon(Icons.Rounded.FolderOpen, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(40.dp)) }
                                    Spacer(Modifier.height(16.dp))
                                    Text("Выберите файл аккаунта", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(
                                        "Он называется Sivo-имя.sivo и обычно лежит в «Документах» или «Загрузках».",
                                        style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant,
                                        textAlign = TextAlign.Center, modifier = Modifier.padding(top = 6.dp)
                                    )
                                }
                            } else {
                                Surface(shape = RoundedCornerShape(24.dp), color = cs.surfaceContainerHigh) {
                                    Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            Modifier.size(44.dp).clip(uiShape(1)).background(cs.primaryContainer),
                                            contentAlignment = Alignment.Center
                                        ) { Icon(Icons.Rounded.Lock, null, tint = cs.onPrimaryContainer) }
                                        Spacer(Modifier.width(14.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(fileName ?: "Файл аккаунта", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                            Text("Зашифрованный файл Sivo", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                        }
                                        TextButton(onClick = { pickOpen() }) { Text("Другой") }
                                    }
                                }
                                AcctField(pass, { pass = it }, "Мастер-пароль", secret = true, icon = Icons.Rounded.Key)
                                Surface(shape = RoundedCornerShape(20.dp), color = cs.errorContainer.copy(alpha = 0.5f)) {
                                    Text(
                                        "Данные на этом телефоне будут заменены данными из файла.",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onErrorContainer,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                                if (error.isNotEmpty()) Text(error, color = cs.error, style = MaterialTheme.typography.bodyMedium)
                                Button(
                                    enabled = !busy && pass.isNotEmpty(),
                                    onClick = { haptics.tick(); doLogin() },
                                    shape = RoundedCornerShape(28.dp),
                                    modifier = Modifier.fillMaxWidth().height(56.dp)
                                ) { Text(if (busy) "Проверяю…" else "Войти", fontWeight = FontWeight.SemiBold) }
                            }
                            Spacer(Modifier.height(24.dp))
                            } else if (loginCloud) {
                                Text(
                                    "Введите данные облака, где лежит ваш аккаунт. Мы найдём в нём файлы Sivo.",
                                    style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant
                                )
                                AcctField(davUrl, { davUrl = it.take(120) }, "Адрес сервера", icon = Icons.Rounded.Link)
                                AcctField(davUser, { davUser = it.take(80) }, "Логин", icon = Icons.Rounded.Person)
                                AcctField(davPass, { davPass = it }, "Пароль приложения", secret = true, icon = Icons.Rounded.Key)
                                if (error.isNotEmpty()) Text(error, color = cs.error, style = MaterialTheme.typography.bodyMedium)
                                Button(
                                    enabled = !busy && davUser.isNotBlank() && davPass.isNotBlank() && davUrl.trim().startsWith("https://"),
                                    onClick = { haptics.tick(); doFindCloud() },
                                    shape = RoundedCornerShape(28.dp),
                                    modifier = Modifier.fillMaxWidth().height(56.dp)
                                ) { Text(if (busy && found.isEmpty()) "Ищу…" else "Найти аккаунты", fontWeight = FontWeight.SemiBold) }
                                found.forEach { f ->
                                    val sel = pickedCloud == f
                                    Row(
                                        Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
                                            .background(if (sel) cs.secondaryContainer else cs.surfaceContainerHigh)
                                            .clickable { haptics.tick(); pickedCloud = f; error = "" }
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Rounded.Lock, null, tint = cs.primary)
                                        Spacer(Modifier.width(12.dp))
                                        Text(f, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                                        if (sel) Icon(Icons.Rounded.Check, null, tint = cs.primary)
                                    }
                                }
                                if (pickedCloud != null) {
                                    AcctField(pass, { pass = it }, "Мастер-пароль", secret = true, icon = Icons.Rounded.Key)
                                    Surface(shape = RoundedCornerShape(20.dp), color = cs.errorContainer.copy(alpha = 0.5f)) {
                                        Text(
                                            "Данные на этом телефоне будут заменены данными из облака.",
                                            style = MaterialTheme.typography.bodySmall, color = cs.onErrorContainer,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                    Button(
                                        enabled = !busy && pass.isNotEmpty(),
                                        onClick = { haptics.tick(); doLogin() },
                                        shape = RoundedCornerShape(28.dp),
                                        modifier = Modifier.fillMaxWidth().height(56.dp)
                                    ) { Text(if (busy) "Проверяю…" else "Войти", fontWeight = FontWeight.SemiBold) }
                                }
                                Spacer(Modifier.height(24.dp))
                            } else {
                                Text(
                                    "Введите имя и пароль, с которыми вы регистрировались на сервере Sivo.",
                                    style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant
                                )
                                if (!Srv.configured) {
                                    AcctField(srvUrl, { srvUrl = it.take(120) }, "Адрес сервера (Project URL)", icon = Icons.Rounded.Link)
                                    AcctField(srvKey, { srvKey = it.take(400) }, "Публичный ключ (anon public)", icon = Icons.Rounded.Key)
                                }
                                AcctField(name, { name = it.take(24) }, "Имя пользователя", icon = Icons.Rounded.Person)
                                AcctField(pass, { pass = it }, "Пароль", secret = true, icon = Icons.Rounded.Key)
                                Surface(shape = RoundedCornerShape(20.dp), color = cs.errorContainer.copy(alpha = 0.5f)) {
                                    Text(
                                        "Данные на этом телефоне будут заменены данными с сервера.",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onErrorContainer,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                                if (error.isNotEmpty()) Text(error, color = cs.error, style = MaterialTheme.typography.bodyMedium)
                                Button(
                                    enabled = !busy && name.isNotBlank() && pass.isNotEmpty() &&
                                        (Srv.configured || (srvUrl.trim().startsWith("https://") && srvKey.isNotBlank())),
                                    onClick = { haptics.tick(); doLoginServer() },
                                    shape = RoundedCornerShape(28.dp),
                                    modifier = Modifier.fillMaxWidth().height(56.dp)
                                ) { Text(if (busy) "Проверяю…" else "Войти", fontWeight = FontWeight.SemiBold) }
                                Spacer(Modifier.height(24.dp))
                            }
                        }
                        else -> {
                            val act = Accounts.active
                            PopIn(0L) {
                                Box(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(36.dp))
                                        .background(Brush.linearGradient(listOf(cs.primaryContainer, cs.tertiaryContainer)))
                                        .padding(22.dp)
                                ) {
                                    Column {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(Modifier.size(72.dp)) {
                                                Box(
                                                    Modifier.fillMaxSize().clip(avatarShapeOf(Avatar.shape, 0))
                                                        .clickable { haptics.tick(); photoLauncher.launch("image/*") }
                                                ) { AccountAvatar(72.dp, 0) }
                                                Box(
                                                    Modifier.align(Alignment.BottomEnd).size(26.dp).clip(CircleShape).background(cs.primary),
                                                    contentAlignment = Alignment.Center
                                                ) { Icon(Icons.Rounded.PhotoCamera, null, tint = cs.onPrimary, modifier = Modifier.size(15.dp)) }
                                            }
                                            Spacer(Modifier.width(16.dp))
                                            Column {
                                                val shownName = Avatar.nick.ifBlank { act }
                                                Text(
                                                    if (shownName.isEmpty()) "Без аккаунта" else shownName,
                                                    style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold,
                                                    color = cs.onPrimaryContainer, maxLines = 1,
                                                    modifier = Modifier.clickable { nickText = Avatar.nick; editNick = true }
                                                )
                                                Text(
                                                    if (act.isEmpty()) "Данные только на этом телефоне"
                                                    else if (Avatar.nick.isNotBlank()) "Аккаунт: " + act else "Вы вошли",
                                                    style = MaterialTheme.typography.bodyMedium, color = cs.onPrimaryContainer.copy(alpha = 0.8f)
                                                )
                                            }
                                        }
                                        Spacer(Modifier.height(14.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            if (act.isEmpty()) {
                                                AcctPill("Пропадут при удалении", WarnColor)
                                            } else {
                                                AcctPill("Зашифровано", OkColor)
                                                if (Accounts.lastSaved > 0) {
                                                    AcctPill(
                                                        "Сохранено " + SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(Accounts.lastSaved)),
                                                        cs.onPrimaryContainer
                                                    )
                                                } else {
                                                    AcctPill("Автосохранение", cs.onPrimaryContainer)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (act.isNotEmpty() && Accounts.lastError.isNotEmpty()) {
                                Surface(shape = RoundedCornerShape(20.dp), color = cs.errorContainer.copy(alpha = 0.5f)) {
                                    Text(
                                        "Не удалось синхронизировать: " + Accounts.lastError + ". Данные остаются на телефоне, попробуем снова при следующем изменении.",
                                        style = MaterialTheme.typography.bodySmall, color = cs.onErrorContainer,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                            if (note.isNotEmpty()) Text(note, color = cs.primary, style = MaterialTheme.typography.bodyMedium)
                            if (error.isNotEmpty()) Text(error, color = cs.error, style = MaterialTheme.typography.bodyMedium)
                            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(cs.surfaceContainerHigh)) {
                                AcctRow(
                                    Icons.Rounded.Edit, "Никнейм",
                                    if (Avatar.nick.isBlank()) "Задайте имя, которое будет видно в профиле" else Avatar.nick,
                                    cs.primary
                                ) {
                                    haptics.tick()
                                    nickText = Avatar.nick
                                    editNick = true
                                }
                                HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = cs.outlineVariant.copy(alpha = 0.5f))
                                AvatarShapePicker(ctx)
                                HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = cs.outlineVariant.copy(alpha = 0.5f))
                                AcctRow(Icons.Rounded.PhotoCamera, "Сменить аватарку", "Выберите фото из галереи", cs.primary) {
                                    haptics.tick()
                                    photoLauncher.launch("image/*")
                                }
                                if (Avatar.bmp != null) {
                                    HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = cs.outlineVariant.copy(alpha = 0.5f))
                                    AcctRow(Icons.Rounded.Close, "Убрать аватарку", "Вернуть значок по умолчанию", cs.onSurfaceVariant) {
                                        Avatar.clear(ctx)
                                        note = "Аватарка убрана"
                                    }
                                }
                            }
                            if (Accounts.list.isNotEmpty()) {
                                Text(
                                    "Аккаунты на этом телефоне", style = MaterialTheme.typography.labelLarge,
                                    color = cs.onSurfaceVariant, modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                                )
                            }
                            Accounts.list.toList().forEachIndexed { idx, a ->
                                val isActive = a.name == Accounts.active
                                val shape = RoundedCornerShape(26.dp)
                                Row(
                                    Modifier.fillMaxWidth().clip(shape)
                                        .background(if (isActive) cs.secondaryContainer else cs.surfaceContainerHigh)
                                        .clickable(enabled = !busy && !isActive) { haptics.tick(); doSwitch(a.name) }
                                        .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AcctAvatar(a.name, 46.dp, idx + 1)
                                    Spacer(Modifier.width(14.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(a.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                        Text(
                                            (if (a.uri.startsWith("srv:")) "Сервер · " else if (a.uri.startsWith("dav:")) "Облако · " else "Файл · ") +
                                                (if (isActive) "активен сейчас" else "нажмите, чтобы переключиться"),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isActive) cs.onSecondaryContainer else cs.onSurfaceVariant
                                        )
                                    }
                                    if (isActive) {
                                        Box(
                                            Modifier.size(28.dp).clip(CircleShape).background(cs.primary),
                                            contentAlignment = Alignment.Center
                                        ) { Icon(Icons.Rounded.Check, null, tint = cs.onPrimary, modifier = Modifier.size(18.dp)) }
                                    }
                                    IconButton(onClick = { confirmForget = a.name }) {
                                        Icon(Icons.Rounded.Close, "Убрать с телефона", tint = cs.onSurfaceVariant, modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                AcctTile(
                                    Icons.Rounded.Add, "Создать", "Новый аккаунт", cs.primary, cs.onPrimary, Modifier.weight(1f)
                                ) { haptics.tick(); error = ""; note = ""; mode = 1 }
                                AcctTile(
                                    Icons.Rounded.FolderOpen, "Войти", "По имени и паролю", cs.tertiaryContainer, cs.onTertiaryContainer, Modifier.weight(1f)
                                ) { haptics.tick(); error = ""; note = ""; picked = null; mode = 2 }
                            }
                            val isCloudAcct = Accounts.list.firstOrNull { it.name == act }?.uri.orEmpty().let { it.startsWith("dav:") || it.startsWith("srv:") }
                            if (act.isNotEmpty()) {
                                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(cs.surfaceContainerHigh)) {
                                    AcctRow(Icons.Rounded.Save, "Сохранить сейчас", "Записать файл прямо сейчас", cs.primary) {
                                        if (!busy) {
                                            haptics.tick()
                                            busy = true
                                            Thread {
                                                val ok = Accounts.saveNow(ctx)
                                                main.post {
                                                    busy = false
                                                    note = if (ok) "Сохранено" else "Не удалось сохранить файл"
                                                }
                                            }.start()
                                        }
                                    }
                                    if (!isCloudAcct) {
                                    HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = cs.outlineVariant.copy(alpha = 0.5f))
                                    AcctRow(Icons.Rounded.Share, "Поделиться файлом", "Отправить копию в другое место", cs.primary) {
                                        haptics.tick()
                                        val a = Accounts.list.firstOrNull { it.name == Accounts.active }
                                        if (a != null) {
                                            val i = Intent(Intent.ACTION_SEND).apply {
                                                type = "application/octet-stream"
                                                putExtra(Intent.EXTRA_STREAM, Uri.parse(a.uri))
                                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                            }
                                            ctx.startActivity(Intent.createChooser(i, "Файл аккаунта"))
                                        }
                                    }
                                    }
                                    HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = cs.outlineVariant.copy(alpha = 0.5f))
                                    AcctRow(Icons.Rounded.PowerSettingsNew, "Выйти из аккаунта", "Данные останутся на телефоне", cs.onSurfaceVariant) {
                                        Accounts.signOut()
                                        note = "Вы вышли. Данные остались на телефоне."
                                    }
                                }
                            }
                            Column(
                                Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                                    .background(cs.errorContainer.copy(alpha = 0.4f))
                            ) {
                                AcctRow(
                                    Icons.Rounded.DeleteForever, "Начать с чистого листа",
                                    "Стереть все данные Sivo на этом телефоне", cs.error
                                ) { confirmWipe = true }
                            }
                            Row(Modifier.padding(horizontal = 8.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Rounded.Lock, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Файл шифруется мастер-паролем (AES-256). После переустановки Sivo выберите его на экране входа. Потеря файла или пароля необратима.",
                                    style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.height(24.dp))
                        }
                    }
                }
            }
        }
    }

    if (editNick) {
        AlertDialog(
            onDismissRequest = { editNick = false },
            title = { Text("Никнейм") },
            text = {
                Column {
                    Text(
                        "Это имя видно в профиле и на аватарке, если нет фото. Имя аккаунта и файл не меняются.",
                        style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    OutlinedTextField(
                        value = nickText, onValueChange = { nickText = it.take(24) }, singleLine = true,
                        label = { Text("Ваш никнейм") }, shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    Avatar.changeNick(ctx, nickText)
                    editNick = false
                    note = if (nickText.isBlank()) "Никнейм убран" else "Никнейм обновлён"
                }) { Text("Сохранить") }
            },
            dismissButton = { TextButton(onClick = { editNick = false }) { Text("Отмена") } }
        )
    }
    if (confirmWipe) {
        AlertDialog(
            onDismissRequest = { confirmWipe = false },
            title = { Text("Начать с чистого листа?") },
            text = { Text("Пароли, карточки, история, закладки и настройки на этом телефоне будут стёрты. Файлы аккаунтов не удаляются.") },
            confirmButton = {
                TextButton(onClick = {
                    confirmWipe = false
                    if (Accounts.wipe()) Accounts.restart(ctx)
                }) { Text("Стереть", color = cs.error) }
            },
            dismissButton = { TextButton(onClick = { confirmWipe = false }) { Text("Отмена") } }
        )
    }
    confirmForget?.let { n ->
        AlertDialog(
            onDismissRequest = { confirmForget = null },
            title = { Text("Убрать «$n» с телефона?") },
            text = { Text("Файл аккаунта останется на месте, и в него можно будет войти снова.") },
            confirmButton = {
                TextButton(onClick = { Accounts.forget(n); confirmForget = null }) { Text("Убрать") }
            },
            dismissButton = { TextButton(onClick = { confirmForget = null }) { Text("Отмена") } }
        )
    }
}

/* ───────────── Аватарка ───────────── */

private object Avatar {
    var bmp by mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null)
        private set
    var shape by mutableIntStateOf(0)
        private set
    var nick by mutableStateOf("")
        private set
    private var prefs: SharedPreferences? = null

    fun changeNick(ctx: Context, v: String) {
        nick = v.trim().take(24)
        prefs?.edit()?.putString("profile_nick", nick)?.apply()
        Accounts.saveAsync(ctx)
    }

    fun changeShape(ctx: Context, mode: Int) {
        shape = mode
        prefs?.edit()?.putInt("avatar_shape", mode)?.apply()
        Accounts.saveAsync(ctx)
    }

    fun init(p: SharedPreferences) {
        prefs = p
        shape = p.getInt("avatar_shape", 0)
        nick = p.getString("profile_nick", "") ?: ""
        val s = p.getString("avatar_b64", null)
        bmp = if (s.isNullOrEmpty()) null else runCatching {
            val b = android.util.Base64.decode(s, android.util.Base64.NO_WRAP)
            android.graphics.BitmapFactory.decodeByteArray(b, 0, b.size)?.asImageBitmap()
        }.getOrNull()
    }

    /** Берёт квадрат из центра фото, учитывает поворот, сжимает до 256 px. */
    fun set(ctx: Context, uri: Uri): Boolean {
        return try {
            val bounds = android.graphics.BitmapFactory.Options()
            bounds.inJustDecodeBounds = true
            ctx.contentResolver.openInputStream(uri)?.use { android.graphics.BitmapFactory.decodeStream(it, null, bounds) }
            var sample = 1
            val big = Math.max(bounds.outWidth, bounds.outHeight)
            while (big / sample > 1024) sample *= 2
            val o2 = android.graphics.BitmapFactory.Options()
            o2.inSampleSize = sample
            val src = ctx.contentResolver.openInputStream(uri)?.use {
                android.graphics.BitmapFactory.decodeStream(it, null, o2)
            } ?: return false
            val orient = runCatching {
                ctx.contentResolver.openInputStream(uri)?.use {
                    android.media.ExifInterface(it).getAttributeInt(android.media.ExifInterface.TAG_ORIENTATION, 1)
                }
            }.getOrNull() ?: 1
            val deg = when (orient) {
                6 -> 90f
                3 -> 180f
                8 -> 270f
                else -> 0f
            }
            val rotated = if (deg != 0f) {
                val m = android.graphics.Matrix()
                m.postRotate(deg)
                android.graphics.Bitmap.createBitmap(src, 0, 0, src.width, src.height, m, true)
            } else src
            val side = Math.min(rotated.width, rotated.height)
            val sq = android.graphics.Bitmap.createBitmap(
                rotated, (rotated.width - side) / 2, (rotated.height - side) / 2, side, side
            )
            val out = android.graphics.Bitmap.createScaledBitmap(sq, 256, 256, true)
            val bos = java.io.ByteArrayOutputStream()
            out.compress(android.graphics.Bitmap.CompressFormat.JPEG, 88, bos)
            val b64 = android.util.Base64.encodeToString(bos.toByteArray(), android.util.Base64.NO_WRAP)
            prefs?.edit()?.putString("avatar_b64", b64)?.apply()
            bmp = out.asImageBitmap()
            Accounts.saveAsync(ctx)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun clear(ctx: Context) {
        prefs?.edit()?.remove("avatar_b64")?.apply()
        bmp = null
        Accounts.saveAsync(ctx)
    }
}

/** Те же фигуры, что у pixelShape, но круг тоже задан точками, чтобы формы перетекали друг в друга. */
private fun pixelPts(k: Int): Pts = when (((k % 8) + 8) % 8) {
    0 -> PolarShape(6, 0.075f)
    1 -> PolarShape(4, 0.26f)
    2 -> PolarShape(12, 0.05f)
    3 -> PolarShape(5, 0.11f)
    4 -> SquircleShape(2.8f, 45f)
    5 -> PolarShape(6, 0f)
    7 -> PolarShape(3, 0.20f)
    else -> PolarShape(8, 0.06f)
}

/** Форма аватарки: 0 — как у остальных значков приложения, 1 — круг, 2 — квадрат, 3 и дальше — фигуры. */
@Composable
private fun avatarPts(mode: Int, index: Int): Pts = when (mode) {
    0 -> pixelPts(index + LocalShapeShift.current)
    1 -> PolarShape(6, 0f)
    2 -> SquircleShape(5f, 0f)
    else -> pixelPts(mode - 3)
}

@Composable
private fun avatarShapeOf(mode: Int, index: Int = 1): Shape = avatarPts(mode, index) as Shape

/** Форма с анимацией: при смене формы аватарка пружинисто перетекает в новую и чуть поворачивается. */
@Composable
private fun rememberAvatarShape(index: Int): Pair<Shape, Float> {
    val target = avatarPts(Avatar.shape, index)
    val prog = remember { Animatable(1f) }
    var fromMode by remember { mutableIntStateOf(Avatar.shape) }
    var toMode by remember { mutableIntStateOf(Avatar.shape) }
    var first by remember { mutableStateOf(true) }
    LaunchedEffect(Avatar.shape) {
        if (first) {
            first = false
        } else {
            fromMode = toMode
            toMode = Avatar.shape
            prog.snapTo(0f)
            prog.animateTo(1f, spring(dampingRatio = 0.42f, stiffness = 110f))
        }
    }
    return if (prog.isRunning) {
        Pair(MorphShape(avatarPts(fromMode, index), avatarPts(toMode, index), prog.value), (1f - prog.value) * -55f)
    } else {
        Pair(target as Shape, 0f)
    }
}

@Composable
private fun AvatarShapePicker(ctx: Context) {
    val cs = MaterialTheme.colorScheme
    val haptics = LocalHaptics.current
    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Форма аватарки", style = MaterialTheme.typography.labelLarge, color = cs.onSurfaceVariant)
        Row(
            Modifier.horizontalScroll(rememberScrollState()).padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (m in 0..8) {
                val sel = Avatar.shape == m
                val pop by animateFloatAsState(
                    if (sel) 1.18f else 1f,
                    spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "pop"
                )
                Box(
                    Modifier.size(54.dp).clip(CircleShape)
                        .background(if (sel) cs.primaryContainer else cs.surfaceContainerHighest)
                        .clickable { haptics.tick(); Avatar.changeShape(ctx, m) },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        Modifier.size(34.dp).scale(pop).clip(avatarShapeOf(m, 1)).background(if (sel) cs.primary else cs.onSurfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        if (m == 0) Text("А", color = cs.surface, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
        Text(
            if (Avatar.shape == 0) "Автоматически: форма меняется вместе со стилем приложения" else "Своя форма выбрана",
            style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

/** Аватарка: фото, буква имени или значок по умолчанию. */
@Composable
private fun AccountAvatar(size: Dp, index: Int = 0) {
    val cs = MaterialTheme.colorScheme
    val img = Avatar.bmp
    val shown = Avatar.nick.ifBlank { Accounts.active }
    val (sh, rot) = rememberAvatarShape(index)
    if (img != null) {
        androidx.compose.foundation.Image(
            bitmap = img, contentDescription = "Аватарка",
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = Modifier.size(size).graphicsLayer { rotationZ = rot }.clip(sh)
        )
    } else if (shown.isNotEmpty()) {
        Box(Modifier.graphicsLayer { rotationZ = rot }) { AcctAvatar(shown, size, index, sh) }
    } else {
        Box(
            Modifier.size(size).graphicsLayer { rotationZ = rot }.clip(sh).background(cs.primary),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Rounded.Person, null, tint = cs.onPrimary, modifier = Modifier.size(size * 0.5f)) }
    }
}

/** Кнопка с аватаркой на главном экране. */
@Composable
private fun AvatarPill(onClick: () -> Unit) {
    val haptics = LocalHaptics.current
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.88f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "av"
    )
    Box(
        Modifier.size(48.dp).scale(scale)
            .clickable(interactionSource = src, indication = null) {
                haptics.tick()
                onClick()
            },
        contentAlignment = Alignment.Center
    ) { AccountAvatar(42.dp, 1) }
}

/* ───────────── Облако по WebDAV (Яндекс Диск, Nextcloud и др.) ───────────── */

private object Dav {
    class Cfg(val base: String, val user: String, val pass: String)

    private const val DIR = "Sivo"
    private val client = okhttp3.OkHttpClient.Builder()
        .connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .followSslRedirects(false)
        .build()

    private fun url(c: Cfg, path: String): String = c.base.trim().trimEnd('/') + "/" + path.trimStart('/')

    private fun enc(s: String): String = java.net.URLEncoder.encode(s, "UTF-8").replace("+", "%20")

    private fun call(
        c: Cfg, method: String, path: String, body: okhttp3.RequestBody? = null, depth: String? = null
    ): okhttp3.Response {
        if (!c.base.trim().startsWith("https://")) throw java.io.IOException("Облако должно использовать HTTPS")
        val b = okhttp3.Request.Builder()
            .url(url(c, path))
            .header("Authorization", okhttp3.Credentials.basic(c.user, c.pass, Charsets.UTF_8))
        if (depth != null) b.header("Depth", depth)
        b.method(method, body)
        return client.newCall(b.build()).execute()
    }

    private fun fail(code: Int): Nothing = throw java.io.IOException(
        when (code) {
            401 -> "Неверный логин или пароль приложения"
            403 -> "Доступ запрещён. Проверьте права пароля приложения"
            404 -> "Не найдено в облаке"
            507 -> "В облаке нет свободного места"
            else -> "Облако ответило ошибкой " + code
        }
    )

    /** Проверяет адрес, логин и пароль. */
    fun check(c: Cfg) {
        call(c, "PROPFIND", "", depth = "0").use { r ->
            if (r.code != 207 && r.code != 200) fail(r.code)
        }
    }

    private fun ensureDir(c: Cfg) {
        call(c, "MKCOL", DIR).use { r ->
            if (r.code == 401 || r.code == 403) fail(r.code)
        }
    }

    fun put(c: Cfg, name: String, data: ByteArray) {
        ensureDir(c)
        val body = data.toRequestBody("application/octet-stream".toMediaType())
        call(c, "PUT", DIR + "/" + enc(name), body).use { r ->
            if (r.code !in 200..299) fail(r.code)
        }
    }

    fun get(c: Cfg, name: String): ByteArray {
        return call(c, "GET", DIR + "/" + enc(name)).use { r ->
            if (!r.isSuccessful) fail(r.code)
            r.body?.bytes() ?: throw java.io.IOException("Пустой ответ облака")
        }
    }

    /** Имена файлов аккаунтов Sivo в облаке. */
    fun list(c: Cfg): List<String> {
        return call(c, "PROPFIND", DIR + "/", depth = "1").use { r ->
            if (r.code == 404) return@use emptyList<String>()
            if (r.code != 207 && r.code != 200) fail(r.code)
            val txt = r.body?.string().orEmpty()
            Regex("<[^>]*href[^>]*>([^<]+)</[^>]*href>", RegexOption.IGNORE_CASE).findAll(txt)
                .map { java.net.URLDecoder.decode(it.groupValues[1].trim().trimEnd('/'), "UTF-8").substringAfterLast('/') }
                .filter { it.endsWith(".sivo") }
                .distinct()
                .toList()
        }
    }
}

/* ───────────── Сервер Sivo: регистрация по имени и паролю (Supabase) ───────────── */

private object Srv {
    /** Сюда можно один раз вписать адрес и публичный ключ своего проекта, тогда вводить их в приложении не нужно. */
    private const val DEFAULT_URL = "https://avbauplirbjyvmnuabyz.supabase.co"
    private const val DEFAULT_KEY = "sb_publishable_v6K96Tw4RZjkfifGt5xMkA_GvszmD_4"

    class Cfg(val url: String, val key: String, val user: String, val secret: String)

    var url by mutableStateOf("")
        private set
    var key by mutableStateOf("")
        private set
    private var prefs: SharedPreferences? = null

    val configured: Boolean get() = url.isNotBlank() && key.isNotBlank()

    private val client = okhttp3.OkHttpClient.Builder()
        .connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .followRedirects(false)
        .followSslRedirects(false)
        .build()

    fun init(p: SharedPreferences) {
        prefs = p
        url = p.getString("acct_srv_url", DEFAULT_URL) ?: DEFAULT_URL
        key = p.getString("acct_srv_key", DEFAULT_KEY) ?: DEFAULT_KEY
    }

    fun configure(u: String, k: String) {
        url = u.trim().trimEnd('/')
        key = k.trim()
        prefs?.edit()?.putString("acct_srv_url", url)?.putString("acct_srv_key", key)?.apply()
    }

    private fun rpc(c: Cfg, fn: String, body: JSONObject): JSONObject {
        if (!c.url.trim().startsWith("https://")) throw java.io.IOException("Сервер должен использовать HTTPS")
        val rb = okhttp3.Request.Builder()
            .url(c.url.trim().trimEnd('/') + "/rest/v1/rpc/" + fn)
            .header("apikey", c.key)
            .post(body.toString().toRequestBody("application/json".toMediaType()))
        // новые ключи sb_publishable_... не JWT: их передают только в apikey, а старые anon-ключи ещё и как Bearer
        if (c.key.startsWith("eyJ")) rb.header("Authorization", "Bearer " + c.key)
        val req = rb.build()
        return client.newCall(req).execute().use { r ->
            val txt = r.body?.string().orEmpty()
            if (!r.isSuccessful) {
                throw java.io.IOException(
                    when (r.code) {
                        401, 403 -> "Неверный ключ сервера"
                        404 -> "Сервер не настроен: выполните SQL из инструкции"
                        else -> "Сервер ответил ошибкой " + r.code
                    }
                )
            }
            val j = JSONObject(txt)
            when (j.optString("s")) {
                "ok" -> j
                "bad" -> throw java.io.IOException("Неверное имя или пароль")
                "locked" -> throw java.io.IOException("Слишком много попыток. Подождите 5 минут")
                "busy" -> throw java.io.IOException("Сейчас слишком много регистраций. Попробуйте позже")
                "taken" -> throw java.io.IOException("Это имя уже занято")
                "bad_username" -> throw java.io.IOException("Имя: 3–24 символа, латиница, цифры, _ . -")
                "bad_secret" -> throw java.io.IOException("Некорректные данные входа")
                "too_big" -> throw java.io.IOException("Данных слишком много для сервера")
                else -> throw java.io.IOException("Неожиданный ответ сервера")
            }
        }
    }

    private fun body(c: Cfg): JSONObject = JSONObject().put("p_user", c.user).put("p_secret", c.secret)

    fun register(c: Cfg) {
        rpc(c, "sivo_register", body(c))
    }

    fun save(c: Cfg, data: ByteArray) {
        rpc(c, "sivo_save", body(c).put("p_data", android.util.Base64.encodeToString(data, android.util.Base64.NO_WRAP)))
    }

    fun load(c: Cfg): ByteArray {
        val d = rpc(c, "sivo_load", body(c)).optString("d")
        if (d.isEmpty()) throw java.io.IOException("В аккаунте пока нет данных")
        return android.util.Base64.decode(d, android.util.Base64.NO_WRAP)
    }
}

/* ───────────── Защита самого приложения: блокировка входа и защита экрана ───────────── */

private object AppLock {
    private const val GRACE_MS = 30_000L

    var enabled by mutableStateOf(false)
        private set
    var secure by mutableStateOf(false)
        private set

    /** true — приложение закрыто экраном блокировки. */
    var locked by mutableStateOf(false)
    private var prefs: SharedPreferences? = null
    private var leftAt = 0L

    val summary: String
        get() = when {
            enabled && secure -> "Вход по блокировке экрана · скрытие от скриншотов"
            enabled -> "Вход по блокировке экрана"
            secure -> "Скрытие от скриншотов"
            else -> "Выключена"
        }

    fun init(p: SharedPreferences) {
        prefs = p
        enabled = p.getBoolean("app_lock", false)
        secure = p.getBoolean("app_secure", false)
        locked = enabled
    }

    fun changeEnabled(on: Boolean) {
        enabled = on
        prefs?.edit()?.putBoolean("app_lock", on)?.apply()
        if (!on) locked = false
    }

    fun changeSecure(ctx: Context, on: Boolean) {
        secure = on
        prefs?.edit()?.putBoolean("app_secure", on)?.apply()
        val w = (ctx as? Activity)?.window ?: return
        val f = android.view.WindowManager.LayoutParams.FLAG_SECURE
        if (on) w.addFlags(f) else w.clearFlags(f)
    }

    fun onStop() {
        leftAt = android.os.SystemClock.elapsedRealtime()
    }

    /** После возвращения в приложение больше чем через 30 секунд снова просим подтвердить личность. */
    fun onStart() {
        if (enabled && leftAt != 0L && android.os.SystemClock.elapsedRealtime() - leftAt > GRACE_MS) locked = true
    }
}

@Composable
private fun LockScreen() {
    val cs = MaterialTheme.colorScheme
    val ctx = LocalContext.current
    var msg by remember { mutableStateOf("") }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK) {
            AppLock.locked = false
        } else {
            msg = "Не удалось подтвердить. Попробуйте ещё раз"
        }
    }
    fun ask() {
        val km = ctx.getSystemService(Context.KEYGUARD_SERVICE) as android.app.KeyguardManager
        val i = km.createConfirmDeviceCredentialIntent("Sivo", "Подтвердите, что это вы")
        if (i == null) {
            // на телефоне не задана блокировка экрана: закрывать приложение нечем
            AppLock.locked = false
        } else {
            launcher.launch(i)
        }
    }
    LaunchedEffect(Unit) { ask() }
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false, dismissOnClickOutside = false,
            usePlatformDefaultWidth = false, decorFitsSystemWindows = false
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = cs.surface) {
            Column(
                Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    Modifier.size(112.dp).clip(uiShape(3))
                        .background(Brush.linearGradient(listOf(cs.primaryContainer, cs.tertiaryContainer))),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Rounded.Lock, null, tint = cs.onPrimaryContainer, modifier = Modifier.size(52.dp)) }
                Spacer(Modifier.height(24.dp))
                Text("Sivo заблокирован", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(
                    "Подтвердите блокировку экрана телефона, чтобы продолжить",
                    style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant, textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp)
                )
                if (msg.isNotEmpty()) {
                    Text(msg, color = cs.error, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 12.dp))
                }
                Spacer(Modifier.height(28.dp))
                Button(
                    onClick = { msg = ""; ask() }, shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) { Text("Разблокировать", fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}

@Composable
private fun ProtectSwitchRow(title: String, subtitle: String, checked: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
    val cs = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(24.dp), color = cs.surfaceContainerHigh) {
        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant, modifier = Modifier.padding(top = 4.dp))
            }
            Spacer(Modifier.width(12.dp))
            Switch(checked = checked, onCheckedChange = onChange, enabled = enabled)
        }
    }
}

@Composable
private fun AppProtectPage() {
    val cs = MaterialTheme.colorScheme
    val ctx = LocalContext.current
    val haptics = LocalHaptics.current
    val deviceSecure = remember {
        (ctx.getSystemService(Context.KEYGUARD_SERVICE) as android.app.KeyguardManager).isDeviceSecure
    }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "Дополнительная защита самого браузера. На сайты она не влияет.",
            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge
        )
        ProtectSwitchRow(
            "Блокировка при входе",
            "При открытии Sivo и при возврате через 30 секунд нужен PIN, графический ключ или отпечаток, как для разблокировки телефона.",
            AppLock.enabled, enabled = deviceSecure || AppLock.enabled
        ) { haptics.tick(); AppLock.changeEnabled(it) }
        if (!deviceSecure) {
            Text(
                "На телефоне не задана блокировка экрана, поэтому включить защиту нельзя. Задайте PIN или графический ключ в настройках Android.",
                color = cs.error, style = MaterialTheme.typography.bodySmall
            )
        }
        ProtectSwitchRow(
            "Скрывать от скриншотов",
            "Запрещает снимки экрана и скрывает содержимое в списке недавних приложений.",
            AppLock.secure
        ) { haptics.tick(); AppLock.changeSecure(ctx, it) }
        Text(
            "Это настройки именно этого телефона: в аккаунт они не сохраняются.",
            color = cs.onSurfaceVariant, style = MaterialTheme.typography.bodySmall
        )
    }
}
