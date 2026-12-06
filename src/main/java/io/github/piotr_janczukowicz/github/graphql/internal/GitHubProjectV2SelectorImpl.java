package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2RepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2RepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdatesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdatesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2TeamsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2TeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2SelectorImpl implements GitHubProjectV2Selector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";
    private static final String PARAM_NUMBER = "number";

    private final Cursor cursor;

    GitHubProjectV2SelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean closed() {
        return cursor.requiredScalar("closed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R field(
            final String name, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(name, "name");
        return cursor.object(
                "field",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of("name", "String!", name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fields(
            final Paging paging,
            final GitHubProjectV2FieldsFilter filter,
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "fields",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "ProjectV2FieldOrder", filter.orderBy(), GitHubProjectV2FieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fields(
            final Paging paging, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return fields(paging, GitHubProjectV2FieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging,
            final GitHubProjectV2ItemsFilter filter,
            final Function<GitHubProjectV2ItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "items",
                child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "archivedStates",
                        "[ProjectV2ItemArchivedState!]",
                        filter.archivedStates(),
                        GitHubProjectV2ItemArchivedState::value),
                Argument.of(ORDER_BY, "ProjectV2ItemOrder", filter.orderBy(), GitHubProjectV2ItemOrder::toVariable),
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging, final Function<GitHubProjectV2ItemSelector, R> selection) {
        return items(paging, GitHubProjectV2ItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int number() {
        return cursor.requiredScalar(PARAM_NUMBER, LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubProjectV2OwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubProjectV2OwnerSelectorImpl(child)));
    }

    @Override
    public boolean isPublic() {
        return cursor.requiredScalar("public", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String readme() {
        return cursor.scalar("readme", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubProjectV2RepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubProjectV2RepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String shortDescription() {
        return cursor.scalar("shortDescription", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> statusUpdates(
            final Paging paging,
            final GitHubProjectV2StatusUpdatesFilter filter,
            final Function<GitHubProjectV2StatusUpdateSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "statusUpdates",
                child -> selection.apply(new GitHubProjectV2StatusUpdateSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "ProjectV2StatusOrder", filter.orderBy(), GitHubProjectV2StatusOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> statusUpdates(
            final Paging paging, final Function<GitHubProjectV2StatusUpdateSelector, R> selection) {
        return statusUpdates(
                paging, GitHubProjectV2StatusUpdatesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> teams(
            final Paging paging,
            final GitHubProjectV2TeamsFilter filter,
            final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "teams",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "TeamOrder", filter.orderBy(), GitHubTeamOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> teams(
            final Paging paging, final Function<GitHubTeamSelector, R> selection) {
        return teams(paging, GitHubProjectV2TeamsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean template() {
        return cursor.requiredScalar("template", LeafType.BOOLEAN);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R view(
            final int number, final Function<GitHubProjectV2ViewSelector, R> selection) {
        return cursor.object(
                "view",
                child -> selection.apply(new GitHubProjectV2ViewSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.requiredScalar("viewerCanReopen", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.requiredScalar("viewerCanUpdate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> views(
            final Paging paging,
            final GitHubProjectV2ViewsFilter filter,
            final Function<GitHubProjectV2ViewSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "views",
                child -> selection.apply(new GitHubProjectV2ViewSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "ProjectV2ViewOrder", filter.orderBy(), GitHubProjectV2ViewOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> views(
            final Paging paging, final Function<GitHubProjectV2ViewSelector, R> selection) {
        return views(paging, GitHubProjectV2ViewsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workflow(
            final int number, final Function<GitHubProjectV2WorkflowSelector, R> selection) {
        return cursor.object(
                "workflow",
                child -> selection.apply(new GitHubProjectV2WorkflowSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workflows(
            final Paging paging,
            final GitHubProjectV2WorkflowsFilter filter,
            final Function<GitHubProjectV2WorkflowSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "workflows",
                child -> selection.apply(new GitHubProjectV2WorkflowSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "ProjectV2WorkflowOrder",
                        filter.orderBy(),
                        GitHubProjectV2WorkflowOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workflows(
            final Paging paging, final Function<GitHubProjectV2WorkflowSelector, R> selection) {
        return workflows(paging, GitHubProjectV2WorkflowsFilterBuilder.builder().build(), selection);
    }
}
