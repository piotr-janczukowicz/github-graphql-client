package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnvironmentSelectorImpl implements GitHubEnvironmentSelector {

    private final Cursor cursor;

    GitHubEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable Boolean isPinned() {
        return cursor.scalar("isPinned", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestCompletedDeployment(
            final Function<GitHubDeploymentSelector, R> selection) {
        return cursor.object(
                "latestCompletedDeployment", child -> selection.apply(new GitHubDeploymentSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer pinnedPosition() {
        return cursor.scalar("pinnedPosition", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> protectionRules(
            final Paging paging, final Function<GitHubDeploymentProtectionRuleSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "protectionRules",
                child -> selection.apply(new GitHubDeploymentProtectionRuleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
