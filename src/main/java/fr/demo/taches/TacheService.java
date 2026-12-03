package fr.demo.taches;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TacheService {

    private final TacheRepository repository;


    public TacheService(TacheRepository repository) {
        this.repository = repository;
    }

    public List<Tache> lister() {
        return repository.findAll();
    }

    public Tache ajouter(String titre) {
        if (titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("Le titre est obligatoire");
        }
        return repository.save(new Tache(titre.trim()));
    }

    public void supprimer(Long id) {
        repository.deleteById(id);
    }

    public List<Tache> rechercher(String texte) {
        return repository.findByTitreContainingIgnoreCase(texte);
    }

    public Tache swapState(Long id, Boolean checked) {
        Tache tache = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        tache.setChecked(checked);
        return repository.save(tache);
    }
}
