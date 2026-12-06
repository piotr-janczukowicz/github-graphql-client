package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeploymentProtectionRuleSelectorImpl implements GitHubDeploymentProtectionRuleSelector {

    private final Cursor cursor;

    GitHubDeploymentProtectionRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable Boolean preventSelfReview() {
        return cursor.scalar("preventSelfReview", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewers(
            final Paging paging, final Function<GitHubDeploymentReviewerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "reviewers",
                child -> selection.apply(new GitHubDeploymentReviewerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int timeout() {
        return cursor.requiredScalar("timeout", LeafType.INT);
    }

    @Override
    public GitHubDeploymentProtectionRuleType type() {
        return cursor.requiredScalar(
                "type",
                LeafType.ofEnum(
                        GitHubDeploymentProtectionRuleType::of, GitHubDeploymentProtectionRuleType.BRANCH_POLICY));
    }
}
