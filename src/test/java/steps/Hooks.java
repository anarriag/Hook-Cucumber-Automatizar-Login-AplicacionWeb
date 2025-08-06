package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {
    @Before
    public void setUp() {
        System.out.println("[HOOK] Abriendo navegador...");
        // WebDriver driver = new ChromeDriver();

        // Webdriver: Es una interfaz de Selenium que define los métodos necesarios para
        // controlar un navegador web (como abrir páginas, hacer clic, escribir textos,
        // etc.
        // driver: Es el nombre de la variable que se usará para interactuar con el
        // navegador.
        // new ChromeDriver(): Crea una nueva instancia del navegador Google Chrome
        // controlado por Selenium. Esto abrirá una ventana de Chrome (o usará un
        // proceso sin interfaz, si está configurado como headless).

        // driver.manage().window().maximize();

        // driver.manage() accede a la gestión del navegador, incluyendo la ventana,
        // cookies, tiempo de espera, etc.
        // .window() accede a las funciones relacionadas con la ventana del navegador.
        // .maximize() intenta maximizar la ventana del navegador para que ocupe toda la
        // pantalla.
        //
    }

    @After
    public void tearDown() {
        System.out.println("[HOOK] Cerrando navegador...");
        // driver.quit();

        // driver: es la instancia del navegador web que estás controlando mediante
        // Selenium (por ejemplo, ChromeDriver, FirefoxDriver, etc.).
        // .quit(): es un método de la interfaz WebDriver que cierra todas las ventanas
        // del navegador abiertas por Selenium y finaliza la sesión del WebDriver.

    }
}