package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToMergeQueueEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToProjectV2EventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToStackEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubArchivedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssigneeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAuditEntryActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoMergeDisabledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoMergeEnabledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoRebaseEnabledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoSquashEnabledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutomaticBaseChangeFailedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutomaticBaseChangeSucceededEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBaseRefChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBaseRefDeletedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBaseRefForcePushedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlobSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlockedByAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlockedByRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlockingAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlockingRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchActorAllowanceActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchNamePatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassForcePushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassPullRequestAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClaimableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCloserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeCoverageParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeOfConductSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualityParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeScanningParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentDeletedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAuthorEmailPatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitMessagePatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitterEmailPatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConnectedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertToDraftEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertedFromDraftEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertedNoteToIssueEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertedToDiscussionEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCrossReferencedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertySourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCweSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDemilestonedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphManifestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeployKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeployedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentEnvironmentChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDisconnectedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDraftIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseRepositoryInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFileExtensionRestrictionParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFilePathRestrictionParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGenericHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGpgSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHeadRefDeletedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHeadRefForcePushedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHeadRefRestoredEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentPinnedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentUnpinnedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldMultiSelectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldMultiSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldNumberSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldNumberValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldTextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldTextValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabeledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkedBranchSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarkedAsDuplicateEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMaxFilePathLengthParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMaxFileSizeParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMemberFeatureRequestNotificationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMembersCanDeleteReposClearAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMembersCanDeleteReposDisableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMembersCanDeleteReposEnableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMentionedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestonedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMinimizableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMovedColumnsInProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMutationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNodeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOauthApplicationCreateAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgAddBillingManagerAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgAddMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgBlockUserAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgConfigDisableCollaboratorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgConfigEnableCollaboratorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgCreateAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgDisableOauthAppRestrictionsAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgDisableSamlAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgDisableTwoFactorRequirementAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnableOauthAppRestrictionsAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnableSamlAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnableTwoFactorRequirementAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgInviteMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgInviteToBusinessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgOauthAppAccessApprovedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgOauthAppAccessBlockedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgOauthAppAccessDeniedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgOauthAppAccessRequestedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgOauthAppAccessUnblockedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveBillingManagerAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveOutsideCollaboratorAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberAuditEntryMembershipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUnblockUserAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateDefaultRepositoryPermissionAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberRepositoryInvitationPermissionAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTeamsHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationsHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageTagSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubParentIssueAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubParentIssueRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingAssigneeSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingCloseSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingFieldSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingIssueSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingLabelSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingTypeSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPrivateRepositoryForkingDisableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPrivateRepositoryForkingEnableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IssueFieldValuesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemContentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldIterationValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldLabelValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldMilestoneValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldMultiSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldNumberValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldPullRequestValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldRepositoryValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldReviewerValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldSingleSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldTextValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldUserValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemIssueFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemStatusChangedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IterationFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2WorkflowSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPublicKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitCommentThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestRevisionMarkerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReadyForReviewEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReferencedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReferencedSubjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseAssetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemovedFromMergeQueueEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemovedFromProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemovedFromProjectV2EventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemovedFromStackEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRenamedTitleEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRenamedTitleSubjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReopenedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAccessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAddMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAddTopicAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoArchivedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoChangeMergeSettingAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigDisableAnonymousGitAccessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigDisableCollaboratorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigDisableContributorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigDisableSockpuppetDisallowedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigEnableAnonymousGitAccessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigEnableCollaboratorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigEnableContributorsOnlyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigEnableSockpuppetDisallowedAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigLockAnonymousGitAccessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoConfigUnlockAnonymousGitAccessAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoCreateAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoDestroyAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoRemoveMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoRemoveTopicAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibilityChangeDisableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibilityChangeEnableAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequestedReviewerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredDeploymentsParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredStatusChecksParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewStatusHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleSourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSearchResultItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSmimeSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeatureableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSshSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubIssueAddedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubIssueRemovedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscribableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscribedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTagNamePatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTagSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamAddMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamAddRepositoryAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamChangeParentTeamAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRemoveMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRemoveRepositoryAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTransferredEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnarchivedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnassignedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUniformResourceLocatableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnknownSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnlabeledEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnlockedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnmarkedAsDuplicateEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnpinnedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnsubscribedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserBlockedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserNamespaceRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubViewerHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVotableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowsParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Branch;
import io.github.piotr_janczukowicz.graphql.internal.Branches;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.OperationPlanner;
import java.util.Map;
import java.util.Set;

/** The root selectors, the branch table and the planner of the schema. */
public final class Selectors {

    /** Plans a query or mutation over the root selectors. */
    public static final OperationPlanner<GitHubQuerySelector, GitHubMutationSelector> PLANNER =
            OperationPlanner.of(Selectors::query, Selectors::mutation);

    static final Branches BRANCHES = Branches.of(
            Map.ofEntries(
                    Map.entry(
                            GitHubAddedToMergeQueueEventSelector.class,
                            new Branch("AddedToMergeQueueEvent", GitHubAddedToMergeQueueEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAddedToProjectEventSelector.class,
                            new Branch("AddedToProjectEvent", GitHubAddedToProjectEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAddedToProjectV2EventSelector.class,
                            new Branch("AddedToProjectV2Event", GitHubAddedToProjectV2EventSelectorImpl::new)),
                    Map.entry(
                            GitHubAddedToStackEventSelector.class,
                            new Branch("AddedToStackEvent", GitHubAddedToStackEventSelectorImpl::new)),
                    Map.entry(GitHubAppSelector.class, new Branch("App", GitHubAppSelectorImpl::new)),
                    Map.entry(
                            GitHubArchivedEventSelector.class,
                            new Branch("ArchivedEvent", GitHubArchivedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAssignedEventSelector.class,
                            new Branch("AssignedEvent", GitHubAssignedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutoMergeDisabledEventSelector.class,
                            new Branch("AutoMergeDisabledEvent", GitHubAutoMergeDisabledEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutoMergeEnabledEventSelector.class,
                            new Branch("AutoMergeEnabledEvent", GitHubAutoMergeEnabledEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutoRebaseEnabledEventSelector.class,
                            new Branch("AutoRebaseEnabledEvent", GitHubAutoRebaseEnabledEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutoSquashEnabledEventSelector.class,
                            new Branch("AutoSquashEnabledEvent", GitHubAutoSquashEnabledEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutomaticBaseChangeFailedEventSelector.class,
                            new Branch(
                                    "AutomaticBaseChangeFailedEvent",
                                    GitHubAutomaticBaseChangeFailedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubAutomaticBaseChangeSucceededEventSelector.class,
                            new Branch(
                                    "AutomaticBaseChangeSucceededEvent",
                                    GitHubAutomaticBaseChangeSucceededEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBaseRefChangedEventSelector.class,
                            new Branch("BaseRefChangedEvent", GitHubBaseRefChangedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBaseRefDeletedEventSelector.class,
                            new Branch("BaseRefDeletedEvent", GitHubBaseRefDeletedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBaseRefForcePushedEventSelector.class,
                            new Branch("BaseRefForcePushedEvent", GitHubBaseRefForcePushedEventSelectorImpl::new)),
                    Map.entry(GitHubBlobSelector.class, new Branch("Blob", GitHubBlobSelectorImpl::new)),
                    Map.entry(
                            GitHubBlockedByAddedEventSelector.class,
                            new Branch("BlockedByAddedEvent", GitHubBlockedByAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBlockedByRemovedEventSelector.class,
                            new Branch("BlockedByRemovedEvent", GitHubBlockedByRemovedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBlockingAddedEventSelector.class,
                            new Branch("BlockingAddedEvent", GitHubBlockingAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubBlockingRemovedEventSelector.class,
                            new Branch("BlockingRemovedEvent", GitHubBlockingRemovedEventSelectorImpl::new)),
                    Map.entry(GitHubBotSelector.class, new Branch("Bot", GitHubBotSelectorImpl::new)),
                    Map.entry(
                            GitHubBranchNamePatternParametersSelector.class,
                            new Branch(
                                    "BranchNamePatternParameters", GitHubBranchNamePatternParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubBranchProtectionRuleSelector.class,
                            new Branch("BranchProtectionRule", GitHubBranchProtectionRuleSelectorImpl::new)),
                    Map.entry(
                            GitHubBypassForcePushAllowanceSelector.class,
                            new Branch("BypassForcePushAllowance", GitHubBypassForcePushAllowanceSelectorImpl::new)),
                    Map.entry(
                            GitHubBypassPullRequestAllowanceSelector.class,
                            new Branch(
                                    "BypassPullRequestAllowance", GitHubBypassPullRequestAllowanceSelectorImpl::new)),
                    Map.entry(GitHubCweSelector.class, new Branch("CWE", GitHubCweSelectorImpl::new)),
                    Map.entry(GitHubCheckRunSelector.class, new Branch("CheckRun", GitHubCheckRunSelectorImpl::new)),
                    Map.entry(
                            GitHubCheckSuiteSelector.class,
                            new Branch("CheckSuite", GitHubCheckSuiteSelectorImpl::new)),
                    Map.entry(
                            GitHubClosedEventSelector.class,
                            new Branch("ClosedEvent", GitHubClosedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubCodeCoverageParametersSelector.class,
                            new Branch("CodeCoverageParameters", GitHubCodeCoverageParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCodeOfConductSelector.class,
                            new Branch("CodeOfConduct", GitHubCodeOfConductSelectorImpl::new)),
                    Map.entry(
                            GitHubCodeQualityParametersSelector.class,
                            new Branch("CodeQualityParameters", GitHubCodeQualityParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCodeScanningParametersSelector.class,
                            new Branch("CodeScanningParameters", GitHubCodeScanningParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCommentDeletedEventSelector.class,
                            new Branch("CommentDeletedEvent", GitHubCommentDeletedEventSelectorImpl::new)),
                    Map.entry(GitHubCommitSelector.class, new Branch("Commit", GitHubCommitSelectorImpl::new)),
                    Map.entry(
                            GitHubCommitAuthorEmailPatternParametersSelector.class,
                            new Branch(
                                    "CommitAuthorEmailPatternParameters",
                                    GitHubCommitAuthorEmailPatternParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCommitCommentSelector.class,
                            new Branch("CommitComment", GitHubCommitCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubCommitCommentThreadSelector.class,
                            new Branch("CommitCommentThread", GitHubCommitCommentThreadSelectorImpl::new)),
                    Map.entry(
                            GitHubCommitMessagePatternParametersSelector.class,
                            new Branch(
                                    "CommitMessagePatternParameters",
                                    GitHubCommitMessagePatternParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCommitterEmailPatternParametersSelector.class,
                            new Branch(
                                    "CommitterEmailPatternParameters",
                                    GitHubCommitterEmailPatternParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubComparisonSelector.class,
                            new Branch("Comparison", GitHubComparisonSelectorImpl::new)),
                    Map.entry(
                            GitHubConnectedEventSelector.class,
                            new Branch("ConnectedEvent", GitHubConnectedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubConvertToDraftEventSelector.class,
                            new Branch("ConvertToDraftEvent", GitHubConvertToDraftEventSelectorImpl::new)),
                    Map.entry(
                            GitHubConvertedFromDraftEventSelector.class,
                            new Branch("ConvertedFromDraftEvent", GitHubConvertedFromDraftEventSelectorImpl::new)),
                    Map.entry(
                            GitHubConvertedNoteToIssueEventSelector.class,
                            new Branch("ConvertedNoteToIssueEvent", GitHubConvertedNoteToIssueEventSelectorImpl::new)),
                    Map.entry(
                            GitHubConvertedToDiscussionEventSelector.class,
                            new Branch(
                                    "ConvertedToDiscussionEvent", GitHubConvertedToDiscussionEventSelectorImpl::new)),
                    Map.entry(
                            GitHubCopilotCodeReviewParametersSelector.class,
                            new Branch(
                                    "CopilotCodeReviewParameters", GitHubCopilotCodeReviewParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubCreatedIssueContributionSelector.class,
                            new Branch("CreatedIssueContribution", GitHubCreatedIssueContributionSelectorImpl::new)),
                    Map.entry(
                            GitHubCreatedPullRequestContributionSelector.class,
                            new Branch(
                                    "CreatedPullRequestContribution",
                                    GitHubCreatedPullRequestContributionSelectorImpl::new)),
                    Map.entry(
                            GitHubCreatedRepositoryContributionSelector.class,
                            new Branch(
                                    "CreatedRepositoryContribution",
                                    GitHubCreatedRepositoryContributionSelectorImpl::new)),
                    Map.entry(
                            GitHubCrossReferencedEventSelector.class,
                            new Branch("CrossReferencedEvent", GitHubCrossReferencedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubDemilestonedEventSelector.class,
                            new Branch("DemilestonedEvent", GitHubDemilestonedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubDependencyGraphManifestSelector.class,
                            new Branch("DependencyGraphManifest", GitHubDependencyGraphManifestSelectorImpl::new)),
                    Map.entry(GitHubDeployKeySelector.class, new Branch("DeployKey", GitHubDeployKeySelectorImpl::new)),
                    Map.entry(
                            GitHubDeployedEventSelector.class,
                            new Branch("DeployedEvent", GitHubDeployedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubDeploymentSelector.class,
                            new Branch("Deployment", GitHubDeploymentSelectorImpl::new)),
                    Map.entry(
                            GitHubDeploymentEnvironmentChangedEventSelector.class,
                            new Branch(
                                    "DeploymentEnvironmentChangedEvent",
                                    GitHubDeploymentEnvironmentChangedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubDeploymentReviewSelector.class,
                            new Branch("DeploymentReview", GitHubDeploymentReviewSelectorImpl::new)),
                    Map.entry(
                            GitHubDeploymentStatusSelector.class,
                            new Branch("DeploymentStatus", GitHubDeploymentStatusSelectorImpl::new)),
                    Map.entry(
                            GitHubDisconnectedEventSelector.class,
                            new Branch("DisconnectedEvent", GitHubDisconnectedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubDiscussionSelector.class,
                            new Branch("Discussion", GitHubDiscussionSelectorImpl::new)),
                    Map.entry(
                            GitHubDiscussionCategorySelector.class,
                            new Branch("DiscussionCategory", GitHubDiscussionCategorySelectorImpl::new)),
                    Map.entry(
                            GitHubDiscussionCommentSelector.class,
                            new Branch("DiscussionComment", GitHubDiscussionCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubDiscussionPollSelector.class,
                            new Branch("DiscussionPoll", GitHubDiscussionPollSelectorImpl::new)),
                    Map.entry(
                            GitHubDiscussionPollOptionSelector.class,
                            new Branch("DiscussionPollOption", GitHubDiscussionPollOptionSelectorImpl::new)),
                    Map.entry(
                            GitHubDraftIssueSelector.class,
                            new Branch("DraftIssue", GitHubDraftIssueSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseSelector.class,
                            new Branch("Enterprise", GitHubEnterpriseSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseAdministratorInvitationSelector.class,
                            new Branch(
                                    "EnterpriseAdministratorInvitation",
                                    GitHubEnterpriseAdministratorInvitationSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseIdentityProviderSelector.class,
                            new Branch(
                                    "EnterpriseIdentityProvider", GitHubEnterpriseIdentityProviderSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseMemberInvitationSelector.class,
                            new Branch(
                                    "EnterpriseMemberInvitation", GitHubEnterpriseMemberInvitationSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseRepositoryInfoSelector.class,
                            new Branch("EnterpriseRepositoryInfo", GitHubEnterpriseRepositoryInfoSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseServerInstallationSelector.class,
                            new Branch(
                                    "EnterpriseServerInstallation",
                                    GitHubEnterpriseServerInstallationSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseServerUserAccountSelector.class,
                            new Branch(
                                    "EnterpriseServerUserAccount", GitHubEnterpriseServerUserAccountSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseServerUserAccountEmailSelector.class,
                            new Branch(
                                    "EnterpriseServerUserAccountEmail",
                                    GitHubEnterpriseServerUserAccountEmailSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseServerUserAccountsUploadSelector.class,
                            new Branch(
                                    "EnterpriseServerUserAccountsUpload",
                                    GitHubEnterpriseServerUserAccountsUploadSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseTeamSelector.class,
                            new Branch("EnterpriseTeam", GitHubEnterpriseTeamSelectorImpl::new)),
                    Map.entry(
                            GitHubEnterpriseUserAccountSelector.class,
                            new Branch("EnterpriseUserAccount", GitHubEnterpriseUserAccountSelectorImpl::new)),
                    Map.entry(
                            GitHubEnvironmentSelector.class,
                            new Branch("Environment", GitHubEnvironmentSelectorImpl::new)),
                    Map.entry(
                            GitHubExternalIdentitySelector.class,
                            new Branch("ExternalIdentity", GitHubExternalIdentitySelectorImpl::new)),
                    Map.entry(
                            GitHubFileExtensionRestrictionParametersSelector.class,
                            new Branch(
                                    "FileExtensionRestrictionParameters",
                                    GitHubFileExtensionRestrictionParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubFilePathRestrictionParametersSelector.class,
                            new Branch(
                                    "FilePathRestrictionParameters",
                                    GitHubFilePathRestrictionParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubGenericHovercardContextSelector.class,
                            new Branch("GenericHovercardContext", GitHubGenericHovercardContextSelectorImpl::new)),
                    Map.entry(GitHubGistSelector.class, new Branch("Gist", GitHubGistSelectorImpl::new)),
                    Map.entry(
                            GitHubGistCommentSelector.class,
                            new Branch("GistComment", GitHubGistCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubGpgSignatureSelector.class,
                            new Branch("GpgSignature", GitHubGpgSignatureSelectorImpl::new)),
                    Map.entry(
                            GitHubHeadRefDeletedEventSelector.class,
                            new Branch("HeadRefDeletedEvent", GitHubHeadRefDeletedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubHeadRefForcePushedEventSelector.class,
                            new Branch("HeadRefForcePushedEvent", GitHubHeadRefForcePushedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubHeadRefRestoredEventSelector.class,
                            new Branch("HeadRefRestoredEvent", GitHubHeadRefRestoredEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIpAllowListEntrySelector.class,
                            new Branch("IpAllowListEntry", GitHubIpAllowListEntrySelectorImpl::new)),
                    Map.entry(GitHubIssueSelector.class, new Branch("Issue", GitHubIssueSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueCommentSelector.class,
                            new Branch("IssueComment", GitHubIssueCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueCommentPinnedEventSelector.class,
                            new Branch("IssueCommentPinnedEvent", GitHubIssueCommentPinnedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueCommentUnpinnedEventSelector.class,
                            new Branch("IssueCommentUnpinnedEvent", GitHubIssueCommentUnpinnedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldAddedEventSelector.class,
                            new Branch("IssueFieldAddedEvent", GitHubIssueFieldAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldChangedEventSelector.class,
                            new Branch("IssueFieldChangedEvent", GitHubIssueFieldChangedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldDateSelector.class,
                            new Branch("IssueFieldDate", GitHubIssueFieldDateSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldDateValueSelector.class,
                            new Branch("IssueFieldDateValue", GitHubIssueFieldDateValueSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldMultiSelectSelector.class,
                            new Branch("IssueFieldMultiSelect", GitHubIssueFieldMultiSelectSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldMultiSelectValueSelector.class,
                            new Branch(
                                    "IssueFieldMultiSelectValue", GitHubIssueFieldMultiSelectValueSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldNumberSelector.class,
                            new Branch("IssueFieldNumber", GitHubIssueFieldNumberSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldNumberValueSelector.class,
                            new Branch("IssueFieldNumberValue", GitHubIssueFieldNumberValueSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldRemovedEventSelector.class,
                            new Branch("IssueFieldRemovedEvent", GitHubIssueFieldRemovedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldSingleSelectSelector.class,
                            new Branch("IssueFieldSingleSelect", GitHubIssueFieldSingleSelectSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldSingleSelectOptionSelector.class,
                            new Branch(
                                    "IssueFieldSingleSelectOption",
                                    GitHubIssueFieldSingleSelectOptionSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldSingleSelectValueSelector.class,
                            new Branch(
                                    "IssueFieldSingleSelectValue", GitHubIssueFieldSingleSelectValueSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldTextSelector.class,
                            new Branch("IssueFieldText", GitHubIssueFieldTextSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueFieldTextValueSelector.class,
                            new Branch("IssueFieldTextValue", GitHubIssueFieldTextValueSelectorImpl::new)),
                    Map.entry(GitHubIssueTypeSelector.class, new Branch("IssueType", GitHubIssueTypeSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueTypeAddedEventSelector.class,
                            new Branch("IssueTypeAddedEvent", GitHubIssueTypeAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueTypeChangedEventSelector.class,
                            new Branch("IssueTypeChangedEvent", GitHubIssueTypeChangedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubIssueTypeRemovedEventSelector.class,
                            new Branch("IssueTypeRemovedEvent", GitHubIssueTypeRemovedEventSelectorImpl::new)),
                    Map.entry(GitHubLabelSelector.class, new Branch("Label", GitHubLabelSelectorImpl::new)),
                    Map.entry(
                            GitHubLabeledEventSelector.class,
                            new Branch("LabeledEvent", GitHubLabeledEventSelectorImpl::new)),
                    Map.entry(GitHubLanguageSelector.class, new Branch("Language", GitHubLanguageSelectorImpl::new)),
                    Map.entry(GitHubLicenseSelector.class, new Branch("License", GitHubLicenseSelectorImpl::new)),
                    Map.entry(
                            GitHubLinkedBranchSelector.class,
                            new Branch("LinkedBranch", GitHubLinkedBranchSelectorImpl::new)),
                    Map.entry(
                            GitHubLockedEventSelector.class,
                            new Branch("LockedEvent", GitHubLockedEventSelectorImpl::new)),
                    Map.entry(GitHubMannequinSelector.class, new Branch("Mannequin", GitHubMannequinSelectorImpl::new)),
                    Map.entry(
                            GitHubMarkedAsDuplicateEventSelector.class,
                            new Branch("MarkedAsDuplicateEvent", GitHubMarkedAsDuplicateEventSelectorImpl::new)),
                    Map.entry(
                            GitHubMarketplaceCategorySelector.class,
                            new Branch("MarketplaceCategory", GitHubMarketplaceCategorySelectorImpl::new)),
                    Map.entry(
                            GitHubMarketplaceListingSelector.class,
                            new Branch("MarketplaceListing", GitHubMarketplaceListingSelectorImpl::new)),
                    Map.entry(
                            GitHubMaxFilePathLengthParametersSelector.class,
                            new Branch(
                                    "MaxFilePathLengthParameters", GitHubMaxFilePathLengthParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubMaxFileSizeParametersSelector.class,
                            new Branch("MaxFileSizeParameters", GitHubMaxFileSizeParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubMemberFeatureRequestNotificationSelector.class,
                            new Branch(
                                    "MemberFeatureRequestNotification",
                                    GitHubMemberFeatureRequestNotificationSelectorImpl::new)),
                    Map.entry(
                            GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                            new Branch(
                                    "MembersCanDeleteReposClearAuditEntry",
                                    GitHubMembersCanDeleteReposClearAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubMembersCanDeleteReposDisableAuditEntrySelector.class,
                            new Branch(
                                    "MembersCanDeleteReposDisableAuditEntry",
                                    GitHubMembersCanDeleteReposDisableAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubMembersCanDeleteReposEnableAuditEntrySelector.class,
                            new Branch(
                                    "MembersCanDeleteReposEnableAuditEntry",
                                    GitHubMembersCanDeleteReposEnableAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubMentionedEventSelector.class,
                            new Branch("MentionedEvent", GitHubMentionedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubMergeQueueSelector.class,
                            new Branch("MergeQueue", GitHubMergeQueueSelectorImpl::new)),
                    Map.entry(
                            GitHubMergeQueueEntrySelector.class,
                            new Branch("MergeQueueEntry", GitHubMergeQueueEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubMergeQueueParametersSelector.class,
                            new Branch("MergeQueueParameters", GitHubMergeQueueParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubMergedEventSelector.class,
                            new Branch("MergedEvent", GitHubMergedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubMigrationSourceSelector.class,
                            new Branch("MigrationSource", GitHubMigrationSourceSelectorImpl::new)),
                    Map.entry(GitHubMilestoneSelector.class, new Branch("Milestone", GitHubMilestoneSelectorImpl::new)),
                    Map.entry(
                            GitHubMilestonedEventSelector.class,
                            new Branch("MilestonedEvent", GitHubMilestonedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubMovedColumnsInProjectEventSelector.class,
                            new Branch(
                                    "MovedColumnsInProjectEvent", GitHubMovedColumnsInProjectEventSelectorImpl::new)),
                    Map.entry(
                            GitHubOidcProviderSelector.class,
                            new Branch("OIDCProvider", GitHubOidcProviderSelectorImpl::new)),
                    Map.entry(
                            GitHubOauthApplicationCreateAuditEntrySelector.class,
                            new Branch(
                                    "OauthApplicationCreateAuditEntry",
                                    GitHubOauthApplicationCreateAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgAddBillingManagerAuditEntrySelector.class,
                            new Branch(
                                    "OrgAddBillingManagerAuditEntry",
                                    GitHubOrgAddBillingManagerAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgAddMemberAuditEntrySelector.class,
                            new Branch("OrgAddMemberAuditEntry", GitHubOrgAddMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgBlockUserAuditEntrySelector.class,
                            new Branch("OrgBlockUserAuditEntry", GitHubOrgBlockUserAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "OrgConfigDisableCollaboratorsOnlyAuditEntry",
                                    GitHubOrgConfigDisableCollaboratorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "OrgConfigEnableCollaboratorsOnlyAuditEntry",
                                    GitHubOrgConfigEnableCollaboratorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgCreateAuditEntrySelector.class,
                            new Branch("OrgCreateAuditEntry", GitHubOrgCreateAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgDisableOauthAppRestrictionsAuditEntrySelector.class,
                            new Branch(
                                    "OrgDisableOauthAppRestrictionsAuditEntry",
                                    GitHubOrgDisableOauthAppRestrictionsAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgDisableSamlAuditEntrySelector.class,
                            new Branch("OrgDisableSamlAuditEntry", GitHubOrgDisableSamlAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgDisableTwoFactorRequirementAuditEntrySelector.class,
                            new Branch(
                                    "OrgDisableTwoFactorRequirementAuditEntry",
                                    GitHubOrgDisableTwoFactorRequirementAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgEnableOauthAppRestrictionsAuditEntrySelector.class,
                            new Branch(
                                    "OrgEnableOauthAppRestrictionsAuditEntry",
                                    GitHubOrgEnableOauthAppRestrictionsAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgEnableSamlAuditEntrySelector.class,
                            new Branch("OrgEnableSamlAuditEntry", GitHubOrgEnableSamlAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgEnableTwoFactorRequirementAuditEntrySelector.class,
                            new Branch(
                                    "OrgEnableTwoFactorRequirementAuditEntry",
                                    GitHubOrgEnableTwoFactorRequirementAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgInviteMemberAuditEntrySelector.class,
                            new Branch("OrgInviteMemberAuditEntry", GitHubOrgInviteMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgInviteToBusinessAuditEntrySelector.class,
                            new Branch(
                                    "OrgInviteToBusinessAuditEntry",
                                    GitHubOrgInviteToBusinessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgOauthAppAccessApprovedAuditEntrySelector.class,
                            new Branch(
                                    "OrgOauthAppAccessApprovedAuditEntry",
                                    GitHubOrgOauthAppAccessApprovedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgOauthAppAccessBlockedAuditEntrySelector.class,
                            new Branch(
                                    "OrgOauthAppAccessBlockedAuditEntry",
                                    GitHubOrgOauthAppAccessBlockedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgOauthAppAccessDeniedAuditEntrySelector.class,
                            new Branch(
                                    "OrgOauthAppAccessDeniedAuditEntry",
                                    GitHubOrgOauthAppAccessDeniedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgOauthAppAccessRequestedAuditEntrySelector.class,
                            new Branch(
                                    "OrgOauthAppAccessRequestedAuditEntry",
                                    GitHubOrgOauthAppAccessRequestedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgOauthAppAccessUnblockedAuditEntrySelector.class,
                            new Branch(
                                    "OrgOauthAppAccessUnblockedAuditEntry",
                                    GitHubOrgOauthAppAccessUnblockedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRemoveBillingManagerAuditEntrySelector.class,
                            new Branch(
                                    "OrgRemoveBillingManagerAuditEntry",
                                    GitHubOrgRemoveBillingManagerAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRemoveMemberAuditEntrySelector.class,
                            new Branch("OrgRemoveMemberAuditEntry", GitHubOrgRemoveMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRemoveOutsideCollaboratorAuditEntrySelector.class,
                            new Branch(
                                    "OrgRemoveOutsideCollaboratorAuditEntry",
                                    GitHubOrgRemoveOutsideCollaboratorAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRestoreMemberAuditEntrySelector.class,
                            new Branch(
                                    "OrgRestoreMemberAuditEntry", GitHubOrgRestoreMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector.class,
                            new Branch(
                                    "OrgRestoreMemberMembershipOrganizationAuditEntryData",
                                    GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelector.class,
                            new Branch(
                                    "OrgRestoreMemberMembershipRepositoryAuditEntryData",
                                    GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl::new)),
                    Map.entry(
                            GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector.class,
                            new Branch(
                                    "OrgRestoreMemberMembershipTeamAuditEntryData",
                                    GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl::new)),
                    Map.entry(
                            GitHubOrgUnblockUserAuditEntrySelector.class,
                            new Branch("OrgUnblockUserAuditEntry", GitHubOrgUnblockUserAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgUpdateDefaultRepositoryPermissionAuditEntrySelector.class,
                            new Branch(
                                    "OrgUpdateDefaultRepositoryPermissionAuditEntry",
                                    GitHubOrgUpdateDefaultRepositoryPermissionAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgUpdateMemberAuditEntrySelector.class,
                            new Branch("OrgUpdateMemberAuditEntry", GitHubOrgUpdateMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntrySelector.class,
                            new Branch(
                                    "OrgUpdateMemberRepositoryCreationPermissionAuditEntry",
                                    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrgUpdateMemberRepositoryInvitationPermissionAuditEntrySelector.class,
                            new Branch(
                                    "OrgUpdateMemberRepositoryInvitationPermissionAuditEntry",
                                    GitHubOrgUpdateMemberRepositoryInvitationPermissionAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationSelector.class,
                            new Branch("Organization", GitHubOrganizationSelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationIdentityProviderSelector.class,
                            new Branch(
                                    "OrganizationIdentityProvider",
                                    GitHubOrganizationIdentityProviderSelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationInvitationSelector.class,
                            new Branch("OrganizationInvitation", GitHubOrganizationInvitationSelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationMigrationSelector.class,
                            new Branch("OrganizationMigration", GitHubOrganizationMigrationSelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationTeamsHovercardContextSelector.class,
                            new Branch(
                                    "OrganizationTeamsHovercardContext",
                                    GitHubOrganizationTeamsHovercardContextSelectorImpl::new)),
                    Map.entry(
                            GitHubOrganizationsHovercardContextSelector.class,
                            new Branch(
                                    "OrganizationsHovercardContext",
                                    GitHubOrganizationsHovercardContextSelectorImpl::new)),
                    Map.entry(GitHubPackageSelector.class, new Branch("Package", GitHubPackageSelectorImpl::new)),
                    Map.entry(
                            GitHubPackageFileSelector.class,
                            new Branch("PackageFile", GitHubPackageFileSelectorImpl::new)),
                    Map.entry(
                            GitHubPackageTagSelector.class,
                            new Branch("PackageTag", GitHubPackageTagSelectorImpl::new)),
                    Map.entry(
                            GitHubPackageVersionSelector.class,
                            new Branch("PackageVersion", GitHubPackageVersionSelectorImpl::new)),
                    Map.entry(
                            GitHubParentIssueAddedEventSelector.class,
                            new Branch("ParentIssueAddedEvent", GitHubParentIssueAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubParentIssueRemovedEventSelector.class,
                            new Branch("ParentIssueRemovedEvent", GitHubParentIssueRemovedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubPendingAssigneeSuggestionSelector.class,
                            new Branch("PendingAssigneeSuggestion", GitHubPendingAssigneeSuggestionSelectorImpl::new)),
                    Map.entry(
                            GitHubPendingCloseSuggestionSelector.class,
                            new Branch("PendingCloseSuggestion", GitHubPendingCloseSuggestionSelectorImpl::new)),
                    Map.entry(
                            GitHubPendingFieldSuggestionSelector.class,
                            new Branch("PendingFieldSuggestion", GitHubPendingFieldSuggestionSelectorImpl::new)),
                    Map.entry(
                            GitHubPendingLabelSuggestionSelector.class,
                            new Branch("PendingLabelSuggestion", GitHubPendingLabelSuggestionSelectorImpl::new)),
                    Map.entry(
                            GitHubPendingTypeSuggestionSelector.class,
                            new Branch("PendingTypeSuggestion", GitHubPendingTypeSuggestionSelectorImpl::new)),
                    Map.entry(
                            GitHubPinnedDiscussionSelector.class,
                            new Branch("PinnedDiscussion", GitHubPinnedDiscussionSelectorImpl::new)),
                    Map.entry(
                            GitHubPinnedEnvironmentSelector.class,
                            new Branch("PinnedEnvironment", GitHubPinnedEnvironmentSelectorImpl::new)),
                    Map.entry(
                            GitHubPinnedEventSelector.class,
                            new Branch("PinnedEvent", GitHubPinnedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubPinnedIssueSelector.class,
                            new Branch("PinnedIssue", GitHubPinnedIssueSelectorImpl::new)),
                    Map.entry(
                            GitHubPinnedIssueCommentSelector.class,
                            new Branch("PinnedIssueComment", GitHubPinnedIssueCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubPlanningStatusSelector.class,
                            new Branch("PlanningStatus", GitHubPlanningStatusSelectorImpl::new)),
                    Map.entry(
                            GitHubPrivateRepositoryForkingDisableAuditEntrySelector.class,
                            new Branch(
                                    "PrivateRepositoryForkingDisableAuditEntry",
                                    GitHubPrivateRepositoryForkingDisableAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubPrivateRepositoryForkingEnableAuditEntrySelector.class,
                            new Branch(
                                    "PrivateRepositoryForkingEnableAuditEntry",
                                    GitHubPrivateRepositoryForkingEnableAuditEntrySelectorImpl::new)),
                    Map.entry(GitHubProjectSelector.class, new Branch("Project", GitHubProjectSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectCardSelector.class,
                            new Branch("ProjectCard", GitHubProjectCardSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectColumnSelector.class,
                            new Branch("ProjectColumn", GitHubProjectColumnSelectorImpl::new)),
                    Map.entry(GitHubProjectV2Selector.class, new Branch("ProjectV2", GitHubProjectV2SelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2FieldSelector.class,
                            new Branch("ProjectV2Field", GitHubProjectV2FieldSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemSelector.class,
                            new Branch("ProjectV2Item", GitHubProjectV2ItemSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldDateValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldDateValue", GitHubProjectV2ItemFieldDateValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldIterationValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldIterationValue",
                                    GitHubProjectV2ItemFieldIterationValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldLabelValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldLabelValue",
                                    GitHubProjectV2ItemFieldLabelValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldMilestoneValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldMilestoneValue",
                                    GitHubProjectV2ItemFieldMilestoneValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldMultiSelectValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldMultiSelectValue",
                                    GitHubProjectV2ItemFieldMultiSelectValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldNumberValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldNumberValue",
                                    GitHubProjectV2ItemFieldNumberValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldPullRequestValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldPullRequestValue",
                                    GitHubProjectV2ItemFieldPullRequestValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldRepositoryValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldRepositoryValue",
                                    GitHubProjectV2ItemFieldRepositoryValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldReviewerValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldReviewerValue",
                                    GitHubProjectV2ItemFieldReviewerValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldSingleSelectValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldSingleSelectValue",
                                    GitHubProjectV2ItemFieldSingleSelectValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldTextValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldTextValue", GitHubProjectV2ItemFieldTextValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemFieldUserValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemFieldUserValue", GitHubProjectV2ItemFieldUserValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemIssueFieldValueSelector.class,
                            new Branch(
                                    "ProjectV2ItemIssueFieldValue",
                                    GitHubProjectV2ItemIssueFieldValueSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ItemStatusChangedEventSelector.class,
                            new Branch(
                                    "ProjectV2ItemStatusChangedEvent",
                                    GitHubProjectV2ItemStatusChangedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2IterationFieldSelector.class,
                            new Branch("ProjectV2IterationField", GitHubProjectV2IterationFieldSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2MultiSelectFieldSelector.class,
                            new Branch("ProjectV2MultiSelectField", GitHubProjectV2MultiSelectFieldSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2SingleSelectFieldSelector.class,
                            new Branch(
                                    "ProjectV2SingleSelectField", GitHubProjectV2SingleSelectFieldSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2StatusUpdateSelector.class,
                            new Branch("ProjectV2StatusUpdate", GitHubProjectV2StatusUpdateSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2ViewSelector.class,
                            new Branch("ProjectV2View", GitHubProjectV2ViewSelectorImpl::new)),
                    Map.entry(
                            GitHubProjectV2WorkflowSelector.class,
                            new Branch("ProjectV2Workflow", GitHubProjectV2WorkflowSelectorImpl::new)),
                    Map.entry(GitHubPublicKeySelector.class, new Branch("PublicKey", GitHubPublicKeySelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestSelector.class,
                            new Branch("PullRequest", GitHubPullRequestSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestCommitSelector.class,
                            new Branch("PullRequestCommit", GitHubPullRequestCommitSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestCommitCommentThreadSelector.class,
                            new Branch(
                                    "PullRequestCommitCommentThread",
                                    GitHubPullRequestCommitCommentThreadSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestParametersSelector.class,
                            new Branch("PullRequestParameters", GitHubPullRequestParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestReviewSelector.class,
                            new Branch("PullRequestReview", GitHubPullRequestReviewSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestReviewCommentSelector.class,
                            new Branch("PullRequestReviewComment", GitHubPullRequestReviewCommentSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestReviewThreadSelector.class,
                            new Branch("PullRequestReviewThread", GitHubPullRequestReviewThreadSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestRevisionMarkerSelector.class,
                            new Branch("PullRequestRevisionMarker", GitHubPullRequestRevisionMarkerSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestStackSelector.class,
                            new Branch("PullRequestStack", GitHubPullRequestStackSelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestStackEntrySelector.class,
                            new Branch("PullRequestStackEntry", GitHubPullRequestStackEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubPullRequestThreadSelector.class,
                            new Branch("PullRequestThread", GitHubPullRequestThreadSelectorImpl::new)),
                    Map.entry(GitHubPushSelector.class, new Branch("Push", GitHubPushSelectorImpl::new)),
                    Map.entry(
                            GitHubPushAllowanceSelector.class,
                            new Branch("PushAllowance", GitHubPushAllowanceSelectorImpl::new)),
                    Map.entry(GitHubQuerySelector.class, new Branch("Query", GitHubQuerySelectorImpl::new)),
                    Map.entry(GitHubReactionSelector.class, new Branch("Reaction", GitHubReactionSelectorImpl::new)),
                    Map.entry(
                            GitHubReadyForReviewEventSelector.class,
                            new Branch("ReadyForReviewEvent", GitHubReadyForReviewEventSelectorImpl::new)),
                    Map.entry(GitHubRefSelector.class, new Branch("Ref", GitHubRefSelectorImpl::new)),
                    Map.entry(
                            GitHubReferencedEventSelector.class,
                            new Branch("ReferencedEvent", GitHubReferencedEventSelectorImpl::new)),
                    Map.entry(GitHubReleaseSelector.class, new Branch("Release", GitHubReleaseSelectorImpl::new)),
                    Map.entry(
                            GitHubReleaseAssetSelector.class,
                            new Branch("ReleaseAsset", GitHubReleaseAssetSelectorImpl::new)),
                    Map.entry(
                            GitHubRemovedFromMergeQueueEventSelector.class,
                            new Branch(
                                    "RemovedFromMergeQueueEvent", GitHubRemovedFromMergeQueueEventSelectorImpl::new)),
                    Map.entry(
                            GitHubRemovedFromProjectEventSelector.class,
                            new Branch("RemovedFromProjectEvent", GitHubRemovedFromProjectEventSelectorImpl::new)),
                    Map.entry(
                            GitHubRemovedFromProjectV2EventSelector.class,
                            new Branch("RemovedFromProjectV2Event", GitHubRemovedFromProjectV2EventSelectorImpl::new)),
                    Map.entry(
                            GitHubRemovedFromStackEventSelector.class,
                            new Branch("RemovedFromStackEvent", GitHubRemovedFromStackEventSelectorImpl::new)),
                    Map.entry(
                            GitHubRenamedTitleEventSelector.class,
                            new Branch("RenamedTitleEvent", GitHubRenamedTitleEventSelectorImpl::new)),
                    Map.entry(
                            GitHubReopenedEventSelector.class,
                            new Branch("ReopenedEvent", GitHubReopenedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubRepoAccessAuditEntrySelector.class,
                            new Branch("RepoAccessAuditEntry", GitHubRepoAccessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoAddMemberAuditEntrySelector.class,
                            new Branch("RepoAddMemberAuditEntry", GitHubRepoAddMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoAddTopicAuditEntrySelector.class,
                            new Branch("RepoAddTopicAuditEntry", GitHubRepoAddTopicAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoArchivedAuditEntrySelector.class,
                            new Branch("RepoArchivedAuditEntry", GitHubRepoArchivedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoChangeMergeSettingAuditEntrySelector.class,
                            new Branch(
                                    "RepoChangeMergeSettingAuditEntry",
                                    GitHubRepoChangeMergeSettingAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigDisableAnonymousGitAccessAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigDisableAnonymousGitAccessAuditEntry",
                                    GitHubRepoConfigDisableAnonymousGitAccessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigDisableCollaboratorsOnlyAuditEntry",
                                    GitHubRepoConfigDisableCollaboratorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigDisableContributorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigDisableContributorsOnlyAuditEntry",
                                    GitHubRepoConfigDisableContributorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigDisableSockpuppetDisallowedAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigDisableSockpuppetDisallowedAuditEntry",
                                    GitHubRepoConfigDisableSockpuppetDisallowedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigEnableAnonymousGitAccessAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigEnableAnonymousGitAccessAuditEntry",
                                    GitHubRepoConfigEnableAnonymousGitAccessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigEnableCollaboratorsOnlyAuditEntry",
                                    GitHubRepoConfigEnableCollaboratorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigEnableContributorsOnlyAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigEnableContributorsOnlyAuditEntry",
                                    GitHubRepoConfigEnableContributorsOnlyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigEnableSockpuppetDisallowedAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigEnableSockpuppetDisallowedAuditEntry",
                                    GitHubRepoConfigEnableSockpuppetDisallowedAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigLockAnonymousGitAccessAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigLockAnonymousGitAccessAuditEntry",
                                    GitHubRepoConfigLockAnonymousGitAccessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoConfigUnlockAnonymousGitAccessAuditEntrySelector.class,
                            new Branch(
                                    "RepoConfigUnlockAnonymousGitAccessAuditEntry",
                                    GitHubRepoConfigUnlockAnonymousGitAccessAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoCreateAuditEntrySelector.class,
                            new Branch("RepoCreateAuditEntry", GitHubRepoCreateAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoDestroyAuditEntrySelector.class,
                            new Branch("RepoDestroyAuditEntry", GitHubRepoDestroyAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoRemoveMemberAuditEntrySelector.class,
                            new Branch(
                                    "RepoRemoveMemberAuditEntry", GitHubRepoRemoveMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepoRemoveTopicAuditEntrySelector.class,
                            new Branch("RepoRemoveTopicAuditEntry", GitHubRepoRemoveTopicAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepositorySelector.class,
                            new Branch("Repository", GitHubRepositorySelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryCustomPropertySelector.class,
                            new Branch("RepositoryCustomProperty", GitHubRepositoryCustomPropertySelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryInvitationSelector.class,
                            new Branch("RepositoryInvitation", GitHubRepositoryInvitationSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryMigrationSelector.class,
                            new Branch("RepositoryMigration", GitHubRepositoryMigrationSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryRuleSelector.class,
                            new Branch("RepositoryRule", GitHubRepositoryRuleSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryRulesetSelector.class,
                            new Branch("RepositoryRuleset", GitHubRepositoryRulesetSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryRulesetBypassActorSelector.class,
                            new Branch(
                                    "RepositoryRulesetBypassActor",
                                    GitHubRepositoryRulesetBypassActorSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryTopicSelector.class,
                            new Branch("RepositoryTopic", GitHubRepositoryTopicSelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryVisibilityChangeDisableAuditEntrySelector.class,
                            new Branch(
                                    "RepositoryVisibilityChangeDisableAuditEntry",
                                    GitHubRepositoryVisibilityChangeDisableAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryVisibilityChangeEnableAuditEntrySelector.class,
                            new Branch(
                                    "RepositoryVisibilityChangeEnableAuditEntry",
                                    GitHubRepositoryVisibilityChangeEnableAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubRepositoryVulnerabilityAlertSelector.class,
                            new Branch(
                                    "RepositoryVulnerabilityAlert",
                                    GitHubRepositoryVulnerabilityAlertSelectorImpl::new)),
                    Map.entry(
                            GitHubRequiredDeploymentsParametersSelector.class,
                            new Branch(
                                    "RequiredDeploymentsParameters",
                                    GitHubRequiredDeploymentsParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubRequiredStatusChecksParametersSelector.class,
                            new Branch(
                                    "RequiredStatusChecksParameters",
                                    GitHubRequiredStatusChecksParametersSelectorImpl::new)),
                    Map.entry(
                            GitHubRestrictedContributionSelector.class,
                            new Branch("RestrictedContribution", GitHubRestrictedContributionSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewDismissalAllowanceSelector.class,
                            new Branch("ReviewDismissalAllowance", GitHubReviewDismissalAllowanceSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewDismissedEventSelector.class,
                            new Branch("ReviewDismissedEvent", GitHubReviewDismissedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewRequestSelector.class,
                            new Branch("ReviewRequest", GitHubReviewRequestSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewRequestRemovedEventSelector.class,
                            new Branch("ReviewRequestRemovedEvent", GitHubReviewRequestRemovedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewRequestedEventSelector.class,
                            new Branch("ReviewRequestedEvent", GitHubReviewRequestedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubReviewStatusHovercardContextSelector.class,
                            new Branch(
                                    "ReviewStatusHovercardContext",
                                    GitHubReviewStatusHovercardContextSelectorImpl::new)),
                    Map.entry(
                            GitHubSavedReplySelector.class,
                            new Branch("SavedReply", GitHubSavedReplySelectorImpl::new)),
                    Map.entry(
                            GitHubSecurityAdvisorySelector.class,
                            new Branch("SecurityAdvisory", GitHubSecurityAdvisorySelectorImpl::new)),
                    Map.entry(
                            GitHubSmimeSignatureSelector.class,
                            new Branch("SmimeSignature", GitHubSmimeSignatureSelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorsActivitySelector.class,
                            new Branch("SponsorsActivity", GitHubSponsorsActivitySelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorsListingSelector.class,
                            new Branch("SponsorsListing", GitHubSponsorsListingSelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorsListingFeaturedItemSelector.class,
                            new Branch(
                                    "SponsorsListingFeaturedItem", GitHubSponsorsListingFeaturedItemSelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorsTierSelector.class,
                            new Branch("SponsorsTier", GitHubSponsorsTierSelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorshipSelector.class,
                            new Branch("Sponsorship", GitHubSponsorshipSelectorImpl::new)),
                    Map.entry(
                            GitHubSponsorshipNewsletterSelector.class,
                            new Branch("SponsorshipNewsletter", GitHubSponsorshipNewsletterSelectorImpl::new)),
                    Map.entry(
                            GitHubSshSignatureSelector.class,
                            new Branch("SshSignature", GitHubSshSignatureSelectorImpl::new)),
                    Map.entry(GitHubStatusSelector.class, new Branch("Status", GitHubStatusSelectorImpl::new)),
                    Map.entry(
                            GitHubStatusCheckRollupSelector.class,
                            new Branch("StatusCheckRollup", GitHubStatusCheckRollupSelectorImpl::new)),
                    Map.entry(
                            GitHubStatusContextSelector.class,
                            new Branch("StatusContext", GitHubStatusContextSelectorImpl::new)),
                    Map.entry(
                            GitHubSubIssueAddedEventSelector.class,
                            new Branch("SubIssueAddedEvent", GitHubSubIssueAddedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubSubIssueRemovedEventSelector.class,
                            new Branch("SubIssueRemovedEvent", GitHubSubIssueRemovedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubSubscribedEventSelector.class,
                            new Branch("SubscribedEvent", GitHubSubscribedEventSelectorImpl::new)),
                    Map.entry(GitHubTagSelector.class, new Branch("Tag", GitHubTagSelectorImpl::new)),
                    Map.entry(
                            GitHubTagNamePatternParametersSelector.class,
                            new Branch("TagNamePatternParameters", GitHubTagNamePatternParametersSelectorImpl::new)),
                    Map.entry(GitHubTeamSelector.class, new Branch("Team", GitHubTeamSelectorImpl::new)),
                    Map.entry(
                            GitHubTeamAddMemberAuditEntrySelector.class,
                            new Branch("TeamAddMemberAuditEntry", GitHubTeamAddMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubTeamAddRepositoryAuditEntrySelector.class,
                            new Branch(
                                    "TeamAddRepositoryAuditEntry", GitHubTeamAddRepositoryAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubTeamChangeParentTeamAuditEntrySelector.class,
                            new Branch(
                                    "TeamChangeParentTeamAuditEntry",
                                    GitHubTeamChangeParentTeamAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubTeamRemoveMemberAuditEntrySelector.class,
                            new Branch(
                                    "TeamRemoveMemberAuditEntry", GitHubTeamRemoveMemberAuditEntrySelectorImpl::new)),
                    Map.entry(
                            GitHubTeamRemoveRepositoryAuditEntrySelector.class,
                            new Branch(
                                    "TeamRemoveRepositoryAuditEntry",
                                    GitHubTeamRemoveRepositoryAuditEntrySelectorImpl::new)),
                    Map.entry(GitHubTopicSelector.class, new Branch("Topic", GitHubTopicSelectorImpl::new)),
                    Map.entry(
                            GitHubTransferredEventSelector.class,
                            new Branch("TransferredEvent", GitHubTransferredEventSelectorImpl::new)),
                    Map.entry(GitHubTreeSelector.class, new Branch("Tree", GitHubTreeSelectorImpl::new)),
                    Map.entry(
                            GitHubUnarchivedEventSelector.class,
                            new Branch("UnarchivedEvent", GitHubUnarchivedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnassignedEventSelector.class,
                            new Branch("UnassignedEvent", GitHubUnassignedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnknownSignatureSelector.class,
                            new Branch("UnknownSignature", GitHubUnknownSignatureSelectorImpl::new)),
                    Map.entry(
                            GitHubUnlabeledEventSelector.class,
                            new Branch("UnlabeledEvent", GitHubUnlabeledEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnlockedEventSelector.class,
                            new Branch("UnlockedEvent", GitHubUnlockedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnmarkedAsDuplicateEventSelector.class,
                            new Branch("UnmarkedAsDuplicateEvent", GitHubUnmarkedAsDuplicateEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnpinnedEventSelector.class,
                            new Branch("UnpinnedEvent", GitHubUnpinnedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUnsubscribedEventSelector.class,
                            new Branch("UnsubscribedEvent", GitHubUnsubscribedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUpdateParametersSelector.class,
                            new Branch("UpdateParameters", GitHubUpdateParametersSelectorImpl::new)),
                    Map.entry(GitHubUserSelector.class, new Branch("User", GitHubUserSelectorImpl::new)),
                    Map.entry(
                            GitHubUserBlockedEventSelector.class,
                            new Branch("UserBlockedEvent", GitHubUserBlockedEventSelectorImpl::new)),
                    Map.entry(
                            GitHubUserContentEditSelector.class,
                            new Branch("UserContentEdit", GitHubUserContentEditSelectorImpl::new)),
                    Map.entry(GitHubUserListSelector.class, new Branch("UserList", GitHubUserListSelectorImpl::new)),
                    Map.entry(
                            GitHubUserNamespaceRepositorySelector.class,
                            new Branch("UserNamespaceRepository", GitHubUserNamespaceRepositorySelectorImpl::new)),
                    Map.entry(
                            GitHubUserStatusSelector.class,
                            new Branch("UserStatus", GitHubUserStatusSelectorImpl::new)),
                    Map.entry(
                            GitHubVerifiableDomainSelector.class,
                            new Branch("VerifiableDomain", GitHubVerifiableDomainSelectorImpl::new)),
                    Map.entry(
                            GitHubViewerHovercardContextSelector.class,
                            new Branch("ViewerHovercardContext", GitHubViewerHovercardContextSelectorImpl::new)),
                    Map.entry(GitHubWorkflowSelector.class, new Branch("Workflow", GitHubWorkflowSelectorImpl::new)),
                    Map.entry(
                            GitHubWorkflowRunSelector.class,
                            new Branch("WorkflowRun", GitHubWorkflowRunSelectorImpl::new)),
                    Map.entry(
                            GitHubWorkflowRunFileSelector.class,
                            new Branch("WorkflowRunFile", GitHubWorkflowRunFileSelectorImpl::new)),
                    Map.entry(
                            GitHubWorkflowsParametersSelector.class,
                            new Branch("WorkflowsParameters", GitHubWorkflowsParametersSelectorImpl::new))),
            Map.ofEntries(
                    Map.entry(
                            GitHubActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubEnterpriseUserAccountSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubAssignableSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubAssigneeSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubAuditEntryActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubBranchActorAllowanceActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class, GitHubTeamSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubBypassActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class,
                                    GitHubEnterpriseTeamSelector.class,
                                    GitHubTeamSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubClaimableSelector.class,
                            Set.<Class<?>>of(GitHubMannequinSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubClosableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubDiscussionSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubMilestoneSelector.class,
                                    GitHubProjectSelector.class,
                                    GitHubProjectV2Selector.class,
                                    GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubCloserSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCommitSelector.class,
                                    GitHubProjectV2Selector.class,
                                    GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubCreatedIssueOrRestrictedContributionSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCreatedIssueContributionSelector.class,
                                    GitHubRestrictedContributionSelector.class)),
                    Map.entry(
                            GitHubCreatedPullRequestOrRestrictedContributionSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCreatedPullRequestContributionSelector.class,
                                    GitHubRestrictedContributionSelector.class)),
                    Map.entry(
                            GitHubCreatedRepositoryOrRestrictedContributionSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCreatedRepositoryContributionSelector.class,
                                    GitHubRestrictedContributionSelector.class)),
                    Map.entry(
                            GitHubCustomPropertySourceSelector.class,
                            Set.<Class<?>>of(GitHubEnterpriseSelector.class, GitHubOrganizationSelector.class)),
                    Map.entry(
                            GitHubDeploymentReviewerSelector.class,
                            Set.<Class<?>>of(GitHubTeamSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubEnterpriseMemberSelector.class,
                            Set.<Class<?>>of(GitHubEnterpriseUserAccountSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubGitObjectSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBlobSelector.class,
                                    GitHubCommitSelector.class,
                                    GitHubTagSelector.class,
                                    GitHubTreeSelector.class)),
                    Map.entry(
                            GitHubGitSignatureSelector.class,
                            Set.<Class<?>>of(
                                    GitHubGpgSignatureSelector.class,
                                    GitHubSmimeSignatureSelector.class,
                                    GitHubSshSignatureSelector.class,
                                    GitHubUnknownSignatureSelector.class)),
                    Map.entry(
                            GitHubHovercardContextSelector.class,
                            Set.<Class<?>>of(
                                    GitHubGenericHovercardContextSelector.class,
                                    GitHubOrganizationTeamsHovercardContextSelector.class,
                                    GitHubOrganizationsHovercardContextSelector.class,
                                    GitHubReviewStatusHovercardContextSelector.class,
                                    GitHubViewerHovercardContextSelector.class)),
                    Map.entry(
                            GitHubIpAllowListOwnerSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class,
                                    GitHubEnterpriseSelector.class,
                                    GitHubOrganizationSelector.class)),
                    Map.entry(
                            GitHubIssueFieldValueSelector.class,
                            Set.<Class<?>>of(
                                    GitHubIssueFieldDateValueSelector.class,
                                    GitHubIssueFieldMultiSelectValueSelector.class,
                                    GitHubIssueFieldNumberValueSelector.class,
                                    GitHubIssueFieldSingleSelectValueSelector.class,
                                    GitHubIssueFieldTextValueSelector.class)),
                    Map.entry(
                            GitHubIssueFieldsSelector.class,
                            Set.<Class<?>>of(
                                    GitHubIssueFieldDateSelector.class,
                                    GitHubIssueFieldMultiSelectSelector.class,
                                    GitHubIssueFieldNumberSelector.class,
                                    GitHubIssueFieldSingleSelectSelector.class,
                                    GitHubIssueFieldTextSelector.class)),
                    Map.entry(
                            GitHubIssueOrPullRequestSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubIssueTimelineItemSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAssignedEventSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCommitSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubDemilestonedEventSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubLabeledEventSelector.class,
                                    GitHubLockedEventSelector.class,
                                    GitHubMilestonedEventSelector.class,
                                    GitHubReferencedEventSelector.class,
                                    GitHubRenamedTitleEventSelector.class,
                                    GitHubReopenedEventSelector.class,
                                    GitHubSubscribedEventSelector.class,
                                    GitHubTransferredEventSelector.class,
                                    GitHubUnassignedEventSelector.class,
                                    GitHubUnlabeledEventSelector.class,
                                    GitHubUnlockedEventSelector.class,
                                    GitHubUnsubscribedEventSelector.class,
                                    GitHubUserBlockedEventSelector.class)),
                    Map.entry(
                            GitHubIssueTimelineItemsSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAddedToProjectEventSelector.class,
                                    GitHubAddedToProjectV2EventSelector.class,
                                    GitHubAssignedEventSelector.class,
                                    GitHubBlockedByAddedEventSelector.class,
                                    GitHubBlockedByRemovedEventSelector.class,
                                    GitHubBlockingAddedEventSelector.class,
                                    GitHubBlockingRemovedEventSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCommentDeletedEventSelector.class,
                                    GitHubConnectedEventSelector.class,
                                    GitHubConvertedFromDraftEventSelector.class,
                                    GitHubConvertedNoteToIssueEventSelector.class,
                                    GitHubConvertedToDiscussionEventSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubDemilestonedEventSelector.class,
                                    GitHubDisconnectedEventSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubIssueCommentPinnedEventSelector.class,
                                    GitHubIssueCommentUnpinnedEventSelector.class,
                                    GitHubIssueFieldAddedEventSelector.class,
                                    GitHubIssueFieldChangedEventSelector.class,
                                    GitHubIssueFieldRemovedEventSelector.class,
                                    GitHubIssueTypeAddedEventSelector.class,
                                    GitHubIssueTypeChangedEventSelector.class,
                                    GitHubIssueTypeRemovedEventSelector.class,
                                    GitHubLabeledEventSelector.class,
                                    GitHubLockedEventSelector.class,
                                    GitHubMarkedAsDuplicateEventSelector.class,
                                    GitHubMentionedEventSelector.class,
                                    GitHubMilestonedEventSelector.class,
                                    GitHubMovedColumnsInProjectEventSelector.class,
                                    GitHubParentIssueAddedEventSelector.class,
                                    GitHubParentIssueRemovedEventSelector.class,
                                    GitHubPinnedEventSelector.class,
                                    GitHubProjectV2ItemStatusChangedEventSelector.class,
                                    GitHubReferencedEventSelector.class,
                                    GitHubRemovedFromProjectEventSelector.class,
                                    GitHubRemovedFromProjectV2EventSelector.class,
                                    GitHubRenamedTitleEventSelector.class,
                                    GitHubReopenedEventSelector.class,
                                    GitHubSubIssueAddedEventSelector.class,
                                    GitHubSubIssueRemovedEventSelector.class,
                                    GitHubSubscribedEventSelector.class,
                                    GitHubTransferredEventSelector.class,
                                    GitHubUnassignedEventSelector.class,
                                    GitHubUnlabeledEventSelector.class,
                                    GitHubUnlockedEventSelector.class,
                                    GitHubUnmarkedAsDuplicateEventSelector.class,
                                    GitHubUnpinnedEventSelector.class,
                                    GitHubUnsubscribedEventSelector.class,
                                    GitHubUserBlockedEventSelector.class)),
                    Map.entry(
                            GitHubLabelableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubDiscussionSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubLockableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubDiscussionSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubMilestoneItemSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubMinimizableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCommitCommentSelector.class,
                                    GitHubDiscussionCommentSelector.class,
                                    GitHubGistCommentSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubPullRequestReviewSelector.class,
                                    GitHubPullRequestReviewCommentSelector.class)),
                    Map.entry(
                            GitHubNodeSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAddedToMergeQueueEventSelector.class,
                                    GitHubAddedToProjectEventSelector.class,
                                    GitHubAddedToProjectV2EventSelector.class,
                                    GitHubAddedToStackEventSelector.class,
                                    GitHubAppSelector.class,
                                    GitHubArchivedEventSelector.class,
                                    GitHubAssignedEventSelector.class,
                                    GitHubAutoMergeDisabledEventSelector.class,
                                    GitHubAutoMergeEnabledEventSelector.class,
                                    GitHubAutoRebaseEnabledEventSelector.class,
                                    GitHubAutoSquashEnabledEventSelector.class,
                                    GitHubAutomaticBaseChangeFailedEventSelector.class,
                                    GitHubAutomaticBaseChangeSucceededEventSelector.class,
                                    GitHubBaseRefChangedEventSelector.class,
                                    GitHubBaseRefDeletedEventSelector.class,
                                    GitHubBaseRefForcePushedEventSelector.class,
                                    GitHubBlobSelector.class,
                                    GitHubBlockedByAddedEventSelector.class,
                                    GitHubBlockedByRemovedEventSelector.class,
                                    GitHubBlockingAddedEventSelector.class,
                                    GitHubBlockingRemovedEventSelector.class,
                                    GitHubBotSelector.class,
                                    GitHubBranchProtectionRuleSelector.class,
                                    GitHubBypassForcePushAllowanceSelector.class,
                                    GitHubBypassPullRequestAllowanceSelector.class,
                                    GitHubCweSelector.class,
                                    GitHubCheckRunSelector.class,
                                    GitHubCheckSuiteSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCodeOfConductSelector.class,
                                    GitHubCommentDeletedEventSelector.class,
                                    GitHubCommitSelector.class,
                                    GitHubCommitCommentSelector.class,
                                    GitHubCommitCommentThreadSelector.class,
                                    GitHubComparisonSelector.class,
                                    GitHubConnectedEventSelector.class,
                                    GitHubConvertToDraftEventSelector.class,
                                    GitHubConvertedFromDraftEventSelector.class,
                                    GitHubConvertedNoteToIssueEventSelector.class,
                                    GitHubConvertedToDiscussionEventSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubDemilestonedEventSelector.class,
                                    GitHubDependencyGraphManifestSelector.class,
                                    GitHubDeployKeySelector.class,
                                    GitHubDeployedEventSelector.class,
                                    GitHubDeploymentSelector.class,
                                    GitHubDeploymentEnvironmentChangedEventSelector.class,
                                    GitHubDeploymentReviewSelector.class,
                                    GitHubDeploymentStatusSelector.class,
                                    GitHubDisconnectedEventSelector.class,
                                    GitHubDiscussionSelector.class,
                                    GitHubDiscussionCategorySelector.class,
                                    GitHubDiscussionCommentSelector.class,
                                    GitHubDiscussionPollSelector.class,
                                    GitHubDiscussionPollOptionSelector.class,
                                    GitHubDraftIssueSelector.class,
                                    GitHubEnterpriseSelector.class,
                                    GitHubEnterpriseAdministratorInvitationSelector.class,
                                    GitHubEnterpriseIdentityProviderSelector.class,
                                    GitHubEnterpriseMemberInvitationSelector.class,
                                    GitHubEnterpriseRepositoryInfoSelector.class,
                                    GitHubEnterpriseServerInstallationSelector.class,
                                    GitHubEnterpriseServerUserAccountSelector.class,
                                    GitHubEnterpriseServerUserAccountEmailSelector.class,
                                    GitHubEnterpriseServerUserAccountsUploadSelector.class,
                                    GitHubEnterpriseTeamSelector.class,
                                    GitHubEnterpriseUserAccountSelector.class,
                                    GitHubEnvironmentSelector.class,
                                    GitHubExternalIdentitySelector.class,
                                    GitHubGistSelector.class,
                                    GitHubGistCommentSelector.class,
                                    GitHubHeadRefDeletedEventSelector.class,
                                    GitHubHeadRefForcePushedEventSelector.class,
                                    GitHubHeadRefRestoredEventSelector.class,
                                    GitHubIpAllowListEntrySelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubIssueCommentPinnedEventSelector.class,
                                    GitHubIssueCommentUnpinnedEventSelector.class,
                                    GitHubIssueFieldAddedEventSelector.class,
                                    GitHubIssueFieldChangedEventSelector.class,
                                    GitHubIssueFieldDateSelector.class,
                                    GitHubIssueFieldDateValueSelector.class,
                                    GitHubIssueFieldMultiSelectSelector.class,
                                    GitHubIssueFieldMultiSelectValueSelector.class,
                                    GitHubIssueFieldNumberSelector.class,
                                    GitHubIssueFieldNumberValueSelector.class,
                                    GitHubIssueFieldRemovedEventSelector.class,
                                    GitHubIssueFieldSingleSelectSelector.class,
                                    GitHubIssueFieldSingleSelectOptionSelector.class,
                                    GitHubIssueFieldSingleSelectValueSelector.class,
                                    GitHubIssueFieldTextSelector.class,
                                    GitHubIssueFieldTextValueSelector.class,
                                    GitHubIssueTypeSelector.class,
                                    GitHubIssueTypeAddedEventSelector.class,
                                    GitHubIssueTypeChangedEventSelector.class,
                                    GitHubIssueTypeRemovedEventSelector.class,
                                    GitHubLabelSelector.class,
                                    GitHubLabeledEventSelector.class,
                                    GitHubLanguageSelector.class,
                                    GitHubLicenseSelector.class,
                                    GitHubLinkedBranchSelector.class,
                                    GitHubLockedEventSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubMarkedAsDuplicateEventSelector.class,
                                    GitHubMarketplaceCategorySelector.class,
                                    GitHubMarketplaceListingSelector.class,
                                    GitHubMemberFeatureRequestNotificationSelector.class,
                                    GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                                    GitHubMembersCanDeleteReposDisableAuditEntrySelector.class,
                                    GitHubMembersCanDeleteReposEnableAuditEntrySelector.class,
                                    GitHubMentionedEventSelector.class,
                                    GitHubMergeQueueSelector.class,
                                    GitHubMergeQueueEntrySelector.class,
                                    GitHubMergedEventSelector.class,
                                    GitHubMigrationSourceSelector.class,
                                    GitHubMilestoneSelector.class,
                                    GitHubMilestonedEventSelector.class,
                                    GitHubMovedColumnsInProjectEventSelector.class,
                                    GitHubOidcProviderSelector.class,
                                    GitHubOauthApplicationCreateAuditEntrySelector.class,
                                    GitHubOrgAddBillingManagerAuditEntrySelector.class,
                                    GitHubOrgAddMemberAuditEntrySelector.class,
                                    GitHubOrgBlockUserAuditEntrySelector.class,
                                    GitHubOrgConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubOrgConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubOrgCreateAuditEntrySelector.class,
                                    GitHubOrgDisableOauthAppRestrictionsAuditEntrySelector.class,
                                    GitHubOrgDisableSamlAuditEntrySelector.class,
                                    GitHubOrgDisableTwoFactorRequirementAuditEntrySelector.class,
                                    GitHubOrgEnableOauthAppRestrictionsAuditEntrySelector.class,
                                    GitHubOrgEnableSamlAuditEntrySelector.class,
                                    GitHubOrgEnableTwoFactorRequirementAuditEntrySelector.class,
                                    GitHubOrgInviteMemberAuditEntrySelector.class,
                                    GitHubOrgInviteToBusinessAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessApprovedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessBlockedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessDeniedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessRequestedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessUnblockedAuditEntrySelector.class,
                                    GitHubOrgRemoveBillingManagerAuditEntrySelector.class,
                                    GitHubOrgRemoveMemberAuditEntrySelector.class,
                                    GitHubOrgRemoveOutsideCollaboratorAuditEntrySelector.class,
                                    GitHubOrgRestoreMemberAuditEntrySelector.class,
                                    GitHubOrgUnblockUserAuditEntrySelector.class,
                                    GitHubOrgUpdateDefaultRepositoryPermissionAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberRepositoryInvitationPermissionAuditEntrySelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubOrganizationIdentityProviderSelector.class,
                                    GitHubOrganizationInvitationSelector.class,
                                    GitHubOrganizationMigrationSelector.class,
                                    GitHubPackageSelector.class,
                                    GitHubPackageFileSelector.class,
                                    GitHubPackageTagSelector.class,
                                    GitHubPackageVersionSelector.class,
                                    GitHubParentIssueAddedEventSelector.class,
                                    GitHubParentIssueRemovedEventSelector.class,
                                    GitHubPendingAssigneeSuggestionSelector.class,
                                    GitHubPendingCloseSuggestionSelector.class,
                                    GitHubPendingFieldSuggestionSelector.class,
                                    GitHubPendingLabelSuggestionSelector.class,
                                    GitHubPendingTypeSuggestionSelector.class,
                                    GitHubPinnedDiscussionSelector.class,
                                    GitHubPinnedEnvironmentSelector.class,
                                    GitHubPinnedEventSelector.class,
                                    GitHubPinnedIssueSelector.class,
                                    GitHubPinnedIssueCommentSelector.class,
                                    GitHubPlanningStatusSelector.class,
                                    GitHubPrivateRepositoryForkingDisableAuditEntrySelector.class,
                                    GitHubPrivateRepositoryForkingEnableAuditEntrySelector.class,
                                    GitHubProjectSelector.class,
                                    GitHubProjectCardSelector.class,
                                    GitHubProjectColumnSelector.class,
                                    GitHubProjectV2Selector.class,
                                    GitHubProjectV2FieldSelector.class,
                                    GitHubProjectV2ItemSelector.class,
                                    GitHubProjectV2ItemFieldDateValueSelector.class,
                                    GitHubProjectV2ItemFieldIterationValueSelector.class,
                                    GitHubProjectV2ItemFieldMultiSelectValueSelector.class,
                                    GitHubProjectV2ItemFieldNumberValueSelector.class,
                                    GitHubProjectV2ItemFieldSingleSelectValueSelector.class,
                                    GitHubProjectV2ItemFieldTextValueSelector.class,
                                    GitHubProjectV2ItemStatusChangedEventSelector.class,
                                    GitHubProjectV2IterationFieldSelector.class,
                                    GitHubProjectV2MultiSelectFieldSelector.class,
                                    GitHubProjectV2SingleSelectFieldSelector.class,
                                    GitHubProjectV2StatusUpdateSelector.class,
                                    GitHubProjectV2ViewSelector.class,
                                    GitHubProjectV2WorkflowSelector.class,
                                    GitHubPublicKeySelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubPullRequestCommitSelector.class,
                                    GitHubPullRequestCommitCommentThreadSelector.class,
                                    GitHubPullRequestReviewSelector.class,
                                    GitHubPullRequestReviewCommentSelector.class,
                                    GitHubPullRequestReviewThreadSelector.class,
                                    GitHubPullRequestStackSelector.class,
                                    GitHubPullRequestStackEntrySelector.class,
                                    GitHubPullRequestThreadSelector.class,
                                    GitHubPushSelector.class,
                                    GitHubPushAllowanceSelector.class,
                                    GitHubQuerySelector.class,
                                    GitHubReactionSelector.class,
                                    GitHubReadyForReviewEventSelector.class,
                                    GitHubRefSelector.class,
                                    GitHubReferencedEventSelector.class,
                                    GitHubReleaseSelector.class,
                                    GitHubReleaseAssetSelector.class,
                                    GitHubRemovedFromMergeQueueEventSelector.class,
                                    GitHubRemovedFromProjectEventSelector.class,
                                    GitHubRemovedFromProjectV2EventSelector.class,
                                    GitHubRemovedFromStackEventSelector.class,
                                    GitHubRenamedTitleEventSelector.class,
                                    GitHubReopenedEventSelector.class,
                                    GitHubRepoAccessAuditEntrySelector.class,
                                    GitHubRepoAddMemberAuditEntrySelector.class,
                                    GitHubRepoAddTopicAuditEntrySelector.class,
                                    GitHubRepoArchivedAuditEntrySelector.class,
                                    GitHubRepoChangeMergeSettingAuditEntrySelector.class,
                                    GitHubRepoConfigDisableAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigDisableContributorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigDisableSockpuppetDisallowedAuditEntrySelector.class,
                                    GitHubRepoConfigEnableAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigEnableContributorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigEnableSockpuppetDisallowedAuditEntrySelector.class,
                                    GitHubRepoConfigLockAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigUnlockAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoCreateAuditEntrySelector.class,
                                    GitHubRepoDestroyAuditEntrySelector.class,
                                    GitHubRepoRemoveMemberAuditEntrySelector.class,
                                    GitHubRepoRemoveTopicAuditEntrySelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubRepositoryCustomPropertySelector.class,
                                    GitHubRepositoryInvitationSelector.class,
                                    GitHubRepositoryMigrationSelector.class,
                                    GitHubRepositoryRuleSelector.class,
                                    GitHubRepositoryRulesetSelector.class,
                                    GitHubRepositoryRulesetBypassActorSelector.class,
                                    GitHubRepositoryTopicSelector.class,
                                    GitHubRepositoryVisibilityChangeDisableAuditEntrySelector.class,
                                    GitHubRepositoryVisibilityChangeEnableAuditEntrySelector.class,
                                    GitHubRepositoryVulnerabilityAlertSelector.class,
                                    GitHubReviewDismissalAllowanceSelector.class,
                                    GitHubReviewDismissedEventSelector.class,
                                    GitHubReviewRequestSelector.class,
                                    GitHubReviewRequestRemovedEventSelector.class,
                                    GitHubReviewRequestedEventSelector.class,
                                    GitHubSavedReplySelector.class,
                                    GitHubSecurityAdvisorySelector.class,
                                    GitHubSponsorsActivitySelector.class,
                                    GitHubSponsorsListingSelector.class,
                                    GitHubSponsorsListingFeaturedItemSelector.class,
                                    GitHubSponsorsTierSelector.class,
                                    GitHubSponsorshipSelector.class,
                                    GitHubSponsorshipNewsletterSelector.class,
                                    GitHubStatusSelector.class,
                                    GitHubStatusCheckRollupSelector.class,
                                    GitHubStatusContextSelector.class,
                                    GitHubSubIssueAddedEventSelector.class,
                                    GitHubSubIssueRemovedEventSelector.class,
                                    GitHubSubscribedEventSelector.class,
                                    GitHubTagSelector.class,
                                    GitHubTeamSelector.class,
                                    GitHubTeamAddMemberAuditEntrySelector.class,
                                    GitHubTeamAddRepositoryAuditEntrySelector.class,
                                    GitHubTeamChangeParentTeamAuditEntrySelector.class,
                                    GitHubTeamRemoveMemberAuditEntrySelector.class,
                                    GitHubTeamRemoveRepositoryAuditEntrySelector.class,
                                    GitHubTopicSelector.class,
                                    GitHubTransferredEventSelector.class,
                                    GitHubTreeSelector.class,
                                    GitHubUnarchivedEventSelector.class,
                                    GitHubUnassignedEventSelector.class,
                                    GitHubUnlabeledEventSelector.class,
                                    GitHubUnlockedEventSelector.class,
                                    GitHubUnmarkedAsDuplicateEventSelector.class,
                                    GitHubUnpinnedEventSelector.class,
                                    GitHubUnsubscribedEventSelector.class,
                                    GitHubUserSelector.class,
                                    GitHubUserBlockedEventSelector.class,
                                    GitHubUserContentEditSelector.class,
                                    GitHubUserListSelector.class,
                                    GitHubUserNamespaceRepositorySelector.class,
                                    GitHubUserStatusSelector.class,
                                    GitHubVerifiableDomainSelector.class,
                                    GitHubWorkflowSelector.class,
                                    GitHubWorkflowRunSelector.class,
                                    GitHubWorkflowRunFileSelector.class)),
                    Map.entry(
                            GitHubOrgRestoreMemberAuditEntryMembershipSelector.class,
                            Set.<Class<?>>of(
                                    GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector.class,
                                    GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelector.class,
                                    GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector.class)),
                    Map.entry(
                            GitHubOrganizationAuditEntrySelector.class,
                            Set.<Class<?>>of(
                                    GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                                    GitHubMembersCanDeleteReposDisableAuditEntrySelector.class,
                                    GitHubMembersCanDeleteReposEnableAuditEntrySelector.class,
                                    GitHubOauthApplicationCreateAuditEntrySelector.class,
                                    GitHubOrgAddBillingManagerAuditEntrySelector.class,
                                    GitHubOrgAddMemberAuditEntrySelector.class,
                                    GitHubOrgBlockUserAuditEntrySelector.class,
                                    GitHubOrgConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubOrgConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubOrgCreateAuditEntrySelector.class,
                                    GitHubOrgDisableOauthAppRestrictionsAuditEntrySelector.class,
                                    GitHubOrgDisableSamlAuditEntrySelector.class,
                                    GitHubOrgDisableTwoFactorRequirementAuditEntrySelector.class,
                                    GitHubOrgEnableOauthAppRestrictionsAuditEntrySelector.class,
                                    GitHubOrgEnableSamlAuditEntrySelector.class,
                                    GitHubOrgEnableTwoFactorRequirementAuditEntrySelector.class,
                                    GitHubOrgInviteMemberAuditEntrySelector.class,
                                    GitHubOrgInviteToBusinessAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessApprovedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessBlockedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessDeniedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessRequestedAuditEntrySelector.class,
                                    GitHubOrgOauthAppAccessUnblockedAuditEntrySelector.class,
                                    GitHubOrgRemoveBillingManagerAuditEntrySelector.class,
                                    GitHubOrgRemoveMemberAuditEntrySelector.class,
                                    GitHubOrgRemoveOutsideCollaboratorAuditEntrySelector.class,
                                    GitHubOrgRestoreMemberAuditEntrySelector.class,
                                    GitHubOrgUnblockUserAuditEntrySelector.class,
                                    GitHubOrgUpdateDefaultRepositoryPermissionAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntrySelector.class,
                                    GitHubOrgUpdateMemberRepositoryInvitationPermissionAuditEntrySelector.class,
                                    GitHubPrivateRepositoryForkingDisableAuditEntrySelector.class,
                                    GitHubPrivateRepositoryForkingEnableAuditEntrySelector.class,
                                    GitHubRepoAccessAuditEntrySelector.class,
                                    GitHubRepoAddMemberAuditEntrySelector.class,
                                    GitHubRepoAddTopicAuditEntrySelector.class,
                                    GitHubRepoArchivedAuditEntrySelector.class,
                                    GitHubRepoChangeMergeSettingAuditEntrySelector.class,
                                    GitHubRepoConfigDisableAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigDisableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigDisableContributorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigDisableSockpuppetDisallowedAuditEntrySelector.class,
                                    GitHubRepoConfigEnableAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigEnableCollaboratorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigEnableContributorsOnlyAuditEntrySelector.class,
                                    GitHubRepoConfigEnableSockpuppetDisallowedAuditEntrySelector.class,
                                    GitHubRepoConfigLockAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoConfigUnlockAnonymousGitAccessAuditEntrySelector.class,
                                    GitHubRepoCreateAuditEntrySelector.class,
                                    GitHubRepoDestroyAuditEntrySelector.class,
                                    GitHubRepoRemoveMemberAuditEntrySelector.class,
                                    GitHubRepoRemoveTopicAuditEntrySelector.class,
                                    GitHubRepositoryVisibilityChangeDisableAuditEntrySelector.class,
                                    GitHubRepositoryVisibilityChangeEnableAuditEntrySelector.class,
                                    GitHubTeamAddMemberAuditEntrySelector.class,
                                    GitHubTeamAddRepositoryAuditEntrySelector.class,
                                    GitHubTeamChangeParentTeamAuditEntrySelector.class,
                                    GitHubTeamRemoveMemberAuditEntrySelector.class,
                                    GitHubTeamRemoveRepositoryAuditEntrySelector.class)),
                    Map.entry(
                            GitHubPendingIssueSuggestionSelector.class,
                            Set.<Class<?>>of(
                                    GitHubPendingAssigneeSuggestionSelector.class,
                                    GitHubPendingCloseSuggestionSelector.class,
                                    GitHubPendingFieldSuggestionSelector.class,
                                    GitHubPendingLabelSuggestionSelector.class,
                                    GitHubPendingTypeSuggestionSelector.class)),
                    Map.entry(
                            GitHubPinnableItemSelector.class,
                            Set.<Class<?>>of(GitHubGistSelector.class, GitHubRepositorySelector.class)),
                    Map.entry(
                            GitHubProjectCardItemSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubProjectOwnerSelector.class,
                            Set.<Class<?>>of(
                                    GitHubOrganizationSelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubProjectV2ActorSelector.class,
                            Set.<Class<?>>of(GitHubTeamSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubProjectV2FieldConfigurationSelector.class,
                            Set.<Class<?>>of(
                                    GitHubProjectV2FieldSelector.class,
                                    GitHubProjectV2IterationFieldSelector.class,
                                    GitHubProjectV2MultiSelectFieldSelector.class,
                                    GitHubProjectV2SingleSelectFieldSelector.class)),
                    Map.entry(
                            GitHubProjectV2IssueFieldValuesSelector.class,
                            Set.<Class<?>>of(
                                    GitHubIssueFieldDateValueSelector.class,
                                    GitHubIssueFieldMultiSelectValueSelector.class,
                                    GitHubIssueFieldNumberValueSelector.class,
                                    GitHubIssueFieldSingleSelectValueSelector.class,
                                    GitHubIssueFieldTextValueSelector.class)),
                    Map.entry(
                            GitHubProjectV2ItemContentSelector.class,
                            Set.<Class<?>>of(
                                    GitHubDraftIssueSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubProjectV2ItemFieldValueSelector.class,
                            Set.<Class<?>>of(
                                    GitHubProjectV2ItemFieldDateValueSelector.class,
                                    GitHubProjectV2ItemFieldIterationValueSelector.class,
                                    GitHubProjectV2ItemFieldLabelValueSelector.class,
                                    GitHubProjectV2ItemFieldMilestoneValueSelector.class,
                                    GitHubProjectV2ItemFieldMultiSelectValueSelector.class,
                                    GitHubProjectV2ItemFieldNumberValueSelector.class,
                                    GitHubProjectV2ItemFieldPullRequestValueSelector.class,
                                    GitHubProjectV2ItemFieldRepositoryValueSelector.class,
                                    GitHubProjectV2ItemFieldReviewerValueSelector.class,
                                    GitHubProjectV2ItemFieldSingleSelectValueSelector.class,
                                    GitHubProjectV2ItemFieldTextValueSelector.class,
                                    GitHubProjectV2ItemFieldUserValueSelector.class,
                                    GitHubProjectV2ItemIssueFieldValueSelector.class)),
                    Map.entry(
                            GitHubProjectV2OwnerSelector.class,
                            Set.<Class<?>>of(
                                    GitHubIssueSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubPullRequestTimelineItemSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAssignedEventSelector.class,
                                    GitHubBaseRefDeletedEventSelector.class,
                                    GitHubBaseRefForcePushedEventSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCommitSelector.class,
                                    GitHubCommitCommentThreadSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubDemilestonedEventSelector.class,
                                    GitHubDeployedEventSelector.class,
                                    GitHubDeploymentEnvironmentChangedEventSelector.class,
                                    GitHubHeadRefDeletedEventSelector.class,
                                    GitHubHeadRefForcePushedEventSelector.class,
                                    GitHubHeadRefRestoredEventSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubLabeledEventSelector.class,
                                    GitHubLockedEventSelector.class,
                                    GitHubMergedEventSelector.class,
                                    GitHubMilestonedEventSelector.class,
                                    GitHubPullRequestReviewSelector.class,
                                    GitHubPullRequestReviewCommentSelector.class,
                                    GitHubPullRequestReviewThreadSelector.class,
                                    GitHubReferencedEventSelector.class,
                                    GitHubRenamedTitleEventSelector.class,
                                    GitHubReopenedEventSelector.class,
                                    GitHubReviewDismissedEventSelector.class,
                                    GitHubReviewRequestRemovedEventSelector.class,
                                    GitHubReviewRequestedEventSelector.class,
                                    GitHubSubscribedEventSelector.class,
                                    GitHubUnassignedEventSelector.class,
                                    GitHubUnlabeledEventSelector.class,
                                    GitHubUnlockedEventSelector.class,
                                    GitHubUnsubscribedEventSelector.class,
                                    GitHubUserBlockedEventSelector.class)),
                    Map.entry(
                            GitHubPullRequestTimelineItemsSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAddedToMergeQueueEventSelector.class,
                                    GitHubAddedToProjectEventSelector.class,
                                    GitHubAddedToProjectV2EventSelector.class,
                                    GitHubAddedToStackEventSelector.class,
                                    GitHubArchivedEventSelector.class,
                                    GitHubAssignedEventSelector.class,
                                    GitHubAutoMergeDisabledEventSelector.class,
                                    GitHubAutoMergeEnabledEventSelector.class,
                                    GitHubAutoRebaseEnabledEventSelector.class,
                                    GitHubAutoSquashEnabledEventSelector.class,
                                    GitHubAutomaticBaseChangeFailedEventSelector.class,
                                    GitHubAutomaticBaseChangeSucceededEventSelector.class,
                                    GitHubBaseRefChangedEventSelector.class,
                                    GitHubBaseRefDeletedEventSelector.class,
                                    GitHubBaseRefForcePushedEventSelector.class,
                                    GitHubBlockedByAddedEventSelector.class,
                                    GitHubBlockedByRemovedEventSelector.class,
                                    GitHubBlockingAddedEventSelector.class,
                                    GitHubBlockingRemovedEventSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCommentDeletedEventSelector.class,
                                    GitHubConnectedEventSelector.class,
                                    GitHubConvertToDraftEventSelector.class,
                                    GitHubConvertedFromDraftEventSelector.class,
                                    GitHubConvertedNoteToIssueEventSelector.class,
                                    GitHubConvertedToDiscussionEventSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubDemilestonedEventSelector.class,
                                    GitHubDeployedEventSelector.class,
                                    GitHubDeploymentEnvironmentChangedEventSelector.class,
                                    GitHubDisconnectedEventSelector.class,
                                    GitHubHeadRefDeletedEventSelector.class,
                                    GitHubHeadRefForcePushedEventSelector.class,
                                    GitHubHeadRefRestoredEventSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubIssueCommentPinnedEventSelector.class,
                                    GitHubIssueCommentUnpinnedEventSelector.class,
                                    GitHubIssueFieldAddedEventSelector.class,
                                    GitHubIssueFieldChangedEventSelector.class,
                                    GitHubIssueFieldRemovedEventSelector.class,
                                    GitHubIssueTypeAddedEventSelector.class,
                                    GitHubIssueTypeChangedEventSelector.class,
                                    GitHubIssueTypeRemovedEventSelector.class,
                                    GitHubLabeledEventSelector.class,
                                    GitHubLockedEventSelector.class,
                                    GitHubMarkedAsDuplicateEventSelector.class,
                                    GitHubMentionedEventSelector.class,
                                    GitHubMergedEventSelector.class,
                                    GitHubMilestonedEventSelector.class,
                                    GitHubMovedColumnsInProjectEventSelector.class,
                                    GitHubParentIssueAddedEventSelector.class,
                                    GitHubParentIssueRemovedEventSelector.class,
                                    GitHubPinnedEventSelector.class,
                                    GitHubProjectV2ItemStatusChangedEventSelector.class,
                                    GitHubPullRequestCommitSelector.class,
                                    GitHubPullRequestCommitCommentThreadSelector.class,
                                    GitHubPullRequestReviewSelector.class,
                                    GitHubPullRequestReviewThreadSelector.class,
                                    GitHubPullRequestRevisionMarkerSelector.class,
                                    GitHubReadyForReviewEventSelector.class,
                                    GitHubReferencedEventSelector.class,
                                    GitHubRemovedFromMergeQueueEventSelector.class,
                                    GitHubRemovedFromProjectEventSelector.class,
                                    GitHubRemovedFromProjectV2EventSelector.class,
                                    GitHubRemovedFromStackEventSelector.class,
                                    GitHubRenamedTitleEventSelector.class,
                                    GitHubReopenedEventSelector.class,
                                    GitHubReviewDismissedEventSelector.class,
                                    GitHubReviewRequestRemovedEventSelector.class,
                                    GitHubReviewRequestedEventSelector.class,
                                    GitHubSubIssueAddedEventSelector.class,
                                    GitHubSubIssueRemovedEventSelector.class,
                                    GitHubSubscribedEventSelector.class,
                                    GitHubTransferredEventSelector.class,
                                    GitHubUnarchivedEventSelector.class,
                                    GitHubUnassignedEventSelector.class,
                                    GitHubUnlabeledEventSelector.class,
                                    GitHubUnlockedEventSelector.class,
                                    GitHubUnmarkedAsDuplicateEventSelector.class,
                                    GitHubUnpinnedEventSelector.class,
                                    GitHubUnsubscribedEventSelector.class,
                                    GitHubUserBlockedEventSelector.class)),
                    Map.entry(
                            GitHubPushAllowanceActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class, GitHubTeamSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubReactableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCommitCommentSelector.class,
                                    GitHubDiscussionSelector.class,
                                    GitHubDiscussionCommentSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubIssueCommentSelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubPullRequestReviewSelector.class,
                                    GitHubPullRequestReviewCommentSelector.class,
                                    GitHubReleaseSelector.class)),
                    Map.entry(
                            GitHubReactorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubReferencedSubjectSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(
                            GitHubRenamedTitleSubjectSelector.class,
                            Set.<Class<?>>of(GitHubIssueSelector.class, GitHubPullRequestSelector.class)),
                    Map.entry(GitHubRepositoryInfoSelector.class, Set.<Class<?>>of(GitHubRepositorySelector.class)),
                    Map.entry(
                            GitHubRepositoryOwnerSelector.class,
                            Set.<Class<?>>of(GitHubOrganizationSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubRequestedReviewerSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubEnterpriseTeamSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubTeamSelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubReviewDismissalAllowanceActorSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class, GitHubTeamSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubRuleParametersSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBranchNamePatternParametersSelector.class,
                                    GitHubCodeCoverageParametersSelector.class,
                                    GitHubCodeQualityParametersSelector.class,
                                    GitHubCodeScanningParametersSelector.class,
                                    GitHubCommitAuthorEmailPatternParametersSelector.class,
                                    GitHubCommitMessagePatternParametersSelector.class,
                                    GitHubCommitterEmailPatternParametersSelector.class,
                                    GitHubCopilotCodeReviewParametersSelector.class,
                                    GitHubFileExtensionRestrictionParametersSelector.class,
                                    GitHubFilePathRestrictionParametersSelector.class,
                                    GitHubMaxFilePathLengthParametersSelector.class,
                                    GitHubMaxFileSizeParametersSelector.class,
                                    GitHubMergeQueueParametersSelector.class,
                                    GitHubPullRequestParametersSelector.class,
                                    GitHubRequiredDeploymentsParametersSelector.class,
                                    GitHubRequiredStatusChecksParametersSelector.class,
                                    GitHubTagNamePatternParametersSelector.class,
                                    GitHubUpdateParametersSelector.class,
                                    GitHubWorkflowsParametersSelector.class)),
                    Map.entry(
                            GitHubRuleSourceSelector.class,
                            Set.<Class<?>>of(
                                    GitHubEnterpriseSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubRepositorySelector.class)),
                    Map.entry(
                            GitHubSearchResultItemSelector.class,
                            Set.<Class<?>>of(
                                    GitHubAppSelector.class,
                                    GitHubDiscussionSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubMarketplaceListingSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubUserSelector.class)),
                    Map.entry(
                            GitHubSponsorSelector.class,
                            Set.<Class<?>>of(GitHubOrganizationSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubSponsorableSelector.class,
                            Set.<Class<?>>of(GitHubOrganizationSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubSponsorableItemSelector.class,
                            Set.<Class<?>>of(GitHubOrganizationSelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubSponsorsListingFeatureableItemSelector.class,
                            Set.<Class<?>>of(GitHubRepositorySelector.class, GitHubUserSelector.class)),
                    Map.entry(
                            GitHubStarrableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubGistSelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubTopicSelector.class)),
                    Map.entry(
                            GitHubStatusCheckRollupContextSelector.class,
                            Set.<Class<?>>of(GitHubCheckRunSelector.class, GitHubStatusContextSelector.class)),
                    Map.entry(
                            GitHubSubscribableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubCommitSelector.class,
                                    GitHubDiscussionSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubTeamSelector.class)),
                    Map.entry(
                            GitHubUniformResourceLocatableSelector.class,
                            Set.<Class<?>>of(
                                    GitHubBotSelector.class,
                                    GitHubCheckRunSelector.class,
                                    GitHubClosedEventSelector.class,
                                    GitHubCommitSelector.class,
                                    GitHubConvertToDraftEventSelector.class,
                                    GitHubCrossReferencedEventSelector.class,
                                    GitHubGistSelector.class,
                                    GitHubIssueSelector.class,
                                    GitHubMannequinSelector.class,
                                    GitHubMergedEventSelector.class,
                                    GitHubMilestoneSelector.class,
                                    GitHubOrganizationSelector.class,
                                    GitHubPullRequestSelector.class,
                                    GitHubPullRequestCommitSelector.class,
                                    GitHubReadyForReviewEventSelector.class,
                                    GitHubReleaseSelector.class,
                                    GitHubRepositorySelector.class,
                                    GitHubRepositoryTopicSelector.class,
                                    GitHubReviewDismissedEventSelector.class,
                                    GitHubUserSelector.class,
                                    GitHubWorkflowSelector.class,
                                    GitHubWorkflowRunSelector.class,
                                    GitHubWorkflowRunFileSelector.class)),
                    Map.entry(GitHubUserListItemsSelector.class, Set.<Class<?>>of(GitHubRepositorySelector.class)),
                    Map.entry(
                            GitHubVerifiableDomainOwnerSelector.class,
                            Set.<Class<?>>of(GitHubEnterpriseSelector.class, GitHubOrganizationSelector.class)),
                    Map.entry(
                            GitHubVotableSelector.class,
                            Set.<Class<?>>of(GitHubDiscussionSelector.class, GitHubDiscussionCommentSelector.class))));

    private Selectors() {}

    static GitHubQuerySelector query(final Cursor cursor) {
        return new GitHubQuerySelectorImpl(cursor);
    }

    static GitHubMutationSelector mutation(final Cursor cursor) {
        return new GitHubMutationSelectorImpl(cursor);
    }
}
