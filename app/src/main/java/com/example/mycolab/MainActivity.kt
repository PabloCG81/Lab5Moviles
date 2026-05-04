package com.example.recyclerviewcodelab
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycolab.Class.Course
import com.example.mycolab.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var courseAdapter: CourseAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inicializamos ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        loadInitialData()
    }
    private fun setupRecyclerView() {
        // Inicializamos el Adapter pasando una función lambda para el clic
        courseAdapter = CourseAdapter { selectedCourse ->
            Toast.makeText(
                this,
                "Seleccionado: ${selectedCourse.title}",
                Toast.LENGTH_SHORT
            ).show()
        }
        // Configuramos el RecyclerView
        binding.recyclerViewCourses.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = courseAdapter
            setHasFixedSize(true) // Optimización sugerida por la documentación
            val divider = DividerItemDecoration(this@MainActivity, LinearLayoutManager.VERTICAL)
            addItemDecoration(divider  )      }
    }
    private fun loadInitialData() {
        val courses = listOf(
            Course(1, "Kotlin Desde Cero", "Programación", "Básico"),
            Course(2, "Arquitectura MVVM", "Arquitectura", "Intermedio"),
            Course(3, "Master en RecyclerView", "UI/UX", "Avanzado"),
            Course(4, "Inyección de Dependencias", "Arquitectura", "Avanzado"),
            Course(5, "Corrutinas en Android", "Concurrencia", "Intermedio")
        )
        // Enviamos la lista al adaptador
        courseAdapter.submitList(courses)
    }


    private fun updateDataDynamically() {
        binding.recyclerViewCourses.postDelayed({
// Simulamos que el curso 2 cambió su nivel y agregamos un curso nuevo
            val updatedList = listOf(
                Course(1, "Kotlin Desde Cero", "Programación", "Básico"),
                Course(2, "Arquitectura MVVM", "Arquitectura", "Avanzado (Actualizado)"),
                Course(3, "Master en RecyclerView", "UI/UX", "Avanzado"),
                Course(4, "Inyección de Dependencias", "Arquitectura", "Avanzado"),
                Course(5, "Corrutinas en Android", "Concurrencia", "Intermedio"),
                Course(6, "Jetpack Compose", "UI Moderna", "Intermedio") // Nuevo
            )
            courseAdapter.submitList(updatedList)
        }, 3000) // Se ejecuta a los 3 segundos
    }
}