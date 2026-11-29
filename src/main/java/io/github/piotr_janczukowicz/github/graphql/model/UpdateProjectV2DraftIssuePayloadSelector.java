package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateProjectV2DraftIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R draftIssue(Function<DraftIssueSelector, R> selection);
}
