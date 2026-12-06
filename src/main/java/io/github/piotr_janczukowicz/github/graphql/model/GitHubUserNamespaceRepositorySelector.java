package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserNamespaceRepositorySelector {

    String id();

    String name();

    String nameWithOwner();

    <R extends @Nullable Object> R owner(Function<GitHubRepositoryOwnerSelector, R> selection);
}
