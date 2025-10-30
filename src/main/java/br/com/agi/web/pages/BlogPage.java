package br.com.agi.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BlogPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Seletores atualizados
    private By searchIcon = By.cssSelector(".ast-header-search .slide-search");
    private By searchInput = By.cssSelector("input[type='search']");
    private By resultContainer = By.cssSelector(".site-main");
    private By resultEmptyContainer = By.cssSelector("no-results.not-found");

    public BlogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://blogdoagi.com.br/");
        driver.get("https://blogdoagi.com.br/servicos/");
        try {
            Thread.sleep(4000); // espera 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public By getArtigos() {
        try {
            Thread.sleep(2000); // espera 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return By.cssSelector("article"); // ou o seletor correto dos posts
    }

    public void search(String termo){
        try {
            WebElement icon = this.wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", icon);
            icon.click();

        } catch (Exception e) {
            System.out.println("Elemento search não visível");
        }
        WebElement input = this.wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.click();
        input.clear();
        input.sendKeys(termo);
        input.submit();
    }
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> 
            ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }
    public boolean hasResults(String termo) {
        WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(resultContainer));
        return container.getText().toLowerCase().contains(termo.toLowerCase());
    }
}
