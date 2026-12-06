package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubLanguageSelector {

    @Nullable String color();

    String id();

    String name();
}
