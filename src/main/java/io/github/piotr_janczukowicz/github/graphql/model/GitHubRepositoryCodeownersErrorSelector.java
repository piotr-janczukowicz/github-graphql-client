package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryCodeownersErrorSelector {

    int column();

    String kind();

    int line();

    String message();

    String path();

    String source();

    @Nullable String suggestion();
}
