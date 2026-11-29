package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface UserEmailMetadataSelector {

    @Nullable Boolean primary();

    @Nullable String type();

    String value();
}
