package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubExternalIdentityAttributeSelector {

    @Nullable String metadata();

    String name();

    String value();
}
