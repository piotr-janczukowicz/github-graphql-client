package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerUserAccountsUploadOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseServerUserAccountsUploadOrderField field;

    private GitHubEnterpriseServerUserAccountsUploadOrderBuilder() {}

    public static GitHubEnterpriseServerUserAccountsUploadOrderBuilder builder() {
        return new GitHubEnterpriseServerUserAccountsUploadOrderBuilder();
    }

    public static GitHubEnterpriseServerUserAccountsUploadOrderBuilder builder(final GitHubEnterpriseServerUserAccountsUploadOrder from) {
        return new GitHubEnterpriseServerUserAccountsUploadOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseServerUserAccountsUploadOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseServerUserAccountsUploadOrderBuilder field(final GitHubEnterpriseServerUserAccountsUploadOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseServerUserAccountsUploadOrder build() {
        return new GitHubEnterpriseServerUserAccountsUploadOrder(direction, field);
    }
}
