package com.platzi.platzi_play.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.platzi.platzi_play.domain.Genre;

public record MovieDto(
    Long id,
    String title,
    Integer duration,
    Genre genre,
    LocalDate releaseDate,
    BigDecimal rating
) {
}
