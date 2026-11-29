package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface ConvertProjectCardNoteToIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R projectCard(Function<ProjectCardSelector, R> selection);
}
