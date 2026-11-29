package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CheckAnnotationLevel;
import io.github.piotr_janczukowicz.github.graphql.model.CheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.CheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.CodeQualitySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.CommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.CommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.ComparisonStatus;
import io.github.piotr_janczukowicz.github.graphql.model.ContributionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffort;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewRequestReason;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewRunnerConfiguredBy;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewRunnerType;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewSeverity;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewSourceKind;
import io.github.piotr_janczukowicz.github.graphql.model.CustomPropertyValueType;
import io.github.piotr_janczukowicz.github.graphql.model.DeploymentProtectionRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.DeploymentReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.DeploymentState;
import io.github.piotr_janczukowicz.github.graphql.model.DeploymentStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.DiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.DiscussionStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseAllowPrivateRepositoryForkingPolicyValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseDefaultRepositoryPermissionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseDisallowedMethodsSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseEnabledDisabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseMembersCanCreateRepositoriesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseMembersCanMakePurchasesSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseServerUserAccountsUploadSyncState;
import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseTeamOrganizationSelectionType;
import io.github.piotr_janczukowicz.github.graphql.model.FileViewedState;
import io.github.piotr_janczukowicz.github.graphql.model.FundingPlatform;
import io.github.piotr_janczukowicz.github.graphql.model.GitSignatureState;
import io.github.piotr_janczukowicz.github.graphql.model.IpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.IpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.IpAllowListUserLevelEnforcementEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.IssueCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.IssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.IssueFieldDataType;
import io.github.piotr_janczukowicz.github.graphql.model.IssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.IssueFieldVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.IssueState;
import io.github.piotr_janczukowicz.github.graphql.model.IssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.IssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.LockReason;
import io.github.piotr_janczukowicz.github.graphql.model.MergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.MergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.MergeQueueEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.MergeQueueGroupingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.MergeQueueMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.MergeQueueMergingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.MergeStateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.MergeableState;
import io.github.piotr_janczukowicz.github.graphql.model.MigrationSourceType;
import io.github.piotr_janczukowicz.github.graphql.model.MigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.MilestoneState;
import io.github.piotr_janczukowicz.github.graphql.model.NotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.OIDCProviderType;
import io.github.piotr_janczukowicz.github.graphql.model.OauthApplicationCreateAuditEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.OperationType;
import io.github.piotr_janczukowicz.github.graphql.model.OrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.OrgAddMemberAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.OrgCreateAuditEntryBillingPlan;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRemoveBillingManagerAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRemoveMemberAuditEntryMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRemoveMemberAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRemoveOutsideCollaboratorAuditEntryMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRemoveOutsideCollaboratorAuditEntryReason;
import io.github.piotr_janczukowicz.github.graphql.model.OrgUpdateDefaultRepositoryPermissionAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.OrgUpdateMemberAuditEntryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyConflict;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewSettingsConflict;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationInvitationRole;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationInvitationType;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.PackageType;
import io.github.piotr_janczukowicz.github.graphql.model.PatchStatus;
import io.github.piotr_janczukowicz.github.graphql.model.PinnedDiscussionGradient;
import io.github.piotr_janczukowicz.github.graphql.model.PinnedDiscussionPattern;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardState;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnPurpose;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2FieldType;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ItemType;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2SingleSelectFieldOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2StatusUpdateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewLayout;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestAllowedMergeMethods;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewCommentState;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewDecision;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewThreadResolutionReason;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.ReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.RepoAccessAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepoAddMemberAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepoArchivedAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepoChangeMergeSettingAuditEntryMergeType;
import io.github.piotr_janczukowicz.github.graphql.model.RepoCreateAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepoDestroyAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepoRemoveMemberAuditEntryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCustomPropertyValuesEditableBy;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryInteractionLimit;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryInteractionLimitOrigin;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryVulnerabilityAlertDependencyRelationship;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryVulnerabilityAlertDependencyScope;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryVulnerabilityAlertState;
import io.github.piotr_janczukowicz.github.graphql.model.RuleEnforcement;
import io.github.piotr_janczukowicz.github.graphql.model.SamlDigestAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.SamlSignatureAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.SecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.SecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.SecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.SocialAccountProvider;
import io.github.piotr_janczukowicz.github.graphql.model.SponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.SponsorsGoalKind;
import io.github.piotr_janczukowicz.github.graphql.model.SponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.SponsorshipPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.SquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.SquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.StatusState;
import io.github.piotr_janczukowicz.github.graphql.model.SubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.TeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.TeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.TeamReviewAssignmentAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.ThreadSubscriptionFormAction;
import io.github.piotr_janczukowicz.github.graphql.model.ThreadSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.UserBlockDuration;
import io.github.piotr_janczukowicz.github.graphql.model.UserViewType;
import io.github.piotr_janczukowicz.github.graphql.model.WorkflowState;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class ReadEnumDecodeTest {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();

    private static Stream<Arguments> readEnums() {
        return Stream.of(
                Arguments.of(
                        "CheckAnnotationLevel",
                        ScalarType.enumeration(CheckAnnotationLevel::of, CheckAnnotationLevel.UNRECOGNIZED),
                        CheckAnnotationLevel.UNRECOGNIZED),
                Arguments.of(
                        "CheckConclusionState",
                        ScalarType.enumeration(CheckConclusionState::of, CheckConclusionState.UNRECOGNIZED),
                        CheckConclusionState.UNRECOGNIZED),
                Arguments.of(
                        "CheckStatusState",
                        ScalarType.enumeration(CheckStatusState::of, CheckStatusState.UNRECOGNIZED),
                        CheckStatusState.UNRECOGNIZED),
                Arguments.of(
                        "CodeQualitySeverity",
                        ScalarType.enumeration(CodeQualitySeverity::of, CodeQualitySeverity.UNRECOGNIZED),
                        CodeQualitySeverity.UNRECOGNIZED),
                Arguments.of(
                        "CommentAuthorAssociation",
                        ScalarType.enumeration(CommentAuthorAssociation::of, CommentAuthorAssociation.UNRECOGNIZED),
                        CommentAuthorAssociation.UNRECOGNIZED),
                Arguments.of(
                        "CommentCannotUpdateReason",
                        ScalarType.enumeration(CommentCannotUpdateReason::of, CommentCannotUpdateReason.UNRECOGNIZED),
                        CommentCannotUpdateReason.UNRECOGNIZED),
                Arguments.of(
                        "ComparisonStatus",
                        ScalarType.enumeration(ComparisonStatus::of, ComparisonStatus.UNRECOGNIZED),
                        ComparisonStatus.UNRECOGNIZED),
                Arguments.of(
                        "ContributionLevel",
                        ScalarType.enumeration(ContributionLevel::of, ContributionLevel.UNRECOGNIZED),
                        ContributionLevel.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewEffort",
                        ScalarType.enumeration(CopilotCodeReviewEffort::of, CopilotCodeReviewEffort.UNRECOGNIZED),
                        CopilotCodeReviewEffort.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewEffortLevel",
                        ScalarType.enumeration(
                                CopilotCodeReviewEffortLevel::of, CopilotCodeReviewEffortLevel.UNRECOGNIZED),
                        CopilotCodeReviewEffortLevel.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewRequestReason",
                        ScalarType.enumeration(
                                CopilotCodeReviewRequestReason::of, CopilotCodeReviewRequestReason.UNRECOGNIZED),
                        CopilotCodeReviewRequestReason.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewRunnerConfiguredBy",
                        ScalarType.enumeration(
                                CopilotCodeReviewRunnerConfiguredBy::of,
                                CopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED),
                        CopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewRunnerType",
                        ScalarType.enumeration(
                                CopilotCodeReviewRunnerType::of, CopilotCodeReviewRunnerType.UNRECOGNIZED),
                        CopilotCodeReviewRunnerType.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewSeverity",
                        ScalarType.enumeration(CopilotCodeReviewSeverity::of, CopilotCodeReviewSeverity.UNRECOGNIZED),
                        CopilotCodeReviewSeverity.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewSeverityFilter",
                        ScalarType.enumeration(
                                CopilotCodeReviewSeverityFilter::of, CopilotCodeReviewSeverityFilter.UNRECOGNIZED),
                        CopilotCodeReviewSeverityFilter.UNRECOGNIZED),
                Arguments.of(
                        "CopilotCodeReviewSourceKind",
                        ScalarType.enumeration(
                                CopilotCodeReviewSourceKind::of, CopilotCodeReviewSourceKind.UNRECOGNIZED),
                        CopilotCodeReviewSourceKind.UNRECOGNIZED),
                Arguments.of(
                        "CustomPropertyValueType",
                        ScalarType.enumeration(CustomPropertyValueType::of, CustomPropertyValueType.UNRECOGNIZED),
                        CustomPropertyValueType.UNRECOGNIZED),
                Arguments.of(
                        "DeploymentProtectionRuleType",
                        ScalarType.enumeration(
                                DeploymentProtectionRuleType::of, DeploymentProtectionRuleType.UNRECOGNIZED),
                        DeploymentProtectionRuleType.UNRECOGNIZED),
                Arguments.of(
                        "DeploymentReviewState",
                        ScalarType.enumeration(DeploymentReviewState::of, DeploymentReviewState.UNRECOGNIZED),
                        DeploymentReviewState.UNRECOGNIZED),
                Arguments.of(
                        "DeploymentState",
                        ScalarType.enumeration(DeploymentState::of, DeploymentState.UNRECOGNIZED),
                        DeploymentState.UNRECOGNIZED),
                Arguments.of(
                        "DeploymentStatusState",
                        ScalarType.enumeration(DeploymentStatusState::of, DeploymentStatusState.UNRECOGNIZED),
                        DeploymentStatusState.UNRECOGNIZED),
                Arguments.of(
                        "DiffSide", ScalarType.enumeration(DiffSide::of, DiffSide.UNRECOGNIZED), DiffSide.UNRECOGNIZED),
                Arguments.of(
                        "DiscussionStateReason",
                        ScalarType.enumeration(DiscussionStateReason::of, DiscussionStateReason.UNRECOGNIZED),
                        DiscussionStateReason.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseAdministratorRole",
                        ScalarType.enumeration(
                                EnterpriseAdministratorRole::of, EnterpriseAdministratorRole.UNRECOGNIZED),
                        EnterpriseAdministratorRole.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseAllowPrivateRepositoryForkingPolicyValue",
                        ScalarType.enumeration(
                                EnterpriseAllowPrivateRepositoryForkingPolicyValue::of,
                                EnterpriseAllowPrivateRepositoryForkingPolicyValue.UNRECOGNIZED),
                        EnterpriseAllowPrivateRepositoryForkingPolicyValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseCopilotCodeReviewPolicyState",
                        ScalarType.enumeration(
                                EnterpriseCopilotCodeReviewPolicyState::of,
                                EnterpriseCopilotCodeReviewPolicyState.UNRECOGNIZED),
                        EnterpriseCopilotCodeReviewPolicyState.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseDefaultRepositoryPermissionSettingValue",
                        ScalarType.enumeration(
                                EnterpriseDefaultRepositoryPermissionSettingValue::of,
                                EnterpriseDefaultRepositoryPermissionSettingValue.UNRECOGNIZED),
                        EnterpriseDefaultRepositoryPermissionSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseDisallowedMethodsSettingValue",
                        ScalarType.enumeration(
                                EnterpriseDisallowedMethodsSettingValue::of,
                                EnterpriseDisallowedMethodsSettingValue.UNRECOGNIZED),
                        EnterpriseDisallowedMethodsSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseEnabledDisabledSettingValue",
                        ScalarType.enumeration(
                                EnterpriseEnabledDisabledSettingValue::of,
                                EnterpriseEnabledDisabledSettingValue.UNRECOGNIZED),
                        EnterpriseEnabledDisabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseEnabledSettingValue",
                        ScalarType.enumeration(
                                EnterpriseEnabledSettingValue::of, EnterpriseEnabledSettingValue.UNRECOGNIZED),
                        EnterpriseEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseMembersCanCreateRepositoriesSettingValue",
                        ScalarType.enumeration(
                                EnterpriseMembersCanCreateRepositoriesSettingValue::of,
                                EnterpriseMembersCanCreateRepositoriesSettingValue.UNRECOGNIZED),
                        EnterpriseMembersCanCreateRepositoriesSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseMembersCanMakePurchasesSettingValue",
                        ScalarType.enumeration(
                                EnterpriseMembersCanMakePurchasesSettingValue::of,
                                EnterpriseMembersCanMakePurchasesSettingValue.UNRECOGNIZED),
                        EnterpriseMembersCanMakePurchasesSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseServerUserAccountsUploadSyncState",
                        ScalarType.enumeration(
                                EnterpriseServerUserAccountsUploadSyncState::of,
                                EnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED),
                        EnterpriseServerUserAccountsUploadSyncState.UNRECOGNIZED),
                Arguments.of(
                        "EnterpriseTeamOrganizationSelectionType",
                        ScalarType.enumeration(
                                EnterpriseTeamOrganizationSelectionType::of,
                                EnterpriseTeamOrganizationSelectionType.UNRECOGNIZED),
                        EnterpriseTeamOrganizationSelectionType.UNRECOGNIZED),
                Arguments.of(
                        "FileViewedState",
                        ScalarType.enumeration(FileViewedState::of, FileViewedState.UNRECOGNIZED),
                        FileViewedState.UNRECOGNIZED),
                Arguments.of(
                        "FundingPlatform",
                        ScalarType.enumeration(FundingPlatform::of, FundingPlatform.UNRECOGNIZED),
                        FundingPlatform.UNRECOGNIZED),
                Arguments.of(
                        "GitSignatureState",
                        ScalarType.enumeration(GitSignatureState::of, GitSignatureState.UNRECOGNIZED),
                        GitSignatureState.UNRECOGNIZED),
                Arguments.of(
                        "IpAllowListEnabledSettingValue",
                        ScalarType.enumeration(
                                IpAllowListEnabledSettingValue::of, IpAllowListEnabledSettingValue.UNRECOGNIZED),
                        IpAllowListEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "IpAllowListForInstalledAppsEnabledSettingValue",
                        ScalarType.enumeration(
                                IpAllowListForInstalledAppsEnabledSettingValue::of,
                                IpAllowListForInstalledAppsEnabledSettingValue.UNRECOGNIZED),
                        IpAllowListForInstalledAppsEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "IpAllowListUserLevelEnforcementEnabledSettingValue",
                        ScalarType.enumeration(
                                IpAllowListUserLevelEnforcementEnabledSettingValue::of,
                                IpAllowListUserLevelEnforcementEnabledSettingValue.UNRECOGNIZED),
                        IpAllowListUserLevelEnforcementEnabledSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "IssueCreationPolicy",
                        ScalarType.enumeration(IssueCreationPolicy::of, IssueCreationPolicy.UNRECOGNIZED),
                        IssueCreationPolicy.UNRECOGNIZED),
                Arguments.of(
                        "IssueEventConfidenceLevel",
                        ScalarType.enumeration(IssueEventConfidenceLevel::of, IssueEventConfidenceLevel.UNRECOGNIZED),
                        IssueEventConfidenceLevel.UNRECOGNIZED),
                Arguments.of(
                        "IssueFieldDataType",
                        ScalarType.enumeration(IssueFieldDataType::of, IssueFieldDataType.UNRECOGNIZED),
                        IssueFieldDataType.UNRECOGNIZED),
                Arguments.of(
                        "IssueFieldSingleSelectOptionColor",
                        ScalarType.enumeration(
                                IssueFieldSingleSelectOptionColor::of, IssueFieldSingleSelectOptionColor.UNRECOGNIZED),
                        IssueFieldSingleSelectOptionColor.UNRECOGNIZED),
                Arguments.of(
                        "IssueFieldVisibility",
                        ScalarType.enumeration(IssueFieldVisibility::of, IssueFieldVisibility.UNRECOGNIZED),
                        IssueFieldVisibility.UNRECOGNIZED),
                Arguments.of(
                        "IssueState",
                        ScalarType.enumeration(IssueState::of, IssueState.UNRECOGNIZED),
                        IssueState.UNRECOGNIZED),
                Arguments.of(
                        "IssueStateReason",
                        ScalarType.enumeration(IssueStateReason::of, IssueStateReason.UNRECOGNIZED),
                        IssueStateReason.UNRECOGNIZED),
                Arguments.of(
                        "IssueTypeColor",
                        ScalarType.enumeration(IssueTypeColor::of, IssueTypeColor.UNRECOGNIZED),
                        IssueTypeColor.UNRECOGNIZED),
                Arguments.of(
                        "LockReason",
                        ScalarType.enumeration(LockReason::of, LockReason.UNRECOGNIZED),
                        LockReason.UNRECOGNIZED),
                Arguments.of(
                        "MergeCommitMessage",
                        ScalarType.enumeration(MergeCommitMessage::of, MergeCommitMessage.UNRECOGNIZED),
                        MergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "MergeCommitTitle",
                        ScalarType.enumeration(MergeCommitTitle::of, MergeCommitTitle.UNRECOGNIZED),
                        MergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "MergeQueueEntryState",
                        ScalarType.enumeration(MergeQueueEntryState::of, MergeQueueEntryState.UNRECOGNIZED),
                        MergeQueueEntryState.UNRECOGNIZED),
                Arguments.of(
                        "MergeQueueGroupingStrategy",
                        ScalarType.enumeration(MergeQueueGroupingStrategy::of, MergeQueueGroupingStrategy.UNRECOGNIZED),
                        MergeQueueGroupingStrategy.UNRECOGNIZED),
                Arguments.of(
                        "MergeQueueMergeMethod",
                        ScalarType.enumeration(MergeQueueMergeMethod::of, MergeQueueMergeMethod.UNRECOGNIZED),
                        MergeQueueMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "MergeQueueMergingStrategy",
                        ScalarType.enumeration(MergeQueueMergingStrategy::of, MergeQueueMergingStrategy.UNRECOGNIZED),
                        MergeQueueMergingStrategy.UNRECOGNIZED),
                Arguments.of(
                        "MergeStateStatus",
                        ScalarType.enumeration(MergeStateStatus::of, MergeStateStatus.UNRECOGNIZED),
                        MergeStateStatus.UNRECOGNIZED),
                Arguments.of(
                        "MergeableState",
                        ScalarType.enumeration(MergeableState::of, MergeableState.UNRECOGNIZED),
                        MergeableState.UNRECOGNIZED),
                Arguments.of(
                        "MigrationSourceType",
                        ScalarType.enumeration(MigrationSourceType::of, MigrationSourceType.UNRECOGNIZED),
                        MigrationSourceType.UNRECOGNIZED),
                Arguments.of(
                        "MigrationState",
                        ScalarType.enumeration(MigrationState::of, MigrationState.UNRECOGNIZED),
                        MigrationState.UNRECOGNIZED),
                Arguments.of(
                        "MilestoneState",
                        ScalarType.enumeration(MilestoneState::of, MilestoneState.UNRECOGNIZED),
                        MilestoneState.UNRECOGNIZED),
                Arguments.of(
                        "NotificationRestrictionSettingValue",
                        ScalarType.enumeration(
                                NotificationRestrictionSettingValue::of,
                                NotificationRestrictionSettingValue.UNRECOGNIZED),
                        NotificationRestrictionSettingValue.UNRECOGNIZED),
                Arguments.of(
                        "OIDCProviderType",
                        ScalarType.enumeration(OIDCProviderType::of, OIDCProviderType.UNRECOGNIZED),
                        OIDCProviderType.UNRECOGNIZED),
                Arguments.of(
                        "OauthApplicationCreateAuditEntryState",
                        ScalarType.enumeration(
                                OauthApplicationCreateAuditEntryState::of,
                                OauthApplicationCreateAuditEntryState.UNRECOGNIZED),
                        OauthApplicationCreateAuditEntryState.UNRECOGNIZED),
                Arguments.of(
                        "OperationType",
                        ScalarType.enumeration(OperationType::of, OperationType.UNRECOGNIZED),
                        OperationType.UNRECOGNIZED),
                Arguments.of(
                        "OrderDirection",
                        ScalarType.enumeration(OrderDirection::of, OrderDirection.UNRECOGNIZED),
                        OrderDirection.UNRECOGNIZED),
                Arguments.of(
                        "OrgAddMemberAuditEntryPermission",
                        ScalarType.enumeration(
                                OrgAddMemberAuditEntryPermission::of, OrgAddMemberAuditEntryPermission.UNRECOGNIZED),
                        OrgAddMemberAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "OrgCreateAuditEntryBillingPlan",
                        ScalarType.enumeration(
                                OrgCreateAuditEntryBillingPlan::of, OrgCreateAuditEntryBillingPlan.UNRECOGNIZED),
                        OrgCreateAuditEntryBillingPlan.UNRECOGNIZED),
                Arguments.of(
                        "OrgRemoveBillingManagerAuditEntryReason",
                        ScalarType.enumeration(
                                OrgRemoveBillingManagerAuditEntryReason::of,
                                OrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED),
                        OrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "OrgRemoveMemberAuditEntryMembershipType",
                        ScalarType.enumeration(
                                OrgRemoveMemberAuditEntryMembershipType::of,
                                OrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED),
                        OrgRemoveMemberAuditEntryMembershipType.UNRECOGNIZED),
                Arguments.of(
                        "OrgRemoveMemberAuditEntryReason",
                        ScalarType.enumeration(
                                OrgRemoveMemberAuditEntryReason::of, OrgRemoveMemberAuditEntryReason.UNRECOGNIZED),
                        OrgRemoveMemberAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "OrgRemoveOutsideCollaboratorAuditEntryMembershipType",
                        ScalarType.enumeration(
                                OrgRemoveOutsideCollaboratorAuditEntryMembershipType::of,
                                OrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED),
                        OrgRemoveOutsideCollaboratorAuditEntryMembershipType.UNRECOGNIZED),
                Arguments.of(
                        "OrgRemoveOutsideCollaboratorAuditEntryReason",
                        ScalarType.enumeration(
                                OrgRemoveOutsideCollaboratorAuditEntryReason::of,
                                OrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED),
                        OrgRemoveOutsideCollaboratorAuditEntryReason.UNRECOGNIZED),
                Arguments.of(
                        "OrgUpdateDefaultRepositoryPermissionAuditEntryPermission",
                        ScalarType.enumeration(
                                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission::of,
                                OrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED),
                        OrgUpdateDefaultRepositoryPermissionAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "OrgUpdateMemberAuditEntryPermission",
                        ScalarType.enumeration(
                                OrgUpdateMemberAuditEntryPermission::of,
                                OrgUpdateMemberAuditEntryPermission.UNRECOGNIZED),
                        OrgUpdateMemberAuditEntryPermission.UNRECOGNIZED),
                Arguments.of(
                        "OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility",
                        ScalarType.enumeration(
                                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::of,
                                OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED),
                        OrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationCopilotCodeReviewPolicyConflict",
                        ScalarType.enumeration(
                                OrganizationCopilotCodeReviewPolicyConflict::of,
                                OrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED),
                        OrganizationCopilotCodeReviewPolicyConflict.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationCopilotCodeReviewPolicyManager",
                        ScalarType.enumeration(
                                OrganizationCopilotCodeReviewPolicyManager::of,
                                OrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED),
                        OrganizationCopilotCodeReviewPolicyManager.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationCopilotCodeReviewPolicyState",
                        ScalarType.enumeration(
                                OrganizationCopilotCodeReviewPolicyState::of,
                                OrganizationCopilotCodeReviewPolicyState.UNRECOGNIZED),
                        OrganizationCopilotCodeReviewPolicyState.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationCopilotCodeReviewSettingsConflict",
                        ScalarType.enumeration(
                                OrganizationCopilotCodeReviewSettingsConflict::of,
                                OrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED),
                        OrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationInvitationRole",
                        ScalarType.enumeration(OrganizationInvitationRole::of, OrganizationInvitationRole.UNRECOGNIZED),
                        OrganizationInvitationRole.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationInvitationSource",
                        ScalarType.enumeration(
                                OrganizationInvitationSource::of, OrganizationInvitationSource.UNRECOGNIZED),
                        OrganizationInvitationSource.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationInvitationType",
                        ScalarType.enumeration(OrganizationInvitationType::of, OrganizationInvitationType.UNRECOGNIZED),
                        OrganizationInvitationType.UNRECOGNIZED),
                Arguments.of(
                        "OrganizationMigrationState",
                        ScalarType.enumeration(OrganizationMigrationState::of, OrganizationMigrationState.UNRECOGNIZED),
                        OrganizationMigrationState.UNRECOGNIZED),
                Arguments.of(
                        "PackageType",
                        ScalarType.enumeration(PackageType::of, PackageType.UNRECOGNIZED),
                        PackageType.UNRECOGNIZED),
                Arguments.of(
                        "PatchStatus",
                        ScalarType.enumeration(PatchStatus::of, PatchStatus.UNRECOGNIZED),
                        PatchStatus.UNRECOGNIZED),
                Arguments.of(
                        "PinnedDiscussionGradient",
                        ScalarType.enumeration(PinnedDiscussionGradient::of, PinnedDiscussionGradient.UNRECOGNIZED),
                        PinnedDiscussionGradient.UNRECOGNIZED),
                Arguments.of(
                        "PinnedDiscussionPattern",
                        ScalarType.enumeration(PinnedDiscussionPattern::of, PinnedDiscussionPattern.UNRECOGNIZED),
                        PinnedDiscussionPattern.UNRECOGNIZED),
                Arguments.of(
                        "ProjectCardState",
                        ScalarType.enumeration(ProjectCardState::of, ProjectCardState.UNRECOGNIZED),
                        ProjectCardState.UNRECOGNIZED),
                Arguments.of(
                        "ProjectColumnPurpose",
                        ScalarType.enumeration(ProjectColumnPurpose::of, ProjectColumnPurpose.UNRECOGNIZED),
                        ProjectColumnPurpose.UNRECOGNIZED),
                Arguments.of(
                        "ProjectState",
                        ScalarType.enumeration(ProjectState::of, ProjectState.UNRECOGNIZED),
                        ProjectState.UNRECOGNIZED),
                Arguments.of(
                        "ProjectV2FieldType",
                        ScalarType.enumeration(ProjectV2FieldType::of, ProjectV2FieldType.UNRECOGNIZED),
                        ProjectV2FieldType.UNRECOGNIZED),
                Arguments.of(
                        "ProjectV2ItemType",
                        ScalarType.enumeration(ProjectV2ItemType::of, ProjectV2ItemType.UNRECOGNIZED),
                        ProjectV2ItemType.UNRECOGNIZED),
                Arguments.of(
                        "ProjectV2SingleSelectFieldOptionColor",
                        ScalarType.enumeration(
                                ProjectV2SingleSelectFieldOptionColor::of,
                                ProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED),
                        ProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED),
                Arguments.of(
                        "ProjectV2StatusUpdateStatus",
                        ScalarType.enumeration(
                                ProjectV2StatusUpdateStatus::of, ProjectV2StatusUpdateStatus.UNRECOGNIZED),
                        ProjectV2StatusUpdateStatus.UNRECOGNIZED),
                Arguments.of(
                        "ProjectV2ViewLayout",
                        ScalarType.enumeration(ProjectV2ViewLayout::of, ProjectV2ViewLayout.UNRECOGNIZED),
                        ProjectV2ViewLayout.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestAllowedMergeMethods",
                        ScalarType.enumeration(
                                PullRequestAllowedMergeMethods::of, PullRequestAllowedMergeMethods.UNRECOGNIZED),
                        PullRequestAllowedMergeMethods.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestCreationPolicy",
                        ScalarType.enumeration(PullRequestCreationPolicy::of, PullRequestCreationPolicy.UNRECOGNIZED),
                        PullRequestCreationPolicy.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestMergeMethod",
                        ScalarType.enumeration(PullRequestMergeMethod::of, PullRequestMergeMethod.UNRECOGNIZED),
                        PullRequestMergeMethod.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestReviewCommentState",
                        ScalarType.enumeration(
                                PullRequestReviewCommentState::of, PullRequestReviewCommentState.UNRECOGNIZED),
                        PullRequestReviewCommentState.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestReviewDecision",
                        ScalarType.enumeration(PullRequestReviewDecision::of, PullRequestReviewDecision.UNRECOGNIZED),
                        PullRequestReviewDecision.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestReviewState",
                        ScalarType.enumeration(PullRequestReviewState::of, PullRequestReviewState.UNRECOGNIZED),
                        PullRequestReviewState.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestReviewThreadResolutionReason",
                        ScalarType.enumeration(
                                PullRequestReviewThreadResolutionReason::of,
                                PullRequestReviewThreadResolutionReason.UNRECOGNIZED),
                        PullRequestReviewThreadResolutionReason.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestReviewThreadSubjectType",
                        ScalarType.enumeration(
                                PullRequestReviewThreadSubjectType::of,
                                PullRequestReviewThreadSubjectType.UNRECOGNIZED),
                        PullRequestReviewThreadSubjectType.UNRECOGNIZED),
                Arguments.of(
                        "PullRequestState",
                        ScalarType.enumeration(PullRequestState::of, PullRequestState.UNRECOGNIZED),
                        PullRequestState.UNRECOGNIZED),
                Arguments.of(
                        "ReactionContent",
                        ScalarType.enumeration(ReactionContent::of, ReactionContent.UNRECOGNIZED),
                        ReactionContent.UNRECOGNIZED),
                Arguments.of(
                        "RepoAccessAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoAccessAuditEntryVisibility::of, RepoAccessAuditEntryVisibility.UNRECOGNIZED),
                        RepoAccessAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepoAddMemberAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoAddMemberAuditEntryVisibility::of, RepoAddMemberAuditEntryVisibility.UNRECOGNIZED),
                        RepoAddMemberAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepoArchivedAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoArchivedAuditEntryVisibility::of, RepoArchivedAuditEntryVisibility.UNRECOGNIZED),
                        RepoArchivedAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepoChangeMergeSettingAuditEntryMergeType",
                        ScalarType.enumeration(
                                RepoChangeMergeSettingAuditEntryMergeType::of,
                                RepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED),
                        RepoChangeMergeSettingAuditEntryMergeType.UNRECOGNIZED),
                Arguments.of(
                        "RepoCreateAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoCreateAuditEntryVisibility::of, RepoCreateAuditEntryVisibility.UNRECOGNIZED),
                        RepoCreateAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepoDestroyAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoDestroyAuditEntryVisibility::of, RepoDestroyAuditEntryVisibility.UNRECOGNIZED),
                        RepoDestroyAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepoRemoveMemberAuditEntryVisibility",
                        ScalarType.enumeration(
                                RepoRemoveMemberAuditEntryVisibility::of,
                                RepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED),
                        RepoRemoveMemberAuditEntryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryCustomPropertyValuesEditableBy",
                        ScalarType.enumeration(
                                RepositoryCustomPropertyValuesEditableBy::of,
                                RepositoryCustomPropertyValuesEditableBy.UNRECOGNIZED),
                        RepositoryCustomPropertyValuesEditableBy.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryInteractionLimit",
                        ScalarType.enumeration(RepositoryInteractionLimit::of, RepositoryInteractionLimit.UNRECOGNIZED),
                        RepositoryInteractionLimit.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryInteractionLimitOrigin",
                        ScalarType.enumeration(
                                RepositoryInteractionLimitOrigin::of, RepositoryInteractionLimitOrigin.UNRECOGNIZED),
                        RepositoryInteractionLimitOrigin.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryLockReason",
                        ScalarType.enumeration(RepositoryLockReason::of, RepositoryLockReason.UNRECOGNIZED),
                        RepositoryLockReason.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryPermission",
                        ScalarType.enumeration(RepositoryPermission::of, RepositoryPermission.UNRECOGNIZED),
                        RepositoryPermission.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryRuleType",
                        ScalarType.enumeration(RepositoryRuleType::of, RepositoryRuleType.UNRECOGNIZED),
                        RepositoryRuleType.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryRulesetBypassActorBypassMode",
                        ScalarType.enumeration(
                                RepositoryRulesetBypassActorBypassMode::of,
                                RepositoryRulesetBypassActorBypassMode.UNRECOGNIZED),
                        RepositoryRulesetBypassActorBypassMode.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryRulesetTarget",
                        ScalarType.enumeration(RepositoryRulesetTarget::of, RepositoryRulesetTarget.UNRECOGNIZED),
                        RepositoryRulesetTarget.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryVisibility",
                        ScalarType.enumeration(RepositoryVisibility::of, RepositoryVisibility.UNRECOGNIZED),
                        RepositoryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryVulnerabilityAlertDependencyRelationship",
                        ScalarType.enumeration(
                                RepositoryVulnerabilityAlertDependencyRelationship::of,
                                RepositoryVulnerabilityAlertDependencyRelationship.UNRECOGNIZED),
                        RepositoryVulnerabilityAlertDependencyRelationship.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryVulnerabilityAlertDependencyScope",
                        ScalarType.enumeration(
                                RepositoryVulnerabilityAlertDependencyScope::of,
                                RepositoryVulnerabilityAlertDependencyScope.UNRECOGNIZED),
                        RepositoryVulnerabilityAlertDependencyScope.UNRECOGNIZED),
                Arguments.of(
                        "RepositoryVulnerabilityAlertState",
                        ScalarType.enumeration(
                                RepositoryVulnerabilityAlertState::of, RepositoryVulnerabilityAlertState.UNRECOGNIZED),
                        RepositoryVulnerabilityAlertState.UNRECOGNIZED),
                Arguments.of(
                        "RuleEnforcement",
                        ScalarType.enumeration(RuleEnforcement::of, RuleEnforcement.UNRECOGNIZED),
                        RuleEnforcement.UNRECOGNIZED),
                Arguments.of(
                        "SamlDigestAlgorithm",
                        ScalarType.enumeration(SamlDigestAlgorithm::of, SamlDigestAlgorithm.UNRECOGNIZED),
                        SamlDigestAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "SamlSignatureAlgorithm",
                        ScalarType.enumeration(SamlSignatureAlgorithm::of, SamlSignatureAlgorithm.UNRECOGNIZED),
                        SamlSignatureAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "SecurityAdvisoryClassification",
                        ScalarType.enumeration(
                                SecurityAdvisoryClassification::of, SecurityAdvisoryClassification.UNRECOGNIZED),
                        SecurityAdvisoryClassification.UNRECOGNIZED),
                Arguments.of(
                        "SecurityAdvisoryEcosystem",
                        ScalarType.enumeration(SecurityAdvisoryEcosystem::of, SecurityAdvisoryEcosystem.UNRECOGNIZED),
                        SecurityAdvisoryEcosystem.UNRECOGNIZED),
                Arguments.of(
                        "SecurityAdvisorySeverity",
                        ScalarType.enumeration(SecurityAdvisorySeverity::of, SecurityAdvisorySeverity.UNRECOGNIZED),
                        SecurityAdvisorySeverity.UNRECOGNIZED),
                Arguments.of(
                        "SocialAccountProvider",
                        ScalarType.enumeration(SocialAccountProvider::of, SocialAccountProvider.UNRECOGNIZED),
                        SocialAccountProvider.UNRECOGNIZED),
                Arguments.of(
                        "SponsorsActivityAction",
                        ScalarType.enumeration(SponsorsActivityAction::of, SponsorsActivityAction.UNRECOGNIZED),
                        SponsorsActivityAction.UNRECOGNIZED),
                Arguments.of(
                        "SponsorsGoalKind",
                        ScalarType.enumeration(SponsorsGoalKind::of, SponsorsGoalKind.UNRECOGNIZED),
                        SponsorsGoalKind.UNRECOGNIZED),
                Arguments.of(
                        "SponsorshipPaymentSource",
                        ScalarType.enumeration(SponsorshipPaymentSource::of, SponsorshipPaymentSource.UNRECOGNIZED),
                        SponsorshipPaymentSource.UNRECOGNIZED),
                Arguments.of(
                        "SponsorshipPrivacy",
                        ScalarType.enumeration(SponsorshipPrivacy::of, SponsorshipPrivacy.UNRECOGNIZED),
                        SponsorshipPrivacy.UNRECOGNIZED),
                Arguments.of(
                        "SquashMergeCommitMessage",
                        ScalarType.enumeration(SquashMergeCommitMessage::of, SquashMergeCommitMessage.UNRECOGNIZED),
                        SquashMergeCommitMessage.UNRECOGNIZED),
                Arguments.of(
                        "SquashMergeCommitTitle",
                        ScalarType.enumeration(SquashMergeCommitTitle::of, SquashMergeCommitTitle.UNRECOGNIZED),
                        SquashMergeCommitTitle.UNRECOGNIZED),
                Arguments.of(
                        "StatusState",
                        ScalarType.enumeration(StatusState::of, StatusState.UNRECOGNIZED),
                        StatusState.UNRECOGNIZED),
                Arguments.of(
                        "SubscriptionState",
                        ScalarType.enumeration(SubscriptionState::of, SubscriptionState.UNRECOGNIZED),
                        SubscriptionState.UNRECOGNIZED),
                Arguments.of(
                        "TeamNotificationSetting",
                        ScalarType.enumeration(TeamNotificationSetting::of, TeamNotificationSetting.UNRECOGNIZED),
                        TeamNotificationSetting.UNRECOGNIZED),
                Arguments.of(
                        "TeamPrivacy",
                        ScalarType.enumeration(TeamPrivacy::of, TeamPrivacy.UNRECOGNIZED),
                        TeamPrivacy.UNRECOGNIZED),
                Arguments.of(
                        "TeamReviewAssignmentAlgorithm",
                        ScalarType.enumeration(
                                TeamReviewAssignmentAlgorithm::of, TeamReviewAssignmentAlgorithm.UNRECOGNIZED),
                        TeamReviewAssignmentAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "ThreadSubscriptionFormAction",
                        ScalarType.enumeration(
                                ThreadSubscriptionFormAction::of, ThreadSubscriptionFormAction.UNRECOGNIZED),
                        ThreadSubscriptionFormAction.UNRECOGNIZED),
                Arguments.of(
                        "ThreadSubscriptionState",
                        ScalarType.enumeration(ThreadSubscriptionState::of, ThreadSubscriptionState.UNRECOGNIZED),
                        ThreadSubscriptionState.UNRECOGNIZED),
                Arguments.of(
                        "UserBlockDuration",
                        ScalarType.enumeration(UserBlockDuration::of, UserBlockDuration.UNRECOGNIZED),
                        UserBlockDuration.UNRECOGNIZED),
                Arguments.of(
                        "UserViewType",
                        ScalarType.enumeration(UserViewType::of, UserViewType.UNRECOGNIZED),
                        UserViewType.UNRECOGNIZED),
                Arguments.of(
                        "WorkflowState",
                        ScalarType.enumeration(WorkflowState::of, WorkflowState.UNRECOGNIZED),
                        WorkflowState.UNRECOGNIZED));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("readEnums")
    void read_shouldReturnUnrecognized_whenTheWireValueIsUnknown(
            final String name, final ScalarType<?> type, final Object unrecognized) {
        final Object read = type.read(MAPPER.readTree("\"__unknown__\""));

        assertThat(read).isEqualTo(unrecognized);
    }
}
