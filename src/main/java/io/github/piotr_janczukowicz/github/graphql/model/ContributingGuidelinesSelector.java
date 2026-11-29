package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface ContributingGuidelinesSelector {

    @Nullable String body();

    @Nullable String resourcePath();

    @Nullable String url();
}
