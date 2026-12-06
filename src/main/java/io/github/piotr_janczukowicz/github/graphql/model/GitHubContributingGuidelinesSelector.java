package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubContributingGuidelinesSelector {

    @Nullable String body();

    @Nullable String resourcePath();

    @Nullable String url();
}
