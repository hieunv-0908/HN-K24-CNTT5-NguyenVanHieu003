package re.java_application_exam01.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.java_application_exam01.model.entity.Artwork;

import java.util.List;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    List<Artwork> findByTitleContaining(String title);

    List<Artwork> findByArtistContaining(String artist);
    
    Page<Artwork> findAll(Pageable pageable);
    
    Page<Artwork> findByTitleContaining(String title, Pageable pageable);
    
    Page<Artwork> findByArtistContaining(String artist, Pageable pageable);
}
