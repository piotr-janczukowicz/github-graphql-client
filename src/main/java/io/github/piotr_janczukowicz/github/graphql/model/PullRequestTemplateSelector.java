package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface PullRequestTemplateSelector {

    @Nullable String body();

    @Nullable String filename();

    <R> R repository(Function<RepositorySelector, R> selection);
}
