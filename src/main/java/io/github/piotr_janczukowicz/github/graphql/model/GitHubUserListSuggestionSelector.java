package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubUserListSuggestionSelector {

    @Nullable String id();

    @Nullable String name();
}
