package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAnnouncementBannerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseBillingInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnterpriseTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountMembershipRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserDeployment;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRoleInOrganization;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTwoFactorCredentialSecurityType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserNamespaceRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"announcementBanner\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"avatarUrl\":\"x\"" + "," + "\"billingEmail\":\"x\"" + ","
            + "\"billingInfo\":{\"allLicensableUsersCount\": 1}" + ","
            + "\"copilotCodeReviewPolicy\":{\"policyState\": \"CONFIGURED_BY_ORGANIZATION_ADMINS\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHTML\":\"x\"" + "," + "\"enterpriseTeam\":{\"combinedSlug\": \"x\"}" + ","
            + "\"enterpriseTeams\":{\"nodes\": [{\"combinedSlug\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + ","
            + "\"innersourceVulnerabilities\":{\"nodes\": [{\"severity\": \"CRITICAL\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"location\":\"x\"" + ","
            + "\"members\":{\"nodes\": [{\"__typename\": \"EnterpriseUserAccount\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"organizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ownerInfo\":{\"affiliatedUsersWithTwoFactorDisabledExist\": true}" + "," + "\"readme\":\"x\""
            + "," + "\"readmeHTML\":\"x\"" + ","
            + "\"repositoryCustomProperties\":{\"nodes\": [{\"allowedValues\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoryCustomProperty\":{\"allowedValues\": [\"x\"]}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"ruleset\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"rulesets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityContactEmail\":\"x\"" + "," + "\"slug\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
            + "\"userNamespaceRepositories\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerIsAdmin\":true" + "," + "\"websiteUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.announcementBanner(GitHubAnnouncementBannerSelector::createdAt));
        values.add(selector.avatarUrl(
                GitHubEnterpriseAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.billingEmail());
        values.add(selector.billingInfo(GitHubEnterpriseBillingInfoSelector::allLicensableUsersCount));
        values.add(selector.copilotCodeReviewPolicy(GitHubEnterpriseCopilotCodeReviewPolicySelector::policyState));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.enterpriseTeam("x", GitHubEnterpriseTeamSelector::combinedSlug));
        values.add(selector.enterpriseTeams(
                Paging.first(1),
                GitHubEnterpriseEnterpriseTeamsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseTeamOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseTeamOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .userLogins(List.of("x"))
                        .build(),
                GitHubEnterpriseTeamSelector::combinedSlug));
        values.add(selector.id());
        values.add(selector.innersourceVulnerabilities(
                Paging.first(1),
                GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder.builder()
                        .ecosystem(GitHubSecurityAdvisoryEcosystem.ACTIONS)
                        .orderBy(GitHubSecurityVulnerabilityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSecurityVulnerabilityOrderField.UPDATED_AT)
                                .build())
                        .packageValue("x")
                        .severities(List.of(GitHubSecurityAdvisorySeverity.CRITICAL))
                        .build(),
                GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.location());
        values.add(selector.members(
                Paging.first(1),
                GitHubEnterpriseMembersFilterBuilder.builder()
                        .deployment(GitHubEnterpriseUserDeployment.CLOUD)
                        .hasTwoFactorEnabled(true)
                        .orderBy(GitHubEnterpriseMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseMemberOrderField.CREATED_AT)
                                .build())
                        .organizationLogins(List.of("x"))
                        .query("x")
                        .role(GitHubEnterpriseUserAccountMembershipRole.MEMBER)
                        .twoFactorMethodSecurity(GitHubTwoFactorCredentialSecurityType.DISABLED)
                        .build(),
                child -> child.on(
                        GitHubEnterpriseUserAccountSelector.class, GitHubEnterpriseUserAccountSelector::avatarUrl)));
        values.add(selector.name());
        values.add(selector.organizations(
                Paging.first(1),
                GitHubEnterpriseOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .viewerOrganizationRole(GitHubRoleInOrganization.DIRECT_MEMBER)
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.ownerInfo(GitHubEnterpriseOwnerInfoSelector::affiliatedUsersWithTwoFactorDisabledExist));
        values.add(selector.readme());
        values.add(selector.readmeHTML());
        values.add(selector.repositoryCustomProperties(
                Paging.first(1), GitHubRepositoryCustomPropertySelector::allowedValues));
        values.add(selector.repositoryCustomProperty("x", GitHubRepositoryCustomPropertySelector::allowedValues));
        values.add(selector.resourcePath());
        values.add(selector.ruleset(1, GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.rulesets(Paging.first(1), GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.securityContactEmail());
        values.add(selector.slug());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userNamespaceRepositories(
                Paging.first(1),
                GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder.builder()
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubUserNamespaceRepositorySelector::id));
        values.add(selector.viewerIsAdmin());
        values.add(selector.websiteUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.enterpriseTeams(Paging.first(1), GitHubEnterpriseTeamSelector::combinedSlug));
        values.add(selector.innersourceVulnerabilities(Paging.first(1), GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.members(
                Paging.first(1),
                child -> child.on(
                        GitHubEnterpriseUserAccountSelector.class, GitHubEnterpriseUserAccountSelector::avatarUrl)));
        values.add(selector.organizations(Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.userNamespaceRepositories(Paging.first(1), GitHubUserNamespaceRepositorySelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubEnterpriseSelectorImpl::new, GitHubEnterpriseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        1,
                        GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of(List.of("x")), false, null),
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubEnterpriseSelectorImpl::new, GitHubEnterpriseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
