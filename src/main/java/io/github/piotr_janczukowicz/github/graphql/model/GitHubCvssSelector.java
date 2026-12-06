package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubCvssSelector {

    double score();

    @Nullable String vectorString();
}
