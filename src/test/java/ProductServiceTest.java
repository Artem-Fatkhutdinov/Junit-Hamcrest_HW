import org.junit.jupiter.api.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class ProductServiceTest {

    private ProductService service;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Начало тестирования товаров");
    }

    @BeforeEach
    void setUp() {
        service = new ProductService();
    }


    @Test
    void shouldAddValidProduct(){

        Product product = new Product("Компьютер", 100_000, 1);

        boolean actual = service.addProduct(product);

        Assertions.assertTrue(actual);

        //Hamcrest
        assertThat(actual,equalTo(true));

    }

    @AfterEach
    void tearDown() {
        service = null;
    }

    @AfterAll
    static void afterAll() {
        System.out.println("Тестирование товаров завершено");
    }
}

