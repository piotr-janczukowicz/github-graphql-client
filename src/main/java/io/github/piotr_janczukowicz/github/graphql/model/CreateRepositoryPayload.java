package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateRepositoryPayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean hasIssuesEnabled,
        @Nullable Boolean hasWikiEnabled,
        @Nullable String homepageUrl,
        String name,
        @Nullable String ownerId,
        @Nullable String teamId,
        @Nullable Boolean template,
        RepositoryVisibility visibility) {
    public CreateRepositoryPayload {
        requireNonNull(name, "name");
        requireNonNull(visibility, "visibility");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("hasIssuesEnabled", hasIssuesEnabled)
                .value("hasWikiEnabled", hasWikiEnabled)
                .value("homepageUrl", homepageUrl)
                .value("name", name)
                .value("ownerId", ownerId)
                .value("teamId", teamId)
                .value("template", template)
                .value("visibility", visibility, RepositoryVisibility::value)
                .build();
    }
}
