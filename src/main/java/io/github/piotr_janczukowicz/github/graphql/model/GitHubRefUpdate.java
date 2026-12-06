package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRefUpdate(
        String afterOid,
        @Nullable String beforeOid,
        @Nullable Boolean force,
        String name) {
    public GitHubRefUpdate {
        requireNonNull(afterOid, "afterOid");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("afterOid", afterOid)
                .value("beforeOid", beforeOid)
                .value("force", force)
                .value("name", name)
                .build();
    }
}
