package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface CodeCoverageParametersSelector {

    @Nullable Double maxCoverageDrop();

    @Nullable Double minimumCoverage();
}
