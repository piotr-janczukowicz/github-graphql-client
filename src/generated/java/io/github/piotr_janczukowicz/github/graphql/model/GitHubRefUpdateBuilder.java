package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRefUpdateBuilder {

    private String afterOid;
    private String beforeOid;
    private Boolean force;
    private String name;

    private GitHubRefUpdateBuilder() {}

    public static GitHubRefUpdateBuilder builder() {
        return new GitHubRefUpdateBuilder();
    }

    public static GitHubRefUpdateBuilder builder(final GitHubRefUpdate from) {
        return new GitHubRefUpdateBuilder()
                .afterOid(from.afterOid())
                .beforeOid(from.beforeOid())
                .force(from.force())
                .name(from.name());
    }

    public GitHubRefUpdateBuilder afterOid(final String afterOid) {
        this.afterOid = afterOid;
        return this;
    }

    public GitHubRefUpdateBuilder beforeOid(final String beforeOid) {
        this.beforeOid = beforeOid;
        return this;
    }

    public GitHubRefUpdateBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitHubRefUpdateBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRefUpdate build() {
        return new GitHubRefUpdate(afterOid, beforeOid, force, name);
    }
}
