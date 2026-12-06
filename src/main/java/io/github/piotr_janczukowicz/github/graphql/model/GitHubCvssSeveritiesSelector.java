package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCvssSeveritiesSelector {

    <R extends @Nullable Object> @Nullable R cvssV3(Function<GitHubCvssSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cvssV4(Function<GitHubCvssSelector, R> selection);
}
