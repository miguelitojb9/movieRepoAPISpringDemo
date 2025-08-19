package com.platzi.platzi_play.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.domain.repository.MovieRepository;

import dev.langchain4j.agent.tool.Tool;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // @Tool("Get all movies from the database")
    public List<MovieDto> getAll() {
        return this.movieRepository.findAllMovies();
    }

    public MovieDto getById(long id) {
        return this.movieRepository.findById(id);
    }

    public MovieDto add(MovieDto movieDto) {
        return this.movieRepository.save(movieDto);
    }

    public MovieDto update(Long id, UpdateMovieDto movieDto) {
        return this.movieRepository.update(id, movieDto);
    }

    public void delete(Long id) {
        
        this.movieRepository.delete(id);
    }
}
