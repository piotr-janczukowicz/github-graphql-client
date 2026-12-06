package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRerequestCheckSuitePayloadSelector {

    <R extends @Nullable Object> @Nullable R checkSuite(Function<GitHubCheckSuiteSelector, R> selection);

    @Nullable String clientMutationId();
}
