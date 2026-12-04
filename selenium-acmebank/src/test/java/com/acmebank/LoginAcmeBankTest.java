package com.acmebank;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Path;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class LoginAcmeBankTest {

    protected WebDriver driver;
    protected String urlLogin;

    @BeforeEach
    void configurarWebDriver() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        Path rutaHtml = Path.of("C:/Cibertec/Pruebas de Software/T2/git/login_acmebank.html");
        urlLogin = rutaHtml.toUri().toString();
    }

    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void bloqueA_configurarYabrirLogin() {
        driver.get(urlLogin);
        System.out.println("Página cargada: " + driver.getTitle());
    }

    @Test
    void escenario1_loginExitoso() {
        driver.get(urlLogin);

        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensaje.getText());
        assertTrue(mensaje.getAttribute("class").contains("success"));
    }

    @Test
    void escenario2_credencialesInvalidas() {
        driver.get(urlLogin);

        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertFalse(mensaje.getText().isBlank());
        assertTrue(mensaje.getAttribute("class").contains("error"));
    }

    @Test
    void escenario3_camposVacios() {
        driver.get(urlLogin);

        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensaje.getText());
        assertTrue(mensaje.getAttribute("class").contains("error"));
    }
}