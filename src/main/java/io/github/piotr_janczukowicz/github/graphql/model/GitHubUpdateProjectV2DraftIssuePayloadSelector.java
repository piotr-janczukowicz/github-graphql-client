package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateProjectV2DraftIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R draftIssue(Function<GitHubDraftIssueSelector, R> selection);
}
