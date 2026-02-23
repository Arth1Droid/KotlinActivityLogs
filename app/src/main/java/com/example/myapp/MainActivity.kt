package com.example.myapp

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapp.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "→ onCreate: App iniciado")

        val tvMensagem: TextView = findViewById(R.id.tvMensagem)
        val btnMudar: Button = findViewById(R.id.btnMudar)
        Log.d(TAG, "→ Views encontradas com sucesso")

        var cliques = 0

        btnMudar.setOnClickListener {
            cliques++
            Log.i(TAG, "→ Botão clicado! Total: $cliques")
            tvMensagem.text = "Cliques: $cliques"
        }

    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "→ onStart: Tela visível")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "→ onResume: App em foco")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "→ onPause: Perdeu foco")
    }
}