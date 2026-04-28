package re.java_application_exam01.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.java_application_exam01.model.entity.Artwork;
import re.java_application_exam01.service.ArtworkService;

import java.util.List;

@Controller
@AllArgsConstructor
public class ArtworkController {
    private final ArtworkService artworkService;
    @GetMapping("/artwork")
    public String listArtworks(@RequestParam(defaultValue = "0") int page, 
                              @RequestParam(defaultValue = "5") int size, 
                              Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Page<Artwork> artworkPage = artworkService.findAll(pageable);
        List<Artwork> artists = artworkService.findAll();
        model.addAttribute("artworks", artworkPage.getContent());
        model.addAttribute("artists", artists);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", artworkPage.getTotalPages());
        model.addAttribute("totalItems", artworkPage.getTotalElements());
        model.addAttribute("action", "add");
        return "list-artwork";
    }

    @GetMapping("/delete")
    public String deleteArtwork(@RequestParam("id") Long id, 
                               @RequestParam(defaultValue = "0") int page,
                               Model model) {
        artworkService.deleteById(id);
        return "redirect:/artwork?page=" + page;
    }

    @PostMapping("/add")
    public String addArtwork(@Valid @ModelAttribute Artwork artwork, Model model) {
        artworkService.save(artwork);
        return "redirect:/artwork";
    }

    // lỗi
    @GetMapping("/edit")
    public String editArtwork(@RequestParam("id") Long id, Model model) {
        model.addAttribute("artwork", artworkService.findById(id).orElse(null));
        model.addAttribute("action", "edit");
        return "redirect:artwork";
    }

    @GetMapping("/search")
    public String searchArtworks(@RequestParam(value = "title", required = false, defaultValue = "") String title, 
                                @RequestParam(value = "artist", required = false, defaultValue = "") String artist,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "5") int size, Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Page<Artwork> artworkPage;
        
        if (!title.isEmpty()) {
            artworkPage = artworkService.findByTitleContaining(title, pageable);
        } else if (!artist.isEmpty()) {
            artworkPage = artworkService.findByArtistContaining(artist, pageable);
        } else {
            artworkPage = artworkService.findAll(pageable);
        }
        
        model.addAttribute("artworks", artworkPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", artworkPage.getTotalPages());
        model.addAttribute("totalItems", artworkPage.getTotalElements());
        model.addAttribute("action", "add");
        return "list-artwork";
    }
}
