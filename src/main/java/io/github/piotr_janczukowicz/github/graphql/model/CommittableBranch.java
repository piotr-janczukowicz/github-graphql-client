package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CommittableBranch(
        @Nullable String branchName,
        @Nullable String id,
        @Nullable String repositoryNameWithOwner) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branchName", branchName)
                .value("id", id)
                .value("repositoryNameWithOwner", repositoryNameWithOwner)
                .build();
    }
}
