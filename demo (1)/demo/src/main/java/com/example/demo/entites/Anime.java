package com.example.demo.entites;

import jakarta.persistence.*;

@Entity
@Table(name = "Anime")
public class Anime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;

    private int episodes;

    public Anime(Integer id, String title, int episodes) {
        this.id = id;
        this.title = title;
        this.episodes = episodes;
    }



    //3shan Jpa ya2dr ydef Object
     public Anime(){

     }
    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }
}
