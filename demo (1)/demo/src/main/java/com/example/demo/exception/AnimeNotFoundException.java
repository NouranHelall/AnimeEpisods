package com.example.demo.exception;

public class AnimeNotFoundException extends RuntimeException{
    public AnimeNotFoundException(Integer id){
        super("this id is not found" +" "+ id);
    }
}
