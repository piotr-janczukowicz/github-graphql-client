package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationTeamsFilterBuilder {

    private Boolean ldapMapped;
    private GitHubTeamNotificationSetting notificationSetting;
    private GitHubTeamOrder orderBy;
    private GitHubTeamPrivacy privacy;
    private String query;
    private GitHubTeamRole role;
    private Boolean rootTeamsOnly;
    private List<String> userLogins;

    private GitHubOrganizationTeamsFilterBuilder() {}

    public static GitHubOrganizationTeamsFilterBuilder builder() {
        return new GitHubOrganizationTeamsFilterBuilder();
    }

    public static GitHubOrganizationTeamsFilterBuilder builder(final GitHubOrganizationTeamsFilter from) {
        return new GitHubOrganizationTeamsFilterBuilder()
                .ldapMapped(from.ldapMapped())
                .notificationSetting(from.notificationSetting())
                .orderBy(from.orderBy())
                .privacy(from.privacy())
                .query(from.query())
                .role(from.role())
                .rootTeamsOnly(from.rootTeamsOnly())
                .userLogins(from.userLogins());
    }

    public GitHubOrganizationTeamsFilterBuilder ldapMapped(final Boolean ldapMapped) {
        this.ldapMapped = ldapMapped;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder notificationSetting(final GitHubTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder orderBy(final GitHubTeamOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder privacy(final GitHubTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder role(final GitHubTeamRole role) {
        this.role = role;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder rootTeamsOnly(final Boolean rootTeamsOnly) {
        this.rootTeamsOnly = rootTeamsOnly;
        return this;
    }

    public GitHubOrganizationTeamsFilterBuilder userLogins(final List<String> userLogins) {
        this.userLogins = userLogins;
        return this;
    }

    public GitHubOrganizationTeamsFilter build() {
        return new GitHubOrganizationTeamsFilter(ldapMapped, notificationSetting, orderBy, privacy, query, role, rootTeamsOnly, userLogins);
    }
}
