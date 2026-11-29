package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface CVSSSelector {

    double score();

    @Nullable String vectorString();
}
