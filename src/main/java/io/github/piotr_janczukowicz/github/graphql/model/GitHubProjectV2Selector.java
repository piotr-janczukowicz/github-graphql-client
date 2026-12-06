package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2Selector {

    boolean closed();

    @Nullable Instant closedAt();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R field(
            String name, Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> fields(
            Paging paging,
            GitHubProjectV2FieldsFilter filter,
            Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> fields(
            Paging paging, Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    String id();

    <R extends @Nullable Object> Connection<R> items(
            Paging paging, GitHubProjectV2ItemsFilter filter, Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> items(Paging paging, Function<GitHubProjectV2ItemSelector, R> selection);

    int number();

    <R extends @Nullable Object> R owner(Function<GitHubProjectV2OwnerSelector, R> selection);

    boolean isPublic();

    @Nullable String readme();

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, GitHubProjectV2RepositoriesFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable String shortDescription();

    <R extends @Nullable Object> Connection<R> statusUpdates(
            Paging paging,
            GitHubProjectV2StatusUpdatesFilter filter,
            Function<GitHubProjectV2StatusUpdateSelector, R> selection);

    <R extends @Nullable Object> Connection<R> statusUpdates(
            Paging paging, Function<GitHubProjectV2StatusUpdateSelector, R> selection);

    <R extends @Nullable Object> Connection<R> teams(
            Paging paging, GitHubProjectV2TeamsFilter filter, Function<GitHubTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> teams(Paging paging, Function<GitHubTeamSelector, R> selection);

    boolean template();

    String title();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> @Nullable R view(int number, Function<GitHubProjectV2ViewSelector, R> selection);

    boolean viewerCanClose();

    boolean viewerCanReopen();

    boolean viewerCanUpdate();

    <R extends @Nullable Object> Connection<R> views(
            Paging paging, GitHubProjectV2ViewsFilter filter, Function<GitHubProjectV2ViewSelector, R> selection);

    <R extends @Nullable Object> Connection<R> views(Paging paging, Function<GitHubProjectV2ViewSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workflow(
            int number, Function<GitHubProjectV2WorkflowSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workflows(
            Paging paging,
            GitHubProjectV2WorkflowsFilter filter,
            Function<GitHubProjectV2WorkflowSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workflows(
            Paging paging, Function<GitHubProjectV2WorkflowSelector, R> selection);
}
