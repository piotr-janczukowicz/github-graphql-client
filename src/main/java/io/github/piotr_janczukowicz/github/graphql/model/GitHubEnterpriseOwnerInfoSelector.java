package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseOwnerInfoSelector {

    <R extends @Nullable Object> Connection<R> admins(
            Paging paging, GitHubEnterpriseOwnerInfoAdminsFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> admins(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> affiliatedUsersWithTwoFactorDisabled(
            Paging paging, Function<GitHubUserSelector, R> selection);

    boolean affiliatedUsersWithTwoFactorDisabledExist();

    GitHubEnterpriseEnabledDisabledSettingValue allowPrivateRepositoryForkingSetting();

    <R extends @Nullable Object> Connection<R> allowPrivateRepositoryForkingSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> allowPrivateRepositoryForkingSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    @Nullable GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue allowPrivateRepositoryForkingSettingPolicyValue();

    GitHubEnterpriseDefaultRepositoryPermissionSettingValue defaultRepositoryPermissionSetting();

    <R extends @Nullable Object> Connection<R> defaultRepositoryPermissionSettingOrganizations(
            GitHubDefaultRepositoryPermissionField value,
            Paging paging,
            GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> defaultRepositoryPermissionSettingOrganizations(
            GitHubDefaultRepositoryPermissionField value,
            Paging paging,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> domains(
            Paging paging,
            GitHubEnterpriseOwnerInfoDomainsFilter filter,
            Function<GitHubVerifiableDomainSelector, R> selection);

    <R extends @Nullable Object> Connection<R> domains(
            Paging paging, Function<GitHubVerifiableDomainSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseServerInstallations(
            Paging paging,
            GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter filter,
            Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseServerInstallations(
            Paging paging, Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> failedInvitations(
            Paging paging,
            GitHubEnterpriseOwnerInfoFailedInvitationsFilter filter,
            Function<GitHubOrganizationInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> failedInvitations(
            Paging paging, Function<GitHubOrganizationInvitationSelector, R> selection);

    GitHubIpAllowListEnabledSettingValue ipAllowListEnabledSetting();

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging,
            GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter filter,
            Function<GitHubIpAllowListEntrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging, Function<GitHubIpAllowListEntrySelector, R> selection);

    GitHubIpAllowListForInstalledAppsEnabledSettingValue ipAllowListForInstalledAppsEnabledSetting();

    GitHubIpAllowListUserLevelEnforcementEnabledSettingValue ipAllowListUserLevelEnforcementEnabledSetting();

    boolean isUpdatingDefaultRepositoryPermission();

    boolean isUpdatingTwoFactorRequirement();

    GitHubEnterpriseEnabledDisabledSettingValue membersCanChangeRepositoryVisibilitySetting();

    <R extends @Nullable Object> Connection<R> membersCanChangeRepositoryVisibilitySettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanChangeRepositoryVisibilitySettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    @Nullable Boolean membersCanCreateInternalRepositoriesSetting();

    @Nullable Boolean membersCanCreatePrivateRepositoriesSetting();

    @Nullable Boolean membersCanCreatePublicRepositoriesSetting();

    @Nullable GitHubEnterpriseMembersCanCreateRepositoriesSettingValue membersCanCreateRepositoriesSetting();

    <R extends @Nullable Object> Connection<R> membersCanCreateRepositoriesSettingOrganizations(
            GitHubOrganizationMembersCanCreateRepositoriesSettingValue value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanCreateRepositoriesSettingOrganizations(
            GitHubOrganizationMembersCanCreateRepositoriesSettingValue value,
            Paging paging,
            Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue membersCanDeleteIssuesSetting();

    <R extends @Nullable Object> Connection<R> membersCanDeleteIssuesSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanDeleteIssuesSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue membersCanDeleteRepositoriesSetting();

    <R extends @Nullable Object> Connection<R> membersCanDeleteRepositoriesSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanDeleteRepositoriesSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue membersCanInviteCollaboratorsSetting();

    <R extends @Nullable Object> Connection<R> membersCanInviteCollaboratorsSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanInviteCollaboratorsSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseMembersCanMakePurchasesSettingValue membersCanMakePurchasesSetting();

    GitHubEnterpriseEnabledDisabledSettingValue membersCanUpdateProtectedBranchesSetting();

    <R extends @Nullable Object> Connection<R> membersCanUpdateProtectedBranchesSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanUpdateProtectedBranchesSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue membersCanViewDependencyInsightsSetting();

    <R extends @Nullable Object> Connection<R> membersCanViewDependencyInsightsSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> membersCanViewDependencyInsightsSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubNotificationRestrictionSettingValue notificationDeliveryRestrictionEnabledSetting();

    <R extends @Nullable Object> @Nullable R oidcProvider(Function<GitHubOidcProviderSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue organizationProjectsSetting();

    <R extends @Nullable Object> Connection<R> organizationProjectsSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizationProjectsSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> outsideCollaborators(
            Paging paging,
            GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter filter,
            Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> outsideCollaborators(
            Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingAdminInvitations(
            Paging paging,
            GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter filter,
            Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingAdminInvitations(
            Paging paging, Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingCollaboratorInvitations(
            Paging paging,
            GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter filter,
            Function<GitHubRepositoryInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingCollaboratorInvitations(
            Paging paging, Function<GitHubRepositoryInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingMemberInvitations(
            Paging paging,
            GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter filter,
            Function<GitHubOrganizationInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingMemberInvitations(
            Paging paging, Function<GitHubOrganizationInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingUnaffiliatedMemberInvitations(
            Paging paging,
            GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter filter,
            Function<GitHubEnterpriseMemberInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingUnaffiliatedMemberInvitations(
            Paging paging, Function<GitHubEnterpriseMemberInvitationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue repositoryDeployKeySetting();

    <R extends @Nullable Object> Connection<R> repositoryDeployKeySettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDeployKeySettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    GitHubEnterpriseEnabledDisabledSettingValue repositoryProjectsSetting();

    <R extends @Nullable Object> Connection<R> repositoryProjectsSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryProjectsSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R samlIdentityProvider(
            Function<GitHubEnterpriseIdentityProviderSelector, R> selection);

    <R extends @Nullable Object> Connection<R> samlIdentityProviderSettingOrganizations(
            GitHubIdentityProviderConfigurationState value,
            Paging paging,
            GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> samlIdentityProviderSettingOrganizations(
            GitHubIdentityProviderConfigurationState value,
            Paging paging,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> supportEntitlements(
            Paging paging,
            GitHubEnterpriseOwnerInfoSupportEntitlementsFilter filter,
            Function<GitHubEnterpriseMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> supportEntitlements(
            Paging paging, Function<GitHubEnterpriseMemberSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    GitHubEnterpriseEnabledDisabledSettingValue teamDiscussionsSetting();

    GitHubEnterpriseDisallowedMethodsSettingValue twoFactorDisallowedMethodsSetting();

    GitHubEnterpriseEnabledSettingValue twoFactorRequiredSetting();

    <R extends @Nullable Object> Connection<R> twoFactorRequiredSettingOrganizations(
            boolean value,
            Paging paging,
            GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> twoFactorRequiredSettingOrganizations(
            boolean value, Paging paging, Function<GitHubOrganizationSelector, R> selection);
}
