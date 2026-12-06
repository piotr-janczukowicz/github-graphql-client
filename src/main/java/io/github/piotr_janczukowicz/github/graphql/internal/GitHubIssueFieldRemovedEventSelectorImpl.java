package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldTimelineOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldRemovedEventSelectorImpl implements GitHubIssueFieldRemovedEventSelector {

    private final Cursor cursor;

    GitHubIssueFieldRemovedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R intent(
            final Function<GitHubIssueUpdateIntentSelector, R> selection) {
        return cursor.object("intent", child -> selection.apply(new GitHubIssueUpdateIntentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueField(final Function<GitHubIssueFieldsSelector, R> selection) {
        return cursor.object("issueField", child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> options(
            final Function<GitHubIssueFieldTimelineOptionSelector, R> selection) {
        return cursor.list("options", child -> selection.apply(new GitHubIssueFieldTimelineOptionSelectorImpl(child)));
    }
}
