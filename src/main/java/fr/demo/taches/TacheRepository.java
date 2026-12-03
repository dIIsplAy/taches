package fr.demo.taches;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TacheRepository extends JpaRepository <Tache, Long> {

     List<Tache> findByTitreContainingIgnoreCase(String texte);


}
