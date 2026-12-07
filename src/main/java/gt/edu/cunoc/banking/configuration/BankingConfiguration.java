package gt.edu.cunoc.banking.configuration;

import gt.edu.cunoc.banking.customers.application.port.out.ICustomerQueryRepository;
import gt.edu.cunoc.banking.customers.features.get.application.GetCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Composición explícita: solo GetCustomerUseCase se registra aquí (los demás usan @Service).
@Configuration
public class BankingConfiguration {

    @Bean
    GetCustomerUseCase getCustomerUseCase(ICustomerQueryRepository customers) {
        return new GetCustomerUseCase(customers);
    }
}
