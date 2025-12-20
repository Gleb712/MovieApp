package com.example.movieapp.data.repositories

import com.example.movieapp.data.models.Movie
import com.example.movieapp.data.models.MockData

class MovieRepository {
    fun getAllMovies(): List<Movie> {
        return MockData.movies
    }

    fun getMovieById(id: Int): Movie? {
        return MockData.movies.find { it.id == id }
    }
}