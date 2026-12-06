package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAuditLogOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubAuditLogOrderField field;

    private GitHubAuditLogOrderBuilder() {}

    public static GitHubAuditLogOrderBuilder builder() {
        return new GitHubAuditLogOrderBuilder();
    }

    public static GitHubAuditLogOrderBuilder builder(final GitHubAuditLogOrder from) {
        return new GitHubAuditLogOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubAuditLogOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubAuditLogOrderBuilder field(final GitHubAuditLogOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubAuditLogOrder build() {
        return new GitHubAuditLogOrder(direction, field);
    }
}
