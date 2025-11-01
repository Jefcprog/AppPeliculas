package com.example.apppeliculas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apppeliculas.data.MockData
// Importa la clase de binding generada
import com.example.apppeliculas.databinding.ActivityMovieListBinding

class MovieListActivity : AppCompatActivity() {

    companion object {
        const val GENRE_NAME = "genre_name"
    }

    private lateinit var binding: ActivityMovieListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMovieListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val genreName = intent.getStringExtra(GENRE_NAME)

        title = "Películas de $genreName"

        binding.movieRecyclerView.layoutManager = LinearLayoutManager(this)

        if (genreName != null) {
            val movies = MockData.getMoviesForGenre(genreName)
            val adapter = MovieAdapter(movies)
            binding.movieRecyclerView.adapter = adapter
        }
    }
}