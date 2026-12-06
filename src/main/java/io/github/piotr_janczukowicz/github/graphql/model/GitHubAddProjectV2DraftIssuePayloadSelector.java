package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAddProjectV2DraftIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectItem(Function<GitHubProjectV2ItemSelector, R> selection);
}
