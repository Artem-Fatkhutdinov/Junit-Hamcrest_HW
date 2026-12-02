import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class UserServiceTest {

    UserService service;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Начало тестирования");
    }

    @BeforeEach
    void setUp() {
        service = new UserService();
        System.out.println("Подготовка к тесту");
    }

    @ParameterizedTest
    @ValueSource(ints = {15,18,30})
    void shouldRejectUserAge(int age){
        User user = new User("Артём", age,"artem.fatkhutdinov@yandex.ru");

        boolean actual = service.register(user);

        Assertions.assertTrue(actual);


        //Hamcrest
        assertThat(actual, equalTo(true));

    }

    @Test
    void shouldRejectUserWithInvalidEmail() {
        User user = new User("Андрей", 25, "invalid-email");

        boolean actual = service.register(user);

        Assertions.assertFalse(actual);
    }

    @AfterEach
    void tearDown() {
        service = null;
        System.out.println("Очистка после теста");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("Тестирование завершено");
    }
}