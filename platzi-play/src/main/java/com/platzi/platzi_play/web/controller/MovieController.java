package com.platzi.platzi_play.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.SuggestRequestDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.domain.service.MovieService;
import com.platzi.platzi_play.domain.service.PlatziPlayAiService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/movies")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    @Autowired
    private PlatziPlayAiService platziPlayAiService;



    @GetMapping
    public ResponseEntity<List<MovieDto>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(movieService.getById(id));
    }

    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody MovieDto entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieService.add(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable("id") Long id, @RequestBody UpdateMovieDto movie) {
        return ResponseEntity.ok(movieService.update(id, movie));
    }
    

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable("id") Long id) {
        movieService.delete(id);
        // Optionally return a response entity
        return ResponseEntity.ok("Movie con ID:"+id+" eliminada con exito");
        // return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
    

    // Additional methods can be added here for more functionality
    @PostMapping("/recomend")
    public ResponseEntity<String> generateMoviesSuggestions(@RequestBody SuggestRequestDto userMessage) {
        return ResponseEntity.ok(platziPlayAiService.generateMovieRecommendation(userMessage.userMessage()));
    }
    

}
