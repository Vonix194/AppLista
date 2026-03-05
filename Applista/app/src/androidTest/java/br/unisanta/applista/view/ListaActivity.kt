package br.unisanta.applista.view

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.applista.R
import br.unisanta.applista.adapter.UsuarioAdapter
import br.unisanta.applista.model.User
import br.unisanta.applista.model.UserDaoImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaActivity : AppCompatActivity(R.layout.activity_lista) {
    private val dao = UserDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val rvContatos: RecyclerView = findViewById(R.id.LIstaContato)
        val users = dao.getUser()
        rvContatos.layoutManager = LinearLayoutManager(this)
        rvContatos.adapter = UsuarioAdapter(users)
    }
}