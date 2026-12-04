package gt.edu.cunoc.banking.customers;

import static org.assertj.core.api.Assertions.assertThat;

import gt.edu.cunoc.banking.customers.CustomerDtos.CreateCustomerRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class WelcomeEmailAfterCommitTests {

    @Autowired
    private CustomerService customers;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Test
    void sendsWelcomeEmailAfterRegistrationCommits(CapturedOutput output) {
        customers.create(new CreateCustomerRequest("Ana Commit", "ana.commit@example.test"));

        assertThat(output).contains("[EMAIL SIMULADO] Bienvenida a ana.commit@example.test");
    }

    @Test
    void doesNotSendWelcomeEmailWhenRegistrationRollsBack(CapturedOutput output) {
        TransactionTemplate transaction = new TransactionTemplate(transactionManager);

        transaction.executeWithoutResult(status -> {
            customers.create(new CreateCustomerRequest("Luis Rollback", "luis.rollback@example.test"));
            status.setRollbackOnly();
        });

        assertThat(output).doesNotContain("Bienvenida a luis.rollback@example.test");
    }
}
