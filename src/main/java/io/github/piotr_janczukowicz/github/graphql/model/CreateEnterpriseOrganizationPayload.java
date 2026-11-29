package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateEnterpriseOrganizationPayload(
        List<String> adminLogins,
        String billingEmail,
        @Nullable String clientMutationId,
        String enterpriseId,
        String login,
        String profileName) {
    public CreateEnterpriseOrganizationPayload {
        adminLogins = ListUtils.copyOf(adminLogins, "adminLogins");
        requireNonNull(billingEmail, "billingEmail");
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(login, "login");
        requireNonNull(profileName, "profileName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("adminLogins", adminLogins)
                .value("billingEmail", billingEmail)
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("login", login)
                .value("profileName", profileName)
                .build();
    }
}
