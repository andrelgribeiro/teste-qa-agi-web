package br.com.agi.web.steps;

import br.com.agi.web.pages.BlogPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;

public class BlogSteps {
    private WebDriver driver;
    private BlogPage blogPage;

    @Given("que o usuário acessa o Blog do Agi")
    public void acessar_blog() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        blogPage = new BlogPage(driver);
        blogPage.open();
    }

    @When("ele pesquisa por {string}")
    public void pesquisa_por(String termo) {
        blogPage.waitForPageLoad();
        blogPage.search(termo);
    }

    @Then("deve ver resultados relacionados a {string}")
    public void deve_ver_resultados(String termo) {
        assertTrue(blogPage.hasResults(termo));
        driver.quit();
    }
    
    @Then("a página deve exibir pelo menos 1 artigo relacionado a {string}")
    public void verificar_resultados(String termo) {
        List<WebElement> artigos = driver.findElements(blogPage.getArtigos());
        assertFalse("Nenhum artigo encontrado para: " + termo, artigos.isEmpty());
    }

    @Then("a página não deve exibir artigos")
    public void verificar_sem_resultados() {
        List<WebElement> artigos = driver.findElements(blogPage.getArtigos());
        assertTrue("Esperava nenhum artigo, mas encontrou alguns", artigos.isEmpty());
    }

}
