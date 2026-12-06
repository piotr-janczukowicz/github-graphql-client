package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDefaultRepositoryPermissionField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDefaultRepositoryPermissionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDisallowedMethodsSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledDisabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanMakePurchasesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAdminsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoDomainsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIdentityProviderConfigurationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListUserLevelEnforcementEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTwoFactorCredentialSecurityType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubEnterpriseOwnerInfoSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"admins\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"affiliatedUsersWithTwoFactorDisabled\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"affiliatedUsersWithTwoFactorDisabledExist\":true" + ","
            + "\"allowPrivateRepositoryForkingSetting\":\"DISABLED\"" + ","
            + "\"allowPrivateRepositoryForkingSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"allowPrivateRepositoryForkingSettingPolicyValue\":\"ENTERPRISE_ORGANIZATIONS\"" + ","
            + "\"defaultRepositoryPermissionSetting\":\"ADMIN\"" + ","
            + "\"defaultRepositoryPermissionSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"domains\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"enterpriseServerInstallations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"failedInvitations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ipAllowListEnabledSetting\":\"DISABLED\"" + ","
            + "\"ipAllowListEntries\":{\"nodes\": [{\"allowListValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ipAllowListForInstalledAppsEnabledSetting\":\"DISABLED\"" + ","
            + "\"ipAllowListUserLevelEnforcementEnabledSetting\":\"DISABLED\"" + ","
            + "\"isUpdatingDefaultRepositoryPermission\":true" + "," + "\"isUpdatingTwoFactorRequirement\":true" + ","
            + "\"membersCanChangeRepositoryVisibilitySetting\":\"DISABLED\"" + ","
            + "\"membersCanChangeRepositoryVisibilitySettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanCreateInternalRepositoriesSetting\":true" + ","
            + "\"membersCanCreatePrivateRepositoriesSetting\":true" + ","
            + "\"membersCanCreatePublicRepositoriesSetting\":true" + ","
            + "\"membersCanCreateRepositoriesSetting\":\"ALL\"" + ","
            + "\"membersCanCreateRepositoriesSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanDeleteIssuesSetting\":\"DISABLED\"" + ","
            + "\"membersCanDeleteIssuesSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanDeleteRepositoriesSetting\":\"DISABLED\"" + ","
            + "\"membersCanDeleteRepositoriesSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanInviteCollaboratorsSetting\":\"DISABLED\"" + ","
            + "\"membersCanInviteCollaboratorsSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanMakePurchasesSetting\":\"DISABLED\"" + ","
            + "\"membersCanUpdateProtectedBranchesSetting\":\"DISABLED\"" + ","
            + "\"membersCanUpdateProtectedBranchesSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanViewDependencyInsightsSetting\":\"DISABLED\"" + ","
            + "\"membersCanViewDependencyInsightsSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"notificationDeliveryRestrictionEnabledSetting\":\"DISABLED\"" + ","
            + "\"oidcProvider\":{\"id\": \"x\"}" + "," + "\"organizationProjectsSetting\":\"DISABLED\"" + ","
            + "\"organizationProjectsSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"outsideCollaborators\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingAdminInvitations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingCollaboratorInvitations\":{\"nodes\": [{\"email\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingMemberInvitations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingUnaffiliatedMemberInvitations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoryDeployKeySetting\":\"DISABLED\"" + ","
            + "\"repositoryDeployKeySettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoryProjectsSetting\":\"DISABLED\"" + ","
            + "\"repositoryProjectsSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"samlIdentityProvider\":{\"digestMethod\": \"SHA1\"}" + ","
            + "\"samlIdentityProviderSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"supportEntitlements\":{\"nodes\": [{\"__typename\": \"EnterpriseUserAccount\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"teamDiscussionsSetting\":\"DISABLED\"" + ","
            + "\"twoFactorDisallowedMethodsSetting\":\"INSECURE\"" + "," + "\"twoFactorRequiredSetting\":\"ENABLED\""
            + ","
            + "\"twoFactorRequiredSettingOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseOwnerInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.admins(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoAdminsFilterBuilder.builder()
                        .hasTwoFactorEnabled(true)
                        .orderBy(GitHubEnterpriseMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseMemberOrderField.CREATED_AT)
                                .build())
                        .organizationLogins(List.of("x"))
                        .query("x")
                        .role(GitHubEnterpriseAdministratorRole.BILLING_MANAGER)
                        .twoFactorMethodSecurity(GitHubTwoFactorCredentialSecurityType.DISABLED)
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(
                selector.affiliatedUsersWithTwoFactorDisabled(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.affiliatedUsersWithTwoFactorDisabledExist());
        values.add(selector.allowPrivateRepositoryForkingSetting());
        values.add(selector.allowPrivateRepositoryForkingSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.allowPrivateRepositoryForkingSettingPolicyValue());
        values.add(selector.defaultRepositoryPermissionSetting());
        values.add(selector.defaultRepositoryPermissionSettingOrganizations(
                GitHubDefaultRepositoryPermissionField.ADMIN,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.domains(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoDomainsFilterBuilder.builder()
                        .isApproved(true)
                        .isVerified(true)
                        .orderBy(GitHubVerifiableDomainOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubVerifiableDomainOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubVerifiableDomainSelector::createdAt));
        values.add(selector.enterpriseServerInstallations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder()
                        .connectedOnly(true)
                        .orderBy(GitHubEnterpriseServerInstallationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseServerInstallationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.failedInvitations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder()
                        .query("x")
                        .build(),
                GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.ipAllowListEnabledSetting());
        values.add(selector.ipAllowListEntries(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder()
                        .orderBy(GitHubIpAllowListEntryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                                .build())
                        .build(),
                GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.ipAllowListForInstalledAppsEnabledSetting());
        values.add(selector.ipAllowListUserLevelEnforcementEnabledSetting());
        values.add(selector.isUpdatingDefaultRepositoryPermission());
        values.add(selector.isUpdatingTwoFactorRequirement());
        values.add(selector.membersCanChangeRepositoryVisibilitySetting());
        values.add(selector.membersCanChangeRepositoryVisibilitySettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanCreateInternalRepositoriesSetting());
        values.add(selector.membersCanCreatePrivateRepositoriesSetting());
        values.add(selector.membersCanCreatePublicRepositoriesSetting());
        values.add(selector.membersCanCreateRepositoriesSetting());
        values.add(selector.membersCanCreateRepositoriesSettingOrganizations(
                GitHubOrganizationMembersCanCreateRepositoriesSettingValue.ALL,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanDeleteIssuesSetting());
        values.add(selector.membersCanDeleteIssuesSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanDeleteRepositoriesSetting());
        values.add(selector.membersCanDeleteRepositoriesSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanInviteCollaboratorsSetting());
        values.add(selector.membersCanInviteCollaboratorsSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanMakePurchasesSetting());
        values.add(selector.membersCanUpdateProtectedBranchesSetting());
        values.add(selector.membersCanUpdateProtectedBranchesSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanViewDependencyInsightsSetting());
        values.add(selector.membersCanViewDependencyInsightsSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.notificationDeliveryRestrictionEnabledSetting());
        values.add(selector.oidcProvider(GitHubOidcProviderSelector::id));
        values.add(selector.organizationProjectsSetting());
        values.add(selector.organizationProjectsSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.outsideCollaborators(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder()
                        .hasTwoFactorEnabled(true)
                        .login("x")
                        .orderBy(GitHubEnterpriseMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseMemberOrderField.CREATED_AT)
                                .build())
                        .organizationLogins(List.of("x"))
                        .query("x")
                        .twoFactorMethodSecurity(GitHubTwoFactorCredentialSecurityType.DISABLED)
                        .visibility(GitHubRepositoryVisibility.INTERNAL)
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.pendingAdminInvitations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseAdministratorInvitationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseAdministratorInvitationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .role(GitHubEnterpriseAdministratorRole.BILLING_MANAGER)
                        .build(),
                GitHubEnterpriseAdministratorInvitationSelector::createdAt));
        values.add(selector.pendingCollaboratorInvitations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder()
                        .orderBy(GitHubRepositoryInvitationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryInvitationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubRepositoryInvitationSelector::email));
        values.add(selector.pendingMemberInvitations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder()
                        .invitationSource(GitHubOrganizationInvitationSource.ENTERPRISE_ORGANIZATION_CREATION)
                        .organizationLogins(List.of("x"))
                        .query("x")
                        .build(),
                GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.pendingUnaffiliatedMemberInvitations(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseMemberInvitationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseMemberInvitationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubEnterpriseMemberInvitationSelector::createdAt));
        values.add(selector.repositoryDeployKeySetting());
        values.add(selector.repositoryDeployKeySettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.repositoryProjectsSetting());
        values.add(selector.repositoryProjectsSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.samlIdentityProvider(GitHubEnterpriseIdentityProviderSelector::digestMethod));
        values.add(selector.samlIdentityProviderSettingOrganizations(
                GitHubIdentityProviderConfigurationState.CONFIGURED,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.supportEntitlements(
                Paging.first(1),
                GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseMemberOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(
                        GitHubEnterpriseUserAccountSelector.class, GitHubEnterpriseUserAccountSelector::avatarUrl)));
        values.add(selector.teamDiscussionsSetting());
        values.add(selector.twoFactorDisallowedMethodsSetting());
        values.add(selector.twoFactorRequiredSetting());
        values.add(selector.twoFactorRequiredSettingOrganizations(
                true,
                Paging.first(1),
                GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseOwnerInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.admins(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.allowPrivateRepositoryForkingSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.defaultRepositoryPermissionSettingOrganizations(
                GitHubDefaultRepositoryPermissionField.ADMIN,
                Paging.first(1),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.domains(Paging.first(1), GitHubVerifiableDomainSelector::createdAt));
        values.add(selector.enterpriseServerInstallations(
                Paging.first(1), GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.failedInvitations(Paging.first(1), GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.ipAllowListEntries(Paging.first(1), GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.membersCanChangeRepositoryVisibilitySettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanCreateRepositoriesSettingOrganizations(
                GitHubOrganizationMembersCanCreateRepositoriesSettingValue.ALL,
                Paging.first(1),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanDeleteIssuesSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanDeleteRepositoriesSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanInviteCollaboratorsSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanUpdateProtectedBranchesSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.membersCanViewDependencyInsightsSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.organizationProjectsSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.outsideCollaborators(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.pendingAdminInvitations(
                Paging.first(1), GitHubEnterpriseAdministratorInvitationSelector::createdAt));
        values.add(selector.pendingCollaboratorInvitations(Paging.first(1), GitHubRepositoryInvitationSelector::email));
        values.add(selector.pendingMemberInvitations(Paging.first(1), GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.pendingUnaffiliatedMemberInvitations(
                Paging.first(1), GitHubEnterpriseMemberInvitationSelector::createdAt));
        values.add(selector.repositoryDeployKeySettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.repositoryProjectsSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.samlIdentityProviderSettingOrganizations(
                GitHubIdentityProviderConfigurationState.CONFIGURED,
                Paging.first(1),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.supportEntitlements(
                Paging.first(1),
                child -> child.on(
                        GitHubEnterpriseUserAccountSelector.class, GitHubEnterpriseUserAccountSelector::avatarUrl)));
        values.add(selector.twoFactorRequiredSettingOrganizations(
                true, Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseOwnerInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseOwnerInfoSelectorImpl::new,
                GitHubEnterpriseOwnerInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue.ENTERPRISE_ORGANIZATIONS,
                        GitHubEnterpriseDefaultRepositoryPermissionSettingValue.ADMIN,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitHubIpAllowListEnabledSettingValue.DISABLED,
                        new Connection<>(List.of("x"), false, null),
                        GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED,
                        GitHubIpAllowListUserLevelEnforcementEnabledSettingValue.DISABLED,
                        true,
                        true,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        true,
                        GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.ALL,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseMembersCanMakePurchasesSettingValue.DISABLED,
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubNotificationRestrictionSettingValue.DISABLED,
                        "x",
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        new Connection<>(List.of(true), false, null),
                        GitHubSamlDigestAlgorithm.SHA1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitHubEnterpriseEnabledDisabledSettingValue.DISABLED,
                        GitHubEnterpriseDisallowedMethodsSettingValue.INSECURE,
                        GitHubEnterpriseEnabledSettingValue.ENABLED,
                        new Connection<>(List.of(true), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseOwnerInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseOwnerInfoSelectorImpl::new,
                GitHubEnterpriseOwnerInfoSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
