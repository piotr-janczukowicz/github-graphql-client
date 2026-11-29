package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateSponsorsTierPayload(
        Integer amount,
        @Nullable String clientMutationId,
        String description,
        @Nullable Boolean isRecurring,
        @Nullable Boolean publish,
        @Nullable String repositoryId,
        @Nullable String repositoryName,
        @Nullable String repositoryOwnerLogin,
        @Nullable String sponsorableId,
        @Nullable String sponsorableLogin,
        @Nullable String welcomeMessage) {
    public CreateSponsorsTierPayload {
        requireNonNull(amount, "amount");
        requireNonNull(description, "description");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("amount", amount)
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("isRecurring", isRecurring)
                .value("publish", publish)
                .value("repositoryId", repositoryId)
                .value("repositoryName", repositoryName)
                .value("repositoryOwnerLogin", repositoryOwnerLogin)
                .value("sponsorableId", sponsorableId)
                .value("sponsorableLogin", sponsorableLogin)
                .value("welcomeMessage", welcomeMessage)
                .build();
    }
}
