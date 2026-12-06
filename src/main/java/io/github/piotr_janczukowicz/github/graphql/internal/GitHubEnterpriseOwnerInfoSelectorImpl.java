package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDefaultRepositoryPermissionField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDefaultRepositoryPermissionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDisallowedMethodsSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledDisabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanMakePurchasesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAdminsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAdminsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDomainsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDomainsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoFailedInvitationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSupportEntitlementsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIdentityProviderConfigurationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListUserLevelEnforcementEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTwoFactorCredentialSecurityType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseOwnerInfoSelectorImpl implements GitHubEnterpriseOwnerInfoSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_ENTERPRISE_MEMBER_ORDER = "EnterpriseMemberOrder";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_ORGANIZATION_ORDER = "OrganizationOrder";
    private static final String TYPE_BOOLEAN_NON_NULL = "Boolean!";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";
    private static final String ORGANIZATION_LOGINS = "organizationLogins";
    private static final String QUERY = "query";
    private static final String PARAM_VALUE = "value";

    private final Cursor cursor;

    GitHubEnterpriseOwnerInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> admins(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoAdminsFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "admins",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("hasTwoFactorEnabled", TYPE_BOOLEAN, filter.hasTwoFactorEnabled()),
                Argument.of(
                        ORDER_BY,
                        TYPE_ENTERPRISE_MEMBER_ORDER,
                        filter.orderBy(),
                        GitHubEnterpriseMemberOrder::toVariable),
                Argument.of(ORGANIZATION_LOGINS, TYPE_STRING_NON_NULL_LIST, filter.organizationLogins()),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(
                        "role", "EnterpriseAdministratorRole", filter.role(), GitHubEnterpriseAdministratorRole::value),
                Argument.of(
                        "twoFactorMethodSecurity",
                        "TwoFactorCredentialSecurityType",
                        filter.twoFactorMethodSecurity(),
                        GitHubTwoFactorCredentialSecurityType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> admins(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return admins(
                paging, GitHubEnterpriseOwnerInfoAdminsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> affiliatedUsersWithTwoFactorDisabled(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "affiliatedUsersWithTwoFactorDisabled",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean affiliatedUsersWithTwoFactorDisabledExist() {
        return cursor.requiredScalar("affiliatedUsersWithTwoFactorDisabledExist", LeafType.BOOLEAN);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue allowPrivateRepositoryForkingSetting() {
        return cursor.requiredScalar(
                "allowPrivateRepositoryForkingSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> allowPrivateRepositoryForkingSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "allowPrivateRepositoryForkingSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> allowPrivateRepositoryForkingSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return allowPrivateRepositoryForkingSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue
            allowPrivateRepositoryForkingSettingPolicyValue() {
        return cursor.scalar(
                "allowPrivateRepositoryForkingSettingPolicyValue",
                LeafType.ofEnum(
                        GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue::of,
                        GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue.ENTERPRISE_ORGANIZATIONS));
    }

    @Override
    public GitHubEnterpriseDefaultRepositoryPermissionSettingValue defaultRepositoryPermissionSetting() {
        return cursor.requiredScalar(
                "defaultRepositoryPermissionSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseDefaultRepositoryPermissionSettingValue::of,
                        GitHubEnterpriseDefaultRepositoryPermissionSettingValue.ADMIN));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> defaultRepositoryPermissionSettingOrganizations(
            final GitHubDefaultRepositoryPermissionField value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(value, PARAM_VALUE);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "defaultRepositoryPermissionSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(
                        PARAM_VALUE,
                        "DefaultRepositoryPermissionField!",
                        value,
                        GitHubDefaultRepositoryPermissionField::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> defaultRepositoryPermissionSettingOrganizations(
            final GitHubDefaultRepositoryPermissionField value,
            final Paging paging,
            final Function<GitHubOrganizationSelector, R> selection) {
        return defaultRepositoryPermissionSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> domains(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoDomainsFilter filter,
            final Function<GitHubVerifiableDomainSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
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
        return domains(
                paging, GitHubEnterpriseOwnerInfoDomainsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseServerInstallations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter filter,
            final Function<GitHubEnterpriseServerInstallationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "enterpriseServerInstallations",
                child -> selection.apply(new GitHubEnterpriseServerInstallationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("connectedOnly", TYPE_BOOLEAN, filter.connectedOnly()),
                Argument.of(
                        ORDER_BY,
                        "EnterpriseServerInstallationOrder",
                        filter.orderBy(),
                        GitHubEnterpriseServerInstallationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseServerInstallations(
            final Paging paging, final Function<GitHubEnterpriseServerInstallationSelector, R> selection) {
        return enterpriseServerInstallations(
                paging,
                GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> failedInvitations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoFailedInvitationsFilter filter,
            final Function<GitHubOrganizationInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "failedInvitations",
                child -> selection.apply(new GitHubOrganizationInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> failedInvitations(
            final Paging paging, final Function<GitHubOrganizationInvitationSelector, R> selection) {
        return failedInvitations(
                paging,
                GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder()
                        .build(),
                selection);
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
            final GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter filter,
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
                GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder()
                        .build(),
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
    public GitHubIpAllowListUserLevelEnforcementEnabledSettingValue ipAllowListUserLevelEnforcementEnabledSetting() {
        return cursor.requiredScalar(
                "ipAllowListUserLevelEnforcementEnabledSetting",
                LeafType.ofEnum(
                        GitHubIpAllowListUserLevelEnforcementEnabledSettingValue::of,
                        GitHubIpAllowListUserLevelEnforcementEnabledSettingValue.DISABLED));
    }

    @Override
    public boolean isUpdatingDefaultRepositoryPermission() {
        return cursor.requiredScalar("isUpdatingDefaultRepositoryPermission", LeafType.BOOLEAN);
    }

    @Override
    public boolean isUpdatingTwoFactorRequirement() {
        return cursor.requiredScalar("isUpdatingTwoFactorRequirement", LeafType.BOOLEAN);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanChangeRepositoryVisibilitySetting() {
        return cursor.requiredScalar(
                "membersCanChangeRepositoryVisibilitySetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanChangeRepositoryVisibilitySettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanChangeRepositoryVisibilitySettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanChangeRepositoryVisibilitySettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanChangeRepositoryVisibilitySettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Boolean membersCanCreateInternalRepositoriesSetting() {
        return cursor.scalar("membersCanCreateInternalRepositoriesSetting", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean membersCanCreatePrivateRepositoriesSetting() {
        return cursor.scalar("membersCanCreatePrivateRepositoriesSetting", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean membersCanCreatePublicRepositoriesSetting() {
        return cursor.scalar("membersCanCreatePublicRepositoriesSetting", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitHubEnterpriseMembersCanCreateRepositoriesSettingValue membersCanCreateRepositoriesSetting() {
        return cursor.scalar(
                "membersCanCreateRepositoriesSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseMembersCanCreateRepositoriesSettingValue::of,
                        GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.ALL));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanCreateRepositoriesSettingOrganizations(
            final GitHubOrganizationMembersCanCreateRepositoriesSettingValue value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(value, PARAM_VALUE);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanCreateRepositoriesSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(
                        PARAM_VALUE,
                        "OrganizationMembersCanCreateRepositoriesSettingValue!",
                        value,
                        GitHubOrganizationMembersCanCreateRepositoriesSettingValue::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanCreateRepositoriesSettingOrganizations(
            final GitHubOrganizationMembersCanCreateRepositoriesSettingValue value,
            final Paging paging,
            final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanCreateRepositoriesSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanDeleteIssuesSetting() {
        return cursor.requiredScalar(
                "membersCanDeleteIssuesSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanDeleteIssuesSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanDeleteIssuesSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanDeleteIssuesSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanDeleteIssuesSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanDeleteRepositoriesSetting() {
        return cursor.requiredScalar(
                "membersCanDeleteRepositoriesSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanDeleteRepositoriesSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanDeleteRepositoriesSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanDeleteRepositoriesSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanDeleteRepositoriesSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanInviteCollaboratorsSetting() {
        return cursor.requiredScalar(
                "membersCanInviteCollaboratorsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanInviteCollaboratorsSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanInviteCollaboratorsSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanInviteCollaboratorsSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanInviteCollaboratorsSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseMembersCanMakePurchasesSettingValue membersCanMakePurchasesSetting() {
        return cursor.requiredScalar(
                "membersCanMakePurchasesSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseMembersCanMakePurchasesSettingValue::of,
                        GitHubEnterpriseMembersCanMakePurchasesSettingValue.DISABLED));
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanUpdateProtectedBranchesSetting() {
        return cursor.requiredScalar(
                "membersCanUpdateProtectedBranchesSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanUpdateProtectedBranchesSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanUpdateProtectedBranchesSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanUpdateProtectedBranchesSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanUpdateProtectedBranchesSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue membersCanViewDependencyInsightsSetting() {
        return cursor.requiredScalar(
                "membersCanViewDependencyInsightsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanViewDependencyInsightsSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "membersCanViewDependencyInsightsSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> membersCanViewDependencyInsightsSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return membersCanViewDependencyInsightsSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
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
    public <R extends @Nullable Object> @Nullable R oidcProvider(
            final Function<GitHubOidcProviderSelector, R> selection) {
        return cursor.object("oidcProvider", child -> selection.apply(new GitHubOidcProviderSelectorImpl(child)));
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue organizationProjectsSetting() {
        return cursor.requiredScalar(
                "organizationProjectsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizationProjectsSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "organizationProjectsSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizationProjectsSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return organizationProjectsSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> outsideCollaborators(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "outsideCollaborators",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("hasTwoFactorEnabled", TYPE_BOOLEAN, filter.hasTwoFactorEnabled()),
                Argument.of("login", TYPE_STRING, filter.login()),
                Argument.of(
                        ORDER_BY,
                        TYPE_ENTERPRISE_MEMBER_ORDER,
                        filter.orderBy(),
                        GitHubEnterpriseMemberOrder::toVariable),
                Argument.of(ORGANIZATION_LOGINS, TYPE_STRING_NON_NULL_LIST, filter.organizationLogins()),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(
                        "twoFactorMethodSecurity",
                        "TwoFactorCredentialSecurityType",
                        filter.twoFactorMethodSecurity(),
                        GitHubTwoFactorCredentialSecurityType::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> outsideCollaborators(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return outsideCollaborators(
                paging,
                GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingAdminInvitations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter filter,
            final Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pendingAdminInvitations",
                child -> selection.apply(new GitHubEnterpriseAdministratorInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "EnterpriseAdministratorInvitationOrder",
                        filter.orderBy(),
                        GitHubEnterpriseAdministratorInvitationOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(
                        "role",
                        "EnterpriseAdministratorRole",
                        filter.role(),
                        GitHubEnterpriseAdministratorRole::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingAdminInvitations(
            final Paging paging, final Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection) {
        return pendingAdminInvitations(
                paging,
                GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingCollaboratorInvitations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter filter,
            final Function<GitHubRepositoryInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pendingCollaboratorInvitations",
                child -> selection.apply(new GitHubRepositoryInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "RepositoryInvitationOrder",
                        filter.orderBy(),
                        GitHubRepositoryInvitationOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingCollaboratorInvitations(
            final Paging paging, final Function<GitHubRepositoryInvitationSelector, R> selection) {
        return pendingCollaboratorInvitations(
                paging,
                GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingMemberInvitations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter filter,
            final Function<GitHubOrganizationInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pendingMemberInvitations",
                child -> selection.apply(new GitHubOrganizationInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "invitationSource",
                        "OrganizationInvitationSource",
                        filter.invitationSource(),
                        GitHubOrganizationInvitationSource::value),
                Argument.of(ORGANIZATION_LOGINS, TYPE_STRING_NON_NULL_LIST, filter.organizationLogins()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingMemberInvitations(
            final Paging paging, final Function<GitHubOrganizationInvitationSelector, R> selection) {
        return pendingMemberInvitations(
                paging,
                GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingUnaffiliatedMemberInvitations(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter filter,
            final Function<GitHubEnterpriseMemberInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pendingUnaffiliatedMemberInvitations",
                child -> selection.apply(new GitHubEnterpriseMemberInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "EnterpriseMemberInvitationOrder",
                        filter.orderBy(),
                        GitHubEnterpriseMemberInvitationOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pendingUnaffiliatedMemberInvitations(
            final Paging paging, final Function<GitHubEnterpriseMemberInvitationSelector, R> selection) {
        return pendingUnaffiliatedMemberInvitations(
                paging,
                GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue repositoryDeployKeySetting() {
        return cursor.requiredScalar(
                "repositoryDeployKeySetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDeployKeySettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryDeployKeySettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDeployKeySettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return repositoryDeployKeySettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue repositoryProjectsSetting() {
        return cursor.requiredScalar(
                "repositoryProjectsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryProjectsSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryProjectsSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryProjectsSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return repositoryProjectsSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R samlIdentityProvider(
            final Function<GitHubEnterpriseIdentityProviderSelector, R> selection) {
        return cursor.object(
                "samlIdentityProvider",
                child -> selection.apply(new GitHubEnterpriseIdentityProviderSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> samlIdentityProviderSettingOrganizations(
            final GitHubIdentityProviderConfigurationState value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(value, PARAM_VALUE);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "samlIdentityProviderSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(
                        PARAM_VALUE,
                        "IdentityProviderConfigurationState!",
                        value,
                        GitHubIdentityProviderConfigurationState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> samlIdentityProviderSettingOrganizations(
            final GitHubIdentityProviderConfigurationState value,
            final Paging paging,
            final Function<GitHubOrganizationSelector, R> selection) {
        return samlIdentityProviderSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> supportEntitlements(
            final Paging paging,
            final GitHubEnterpriseOwnerInfoSupportEntitlementsFilter filter,
            final Function<GitHubEnterpriseMemberSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "supportEntitlements",
                child -> selection.apply(new GitHubEnterpriseMemberSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_ENTERPRISE_MEMBER_ORDER,
                        filter.orderBy(),
                        GitHubEnterpriseMemberOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> supportEntitlements(
            final Paging paging, final Function<GitHubEnterpriseMemberSelector, R> selection) {
        return supportEntitlements(
                paging,
                GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Deprecated
    @Override
    public GitHubEnterpriseEnabledDisabledSettingValue teamDiscussionsSetting() {
        return cursor.requiredScalar(
                "teamDiscussionsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseEnabledDisabledSettingValue::of,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED));
    }

    @Override
    public GitHubEnterpriseDisallowedMethodsSettingValue twoFactorDisallowedMethodsSetting() {
        return cursor.requiredScalar(
                "twoFactorDisallowedMethodsSetting",
                LeafType.ofEnum(
                        GitHubEnterpriseDisallowedMethodsSettingValue::of,
                        GitHubEnterpriseDisallowedMethodsSettingValue.INSECURE));
    }

    @Override
    public GitHubEnterpriseEnabledSettingValue twoFactorRequiredSetting() {
        return cursor.requiredScalar(
                "twoFactorRequiredSetting",
                LeafType.ofEnum(GitHubEnterpriseEnabledSettingValue::of, GitHubEnterpriseEnabledSettingValue.ENABLED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> twoFactorRequiredSettingOrganizations(
            final boolean value,
            final Paging paging,
            final GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "twoFactorRequiredSettingOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_ORGANIZATION_ORDER, filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(PARAM_VALUE, TYPE_BOOLEAN_NON_NULL, value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> twoFactorRequiredSettingOrganizations(
            final boolean value, final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return twoFactorRequiredSettingOrganizations(
                value,
                paging,
                GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
