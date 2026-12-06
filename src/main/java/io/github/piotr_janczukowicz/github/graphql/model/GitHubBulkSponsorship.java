package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubBulkSponsorship(
        Integer amount,
        @Nullable String sponsorableId,
        @Nullable String sponsorableLogin) {
    public GitHubBulkSponsorship {
        requireNonNull(amount, "amount");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("amount", amount)
                .value("sponsorableId", sponsorableId)
                .value("sponsorableLogin", sponsorableLogin)
                .build();
    }
}
