package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleConditionsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetRulesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetRulesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleEnforcement;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleSourceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryRulesetSelectorImpl implements GitHubRepositoryRulesetSelector {

    private final Cursor cursor;

    GitHubRepositoryRulesetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> bypassActors(
            final Paging paging, final Function<GitHubRepositoryRulesetBypassActorSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "bypassActors",
                child -> selection.apply(new GitHubRepositoryRulesetBypassActorSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R conditions(
            final Function<GitHubRepositoryRuleConditionsSelector, R> selection) {
        return cursor.requiredObject(
                "conditions", child -> selection.apply(new GitHubRepositoryRuleConditionsSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public GitHubRuleEnforcement enforcement() {
        return cursor.requiredScalar(
                "enforcement", LeafType.ofEnum(GitHubRuleEnforcement::of, GitHubRuleEnforcement.ACTIVE));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rules(
            final Paging paging,
            final GitHubRepositoryRulesetRulesFilter filter,
            final Function<GitHubRepositoryRuleSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "rules",
                child -> selection.apply(new GitHubRepositoryRuleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("type", "RepositoryRuleType", filter.type(), GitHubRepositoryRuleType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rules(
            final Paging paging, final Function<GitHubRepositoryRuleSelector, R> selection) {
        return rules(paging, GitHubRepositoryRulesetRulesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitHubRuleSourceSelector, R> selection) {
        return cursor.requiredObject("source", child -> selection.apply(new GitHubRuleSourceSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubRepositoryRulesetTarget target() {
        return cursor.scalar(
                "target", LeafType.ofEnum(GitHubRepositoryRulesetTarget::of, GitHubRepositoryRulesetTarget.BRANCH));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
