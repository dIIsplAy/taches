package fr.demo.taches;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InfoController {
    private final String environnement;

    public InfoController(@Value("${app.environnement}") String environnement) {
        this.environnement = environnement;
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of("environnement", environnement);
    }
}
