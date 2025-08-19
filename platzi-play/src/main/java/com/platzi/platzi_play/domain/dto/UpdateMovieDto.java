package com.platzi.platzi_play.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.platzi.platzi_play.domain.Genre;

public record UpdateMovieDto(
    String title,
    LocalDate releaseDate,
    BigDecimal rating
) {
}
