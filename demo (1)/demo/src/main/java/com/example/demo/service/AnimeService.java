
package com.example.demo.service;

import com.example.demo.entites.Anime;
import com.example.demo.exception.AnimeNotFoundException;
import com.example.demo.repository.AnimeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimeService {

    private static final Logger logger =
            LoggerFactory.getLogger(AnimeService.class);

    private final AnimeRepository animeRepository;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    public List<Anime> getAllAnime() {
        logger.info("Getting all anime");
        return animeRepository.findAll();
    }

    public Anime getAnimeById(Integer id) {
        logger.info("Getting anime with id: {}", id);

        return animeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Anime not found with id: {}", id);
                    return new AnimeNotFoundException(id);
                });
    }

    public Anime addAnime(Anime anime) {
        logger.info("Adding anime: {}", anime.getTitle());
        return animeRepository.save(anime);
    }

    public Anime updateAnime(Integer id, Anime updatedAnime) {
        logger.info("Updating anime with id: {}", id);

        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new AnimeNotFoundException(id));

        anime.setTitle(updatedAnime.getTitle());
        anime.setEpisodes(updatedAnime.getEpisodes());

        return animeRepository.save(anime);
    }

    public boolean deleteAnime(Integer id) {
        logger.info("Deleting anime with id: {}", id);

        if (!animeRepository.existsById(id)) {
            logger.warn("Anime not found with id: {}", id);
            return false;
        }

        animeRepository.deleteById(id);
        return true;
    }
}
