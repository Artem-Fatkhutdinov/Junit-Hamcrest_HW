import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class BankAccountTest {
    @Test
    public void shouldRejectCheckBalance() {

        BankAccount account = new BankAccount();

        int actual = account.getBalance();

        int expected = 1000;

        Assertions.assertEquals(expected, actual);


        //Hamcrest
        assertThat(actual,equalTo(expected));


    }
}
