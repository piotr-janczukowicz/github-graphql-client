package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryRulesetBypassActorSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubBypassActorSelector, R> selection);

    @Nullable GitHubRepositoryRulesetBypassActorBypassMode bypassMode();

    boolean deployKey();

    boolean enterpriseOwner();

    boolean enterpriseRole();

    @Nullable BigInteger enterpriseRoleDatabaseId();

    String id();

    boolean organizationAdmin();

    @Nullable Integer repositoryRoleDatabaseId();

    @Nullable String repositoryRoleName();

    <R extends @Nullable Object> @Nullable R repositoryRuleset(Function<GitHubRepositoryRulesetSelector, R> selection);
}
