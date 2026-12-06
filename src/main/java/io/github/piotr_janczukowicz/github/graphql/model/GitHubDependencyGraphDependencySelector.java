package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDependencyGraphDependencySelector {

    boolean hasDependencies();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String packageLabel();

    @Nullable String packageManager();

    String packageName();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String packageUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String relationship();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    String requirements();
}
