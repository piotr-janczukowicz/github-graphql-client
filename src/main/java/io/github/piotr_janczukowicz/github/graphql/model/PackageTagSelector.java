package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface PackageTagSelector {

    String id();

    String name();

    <R> @Nullable R version(Function<PackageVersionSelector, R> selection);
}
