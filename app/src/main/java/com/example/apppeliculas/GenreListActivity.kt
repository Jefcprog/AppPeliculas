package com.example.apppeliculas

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.apppeliculas.data.MockData
// Importa la clase de binding generada
import com.example.apppeliculas.databinding.ActivityGenreListBinding

class GenreListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGenreListBinding
    private lateinit var genreNames: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGenreListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Géneros de Películas"

        genreNames = MockData.getGenres().map { it.name }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, genreNames)
        binding.genreListView.adapter = adapter

        binding.genreListView.setOnItemClickListener { parent, view, position, id ->
            val selectedGenre = genreNames[position]

            val intent = Intent(this, MovieListActivity::class.java).apply {

                putExtra(MovieListActivity.GENRE_NAME, selectedGenre)
            }

            startActivity(intent)
        }
    }
}