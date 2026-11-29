package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DependencyGraphDependencySelector {

    boolean hasDependencies();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String packageLabel();

    @Nullable String packageManager();

    String packageName();

    @Nullable String packageUrl();

    String relationship();

    <R> @Nullable R repository(Function<RepositorySelector, R> selection);

    String requirements();
}
