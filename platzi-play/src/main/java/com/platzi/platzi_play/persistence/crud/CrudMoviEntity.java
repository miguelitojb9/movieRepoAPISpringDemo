package com.platzi.platzi_play.persistence.crud;

import org.springframework.data.repository.CrudRepository;
import com.platzi.platzi_play.persistence.entity.MovieEntity;

public interface CrudMoviEntity extends CrudRepository<MovieEntity, Long> {
    // Additional query methods can be defined here if needed
    public MovieEntity findFirstByTitulo(String titulo);

}
