package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryRulesetBypassActorSelectorImpl implements GitHubRepositoryRulesetBypassActorSelector {

    private final Cursor cursor;

    GitHubRepositoryRulesetBypassActorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubBypassActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubBypassActorSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubRepositoryRulesetBypassActorBypassMode bypassMode() {
        return cursor.scalar(
                "bypassMode",
                LeafType.ofEnum(
                        GitHubRepositoryRulesetBypassActorBypassMode::of,
                        GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS));
    }

    @Override
    public boolean deployKey() {
        return cursor.requiredScalar("deployKey", LeafType.BOOLEAN);
    }

    @Override
    public boolean enterpriseOwner() {
        return cursor.requiredScalar("enterpriseOwner", LeafType.BOOLEAN);
    }

    @Override
    public boolean enterpriseRole() {
        return cursor.requiredScalar("enterpriseRole", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable BigInteger enterpriseRoleDatabaseId() {
        return cursor.scalar("enterpriseRoleDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean organizationAdmin() {
        return cursor.requiredScalar("organizationAdmin", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer repositoryRoleDatabaseId() {
        return cursor.scalar("repositoryRoleDatabaseId", LeafType.INT);
    }

    @Override
    public @Nullable String repositoryRoleName() {
        return cursor.scalar("repositoryRoleName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryRuleset(
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return cursor.object(
                "repositoryRuleset", child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)));
    }
}
