package com.emersondelfino.alcoolougasolina

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var textInputAlcool : TextInputLayout
    private lateinit var textInputGasolina : TextInputLayout
    private lateinit var editAlcool : TextInputEditText
    private lateinit var editGasolina : TextInputEditText
    private lateinit var btnCalcular : Button
    private lateinit var resultado : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        iniciarComponentes()

        btnCalcular.setOnClickListener {
            calcularPreco()
        }
    }

    private fun calcularPreco() {
        var precoAlcool = editAlcool.text.toString()
        var precoGasolina = editAlcool.text.toString()

        var validacao = validarPreco(precoAlcool, precoGasolina)

        if(validacao){
            resultado.text = melhorCombustivel(precoAlcool, precoGasolina)
        }

    }

    private fun melhorCombustivel(precoAlcool: String, precoGasolina: String): String? {
        var pAlcool : Double
        var pGasolina: Double
        var mensagem : String?

        pAlcool = precoAlcool.toDouble()
        pGasolina = precoGasolina.toDouble()

        var resultado = pAlcool / pGasolina

        if(resultado >= 0.7){
          mensagem = "Melhor utilizar gasolina!"
        }else{
          mensagem = "Melhor utilizar álcool!"
        }

        return mensagem;
    }

    private fun validarPreco(pAlcool: String, pGasolina: String): Boolean {
        textInputAlcool.error = null
        textInputGasolina.error = null

        if(pAlcool.isEmpty()){
            textInputAlcool.error = "Digite o preço do Álcool!"
        }

        if(pGasolina.isEmpty()){
            textInputGasolina.error = "Digite o preço da Gasolina!"
        }

        return  pAlcool.isNotEmpty() && pGasolina.isNotEmpty()
    }

    private fun iniciarComponentes() {
        textInputAlcool = this.findViewById(R.id.text_input_alcool)
        textInputGasolina = this.findViewById(R.id.text_input_gasolina)
        editAlcool = this.findViewById(R.id.edit_alcool)
        editGasolina = this.findViewById(R.id.edit_gasolina)
        btnCalcular = this.findViewById(R.id.btn_calcular)
        resultado = this.findViewById(R.id.text_resultado)

    }
}