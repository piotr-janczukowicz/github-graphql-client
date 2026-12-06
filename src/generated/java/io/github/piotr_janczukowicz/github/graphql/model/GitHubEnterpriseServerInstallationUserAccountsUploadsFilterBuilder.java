package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder {

    private GitHubEnterpriseServerUserAccountsUploadOrder orderBy;

    private GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder() {}

    public static GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder builder() {
        return new GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder();
    }

    public static GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder builder(final GitHubEnterpriseServerInstallationUserAccountsUploadsFilter from) {
        return new GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder orderBy(final GitHubEnterpriseServerUserAccountsUploadOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseServerInstallationUserAccountsUploadsFilter build() {
        return new GitHubEnterpriseServerInstallationUserAccountsUploadsFilter(orderBy);
    }
}
