package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubFileChanges(
        @Nullable List<GitHubFileAddition> additions,
        @Nullable List<GitHubFileDeletion> deletions) {
    public GitHubFileChanges {
        additions = ListUtils.copy(additions);
        deletions = ListUtils.copy(deletions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("additions", additions, GitHubFileAddition::toVariable)
                .values("deletions", deletions, GitHubFileDeletion::toVariable)
                .build();
    }
}
