package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2MultiSelectFieldSelectorImpl implements GitHubProjectV2MultiSelectFieldSelector {

    private final Cursor cursor;

    GitHubProjectV2MultiSelectFieldSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitHubProjectV2FieldType dataType() {
        return cursor.requiredScalar(
                "dataType", LeafType.ofEnum(GitHubProjectV2FieldType::of, GitHubProjectV2FieldType.ASSIGNEES));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isIssueField() {
        return cursor.requiredScalar("isIssueField", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueField(final Function<GitHubIssueFieldsSelector, R> selection) {
        return cursor.object("issueField", child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> multiSelectOptions(
            final GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter filter,
            final Function<GitHubProjectV2MultiSelectFieldOptionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredList(
                "multiSelectOptions",
                child -> selection.apply(new GitHubProjectV2MultiSelectFieldOptionSelectorImpl(child)),
                Argument.of("names", "[String!]", filter.names()));
    }

    @Override
    public <R extends @Nullable Object> List<R> multiSelectOptions(
            final Function<GitHubProjectV2MultiSelectFieldOptionSelector, R> selection) {
        return multiSelectOptions(
                GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
