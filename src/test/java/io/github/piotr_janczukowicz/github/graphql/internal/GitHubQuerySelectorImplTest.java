package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeOfConductSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMetadataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNodeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryEnterpriseFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceListingsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRateLimitFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityAdvisoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySponsorablesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRateLimitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSearchType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUniformResourceLocatableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubQuerySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"codeOfConduct\":{\"body\": \"x\"}" + ","
            + "\"codesOfConduct\":[{\"body\": \"x\"}]" + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
            + "\"enterpriseAdministratorInvitation\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"enterpriseAdministratorInvitationByToken\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"enterpriseMemberInvitation\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"enterpriseMemberInvitationByToken\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"id\":\"x\""
            + "," + "\"license\":{\"body\": \"x\"}" + "," + "\"licenses\":[{\"body\": \"x\"}]" + ","
            + "\"marketplaceCategories\":[{\"description\": \"x\"}]" + ","
            + "\"marketplaceCategory\":{\"description\": \"x\"}" + ","
            + "\"marketplaceListing\":{\"companyUrl\": \"x\"}" + ","
            + "\"marketplaceListings\":{\"nodes\": [{\"companyUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"meta\":{\"gitHubServicesSha\": \"x\"}" + "," + "\"node\":{\"id\": \"x\"}" + ","
            + "\"nodes\":[{\"id\": \"x\"}]" + "," + "\"organization\":{\"anyPinnableItems\": true}" + ","
            + "\"rateLimit\":{\"cost\": 1}" + "," + "\"relay\":{\"id\": \"x\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"repositoryOwner\":{\"avatarUrl\": \"x\"}" + ","
            + "\"resource\":{\"resourcePath\": \"x\"}" + ","
            + "\"search\":{\"nodes\": [{\"__typename\": \"App\", \"clientId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"securityAdvisories\":{\"nodes\": [{\"classification\": \"GENERAL\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityAdvisory\":{\"classification\": \"GENERAL\"}" + ","
            + "\"securityVulnerabilities\":{\"nodes\": [{\"severity\": \"CRITICAL\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorables\":{\"nodes\": [{\"__typename\": \"Organization\", \"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"topic\":{\"id\": \"x\"}" + "," + "\"user\":{\"anyPinnableItems\": true}" + ","
            + "\"viewer\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubQuerySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeOfConduct("x", GitHubCodeOfConductSelector::body));
        values.add(selector.codesOfConduct(GitHubCodeOfConductSelector::body));
        values.add(selector.enterprise(
                "x",
                GitHubQueryEnterpriseFilterBuilder.builder()
                        .invitationToken("x")
                        .build(),
                GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.enterpriseAdministratorInvitation(
                "x",
                GitHubEnterpriseAdministratorRole.BILLING_MANAGER,
                "x",
                GitHubEnterpriseAdministratorInvitationSelector::createdAt));
        values.add(selector.enterpriseAdministratorInvitationByToken(
                "x", GitHubEnterpriseAdministratorInvitationSelector::createdAt));
        values.add(selector.enterpriseMemberInvitation("x", "x", GitHubEnterpriseMemberInvitationSelector::createdAt));
        values.add(
                selector.enterpriseMemberInvitationByToken("x", GitHubEnterpriseMemberInvitationSelector::createdAt));
        values.add(selector.id());
        values.add(selector.license("x", GitHubLicenseSelector::body));
        values.add(selector.licenses(GitHubLicenseSelector::body));
        values.add(selector.marketplaceCategories(
                GitHubQueryMarketplaceCategoriesFilterBuilder.builder()
                        .excludeEmpty(true)
                        .excludeSubcategories(true)
                        .includeCategories(List.of("x"))
                        .build(),
                GitHubMarketplaceCategorySelector::description));
        values.add(selector.marketplaceCategory(
                "x",
                GitHubQueryMarketplaceCategoryFilterBuilder.builder()
                        .useTopicAliases(true)
                        .build(),
                GitHubMarketplaceCategorySelector::description));
        values.add(selector.marketplaceListing("x", GitHubMarketplaceListingSelector::companyUrl));
        values.add(selector.marketplaceListings(
                Paging.first(1),
                GitHubQueryMarketplaceListingsFilterBuilder.builder()
                        .adminId("x")
                        .allStates(true)
                        .categorySlug("x")
                        .organizationId("x")
                        .primaryCategoryOnly(true)
                        .slugs(List.of("x"))
                        .useTopicAliases(true)
                        .viewerCanAdmin(true)
                        .withFreeTrialsOnly(true)
                        .build(),
                GitHubMarketplaceListingSelector::companyUrl));
        values.add(selector.meta(GitHubMetadataSelector::gitHubServicesSha));
        values.add(selector.node("x", GitHubNodeSelector::id));
        values.add(selector.nodes(List.of("x"), GitHubNodeSelector::id));
        values.add(selector.organization("x", GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.rateLimit(
                GitHubQueryRateLimitFilterBuilder.builder().dryRun(true).build(), GitHubRateLimitSelector::cost));
        values.add(selector.relay(GitHubQuerySelector::id));
        values.add(selector.repository(
                "x",
                "x",
                GitHubQueryRepositoryFilterBuilder.builder().followRenames(true).build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryOwner("x", GitHubRepositoryOwnerSelector::avatarUrl));
        values.add(selector.resource("x", GitHubUniformResourceLocatableSelector::resourcePath));
        values.add(selector.search(
                "x",
                GitHubSearchType.DISCUSSION,
                Paging.first(1),
                child -> child.on(GitHubAppSelector.class, GitHubAppSelector::clientId)));
        values.add(selector.securityAdvisories(
                Paging.first(1),
                GitHubQuerySecurityAdvisoriesFilterBuilder.builder()
                        .classifications(List.of(GitHubSecurityAdvisoryClassification.GENERAL))
                        .epssPercentage(1.5)
                        .epssPercentile(1.5)
                        .identifier(GitHubSecurityAdvisoryIdentifierFilterBuilder.builder()
                                .type(GitHubSecurityAdvisoryIdentifierType.CVE)
                                .value("x")
                                .build())
                        .isWithdrawn(true)
                        .orderBy(GitHubSecurityAdvisoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSecurityAdvisoryOrderField.EPSS_PERCENTAGE)
                                .build())
                        .publishedSince(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .severities(List.of(GitHubSecurityAdvisorySeverity.CRITICAL))
                        .updatedSince(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubSecurityAdvisorySelector::classification));
        values.add(selector.securityAdvisory("x", GitHubSecurityAdvisorySelector::classification));
        values.add(selector.securityVulnerabilities(
                Paging.first(1),
                GitHubQuerySecurityVulnerabilitiesFilterBuilder.builder()
                        .classifications(List.of(GitHubSecurityAdvisoryClassification.GENERAL))
                        .ecosystem(GitHubSecurityAdvisoryEcosystem.ACTIONS)
                        .orderBy(GitHubSecurityVulnerabilityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSecurityVulnerabilityOrderField.UPDATED_AT)
                                .build())
                        .packageValue("x")
                        .severities(List.of(GitHubSecurityAdvisorySeverity.CRITICAL))
                        .build(),
                GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.sponsorables(
                Paging.first(1),
                GitHubQuerySponsorablesFilterBuilder.builder()
                        .dependencyEcosystem(GitHubSecurityAdvisoryEcosystem.ACTIONS)
                        .ecosystem(GitHubDependencyGraphEcosystem.ACTIONS)
                        .onlyDependencies(true)
                        .orderBy(GitHubSponsorableOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorableOrderField.LOGIN)
                                .build())
                        .orgLoginForDependencies("x")
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.topic("x", GitHubTopicSelector::id));
        values.add(selector.user("x", GitHubUserSelector::anyPinnableItems));
        values.add(selector.viewer(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubQuerySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enterprise("x", GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.marketplaceCategories(GitHubMarketplaceCategorySelector::description));
        values.add(selector.marketplaceCategory("x", GitHubMarketplaceCategorySelector::description));
        values.add(selector.marketplaceListings(Paging.first(1), GitHubMarketplaceListingSelector::companyUrl));
        values.add(selector.rateLimit(GitHubRateLimitSelector::cost));
        values.add(selector.repository("x", "x", GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.securityAdvisories(Paging.first(1), GitHubSecurityAdvisorySelector::classification));
        values.add(selector.securityVulnerabilities(Paging.first(1), GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.sponsorables(
                Paging.first(1),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubQuerySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubQuerySelectorImpl::new, GitHubQuerySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        List.of("x"),
                        List.of("x"),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        List.of("x"),
                        true,
                        1,
                        "x",
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitHubSecurityAdvisoryClassification.GENERAL), false, null),
                        GitHubSecurityAdvisoryClassification.GENERAL,
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubQuerySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubQuerySelectorImpl::new, GitHubQuerySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1,
                        true,
                        new Connection<>(List.of(GitHubSecurityAdvisoryClassification.GENERAL), false, null),
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
