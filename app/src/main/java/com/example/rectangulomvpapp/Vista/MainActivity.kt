package com.example.rectangulomvpapp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulomvpapp.R

class MainActivity : AppCompatActivity(){



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        enableEdgeToEdge();
        setContentView(R.layout.activity_main)

        val btnRectangulo: Button =findViewById<Button>(R.id.btnRectangulo)
        val btnRombo: Button =findViewById<Button>(R.id.btnRombo)
        val btnCirculo: Button =findViewById<Button>(R.id.btnCirculo)
        val btnTriangulo: Button =findViewById<Button>(R.id.btnTriangulo)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Botones para pantallas


        btnRectangulo.setOnClickListener {
            val intent: Intent = Intent(this, MainActivityRectangulo::class.java)
            startActivity(intent)
        }
        btnRombo.setOnClickListener {
            val intent: Intent = Intent(this, MainActivityRombo::class.java)
            startActivity(intent)
        }

        btnCirculo.setOnClickListener {
            val intent: Intent = Intent(this, MainActivityCirculo::class.java)
            startActivity(intent)
        }
        btnTriangulo.setOnClickListener {
            val intent: Intent = Intent(this, MainActivityTriangulo::class.java)
            startActivity(intent)
        }


    }
}