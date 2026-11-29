package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record StartOrganizationMigrationPayload(
        @Nullable String clientMutationId,
        String sourceAccessToken,
        String sourceOrgUrl,
        String targetEnterpriseId,
        String targetOrgName) {
    public StartOrganizationMigrationPayload {
        requireNonNull(sourceAccessToken, "sourceAccessToken");
        requireNonNull(sourceOrgUrl, "sourceOrgUrl");
        requireNonNull(targetEnterpriseId, "targetEnterpriseId");
        requireNonNull(targetOrgName, "targetOrgName");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code sourceAccessToken} redacted
     */
    @Override
    public String toString() {
        return "StartOrganizationMigrationPayload[clientMutationId=" + clientMutationId
                + ", sourceAccessToken=<redacted>, sourceOrgUrl=" + sourceOrgUrl + ", targetEnterpriseId="
                + targetEnterpriseId + ", targetOrgName=" + targetOrgName + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("sourceAccessToken", sourceAccessToken)
                .value("sourceOrgUrl", sourceOrgUrl)
                .value("targetEnterpriseId", targetEnterpriseId)
                .value("targetOrgName", targetOrgName)
                .build();
    }
}
