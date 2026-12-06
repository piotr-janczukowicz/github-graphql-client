package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.math.BigInteger;

@Generated
public final class GitHubRepositoryRulesetBypassActorInputBuilder {

    private String actorId;
    private GitHubRepositoryRulesetBypassActorBypassMode bypassMode;
    private Boolean deployKey;
    private Boolean enterpriseOwner;
    private Boolean enterpriseRole;
    private BigInteger enterpriseRoleDatabaseId;
    private Boolean organizationAdmin;
    private Integer repositoryRoleDatabaseId;

    private GitHubRepositoryRulesetBypassActorInputBuilder() {}

    public static GitHubRepositoryRulesetBypassActorInputBuilder builder() {
        return new GitHubRepositoryRulesetBypassActorInputBuilder();
    }

    public static GitHubRepositoryRulesetBypassActorInputBuilder builder(final GitHubRepositoryRulesetBypassActorInput from) {
        return new GitHubRepositoryRulesetBypassActorInputBuilder()
                .actorId(from.actorId())
                .bypassMode(from.bypassMode())
                .deployKey(from.deployKey())
                .enterpriseOwner(from.enterpriseOwner())
                .enterpriseRole(from.enterpriseRole())
                .enterpriseRoleDatabaseId(from.enterpriseRoleDatabaseId())
                .organizationAdmin(from.organizationAdmin())
                .repositoryRoleDatabaseId(from.repositoryRoleDatabaseId());
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder actorId(final String actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder bypassMode(final GitHubRepositoryRulesetBypassActorBypassMode bypassMode) {
        this.bypassMode = bypassMode;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder deployKey(final Boolean deployKey) {
        this.deployKey = deployKey;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder enterpriseOwner(final Boolean enterpriseOwner) {
        this.enterpriseOwner = enterpriseOwner;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder enterpriseRole(final Boolean enterpriseRole) {
        this.enterpriseRole = enterpriseRole;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder enterpriseRoleDatabaseId(final BigInteger enterpriseRoleDatabaseId) {
        this.enterpriseRoleDatabaseId = enterpriseRoleDatabaseId;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder organizationAdmin(final Boolean organizationAdmin) {
        this.organizationAdmin = organizationAdmin;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInputBuilder repositoryRoleDatabaseId(final Integer repositoryRoleDatabaseId) {
        this.repositoryRoleDatabaseId = repositoryRoleDatabaseId;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorInput build() {
        return new GitHubRepositoryRulesetBypassActorInput(actorId, bypassMode, deployKey, enterpriseOwner, enterpriseRole, enterpriseRoleDatabaseId, organizationAdmin, repositoryRoleDatabaseId);
    }
}
