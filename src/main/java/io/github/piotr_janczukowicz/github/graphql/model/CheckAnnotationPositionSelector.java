package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface CheckAnnotationPositionSelector {

    @Nullable Integer column();

    int line();
}
