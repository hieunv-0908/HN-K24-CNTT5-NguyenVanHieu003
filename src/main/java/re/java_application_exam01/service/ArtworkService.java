package re.java_application_exam01.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import re.java_application_exam01.model.entity.Artwork;
import re.java_application_exam01.repository.ArtworkRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ArtworkService {
    private final ArtworkRepository artworkRepository;

    public List<Artwork> findAll() {
        return artworkRepository.findAll();
    }

    public void save(Artwork artwork) {
        artworkRepository.save(artwork);
    }

    public Optional<Artwork> findById(Long id) {
        return artworkRepository.findById(id);
    }

    public void deleteById(Long id) {
        artworkRepository.deleteById(id);
    }

    public List<Artwork> findByTitleContaining(String title) {
        return artworkRepository.findByTitleContaining(title);
    }

    public List<Artwork> findByArtistContaining(String artist) {
        return artworkRepository.findByArtistContaining(artist);
    }
    
    public Page<Artwork> findAll(Pageable pageable) {
        return artworkRepository.findAll(pageable);
    }
    
    public Page<Artwork> findByTitleContaining(String title, Pageable pageable) {
        return artworkRepository.findByTitleContaining(title, pageable);
    }
    
    public Page<Artwork> findByArtistContaining(String artist, Pageable pageable) {
        return artworkRepository.findByArtistContaining(artist, pageable);
    }
}
