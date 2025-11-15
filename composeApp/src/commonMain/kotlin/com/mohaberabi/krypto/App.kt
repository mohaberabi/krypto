package com.mohaberabi.krypto

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.PixelMap
import androidx.compose.ui.graphics.decodeToImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohaberabi.krypto.krypto.Krypto
import com.mohaberabi.krypto.krypto.decrypt
import com.mohaberabi.krypto.krypto.encrypt
import krypto.composeapp.generated.resources.Res
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi
import kotlin.math.ceil
import kotlin.math.sqrt

@OptIn(ExperimentalEncodingApi::class)
@Composable
@Preview
fun App() {
    var text by remember {
        mutableStateOf("")
    }
    var encrypted by remember {
        mutableStateOf("")
    }
    var decrypted by remember {
        mutableStateOf("")
    }
    MaterialTheme {
        Scaffold { padding ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(padding)
                    .padding(20.dp)
            ) {

                Spacer(Modifier.height(20.dp))
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Type here your text") },
                    value = text,
                    onValueChange = { text = it },
                )

                Button(
                    onClick = {
                        encrypted = Krypto.encrypt(text)
                    },
                ) {
                    Text("Encrypt")
                }

                Text(
                    "Below is encrypted",
                    fontSize = 20.sp, fontWeight = FontWeight.Bold
                )
                Text(encrypted)
                Button(
                    onClick = {
                        decrypted = Krypto.decrypt(encrypted)
                    },
                ) {
                    Text("Decrypt")
                }
                Text(
                    "Below is decrypted",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(decrypted)
            }
        }
    }
}
