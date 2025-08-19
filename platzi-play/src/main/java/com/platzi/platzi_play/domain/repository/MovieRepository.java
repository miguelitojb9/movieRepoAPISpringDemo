package com.platzi.platzi_play.domain.repository;
import java.util.List;
import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;

public interface MovieRepository {
    
    List<MovieDto> findAllMovies();
    MovieDto findById(Long id);
    MovieDto save(MovieDto entity);
    MovieDto update(Long id, UpdateMovieDto entity);
    void delete(Long id);

}
