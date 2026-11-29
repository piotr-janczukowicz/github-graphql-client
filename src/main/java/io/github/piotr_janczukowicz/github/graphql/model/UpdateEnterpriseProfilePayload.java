package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateEnterpriseProfilePayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        String enterpriseId,
        @Nullable String location,
        @Nullable String name,
        @Nullable String securityContactEmail,
        @Nullable String websiteUrl) {
    public UpdateEnterpriseProfilePayload {
        requireNonNull(enterpriseId, "enterpriseId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("enterpriseId", enterpriseId)
                .value("location", location)
                .value("name", name)
                .value("securityContactEmail", securityContactEmail)
                .value("websiteUrl", websiteUrl)
                .build();
    }
}
