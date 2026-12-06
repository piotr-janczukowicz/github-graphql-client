package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDraftIssueSelector {

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitHubUserSelector, R> selection);

    String body();

    String bodyHTML();

    String bodyText();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> projectV2Items(
            Paging paging, Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    String title();

    Instant updatedAt();
}
