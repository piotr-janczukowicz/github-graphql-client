package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface UserListSuggestionSelector {

    @Nullable String id();

    @Nullable String name();
}
