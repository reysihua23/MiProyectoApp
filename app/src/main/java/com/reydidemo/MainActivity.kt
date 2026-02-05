package com.reydidemo

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var tvRegistro : TextView
    private lateinit var ivweb : ImageView
    private lateinit var ivtelefono : ImageView
    private lateinit var ivteclado : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvRegistro = findViewById(R.id.tvRegistro)
        ivweb = findViewById(R.id.ivweb)
        ivtelefono = findViewById(R.id.ivtelefono)
        ivteclado = findViewById(R.id.ivteclado)

        ivweb.setOnClickListener{
            val intent : Intent = Intent(Intent.ACTION_VIEW)
            intent.setData("https//www.google.com/".toUri())
            startActivity(intent)
        }

        ivteclado.setOnClickListener{
            val intent : Intent = Intent(Intent.ACTION_VIEW)

            startActivity(intent)
        }

        ivtelefono.setOnClickListener{
            val intent :Intent = Intent(Intent.ACTION_CALL)
            intent.setData("tel:+519999999999".toUri())
            startActivity(intent)
        }

        tvRegistro.setOnClickListener{
            val intent : Intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}