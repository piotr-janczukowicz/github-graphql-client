package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAnnouncementBannerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAuditLogOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnterpriseOwnerOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAnyPinnableItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAnyPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAuditLogFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAuditLogFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationDomainsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationDomainsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationEnterpriseOwnersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationEnterpriseOwnersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInnersourceVulnerabilitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIpAllowListEntriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueTypesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMannequinsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMannequinsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMemberStatusesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMemberStatusesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPackagesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnableItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryMigrationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryMigrationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsoringFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsActivitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorableFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipNewslettersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsMaintainerFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTeamsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProfileItemShowcaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRoleInOrganization;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityPeriod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationSelectorImpl implements GitHubOrganizationSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String TYPE_ID = "ID";
    private static final String TYPE_DATE_TIME = "DateTime";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";
    private static final String QUERY = "query";
    private static final String PARAM_NAME = "name";
    private static final String REPOSITORY_ID = "repositoryId";
    private static final String ACTIVE_ONLY = "activeOnly";

    private final Cursor cursor;

    GitHubOrganizationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R announcementBanner(
            final Function<GitHubAnnouncementBannerSelector, R> selection) {
        return cursor.object(
                "announcementBanner", child -> selection.apply(new GitHubAnnouncementBannerSelectorImpl(child)));
    }

    @Override
    public boolean anyPinnableItems(final GitHubOrganizationAnyPinnableItemsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "anyPinnableItems",
                LeafType.BOOLEAN,
                Argument.of("type", "PinnableItemType", filter.type(), GitHubPinnableItemType::value));
    }

    @Override
    public boolean anyPinnableItems() {
        return anyPinnableItems(
                GitHubOrganizationAnyPinnableItemsFilterBuilder.builder().build());
    }

    @Override
    public @Nullable Instant archivedAt() {
        return cursor.scalar("archivedAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> auditLog(
            final Paging paging,
            final GitHubOrganizationAuditLogFilter filter,
            final Function<GitHubOrganizationAuditEntrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "auditLog",
                child -> selection.apply(new GitHubOrganizationAuditEntrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "AuditLogOrder", filter.orderBy(), GitHubAuditLogOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> auditLog(
            final Paging paging, final Function<GitHubOrganizationAuditEntrySelector, R> selection) {
        return auditLog(
                paging, GitHubOrganizationAuditLogFilterBuilder.builder().build(), selection);
    }

    @Override
    public String avatarUrl(final GitHubOrganizationAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubOrganizationAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R copilotCodeReviewRunnerConfiguration(
            final Function<GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector, R> selection) {
        return cursor.object(
                "copilotCodeReviewRunnerConfiguration",
                child ->
                        selection.apply(new GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R copilotCodeReviewSettings(
            final Function<GitHubOrganizationCopilotCodeReviewSettingsSelector, R> selection) {
        return cursor.object(
                "copilotCodeReviewSettings",
                child -> selection.apply(new GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl(child)));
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
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHTML() {
        return cursor.scalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> domains(
            final Paging paging,
            final GitHubOrganizationDomainsFilter filter,
            final Function<GitHubVerifiableDomainSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "domains",
                child -> selection.apply(new GitHubVerifiableDomainSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("isApproved", TYPE_BOOLEAN, filter.isApproved()),
                Argument.of("isVerified", TYPE_BOOLEAN, filter.isVerified()),
                Argument.of(
                        ORDER_BY, "VerifiableDomainOrder", filter.orderBy(), GitHubVerifiableDomainOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> domains(
            final Paging paging, final Function<GitHubVerifiableDomainSelector, R> selection) {
        return domains(paging, GitHubOrganizationDomainsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseOwners(
            final Paging paging,
            final GitHubOrganizationEnterpriseOwnersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "enterpriseOwners",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "OrgEnterpriseOwnerOrder",
                        filter.orderBy(),
                        GitHubOrgEnterpriseOwnerOrder::toVariable),
                Argument.of(
                        "organizationRole",
                        "RoleInOrganization",
                        filter.organizationRole(),
                        GitHubRoleInOrganization::value),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseOwners(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return enterpriseOwners(
                paging,
                GitHubOrganizationEnterpriseOwnersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public int estimatedNextSponsorsPayoutInCents() {
        return cursor.requiredScalar("estimatedNextSponsorsPayoutInCents", LeafType.INT);
    }

    @Override
    public boolean hasSponsorsListing() {
        return cursor.requiredScalar("hasSponsorsListing", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            final Paging paging,
            final GitHubOrganizationInnersourceVulnerabilitiesFilter filter,
            final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "innersourceVulnerabilities",
                child -> selection.apply(new GitHubSecurityVulnerabilitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "ecosystem",
                        "SecurityAdvisoryEcosystem",
                        filter.ecosystem(),
                        GitHubSecurityAdvisoryEcosystem::value),
                Argument.of(
                        ORDER_BY,
                        "SecurityVulnerabilityOrder",
                        filter.orderBy(),
                        GitHubSecurityVulnerabilityOrder::toVariable),
                Argument.of("package", TYPE_STRING, filter.packageValue()),
                Argument.of(
                        "severities",
                        "[SecurityAdvisorySeverity!]",
                        filter.severities(),
                        GitHubSecurityAdvisorySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            final Paging paging, final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        return innersourceVulnerabilities(
                paging,
                GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R interactionAbility(
            final Function<GitHubRepositoryInteractionAbilitySelector, R> selection) {
        return cursor.object(
                "interactionAbility",
                child -> selection.apply(new GitHubRepositoryInteractionAbilitySelectorImpl(child)));
    }

    @Override
    public GitHubIpAllowListEnabledSettingValue ipAllowListEnabledSetting() {
        return cursor.requiredScalar(
                "ipAllowListEnabledSetting",
                LeafType.ofEnum(
                        GitHubIpAllowListEnabledSettingValue::of, GitHubIpAllowListEnabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            final Paging paging,
            final GitHubOrganizationIpAllowListEntriesFilter filter,
            final Function<GitHubIpAllowListEntrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "ipAllowListEntries",
                child -> selection.apply(new GitHubIpAllowListEntrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "IpAllowListEntryOrder", filter.orderBy(), GitHubIpAllowListEntryOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            final Paging paging, final Function<GitHubIpAllowListEntrySelector, R> selection) {
        return ipAllowListEntries(
                paging,
                GitHubOrganizationIpAllowListEntriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public GitHubIpAllowListForInstalledAppsEnabledSettingValue ipAllowListForInstalledAppsEnabledSetting() {
        return cursor.requiredScalar(
                "ipAllowListForInstalledAppsEnabledSetting",
                LeafType.ofEnum(
                        GitHubIpAllowListForInstalledAppsEnabledSettingValue::of,
                        GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED));
    }

    @Override
    public boolean isSponsoredBy(final String accountLogin) {
        requireNonNull(accountLogin, "accountLogin");
        return cursor.requiredScalar(
                "isSponsoredBy", LeafType.BOOLEAN, Argument.of("accountLogin", TYPE_STRING_NON_NULL, accountLogin));
    }

    @Override
    public boolean isSponsoringViewer() {
        return cursor.requiredScalar("isSponsoringViewer", LeafType.BOOLEAN);
    }

    @Override
    public boolean isVerified() {
        return cursor.requiredScalar("isVerified", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging,
            final GitHubOrganizationIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueFieldOrder", filter.orderBy(), GitHubIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return issueFields(
                paging, GitHubOrganizationIssueFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging,
            final GitHubOrganizationIssueTypesFilter filter,
            final Function<GitHubIssueTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueTypes",
                child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueTypeOrder", filter.orderBy(), GitHubIssueTypeOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging, final Function<GitHubIssueTypeSelector, R> selection) {
        return issueTypes(
                paging, GitHubOrganizationIssueTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R itemShowcase(final Function<GitHubProfileItemShowcaseSelector, R> selection) {
        return cursor.requiredObject(
                "itemShowcase", child -> selection.apply(new GitHubProfileItemShowcaseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging,
            final GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter filter,
            final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "lifetimeReceivedSponsorshipValues",
                child -> selection.apply(new GitHubSponsorAndLifetimeValueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "SponsorAndLifetimeValueOrder",
                        filter.orderBy(),
                        GitHubSponsorAndLifetimeValueOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging, final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        return lifetimeReceivedSponsorshipValues(
                paging,
                GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable String location() {
        return cursor.scalar("location", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mannequins(
            final Paging paging,
            final GitHubOrganizationMannequinsFilter filter,
            final Function<GitHubMannequinSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "mannequins",
                child -> selection.apply(new GitHubMannequinSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("login", TYPE_STRING, filter.login()),
                Argument.of(ORDER_BY, "MannequinOrder", filter.orderBy(), GitHubMannequinOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mannequins(
            final Paging paging, final Function<GitHubMannequinSelector, R> selection) {
        return mannequins(
                paging, GitHubOrganizationMannequinsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberStatuses(
            final Paging paging,
            final GitHubOrganizationMemberStatusesFilter filter,
            final Function<GitHubUserStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "memberStatuses",
                child -> selection.apply(new GitHubUserStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "UserStatusOrder", filter.orderBy(), GitHubUserStatusOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberStatuses(
            final Paging paging, final Function<GitHubUserStatusSelector, R> selection) {
        return memberStatuses(
                paging, GitHubOrganizationMemberStatusesFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean membersCanForkPrivateRepositories() {
        return cursor.requiredScalar("membersCanForkPrivateRepositories", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersWithRole(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "membersWithRole",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int monthlyEstimatedSponsorsIncomeInCents() {
        return cursor.requiredScalar("monthlyEstimatedSponsorsIncomeInCents", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public String newTeamResourcePath() {
        return cursor.requiredScalar("newTeamResourcePath", LeafType.STRING);
    }

    @Override
    public String newTeamUrl() {
        return cursor.requiredScalar("newTeamUrl", LeafType.STRING);
    }

    @Override
    public GitHubNotificationRestrictionSettingValue notificationDeliveryRestrictionEnabledSetting() {
        return cursor.requiredScalar(
                "notificationDeliveryRestrictionEnabledSetting",
                LeafType.ofEnum(
                        GitHubNotificationRestrictionSettingValue::of,
                        GitHubNotificationRestrictionSettingValue.DISABLED));
    }

    @Override
    public @Nullable String organizationBillingEmail() {
        return cursor.scalar("organizationBillingEmail", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organizationCopilotCodeReviewPolicy(
            final Function<GitHubOrganizationCopilotCodeReviewPolicySelector, R> selection) {
        return cursor.object(
                "organizationCopilotCodeReviewPolicy",
                child -> selection.apply(new GitHubOrganizationCopilotCodeReviewPolicySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging,
            final GitHubOrganizationPackagesFilter filter,
            final Function<GitHubPackageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "packages",
                child -> selection.apply(new GitHubPackageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("names", "[String]", filter.names()),
                Argument.of(ORDER_BY, "PackageOrder", filter.orderBy(), GitHubPackageOrder::toVariable),
                Argument.of("packageType", "PackageType", filter.packageType(), GitHubPackageType::value),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging, final Function<GitHubPackageSelector, R> selection) {
        return packages(
                paging, GitHubOrganizationPackagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingMembers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "pendingMembers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnableItems(
            final Paging paging,
            final GitHubOrganizationPinnableItemsFilter filter,
            final Function<GitHubPinnableItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pinnableItems",
                child -> selection.apply(new GitHubPinnableItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("types", "[PinnableItemType!]", filter.types(), GitHubPinnableItemType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnableItems(
            final Paging paging, final Function<GitHubPinnableItemSelector, R> selection) {
        return pinnableItems(
                paging, GitHubOrganizationPinnableItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging,
            final GitHubOrganizationPinnedIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pinnedIssueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "PinnedIssueFieldOrder", filter.orderBy(), GitHubPinnedIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return pinnedIssueFields(
                paging,
                GitHubOrganizationPinnedIssueFieldsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedItems(
            final Paging paging,
            final GitHubOrganizationPinnedItemsFilter filter,
            final Function<GitHubPinnableItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pinnedItems",
                child -> selection.apply(new GitHubPinnableItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("types", "[PinnableItemType!]", filter.types(), GitHubPinnableItemType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedItems(
            final Paging paging, final Function<GitHubPinnableItemSelector, R> selection) {
        return pinnedItems(
                paging, GitHubOrganizationPinnedItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int pinnedItemsRemaining() {
        return cursor.requiredScalar("pinnedItemsRemaining", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> planningStatuses(
            final Paging paging, final Function<GitHubPlanningStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "planningStatuses",
                child -> selection.apply(new GitHubPlanningStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final int number, final Function<GitHubProjectSelector, R> selection) {
        return cursor.object(
                "project",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of("number", TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(
            final int number, final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object(
                "projectV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of("number", TYPE_INT_NON_NULL, number));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitHubOrganizationProjectsFilter filter,
            final Function<GitHubProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "ProjectOrder", filter.orderBy(), GitHubProjectOrder::toVariable),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("states", "[ProjectState!]", filter.states(), GitHubProjectState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitHubProjectSelector, R> selection) {
        return projects(
                paging, GitHubOrganizationProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String projectsResourcePath() {
        return cursor.requiredScalar("projectsResourcePath", LeafType.STRING);
    }

    @Override
    public String projectsUrl() {
        return cursor.requiredScalar("projectsUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging,
            final GitHubOrganizationProjectsV2Filter filter,
            final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projectsV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "minPermissionLevel",
                        "ProjectV2PermissionLevel",
                        filter.minPermissionLevel(),
                        GitHubProjectV2PermissionLevel::value),
                Argument.of(ORDER_BY, "ProjectV2Order", filter.orderBy(), GitHubProjectV2Order::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(
                paging, GitHubOrganizationProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> recentProjects(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "recentProjects",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubOrganizationRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "affiliations",
                        "[RepositoryAffiliation]",
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of("isArchived", TYPE_BOOLEAN, filter.isArchived()),
                Argument.of("isFork", TYPE_BOOLEAN, filter.isFork()),
                Argument.of("isLocked", TYPE_BOOLEAN, filter.isLocked()),
                Argument.of(ORDER_BY, "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        "[RepositoryAffiliation]",
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("privacy", "RepositoryPrivacy", filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubOrganizationRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name,
            final GitHubOrganizationRepositoryFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "repository",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of("followRenames", TYPE_BOOLEAN, filter.followRenames()),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name, final Function<GitHubRepositorySelector, R> selection) {
        return repository(
                name, GitHubOrganizationRepositoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryCustomProperties(
            final Paging paging, final Function<GitHubRepositoryCustomPropertySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "repositoryCustomProperties",
                child -> selection.apply(new GitHubRepositoryCustomPropertySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            final String propertyName, final Function<GitHubRepositoryCustomPropertySelector, R> selection) {
        requireNonNull(propertyName, "propertyName");
        return cursor.object(
                "repositoryCustomProperty",
                child -> selection.apply(new GitHubRepositoryCustomPropertySelectorImpl(child)),
                Argument.of("propertyName", TYPE_STRING_NON_NULL, propertyName));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            final Paging paging,
            final GitHubOrganizationRepositoryDiscussionCommentsFilter filter,
            final Function<GitHubDiscussionCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryDiscussionComments",
                child -> selection.apply(new GitHubDiscussionCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("onlyAnswers", TYPE_BOOLEAN, filter.onlyAnswers()),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            final Paging paging, final Function<GitHubDiscussionCommentSelector, R> selection) {
        return repositoryDiscussionComments(
                paging,
                GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            final Paging paging,
            final GitHubOrganizationRepositoryDiscussionsFilter filter,
            final Function<GitHubDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryDiscussions",
                child -> selection.apply(new GitHubDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("answered", TYPE_BOOLEAN, filter.answered()),
                Argument.of(ORDER_BY, "DiscussionOrder", filter.orderBy(), GitHubDiscussionOrder::toVariable),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()),
                Argument.of("states", "[DiscussionState!]", filter.states(), GitHubDiscussionState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            final Paging paging, final Function<GitHubDiscussionSelector, R> selection) {
        return repositoryDiscussions(
                paging,
                GitHubOrganizationRepositoryDiscussionsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryMigrations(
            final Paging paging,
            final GitHubOrganizationRepositoryMigrationsFilter filter,
            final Function<GitHubRepositoryMigrationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryMigrations",
                child -> selection.apply(new GitHubRepositoryMigrationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "RepositoryMigrationOrder",
                        filter.orderBy(),
                        GitHubRepositoryMigrationOrder::toVariable),
                Argument.of("repositoryName", TYPE_STRING, filter.repositoryName()),
                Argument.of("state", "MigrationState", filter.state(), GitHubMigrationState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryMigrations(
            final Paging paging, final Function<GitHubRepositoryMigrationSelector, R> selection) {
        return repositoryMigrations(
                paging,
                GitHubOrganizationRepositoryMigrationsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean requiresTwoFactorAuthentication() {
        return cursor.scalar("requiresTwoFactorAuthentication", LeafType.BOOLEAN);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final int databaseId,
            final GitHubOrganizationRulesetFilter filter,
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "ruleset",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of("databaseId", TYPE_INT_NON_NULL, databaseId),
                Argument.of("includeParents", TYPE_BOOLEAN, filter.includeParents()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final int databaseId, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return ruleset(
                databaseId, GitHubOrganizationRulesetFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rulesets(
            final Paging paging,
            final GitHubOrganizationRulesetsFilter filter,
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "rulesets",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("includeParents", TYPE_BOOLEAN, filter.includeParents()),
                Argument.of(
                        "targets",
                        "[RepositoryRulesetTarget!]",
                        filter.targets(),
                        GitHubRepositoryRulesetTarget::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rulesets(
            final Paging paging, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return rulesets(
                paging, GitHubOrganizationRulesetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R samlIdentityProvider(
            final Function<GitHubOrganizationIdentityProviderSelector, R> selection) {
        return cursor.object(
                "samlIdentityProvider",
                child -> selection.apply(new GitHubOrganizationIdentityProviderSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging,
            final GitHubOrganizationSponsoringFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsoring",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsoring(
                paging, GitHubOrganizationSponsoringFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging,
            final GitHubOrganizationSponsorsFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsors",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable),
                Argument.of("tierId", TYPE_ID, filter.tierId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsors(
                paging, GitHubOrganizationSponsorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging,
            final GitHubOrganizationSponsorsActivitiesFilter filter,
            final Function<GitHubSponsorsActivitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorsActivities",
                child -> selection.apply(new GitHubSponsorsActivitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "actions", "[SponsorsActivityAction!]", filter.actions(), GitHubSponsorsActivityAction::value),
                Argument.of("includeAsSponsor", TYPE_BOOLEAN, filter.includeAsSponsor()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(
                        ORDER_BY, "SponsorsActivityOrder", filter.orderBy(), GitHubSponsorsActivityOrder::toVariable),
                Argument.of("period", "SponsorsActivityPeriod", filter.period(), GitHubSponsorsActivityPeriod::value),
                Argument.of("since", TYPE_DATE_TIME, filter.since()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging, final Function<GitHubSponsorsActivitySelector, R> selection) {
        return sponsorsActivities(
                paging,
                GitHubOrganizationSponsorsActivitiesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsListing(
            final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.object("sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final GitHubOrganizationSponsorshipForViewerAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsor(
                GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final GitHubOrganizationSponsorshipForViewerAsSponsorableFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsorable",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsorable(
                GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging,
            final GitHubOrganizationSponsorshipNewslettersFilter filter,
            final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipNewsletters",
                child -> selection.apply(new GitHubSponsorshipNewsletterSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "SponsorshipNewsletterOrder",
                        filter.orderBy(),
                        GitHubSponsorshipNewsletterOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging, final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        return sponsorshipNewsletters(
                paging,
                GitHubOrganizationSponsorshipNewslettersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging,
            final GitHubOrganizationSponsorshipsAsMaintainerFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsMaintainer",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsMaintainer(
                paging,
                GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging,
            final GitHubOrganizationSponsorshipsAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("maintainerLogins", TYPE_STRING_NON_NULL_LIST, filter.maintainerLogins()),
                Argument.of(ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsSponsor(
                paging,
                GitHubOrganizationSponsorshipsAsSponsorFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R team(
            final String slug, final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(slug, "slug");
        return cursor.object(
                "team",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of("slug", TYPE_STRING_NON_NULL, slug));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> teams(
            final Paging paging,
            final GitHubOrganizationTeamsFilter filter,
            final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "teams",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("ldapMapped", TYPE_BOOLEAN, filter.ldapMapped()),
                Argument.of(
                        "notificationSetting",
                        "TeamNotificationSetting",
                        filter.notificationSetting(),
                        GitHubTeamNotificationSetting::value),
                Argument.of(ORDER_BY, "TeamOrder", filter.orderBy(), GitHubTeamOrder::toVariable),
                Argument.of("privacy", "TeamPrivacy", filter.privacy(), GitHubTeamPrivacy::value),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of("role", "TeamRole", filter.role(), GitHubTeamRole::value),
                Argument.of("rootTeamsOnly", TYPE_BOOLEAN, filter.rootTeamsOnly()),
                Argument.of("userLogins", TYPE_STRING_NON_NULL_LIST, filter.userLogins()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> teams(
            final Paging paging, final Function<GitHubTeamSelector, R> selection) {
        return teams(paging, GitHubOrganizationTeamsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String teamsResourcePath() {
        return cursor.requiredScalar("teamsResourcePath", LeafType.STRING);
    }

    @Override
    public String teamsUrl() {
        return cursor.requiredScalar("teamsUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents(
            final GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "totalSponsorshipAmountAsSponsorInCents",
                LeafType.INT,
                Argument.of("since", TYPE_DATE_TIME, filter.since()),
                Argument.of("sponsorableLogins", TYPE_STRING_NON_NULL_LIST, filter.sponsorableLogins()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents() {
        return totalSponsorshipAmountAsSponsorInCents(
                GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .build());
    }

    @Override
    public @Nullable String twitterUsername() {
        return cursor.scalar("twitterUsername", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanAdminister() {
        return cursor.requiredScalar("viewerCanAdminister", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanChangePinnedItems() {
        return cursor.requiredScalar("viewerCanChangePinnedItems", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public boolean viewerCanCreateProjects() {
        return cursor.requiredScalar("viewerCanCreateProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanCreateRepositories() {
        return cursor.requiredScalar("viewerCanCreateRepositories", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanCreateTeams() {
        return cursor.requiredScalar("viewerCanCreateTeams", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSponsor() {
        return cursor.requiredScalar("viewerCanSponsor", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsAMember() {
        return cursor.requiredScalar("viewerIsAMember", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsFollowing() {
        return cursor.requiredScalar("viewerIsFollowing", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsSponsoring() {
        return cursor.requiredScalar("viewerIsSponsoring", LeafType.BOOLEAN);
    }

    @Override
    public boolean webCommitSignoffRequired() {
        return cursor.requiredScalar("webCommitSignoffRequired", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String websiteUrl() {
        return cursor.scalar("websiteUrl", LeafType.STRING);
    }
}
