package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R item(Function<GitHubProjectV2ItemSelector, R> selection);
}
