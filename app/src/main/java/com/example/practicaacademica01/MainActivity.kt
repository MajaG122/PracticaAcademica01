package com.example.practicaacademica01

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaacademica01.adapter.AlumnoAdapter
import com.example.practicaacademica01.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var alumnoMutableList: MutableList<Alumno> = AlumnoProvider.alumnoList.toMutableList()
    private lateinit var adapter: AlumnoAdapter
    private var llmanager = LinearLayoutManager(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnAddAlumno.setOnClickListener { createAlumno() }
        initRecyclerView()
    }

    private fun createAlumno(){
        var alumno = Alumno(
            "Nuevo Alumno",
            "12345678",
            "https://cdn-icons-png.flaticon.com/128/6676/6676016.png",
            "correoAlumno@gmail.com"
        )

        alumnoMutableList.add(index = 10, alumno)
        adapter.notifyItemInserted(alumnoMutableList.size-1)
        llmanager.scrollToPositionWithOffset(10, 20)
    }

    private fun initRecyclerView(){
        adapter = AlumnoAdapter(alumnoMutableList) { alumno ->
            onItemSelected(
                alumno
            )
        }

        binding.recyclerAlumno.layoutManager = llmanager
        binding.recyclerAlumno.adapter = adapter

    }

}

private fun MainActivity.onItemSelected(alumno: Alumno) {}
