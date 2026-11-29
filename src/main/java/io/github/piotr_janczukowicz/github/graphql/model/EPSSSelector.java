package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface EPSSSelector {

    @Nullable Double percentage();

    @Nullable Double percentile();
}
