package com.universidad.ciclodevidademo

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityC : AppCompatActivity() {

    companion object {
        private const val TAG = "ActivityC"
        private const val KEY_VALOR_C = "KEY_VALOR_C"
    }

    private var valorActual: Int = 0

    private lateinit var tvValorModificable: TextView
    private lateinit var btnSumarC: Button
    private lateinit var btnRestarC: Button
    private lateinit var btnGuardarYVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_c)

        Log.d(TAG, "onCreate - instancia: ${this.hashCode()}")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvValorModificable = findViewById(R.id.tvValorModificable)
        btnSumarC = findViewById(R.id.btnSumarC)
        btnRestarC = findViewById(R.id.btnRestarC)
        btnGuardarYVolver = findViewById(R.id.btnGuardarYVolver)

        if (savedInstanceState != null) {
            valorActual = savedInstanceState.getInt(KEY_VALOR_C, 0)
        } else {
            valorActual = intent.getIntExtra("EXTRA_VALOR_INICIAL", 0)
        }

        actualizarUI()

        btnSumarC.setOnClickListener {
            valorActual++
            actualizarUI()
        }

        btnRestarC.setOnClickListener {
            valorActual--
            actualizarUI()
        }

        btnGuardarYVolver.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra("EXTRA_VALOR_MODIFICADO", valorActual)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            Log.d(TAG, "setResult OK ($valorActual) y finalizando ActivityC - instancia: ${this.hashCode()}")
            finish()
        }
    }

    private fun actualizarUI() {
        tvValorModificable.text = valorActual.toString()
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
        outState.putInt(KEY_VALOR_C, valorActual)
        Log.d(TAG, "onSaveInstanceState - Guardando valor C ($valorActual) - instancia: ${this.hashCode()}")
    }
}
