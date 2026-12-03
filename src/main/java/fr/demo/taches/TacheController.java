package fr.demo.taches;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/taches")
public class TacheController {
    // Ce que le navigateur envoie quand il crée une tâche
    public record NouvelleTache(String titre) {
    }

    private final TacheService service;

    public record TacheState(boolean checked) {

    }

    // Injection par constructeur : Spring fournit le service
    public TacheController(TacheService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tache> lister(@RequestParam(required = false) String recherche) {
        if (recherche == null || recherche.isBlank()) {
            return service.lister();
        }
        return service.rechercher(recherche);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tache ajouter(@RequestBody NouvelleTache demande) {
        return service.ajouter(demande.titre());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }

    // Transforme l'erreur métier en réponse HTTP 400 lisible
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> erreur(IllegalArgumentException e) {
        return Map.of("message", e.getMessage());
    }

    @PatchMapping("/{id}")
    public Tache TacheState(@PathVariable Long id, @RequestBody TacheState state) {
        return service.swapState(id, state.checked());
    }

}
