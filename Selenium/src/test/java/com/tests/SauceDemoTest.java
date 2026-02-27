import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SauceDemoTest {

    private WebDriver driver;
    private WebDriverWait wait;

    // Productos a agregar al carrito
    private static final List<String> PRODUCTOS = Arrays.asList(
        "Sauce Labs Bolt T-Shirt",
        "Sauce Labs Backpack",
        "Sauce Labs Bike Light",
        "Sauce Labs Fleece Jacket"
    );

    // ─── Setup ──────────────────────────────────────────────────
    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ─── Teardown ───────────────────────────────────────────────
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ─── Test: Login y agregar 4 productos al carrito ───────────
    @Test
    @DisplayName("Login exitoso y agregar 4 productos al carrito")
    void testAgregarCuatroProductos() {

        driver.get("https://www.saucedemo.com/");

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Validar inventario cargado
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
        assertTrue(driver.getTitle().contains("Swag Labs"), "El título debe contener 'Swag Labs'");
        System.out.println("Login exitoso");

        // Agregar cada producto al carrito
        for (String nombreProducto : PRODUCTOS) {

            // Localizar contenedor del producto
            WebElement productContainer = driver.findElement(By.xpath(
                "//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']"
            ));

            // Obtener y mostrar el precio
            String price = productContainer
                .findElement(By.className("inventory_item_price"))
                .getText();
            System.out.println("Agregando: " + nombreProducto + " - " + price);

            // Clic en botón Add to cart
            productContainer.findElement(By.tagName("button")).click();
        }

        // Validar que el badge del carrito muestre 4
        String cartBadge = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge"))
        ).getText();

        assertEquals("4", cartBadge, "El badge del carrito debe ser '4'");
        System.out.println("4 productos agregados correctamente al carrito");
    }
}