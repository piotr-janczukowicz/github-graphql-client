package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPackageTagSelector {

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R version(Function<GitHubPackageVersionSelector, R> selection);
}
