package com.universidad.ciclodevidademo

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityA : AppCompatActivity() {

    companion object {
        private const val TAG = "ActivityA"
        private const val KEY_CONTADOR = "KEY_CONTADOR"
    }

    private var contador: Int = 0

    private lateinit var tvContador: TextView
    private lateinit var etMensajeA: EditText
    private lateinit var btnIncrementar: Button
    private lateinit var btnDecrementar: Button
    private lateinit var btnIrActivityB: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_a)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvContador = findViewById(R.id.tvContador)
        etMensajeA = findViewById(R.id.etMensajeA)
        btnIncrementar = findViewById(R.id.btnIncrementar)
        btnDecrementar = findViewById(R.id.btnDecrementar)
        btnIrActivityB = findViewById(R.id.btnIrActivityB)

        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt(KEY_CONTADOR, 0)
            Log.d(TAG, "onCreate - Estado restaurado! contador: $contador - instancia: ${this.hashCode()}")
        } else {
            Log.d(TAG, "onCreate - Instancia completamente NUEVA - instancia: ${this.hashCode()}")
        }

        actualizarUIContador()

        btnIncrementar.setOnClickListener {
            contador++
            actualizarUIContador()
        }

        btnDecrementar.setOnClickListener {
            contador--
            actualizarUIContador()
        }

        btnIrActivityB.setOnClickListener {
            val intent = Intent(this, ActivityB::class.java).apply {
                putExtra("EXTRA_MENSAJE_A", etMensajeA.text.toString())
                putExtra("EXTRA_VALOR_A", contador)
            }
            startActivity(intent)
        }
    }

    private fun actualizarUIContador() {
        tvContador.text = contador.toString()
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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CONTADOR, contador)
        Log.d(TAG, "onSaveInstanceState - Guardando contador ($contador) - instancia: ${this.hashCode()}")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        contador = savedInstanceState.getInt(KEY_CONTADOR, 0)
        actualizarUIContador()
        Log.d(TAG, "onRestoreInstanceState - Contador restaurado ($contador) - instancia: ${this.hashCode()}")
    }
}
