package com.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Path;
import java.time.Duration;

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

    @Test
    void bloqueA_configurarYabrirLogin() {
        driver.get(urlLogin);
        System.out.println("Página cargada: " + driver.getTitle());
    }
}