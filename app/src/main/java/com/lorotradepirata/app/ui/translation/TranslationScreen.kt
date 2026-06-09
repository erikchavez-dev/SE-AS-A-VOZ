package com.lorotradepirata.app.ui.translation

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.lorotradepirata.app.theme.*

@Composable
fun TranslationScreen(
    navController: NavController,
    viewModel: TranslationViewModel = viewModel()
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        )
    }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted -> hasCameraPermission = granted }

    val detectedWords by viewModel.detectedWords.collectAsState()
    val currentTranslation by viewModel.currentTranslation.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initTts(context)
        if (!hasCameraPermission) launcher.launch(Manifest.permission.CAMERA)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Camera preview ────────────────────────────────────────────────
        if (hasCameraPermission) {
            val previewView = remember { PreviewView(context) }
            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxSize()
            )
            LaunchedEffect(previewView) {
                val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()
                    val preview = Preview.Builder().build().also { p ->
                        p.setSurfaceProvider(previewView.surfaceProvider)
                    }
                    try {
                        cameraProvider.unbindAll()
                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            CameraSelector.DEFAULT_FRONT_CAMERA,
                            preview
                        )
                    } catch (e: Exception) { e.printStackTrace() }
                }, ContextCompat.getMainExecutor(context))
            }
        } else {
            Box(
                modifier = Modifier.fillMaxSize().background(Color(0xFF1A1A2E)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Se necesita permiso de cámara", color = Color.White, fontSize = 16.sp)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { launcher.launch(Manifest.permission.CAMERA) }) {
                        Text("Conceder permiso")
                    }
                }
            }
        }

        // ── Top bar ───────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .align(Alignment.TopStart),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.35f))
            ) {
                Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = Color.White)
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.Black.copy(alpha = 0.45f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text("Traduciendo...", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(Color(0xFF4DFFA0)))
                        Spacer(Modifier.width(5.dp))
                        Text("LIVE", color = Color(0xFF4DFFA0), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Surface(shape = RoundedCornerShape(8.dp), color = Color.White.copy(alpha = 0.15f)) {
                    Text("ASL ⇔ ES", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                }
            }

            Box(
                modifier = Modifier.size(40.dp).clip(CircleShape).background(BluePrimary)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("U", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        // ── Dashed detection zone ─────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .fillMaxHeight(0.52f)
                .align(Alignment.Center)
                .border(2.dp, Color(0xFF4DFFA0).copy(alpha = 0.8f), RoundedCornerShape(16.dp))
        ) {
            Surface(
                modifier = Modifier.align(Alignment.Center).padding(top = 120.dp),
                shape = RoundedCornerShape(50.dp),
                color = Color.Black.copy(alpha = 0.55f)
            ) {
                Text("Coloca tus manos aquí", color = Color.White, fontSize = 14.sp,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp))
            }
        }

        // ── Right-side buttons ────────────────────────────────────────────
        Column(
            modifier = Modifier.align(Alignment.CenterEnd).padding(end = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CamFab { Icon(Icons.Default.FlashlightOn, contentDescription = "Flash", tint = Color.White) }
            CamFab { Icon(Icons.Default.Cameraswitch, contentDescription = "Girar cámara", tint = Color.White) }
            CamFab { Icon(Icons.Default.History, contentDescription = "Historial", tint = Color.White) }
        }

        // ── Bottom card ───────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text("TRADUCIDO", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextGreen, letterSpacing = 1.5.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (currentTranslation.isEmpty()) "Esperando señas..." else currentTranslation,
                fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextPrimary, lineHeight = 34.sp
            )
            Spacer(Modifier.height(14.dp))
            if (detectedWords.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(detectedWords) { word ->
                        Surface(shape = RoundedCornerShape(50.dp), color = Color(0xFFEEF2FF)) {
                            Text(word, fontSize = 13.sp, color = BluePrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.speakCurrent() }) {
                    Icon(Icons.Default.VolumeUp, contentDescription = "Reproducir", tint = BluePrimary)
                }
                TextButton(onClick = { navController.navigate("history") }) {
                    Text("Ver transcripción →", color = BluePrimary, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
private fun CamFab(icon: @Composable () -> Unit) {
    Box(
        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.40f)),
        contentAlignment = Alignment.Center
    ) { icon() }
}
