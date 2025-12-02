package com.sample.bartest

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.google.android.gms.common.moduleinstall.ModuleInstall
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning
import com.sample.bartest.ui.theme.BartestTheme

class MainActivity : ComponentActivity() {
    private lateinit var scanQrBtn : Button
    private lateinit var scannedValueTv : TextView
    private var isScannerInstalled = false
    private lateinit var scanner : GmsBarcodeScanner
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initVars()

        registerUiListener()


        enableEdgeToEdge()
        setContent {
            BartestTheme {
            }
        }
    }

    private fun installGoogleScanner(){
        val moduleInstall = ModuleInstall.getClient(this)
        val moduleInstallRequest = ModuleInstallRequest.newBuilder()
            .addApi(GmsBarcodeScanning.getClient(this))
            .build()

        moduleInstall.installModules(moduleInstallRequest).addOnSuccessListener {
            isScannerInstalled = true
        }.addOnFailureListener {
            isScannerInstalled = false
            Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun initVars(){
        scanQrBtn = findViewById(R.id.scanQrBtn)
        scannedValueTv = findViewById(R.id.scanQrBtn)
    }

    private fun initializeGoogleScanner() : GmsBarcodeScannerOptions{
        return GmsBarcodeScannerOptions.Builder().
                setBarcodeFormats(Barcode.FORMAT_EAN_13)
            .enableAutoZoom().build()
    }
    private fun registerUiListener() {
        scanQrBtn.setOnClickListener {
            if (isScannerInstalled) {
                startScanning()
            } else {
                Toast.makeText(this, "Please Try Again...", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun startScanning(){

    }
}

@Composable
fun Content() {
    Button(onClick = {}) {
        Text("クリック")
    }
}

@Preview
@Composable
fun ContentPreview(){
    Content()
}
