package fr.demo.taches;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TachePage {

    private final Page page;

    public TachePage(Page page) {
        this.page = page;
    }

    public void ajouter(String titre) {
        page.getByLabel("Nouvelle tâche").fill(titre);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Ajouter")).click();
    }

    public void supprimer(String titre) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Supprimer " + titre).setExact(true)).click();
    }

    public Locator lignes() {
        return page.getByRole(AriaRole.LISTITEM);
    }

    public Locator erreur() {
        return page.getByRole(AriaRole.ALERT);
    }

    public Locator caseTerminer(String titre) {
        return page.getByLabel("Terminer " + titre);
    }

    public Locator env() {
        return page.locator("#env");
    }

    public void terminer(String titre) {
        page.waitForResponse(reponse -> reponse.request().method().equals("PATCH"), () -> caseTerminer(titre).check());

    }
}
