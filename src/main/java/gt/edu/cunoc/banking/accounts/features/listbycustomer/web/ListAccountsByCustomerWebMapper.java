package gt.edu.cunoc.banking.accounts.features.listbycustomer.web;

import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import gt.edu.cunoc.banking.accounts.features.listbycustomer.application.ListAccountsByCustomerQuery;
import java.util.List;

final class ListAccountsByCustomerWebMapper {
    private ListAccountsByCustomerWebMapper() { }

    static ListAccountsByCustomerQuery toQuery(Long customerId) {
        return new ListAccountsByCustomerQuery(customerId);
    }

    static List<ListAccountsByCustomerResponse> toResponse(List<AccountDetails> accounts) {
        return accounts.stream()
            .map(a -> new ListAccountsByCustomerResponse(a.id(), a.customerId(), a.type(), a.balance()))
            .toList();
    }
}
