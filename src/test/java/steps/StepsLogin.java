package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class StepsLogin {

    @Given("el usuario esta en la pagina de login")
    public void usuarioEnLogin() {
        System.out.println("Navegando a la página de login...");
        // driver.get("https://miapp.com/login");
    }

    @When("ingresa {string} y {string}")
    public void ingresarCredenciales(String usuario, String pass) {
        System.out.println("Ingresando credenciales: " + usuario + " / " + pass);
        // driver.findElement(By.id("user")).sendKeys(usuario);
        // driver.findElement(By.id("password")).sendKeys(pass);
        // driver.findElement(By.id("loginButton")).click();
    }

    @Then("se muestra la pantalla principal")
    public void verificarPantallaPrincipal() {
        System.out.println("Validando pantalla principal...");
        // assertTrue(driver.findElement(By.id("welcomeMsg")).isDisplayed());
    }
}
