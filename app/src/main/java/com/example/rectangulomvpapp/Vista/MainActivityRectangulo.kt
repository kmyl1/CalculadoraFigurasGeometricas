package com.example.rectangulomvpapp.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.rectangulomvpapp.Contrato.ContratoRectangulo
import com.example.rectangulomvpapp.Presentador.PresentadorRectangulo
import com.example.rectangulomvpapp.R

class MainActivityRectangulo : AppCompatActivity(), ContratoRectangulo.vista {

    private lateinit var presenter: PresentadorRectangulo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_rectangulo)

        presenter = PresentadorRectangulo(this)

        val edtBase = findViewById<EditText>(R.id.edtBaseRect)
        val edtAltura = findViewById<EditText>(R.id.edtAlturaRect)
        val btnArea = findViewById<Button>(R.id.btnAreaRect)
        val btnPeri = findViewById<Button>(R.id.btnPeriRect)

        btnArea.setOnClickListener {
            presenter.area(edtBase.text.toString().toFloatOrNull() ?: 0f, edtAltura.text.toString().toFloatOrNull() ?: 0f)
        }

        btnPeri.setOnClickListener {
            presenter.perimetro(edtBase.text.toString().toFloatOrNull() ?: 0f, edtAltura.text.toString().toFloatOrNull() ?: 0f)
        }
    }

    override fun showArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoRect).text = "Área: ${"%.2f".format(area)}"
    }

    override fun showPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoRect).text = "Perímetro: ${"%.2f".format(perimetro)}"
    }

    override fun showError(msg: String) {
        findViewById<TextView>(R.id.edtResultadoRect).text = msg
    }
}
