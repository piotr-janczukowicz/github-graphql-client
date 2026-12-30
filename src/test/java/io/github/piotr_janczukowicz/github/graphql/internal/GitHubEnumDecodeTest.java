package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualitySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffort;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRequestReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerConfiguredBy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceScope;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDefaultRepositoryPermissionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDisallowedMethodsSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledDisabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanMakePurchasesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSyncState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationSelectionType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFileViewedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingPlatform;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListUserLevelEnforcementEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDataType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueGroupingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeStateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeableState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOauthApplicationCreateAuditEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgAddMemberAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgCreateAuditEntryBillingPlan;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveBillingManagerAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveMemberAuditEntryMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveMemberAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveOutsideCollaboratorAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPatchStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionGradient;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionPattern;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnPurpose;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewLayout;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAllowedMergeMethods;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewDecision;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadResolutionReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAccessAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAddMemberAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoArchivedAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoChangeMergeSettingAuditEntryMergeType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoCreateAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoDestroyAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoRemoveMemberAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValuesEditableBy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimit;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimitOrigin;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyRelationship;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyScope;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleEnforcement;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlSignatureAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountProvider;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamReviewAssignmentAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionFormAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserBlockDuration;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserViewType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowState;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class GitHubEnumDecodeTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationLevel",
                        LeafType.ofEnum(GitHubCheckAnnotationLevel::of, GitHubCheckAnnotationLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCheckAnnotationLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState",
                        LeafType.ofEnum(GitHubCheckConclusionState::of, GitHubCheckConclusionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCheckConclusionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState",
                        LeafType.ofEnum(GitHubCheckStatusState::of, GitHubCheckStatusState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCheckStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualitySeverity",
                        LeafType.ofEnum(GitHubCodeQualitySeverity::of, GitHubCodeQualitySeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCodeQualitySeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation",
                        LeafType.ofEnum(
                                GitHubCommentAuthorAssociation::of, GitHubCommentAuthorAssociation.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCommentAuthorAssociation.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason",
                        LeafType.ofEnum(
                                GitHubCommentCannotUpdateReason::of, GitHubCommentCannotUpdateReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCommentCannotUpdateReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonStatus",
                        LeafType.ofEnum(GitHubComparisonStatus::of, GitHubComparisonStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubComparisonStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionLevel",
                        LeafType.ofEnum(GitHubContributionLevel::of, GitHubContributionLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubContributionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffort",
                        LeafType.ofEnum(GitHubCopilotCodeReviewEffort::of, GitHubCopilotCodeReviewEffort.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewEffort.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewEffortLevel::of,
                                GitHubCopilotCodeReviewEffortLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewEffortLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRequestReason",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewRequestReason::of,
                                GitHubCopilotCodeReviewRequestReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewRequestReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerConfiguredBy",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewRunnerConfiguredBy::of,
                                GitHubCopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerType",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewRunnerType::of, GitHubCopilotCodeReviewRunnerType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewRunnerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverity",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewSeverity::of, GitHubCopilotCodeReviewSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverityFilter",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewSeverityFilter::of,
                                GitHubCopilotCodeReviewSeverityFilter.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewSeverityFilter.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceKind",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewSourceKind::of, GitHubCopilotCodeReviewSourceKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewSourceKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceScope",
                        LeafType.ofEnum(
                                GitHubCopilotCodeReviewSourceScope::of,
                                GitHubCopilotCodeReviewSourceScope.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCopilotCodeReviewSourceScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueType",
                        LeafType.ofEnum(GitHubCustomPropertyValueType::of, GitHubCustomPropertyValueType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubCustomPropertyValueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleType",
                        LeafType.ofEnum(
                                GitHubDeploymentProtectionRuleType::of,
                                GitHubDeploymentProtectionRuleType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDeploymentProtectionRuleType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewState",
                        LeafType.ofEnum(GitHubDeploymentReviewState::of, GitHubDeploymentReviewState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDeploymentReviewState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentState",
                        LeafType.ofEnum(GitHubDeploymentState::of, GitHubDeploymentState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDeploymentState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentStatusState",
                        LeafType.ofEnum(GitHubDeploymentStatusState::of, GitHubDeploymentStatusState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDeploymentStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide",
                        LeafType.ofEnum(GitHubDiffSide::of, GitHubDiffSide.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDiffSide.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionStateReason",
                        LeafType.ofEnum(GitHubDiscussionStateReason::of, GitHubDiscussionStateReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubDiscussionStateReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole",
                        LeafType.ofEnum(
                                GitHubEnterpriseAdministratorRole::of, GitHubEnterpriseAdministratorRole.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseAdministratorRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue::of,
                                GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState",
                        LeafType.ofEnum(
                                GitHubEnterpriseCopilotCodeReviewPolicyState::of,
                                GitHubEnterpriseCopilotCodeReviewPolicyState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseCopilotCodeReviewPolicyState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDefaultRepositoryPermissionSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseDefaultRepositoryPermissionSettingValue::of,
                                GitHubEnterpriseDefaultRepositoryPermissionSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseDefaultRepositoryPermissionSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseDisallowedMethodsSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseDisallowedMethodsSettingValue::of,
                                GitHubEnterpriseDisallowedMethodsSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseDisallowedMethodsSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledDisabledSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseEnabledDisabledSettingValue::of,
                                GitHubEnterpriseEnabledDisabledSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseEnabledDisabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnabledSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseEnabledSettingValue::of,
                                GitHubEnterpriseEnabledSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanCreateRepositoriesSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseMembersCanCreateRepositoriesSettingValue::of,
                                GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersCanMakePurchasesSettingValue",
                        LeafType.ofEnum(
                                GitHubEnterpriseMembersCanMakePurchasesSettingValue::of,
                                GitHubEnterpriseMembersCanMakePurchasesSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseMembersCanMakePurchasesSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSyncState",
                        LeafType.ofEnum(
                                GitHubEnterpriseServerUserAccountsUploadSyncState::of,
                                GitHubEnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationSelectionType",
                        LeafType.ofEnum(
                                GitHubEnterpriseTeamOrganizationSelectionType::of,
                                GitHubEnterpriseTeamOrganizationSelectionType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubEnterpriseTeamOrganizationSelectionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubFileViewedState",
                        LeafType.ofEnum(GitHubFileViewedState::of, GitHubFileViewedState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubFileViewedState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingPlatform",
                        LeafType.ofEnum(GitHubFundingPlatform::of, GitHubFundingPlatform.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubFundingPlatform.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureState",
                        LeafType.ofEnum(GitHubGitSignatureState::of, GitHubGitSignatureState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubGitSignatureState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue",
                        LeafType.ofEnum(
                                GitHubIpAllowListEnabledSettingValue::of,
                                GitHubIpAllowListEnabledSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIpAllowListEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue",
                        LeafType.ofEnum(
                                GitHubIpAllowListForInstalledAppsEnabledSettingValue::of,
                                GitHubIpAllowListForInstalledAppsEnabledSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIpAllowListForInstalledAppsEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListUserLevelEnforcementEnabledSettingValue",
                        LeafType.ofEnum(
                                GitHubIpAllowListUserLevelEnforcementEnabledSettingValue::of,
                                GitHubIpAllowListUserLevelEnforcementEnabledSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIpAllowListUserLevelEnforcementEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCreationPolicy",
                        LeafType.ofEnum(GitHubIssueCreationPolicy::of, GitHubIssueCreationPolicy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueCreationPolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel",
                        LeafType.ofEnum(
                                GitHubIssueEventConfidenceLevel::of, GitHubIssueEventConfidenceLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueEventConfidenceLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDataType",
                        LeafType.ofEnum(GitHubIssueFieldDataType::of, GitHubIssueFieldDataType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueFieldDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor",
                        LeafType.ofEnum(
                                GitHubIssueFieldSingleSelectOptionColor::of,
                                GitHubIssueFieldSingleSelectOptionColor.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueFieldSingleSelectOptionColor.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldVisibility",
                        LeafType.ofEnum(GitHubIssueFieldVisibility::of, GitHubIssueFieldVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueFieldVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState",
                        LeafType.ofEnum(GitHubIssueState::of, GitHubIssueState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason",
                        LeafType.ofEnum(GitHubIssueStateReason::of, GitHubIssueStateReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueStateReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor",
                        LeafType.ofEnum(GitHubIssueTypeColor::of, GitHubIssueTypeColor.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubIssueTypeColor.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason",
                        LeafType.ofEnum(GitHubLockReason::of, GitHubLockReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubLockReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitMessage",
                        LeafType.ofEnum(GitHubMergeCommitMessage::of, GitHubMergeCommitMessage.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitTitle",
                        LeafType.ofEnum(GitHubMergeCommitTitle::of, GitHubMergeCommitTitle.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntryState",
                        LeafType.ofEnum(GitHubMergeQueueEntryState::of, GitHubMergeQueueEntryState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeQueueEntryState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueGroupingStrategy",
                        LeafType.ofEnum(
                                GitHubMergeQueueGroupingStrategy::of, GitHubMergeQueueGroupingStrategy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeQueueGroupingStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergeMethod",
                        LeafType.ofEnum(GitHubMergeQueueMergeMethod::of, GitHubMergeQueueMergeMethod.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeQueueMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergingStrategy",
                        LeafType.ofEnum(
                                GitHubMergeQueueMergingStrategy::of, GitHubMergeQueueMergingStrategy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeQueueMergingStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeStateStatus",
                        LeafType.ofEnum(GitHubMergeStateStatus::of, GitHubMergeStateStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeStateStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeableState",
                        LeafType.ofEnum(GitHubMergeableState::of, GitHubMergeableState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMergeableState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceType",
                        LeafType.ofEnum(GitHubMigrationSourceType::of, GitHubMigrationSourceType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMigrationSourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationState",
                        LeafType.ofEnum(GitHubMigrationState::of, GitHubMigrationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMigrationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState",
                        LeafType.ofEnum(GitHubMilestoneState::of, GitHubMilestoneState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubMilestoneState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue",
                        LeafType.ofEnum(
                                GitHubNotificationRestrictionSettingValue::of,
                                GitHubNotificationRestrictionSettingValue.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubNotificationRestrictionSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOauthApplicationCreateAuditEntryState",
                        LeafType.ofEnum(
                                GitHubOauthApplicationCreateAuditEntryState::of,
                                GitHubOauthApplicationCreateAuditEntryState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOauthApplicationCreateAuditEntryState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderType",
                        LeafType.ofEnum(GitHubOidcProviderType::of, GitHubOidcProviderType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOidcProviderType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType",
                        LeafType.ofEnum(GitHubOperationType::of, GitHubOperationType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOperationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection",
                        LeafType.ofEnum(GitHubOrderDirection::of, GitHubOrderDirection.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrderDirection.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgAddMemberAuditEntryPermission",
                        LeafType.ofEnum(
                                GitHubOrgAddMemberAuditEntryPermission::of,
                                GitHubOrgAddMemberAuditEntryPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgAddMemberAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgCreateAuditEntryBillingPlan",
                        LeafType.ofEnum(
                                GitHubOrgCreateAuditEntryBillingPlan::of,
                                GitHubOrgCreateAuditEntryBillingPlan.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgCreateAuditEntryBillingPlan.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveBillingManagerAuditEntryReason",
                        LeafType.ofEnum(
                                GitHubOrgRemoveBillingManagerAuditEntryReason::of,
                                GitHubOrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveMemberAuditEntryMembershipType",
                        LeafType.ofEnum(
                                GitHubOrgRemoveMemberAuditEntryMembershipType::of,
                                GitHubOrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveMemberAuditEntryReason",
                        LeafType.ofEnum(
                                GitHubOrgRemoveMemberAuditEntryReason::of,
                                GitHubOrgRemoveMemberAuditEntryReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgRemoveMemberAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType",
                        LeafType.ofEnum(
                                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType::of,
                                GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRemoveOutsideCollaboratorAuditEntryReason",
                        LeafType.ofEnum(
                                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason::of,
                                GitHubOrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission",
                        LeafType.ofEnum(
                                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission::of,
                                GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberAuditEntryPermission",
                        LeafType.ofEnum(
                                GitHubOrgUpdateMemberAuditEntryPermission::of,
                                GitHubOrgUpdateMemberAuditEntryPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgUpdateMemberAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::of,
                                GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyConflict",
                        LeafType.ofEnum(
                                GitHubOrganizationCopilotCodeReviewPolicyConflict::of,
                                GitHubOrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager",
                        LeafType.ofEnum(
                                GitHubOrganizationCopilotCodeReviewPolicyManager::of,
                                GitHubOrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState",
                        LeafType.ofEnum(
                                GitHubOrganizationCopilotCodeReviewPolicyState::of,
                                GitHubOrganizationCopilotCodeReviewPolicyState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationCopilotCodeReviewPolicyState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsConflict",
                        LeafType.ofEnum(
                                GitHubOrganizationCopilotCodeReviewSettingsConflict::of,
                                GitHubOrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationRole",
                        LeafType.ofEnum(
                                GitHubOrganizationInvitationRole::of, GitHubOrganizationInvitationRole.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationInvitationRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource",
                        LeafType.ofEnum(
                                GitHubOrganizationInvitationSource::of,
                                GitHubOrganizationInvitationSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationInvitationSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationType",
                        LeafType.ofEnum(
                                GitHubOrganizationInvitationType::of, GitHubOrganizationInvitationType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationInvitationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationState",
                        LeafType.ofEnum(
                                GitHubOrganizationMigrationState::of, GitHubOrganizationMigrationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubOrganizationMigrationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType",
                        LeafType.ofEnum(GitHubPackageType::of, GitHubPackageType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPackageType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPatchStatus",
                        LeafType.ofEnum(GitHubPatchStatus::of, GitHubPatchStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPatchStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionGradient",
                        LeafType.ofEnum(
                                GitHubPinnedDiscussionGradient::of, GitHubPinnedDiscussionGradient.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPinnedDiscussionGradient.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionPattern",
                        LeafType.ofEnum(GitHubPinnedDiscussionPattern::of, GitHubPinnedDiscussionPattern.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPinnedDiscussionPattern.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardState",
                        LeafType.ofEnum(GitHubProjectCardState::of, GitHubProjectCardState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectCardState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnPurpose",
                        LeafType.ofEnum(GitHubProjectColumnPurpose::of, GitHubProjectColumnPurpose.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectColumnPurpose.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState",
                        LeafType.ofEnum(GitHubProjectState::of, GitHubProjectState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldType",
                        LeafType.ofEnum(GitHubProjectV2FieldType::of, GitHubProjectV2FieldType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectV2FieldType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemType",
                        LeafType.ofEnum(GitHubProjectV2ItemType::of, GitHubProjectV2ItemType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectV2ItemType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionColor",
                        LeafType.ofEnum(
                                GitHubProjectV2SingleSelectFieldOptionColor::of,
                                GitHubProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateStatus",
                        LeafType.ofEnum(
                                GitHubProjectV2StatusUpdateStatus::of, GitHubProjectV2StatusUpdateStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectV2StatusUpdateStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewLayout",
                        LeafType.ofEnum(GitHubProjectV2ViewLayout::of, GitHubProjectV2ViewLayout.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubProjectV2ViewLayout.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAllowedMergeMethods",
                        LeafType.ofEnum(
                                GitHubPullRequestAllowedMergeMethods::of,
                                GitHubPullRequestAllowedMergeMethods.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestAllowedMergeMethods.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationPolicy",
                        LeafType.ofEnum(
                                GitHubPullRequestCreationPolicy::of, GitHubPullRequestCreationPolicy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestCreationPolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod",
                        LeafType.ofEnum(GitHubPullRequestMergeMethod::of, GitHubPullRequestMergeMethod.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentState",
                        LeafType.ofEnum(
                                GitHubPullRequestReviewCommentState::of,
                                GitHubPullRequestReviewCommentState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestReviewCommentState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewDecision",
                        LeafType.ofEnum(
                                GitHubPullRequestReviewDecision::of, GitHubPullRequestReviewDecision.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestReviewDecision.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState",
                        LeafType.ofEnum(GitHubPullRequestReviewState::of, GitHubPullRequestReviewState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestReviewState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadResolutionReason",
                        LeafType.ofEnum(
                                GitHubPullRequestReviewThreadResolutionReason::of,
                                GitHubPullRequestReviewThreadResolutionReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestReviewThreadResolutionReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType",
                        LeafType.ofEnum(
                                GitHubPullRequestReviewThreadSubjectType::of,
                                GitHubPullRequestReviewThreadSubjectType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestReviewThreadSubjectType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState",
                        LeafType.ofEnum(GitHubPullRequestState::of, GitHubPullRequestState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubPullRequestState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent",
                        LeafType.ofEnum(GitHubReactionContent::of, GitHubReactionContent.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubReactionContent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAccessAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoAccessAuditEntryVisibility::of,
                                GitHubRepoAccessAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoAccessAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoAddMemberAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoAddMemberAuditEntryVisibility::of,
                                GitHubRepoAddMemberAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoAddMemberAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoArchivedAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoArchivedAuditEntryVisibility::of,
                                GitHubRepoArchivedAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoArchivedAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoChangeMergeSettingAuditEntryMergeType",
                        LeafType.ofEnum(
                                GitHubRepoChangeMergeSettingAuditEntryMergeType::of,
                                GitHubRepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoCreateAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoCreateAuditEntryVisibility::of,
                                GitHubRepoCreateAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoCreateAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoDestroyAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoDestroyAuditEntryVisibility::of,
                                GitHubRepoDestroyAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoDestroyAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepoRemoveMemberAuditEntryVisibility",
                        LeafType.ofEnum(
                                GitHubRepoRemoveMemberAuditEntryVisibility::of,
                                GitHubRepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValuesEditableBy",
                        LeafType.ofEnum(
                                GitHubRepositoryCustomPropertyValuesEditableBy::of,
                                GitHubRepositoryCustomPropertyValuesEditableBy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryCustomPropertyValuesEditableBy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimit",
                        LeafType.ofEnum(
                                GitHubRepositoryInteractionLimit::of, GitHubRepositoryInteractionLimit.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryInteractionLimit.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimitOrigin",
                        LeafType.ofEnum(
                                GitHubRepositoryInteractionLimitOrigin::of,
                                GitHubRepositoryInteractionLimitOrigin.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryInteractionLimitOrigin.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLockReason",
                        LeafType.ofEnum(GitHubRepositoryLockReason::of, GitHubRepositoryLockReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryLockReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission",
                        LeafType.ofEnum(GitHubRepositoryPermission::of, GitHubRepositoryPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType",
                        LeafType.ofEnum(GitHubRepositoryRuleType::of, GitHubRepositoryRuleType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryRuleType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorBypassMode",
                        LeafType.ofEnum(
                                GitHubRepositoryRulesetBypassActorBypassMode::of,
                                GitHubRepositoryRulesetBypassActorBypassMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryRulesetBypassActorBypassMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget",
                        LeafType.ofEnum(GitHubRepositoryRulesetTarget::of, GitHubRepositoryRulesetTarget.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryRulesetTarget.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility",
                        LeafType.ofEnum(GitHubRepositoryVisibility::of, GitHubRepositoryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyRelationship",
                        LeafType.ofEnum(
                                GitHubRepositoryVulnerabilityAlertDependencyRelationship::of,
                                GitHubRepositoryVulnerabilityAlertDependencyRelationship.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryVulnerabilityAlertDependencyRelationship.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyScope",
                        LeafType.ofEnum(
                                GitHubRepositoryVulnerabilityAlertDependencyScope::of,
                                GitHubRepositoryVulnerabilityAlertDependencyScope.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryVulnerabilityAlertDependencyScope.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertState",
                        LeafType.ofEnum(
                                GitHubRepositoryVulnerabilityAlertState::of,
                                GitHubRepositoryVulnerabilityAlertState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRepositoryVulnerabilityAlertState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleEnforcement",
                        LeafType.ofEnum(GitHubRuleEnforcement::of, GitHubRuleEnforcement.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubRuleEnforcement.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm",
                        LeafType.ofEnum(GitHubSamlDigestAlgorithm::of, GitHubSamlDigestAlgorithm.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSamlDigestAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlSignatureAlgorithm",
                        LeafType.ofEnum(GitHubSamlSignatureAlgorithm::of, GitHubSamlSignatureAlgorithm.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSamlSignatureAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification",
                        LeafType.ofEnum(
                                GitHubSecurityAdvisoryClassification::of,
                                GitHubSecurityAdvisoryClassification.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSecurityAdvisoryClassification.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem",
                        LeafType.ofEnum(
                                GitHubSecurityAdvisoryEcosystem::of, GitHubSecurityAdvisoryEcosystem.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSecurityAdvisoryEcosystem.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity",
                        LeafType.ofEnum(
                                GitHubSecurityAdvisorySeverity::of, GitHubSecurityAdvisorySeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSecurityAdvisorySeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountProvider",
                        LeafType.ofEnum(GitHubSocialAccountProvider::of, GitHubSocialAccountProvider.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSocialAccountProvider.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction",
                        LeafType.ofEnum(GitHubSponsorsActivityAction::of, GitHubSponsorsActivityAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSponsorsActivityAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalKind",
                        LeafType.ofEnum(GitHubSponsorsGoalKind::of, GitHubSponsorsGoalKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSponsorsGoalKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource",
                        LeafType.ofEnum(
                                GitHubSponsorshipPaymentSource::of, GitHubSponsorshipPaymentSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSponsorshipPaymentSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy",
                        LeafType.ofEnum(GitHubSponsorshipPrivacy::of, GitHubSponsorshipPrivacy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSponsorshipPrivacy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitMessage",
                        LeafType.ofEnum(
                                GitHubSquashMergeCommitMessage::of, GitHubSquashMergeCommitMessage.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSquashMergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitTitle",
                        LeafType.ofEnum(GitHubSquashMergeCommitTitle::of, GitHubSquashMergeCommitTitle.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSquashMergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState",
                        LeafType.ofEnum(GitHubStatusState::of, GitHubStatusState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState",
                        LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubSubscriptionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting",
                        LeafType.ofEnum(GitHubTeamNotificationSetting::of, GitHubTeamNotificationSetting.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubTeamNotificationSetting.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy",
                        LeafType.ofEnum(GitHubTeamPrivacy::of, GitHubTeamPrivacy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubTeamPrivacy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamReviewAssignmentAlgorithm",
                        LeafType.ofEnum(
                                GitHubTeamReviewAssignmentAlgorithm::of,
                                GitHubTeamReviewAssignmentAlgorithm.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubTeamReviewAssignmentAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionFormAction",
                        LeafType.ofEnum(
                                GitHubThreadSubscriptionFormAction::of,
                                GitHubThreadSubscriptionFormAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubThreadSubscriptionFormAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionState",
                        LeafType.ofEnum(GitHubThreadSubscriptionState::of, GitHubThreadSubscriptionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubThreadSubscriptionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubUserBlockDuration",
                        LeafType.ofEnum(GitHubUserBlockDuration::of, GitHubUserBlockDuration.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubUserBlockDuration.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubUserViewType",
                        LeafType.ofEnum(GitHubUserViewType::of, GitHubUserViewType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubUserViewType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowState",
                        LeafType.ofEnum(GitHubWorkflowState::of, GitHubWorkflowState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitHubWorkflowState.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final LeafType<?> type, final String json, final Object unrecognized) {
        final Object decoded = type.read(JsonMapper.builder().build().readTree(json));

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
