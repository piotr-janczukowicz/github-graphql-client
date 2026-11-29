package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record BulkSponsorship(
        Integer amount,
        @Nullable String sponsorableId,
        @Nullable String sponsorableLogin) {
    public BulkSponsorship {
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
