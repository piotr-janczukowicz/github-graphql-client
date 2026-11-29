package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateOrganizationWebCommitSignoffSettingPayload(
        @Nullable String clientMutationId, String organizationId, Boolean webCommitSignoffRequired) {
    public UpdateOrganizationWebCommitSignoffSettingPayload {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(webCommitSignoffRequired, "webCommitSignoffRequired");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("webCommitSignoffRequired", webCommitSignoffRequired)
                .build();
    }
}
