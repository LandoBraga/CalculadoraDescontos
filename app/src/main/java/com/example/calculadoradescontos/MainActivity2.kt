package com.example.calculadoradescontos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoradescontos.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botão OK: Envia a percentagem de volta
        binding.buttonOk.setOnClickListener {
            val descontoDigitado = binding.editPercentagemDesconto.text.toString().trim()

            if (descontoDigitado.isNotEmpty()) {
                val intentResultado = Intent()
                intentResultado.putExtra("DESCONTO_VALOR", descontoDigitado)

                setResult(Activity.RESULT_OK, intentResultado) // Carimbo de sucesso
                finish() // Fecha e regressa
            } else {
                binding.editPercentagemDesconto.error = "Insira uma percentagem!"
            }
        }

        // Botão Cancelar: Envia apenas o sinal de cancelado
        binding.buttonCancelar.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }
}