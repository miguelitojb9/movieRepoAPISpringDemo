package com.platzi.platzi_play.persistence.mapper;

import org.mapstruct.Named;

import com.platzi.platzi_play.domain.Genre;

public class GenreMapper {

    @Named("stringToGenre")
    public static Genre stringToGenre(String genre) {
        if (genre == null) {
            return null;
        }
        switch(genre.toUpperCase()) {
            case "ACCION":
                return Genre.ACCION;
            case "AVENTURA":
                return Genre.ADVENTURE;
            case "ANIMADA":
                return Genre.ANIMATION;
            case "DRAMA":
                return Genre.DRAMA;
            case "SIENCIA_FICCION":
                return Genre.SCI_FI;
                
            case "COMEDIA":
                return Genre.COMEDY;
                
                
            case "TERROR":
                return Genre.HORROR;
            default:
                return null; // or throw an exception if you prefer
        }
    }

    @Named("genreToString")
    public static String genreToString(Genre genre) {
        if (genre == null) {
            return null;
        }
        switch(genre) {
            case ACCION:
                return "ACCION";
            case ADVENTURE:
                return "AVENTURA";
            case ANIMATION:
                return "ANIMADA";
            case DRAMA:
                return "DRAMA";
            case SCI_FI:
                return "SIENCIA_FICCION";
                
            case COMEDY:
                return "COMEDIA";
            case HORROR:
                return "TERROR";
            default:
                return null; // or throw an exception if you prefer
        }
    }

}
