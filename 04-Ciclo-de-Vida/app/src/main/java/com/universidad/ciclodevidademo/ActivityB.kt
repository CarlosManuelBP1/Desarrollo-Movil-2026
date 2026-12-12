package com.universidad.ciclodevidademo

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityB : AppCompatActivity() {

    companion object {
        private const val TAG = "ActivityB"
    }

    private lateinit var tvMensajeRecibidoA: TextView
    private lateinit var etValorParaC: EditText
    private lateinit var btnIrActivityC: Button
    private lateinit var tvResultadoC: TextView

    private lateinit var activityResultLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_b)

        Log.d(TAG, "onCreate - instancia: ${this.hashCode()}")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvMensajeRecibidoA = findViewById(R.id.tvMensajeRecibidoA)
        etValorParaC = findViewById(R.id.etValorParaC)
        btnIrActivityC = findViewById(R.id.btnIrActivityC)
        tvResultadoC = findViewById(R.id.tvResultadoC)

        val mensajeRecibido = intent.getStringExtra("EXTRA_MENSAJE_A") ?: "Sin mensaje"
        val valorInicialA = intent.getIntExtra("EXTRA_VALOR_A", 10)
        tvMensajeRecibidoA.text = "$mensajeRecibido (Contador A: $valorInicialA)"
        if (savedInstanceState == null) etValorParaC.setText(valorInicialA.toString())
        tvResultadoC.text = savedInstanceState?.getString("resultadoC") ?: "Sin resultado todavía"
        Log.d(TAG, "Mensaje recibido de A: $mensajeRecibido")

        activityResultLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val valorModificado = data?.getIntExtra("EXTRA_VALOR_MODIFICADO", 0) ?: 0
                tvResultadoC.text = "Valor modificado en C: $valorModificado"
                Log.d(TAG, "ActivityResult OK recibido de ActivityC. Nuevo valor: $valorModificado - instancia: ${this.hashCode()}")
            } else {
                tvResultadoC.text = "Operación cancelada en Activity C"
                Log.d(TAG, "ActivityResult CANCELLED recibido de ActivityC - instancia: ${this.hashCode()}")
            }
        }

        btnIrActivityC.setOnClickListener {
            val valorParaEnviar = etValorParaC.text.toString().toIntOrNull()
            if (valorParaEnviar == null) {
                etValorParaC.error = "Ingresa un número entero válido"
                return@setOnClickListener
            }
            val intentToC = Intent(this, ActivityC::class.java).apply {
                putExtra("EXTRA_VALOR_INICIAL", valorParaEnviar)
            }
            activityResultLauncher.launch(intentToC)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("resultadoC", tvResultadoC.text.toString())
        super.onSaveInstanceState(outState)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart - instancia: ${this.hashCode()}")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume - instancia: ${this.hashCode()}")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause - instancia: ${this.hashCode()}")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop - instancia: ${this.hashCode()}")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart - instancia: ${this.hashCode()}")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy - instancia: ${this.hashCode()}")
    }
}
