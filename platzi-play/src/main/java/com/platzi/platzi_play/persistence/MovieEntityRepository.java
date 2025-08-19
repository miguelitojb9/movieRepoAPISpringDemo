package com.platzi.platzi_play.persistence;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.domain.exception.MovieAlreadyExist;
import com.platzi.platzi_play.domain.repository.MovieRepository;
import com.platzi.platzi_play.persistence.crud.CrudMoviEntity;
import com.platzi.platzi_play.persistence.entity.MovieEntity;
import com.platzi.platzi_play.persistence.mapper.MovieMapper;


@Repository
public class MovieEntityRepository  implements MovieRepository {

    @Autowired
    private CrudMoviEntity crudMovieEntity;
    @Autowired
    private MovieMapper mapper;

    @Override
    public List<MovieDto> findAllMovies() {
        // Implementation to fetch all movies from the database
        return mapper.toMovieDto(crudMovieEntity.findAll());
    }

    @Override
    public MovieDto findById(Long id) {
        return mapper.toMovieDto(crudMovieEntity.findById(id).orElse(null));
    }

    @Override
    public MovieDto save(MovieDto entity) {
        if(crudMovieEntity.findFirstByTitulo(entity.title()) != null) {
            throw new MovieAlreadyExist("Movie with title " + entity.title() + " already exists");
        }
        MovieEntity movieEntity = mapper.toMovieEntity(entity);
        movieEntity.setEstado("D");
        return mapper.toMovieDto(crudMovieEntity.save(movieEntity));
    }

    @Override
    public MovieDto update(Long id, UpdateMovieDto entity) {
        // TODO Auto-generated method stub
        MovieEntity movieEntity = crudMovieEntity.findById(id)
            .orElse(null);
        if (movieEntity== null) {
            return null; // or throw an exception
            
        }
        movieEntity.setTitulo(entity.title());
        movieEntity.setClasificacion(entity.rating());
        movieEntity.setFechaEstreno(entity.releaseDate());
        mapper.updateMovieEntityFromDto(entity, movieEntity);

        return mapper.toMovieDto(crudMovieEntity.save(movieEntity));
        
    }

    @Override
    public void delete(Long id) {
        MovieEntity movieEntity = crudMovieEntity.findById(id)
            .orElse(null);
        if (movieEntity == null) {
            throw new RuntimeException("Movie not found"); // or throw a custom exception
        }
        crudMovieEntity.deleteById(id);
    }

}
