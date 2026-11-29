package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface LinkedBranchSelector {

    String id();

    <R> @Nullable R ref(Function<RefSelector, R> selection);
}
