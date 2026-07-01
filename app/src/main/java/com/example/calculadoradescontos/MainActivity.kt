package com.example.calculadoradescontos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoradescontos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // 1. Criação e registo do Launcher
    private val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultado ->
        // Verificação de Segurança
        if (resultado.resultCode == Activity.RESULT_OK && resultado.data != null) {
            // Extração dos Dados
            val descontoStr = resultado.data?.getStringExtra("DESCONTO_VALOR") ?: "0"
            val percentagemDesconto = descontoStr.toDoubleOrNull() ?: 0.0

            val valorCompra = binding.editValorCompra.text.toString().toDoubleOrNull() ?: 0.0

            // Lógica matemática
            val valorDescontado = valorCompra * (percentagemDesconto / 100.0)
            val precoFinal = valorCompra - valorDescontado

            // Atualização da interface
            binding.textResultadoFinal.text = "Preço Final: %.2f€\n(Desconto de %.0f%%)".format(precoFinal, percentagemDesconto)

        } else if (resultado.resultCode == Activity.RESULT_CANCELED) {
            // Tratamento do cancelamento com Toast
            Toast.makeText(this, "Operação cancelada", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonAplicarDesconto.setOnClickListener {
            val valorStr = binding.editValorCompra.text.toString()

            if (valorStr.isNotEmpty()) {
                // Criação do Intent e disparo através do lançador .launch()
                val intent = Intent(this, MainActivity2::class.java)
                resultLauncher.launch(intent)
            } else {
                binding.editValorCompra.error = "Insira primeiro o valor da compra!"
            }
        }
    }
}