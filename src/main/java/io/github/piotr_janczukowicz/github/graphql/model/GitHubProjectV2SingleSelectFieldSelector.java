package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2SingleSelectFieldSelector {

    Instant createdAt();

    GitHubProjectV2FieldType dataType();

    @Nullable Integer databaseId();

    String id();

    boolean isIssueField();

    <R extends @Nullable Object> @Nullable R issueField(Function<GitHubIssueFieldsSelector, R> selection);

    String name();

    <R extends @Nullable Object> List<R> options(
            GitHubProjectV2SingleSelectFieldOptionsFilter filter,
            Function<GitHubProjectV2SingleSelectFieldOptionSelector, R> selection);

    <R extends @Nullable Object> List<R> options(Function<GitHubProjectV2SingleSelectFieldOptionSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    Instant updatedAt();
}
