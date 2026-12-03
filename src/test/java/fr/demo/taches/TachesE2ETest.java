package fr.demo.taches;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// Démarre l'appli complète sur un port libre pour la durée des tests
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class TachesE2ETest {
    static Playwright playwright;
    static Browser browser;
    @Value("${local.server.port}")
    int port;
    @Autowired
    TacheRepository repository;
    BrowserContext context;
    Page page;

    TachePage taches;

    @BeforeAll
    static void lancerLeNavigateur() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(800)); // sans fenêtre (headless)
    }

    @AfterAll
    static void fermerLeNavigateur() {
        playwright.close();
    }

    @BeforeEach
    void ouvrirLaPage() {
        repository.deleteAll(); // chaque test part d'une base vide
        context = browser.newContext(); // session neuve, isolée

        // AJOUT : démarre l'enregistrement de la trace
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true).setSnapshots(true));
        page = context.newPage();
        page.navigate("http://localhost:" + port + "/");
        taches = new TachePage(page);
    }

    @AfterEach
    void fermerLaSession() {
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("target/traces/trace.zip")));
        context.close();
    }

    @Test
    void ajouterUneTache() {
        taches.ajouter("Faire les courses");
        assertThat(taches.lignes()).hasCount(1);
        assertThat(taches.lignes()).containsText("Faire les courses");
    }

    @Test
    void refuserUnTitreVide() {
        taches.ajouter("");
        assertThat(taches.erreur()).hasText("Le titre est obligatoire");
        assertThat(taches.lignes()).hasCount(0);
    }

    @Test
    void supprimerUneTache() {
        repository.save(new Tache("Tâche à supprimer")); // état préparé côté serveur
        page.reload();
        taches.supprimer("Tâche à supprimer");
        assertThat(taches.lignes()).hasCount(0);
    }

    @Test
    void test() {
        taches.ajouter("est");

        assertThat(taches.lignes()).hasCount(1);
        assertThat(taches.lignes()).containsText("est");

        taches.ajouter("Relire le cours");
        assertThat(taches.lignes()).hasCount(2);
        assertThat(taches.lignes().last()).containsText("Relire le cours");
    }

    @Test
    void testEnvEqualLocal() {
        taches.env();
        assertThat(taches.env()).containsText(" local");
    }

    @Test
    void marqueuneTacheCommeFaite() {
        repository.save(new Tache("Relire le cours"));
        page.reload();

        // coche la case et attend que le serveur ait enregistré le changement
        taches.terminer("Relire le cours");

        page.reload();
        assertThat(taches.caseTerminer("Relire le cours")).isChecked();
    }

}
