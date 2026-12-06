package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCommitAuthor(
        @Nullable List<String> emails, @Nullable String id) {
    public GitHubCommitAuthor {
        emails = ListUtils.copy(emails);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("emails", emails).value("id", id).build();
    }
}
