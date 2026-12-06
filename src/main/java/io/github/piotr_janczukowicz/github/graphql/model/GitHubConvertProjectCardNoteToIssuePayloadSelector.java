package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubConvertProjectCardNoteToIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectCard(Function<GitHubProjectCardSelector, R> selection);
}
