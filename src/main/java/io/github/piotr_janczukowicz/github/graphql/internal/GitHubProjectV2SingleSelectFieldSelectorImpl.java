package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2SingleSelectFieldSelectorImpl implements GitHubProjectV2SingleSelectFieldSelector {

    private final Cursor cursor;

    GitHubProjectV2SingleSelectFieldSelectorImpl(final Cursor cursor) {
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
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> options(
            final GitHubProjectV2SingleSelectFieldOptionsFilter filter,
            final Function<GitHubProjectV2SingleSelectFieldOptionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredList(
                "options",
                child -> selection.apply(new GitHubProjectV2SingleSelectFieldOptionSelectorImpl(child)),
                Argument.of("names", "[String!]", filter.names()));
    }

    @Override
    public <R extends @Nullable Object> List<R> options(
            final Function<GitHubProjectV2SingleSelectFieldOptionSelector, R> selection) {
        return options(
                GitHubProjectV2SingleSelectFieldOptionsFilterBuilder.builder().build(), selection);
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
