package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface UnlinkRepositoryFromProjectPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R project(Function<ProjectSelector, R> selection);

    <R> @Nullable R repository(Function<RepositorySelector, R> selection);
}
