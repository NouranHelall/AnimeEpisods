//package com.example.demo.controller;
//
//import com.example.demo.entites.Anime;
//import com.example.demo.service.AnimeService;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/anime")
//public class AnimeController  {
//    private final AnimeService animeService;
//
//    public AnimeController(AnimeService animeService) {
//        this.animeService = animeService;
//    }
//
//    @GetMapping
//    public List<Anime> getAllAime() {
//        return animeService.getAllAnime();
//    }
//
//    @GetMapping("/{id}")
//    public Anime getAnimeById(@PathVariable Integer id) {
//        return animeService.getAnimeById(id);
//
//    }
//
//    @PostMapping
//    public Anime addanime(@RequestBody Anime anime) {
//        return animeService.addAnime(anime);
//    }
//
//
//    @PutMapping("/{id}")
//    public Anime updateAnime(@PathVariable Integer id,
//                       @RequestBody Anime anime
//    ) {
//        return animeService.updateAnime(id, anime);
//
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteAnime(@PathVariable Integer id){
//         animeService.deleteAnime(id);
//    }
//
//    }
package com.example.demo.controller;

import com.example.demo.api.AnimeApi;
import com.example.demo.entites.Anime;
import com.example.demo.model.AnimeRequest;
import com.example.demo.model.AnimeResponse;
import com.example.demo.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AnimeController implements AnimeApi {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @Override
    public ResponseEntity<List<AnimeResponse>> getAllAnime() {
        return ResponseEntity.ok(
                animeService.getAllAnime().stream().map(this::toResponse).toList());
    }

    @Override
    public ResponseEntity<AnimeResponse> getAnimeById(Integer id) {
        return ResponseEntity.ok(toResponse(animeService.getAnimeById(id)));
    }

    @Override
    public ResponseEntity<AnimeResponse> addAnime(AnimeRequest request) {
        Anime saved = animeService.addAnime(toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(saved));
    }

    @Override
    public ResponseEntity<AnimeResponse> updateAnime(Integer id, AnimeRequest request) {
        return ResponseEntity.ok(
                toResponse(animeService.updateAnime(id, toEntity(request))));
    }

    @Override
    public ResponseEntity<Void> deleteAnime(Integer id) {
        return animeService.deleteAnime(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private Anime toEntity(AnimeRequest request) {
        return new Anime(null, request.getTitle(), request.getEpisodes());
    }

    private AnimeResponse toResponse(Anime anime) {
        AnimeResponse response = new AnimeResponse();
        response.setId(anime.getId());
        response.setTitle(anime.getTitle());
        response.setEpisodes(anime.getEpisodes());
        return response;
    }
}