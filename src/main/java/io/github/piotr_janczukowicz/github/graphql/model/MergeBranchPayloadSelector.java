package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface MergeBranchPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R mergeCommit(Function<CommitSelector, R> selection);
}
