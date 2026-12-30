package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@SuppressWarnings("PMD.LinguisticNaming")
public interface GitHubMutationSelector {

    <R extends @Nullable Object> @Nullable R abortQueuedMigrations(
            GitHubAbortQueuedMigrationsInput input, Function<GitHubAbortQueuedMigrationsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R abortRepositoryMigration(
            GitHubAbortRepositoryMigrationInput input,
            Function<GitHubAbortRepositoryMigrationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R acceptEnterpriseAdministratorInvitation(
            GitHubAcceptEnterpriseAdministratorInvitationInput input,
            Function<GitHubAcceptEnterpriseAdministratorInvitationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R acceptEnterpriseMemberInvitation(
            GitHubAcceptEnterpriseMemberInvitationInput input,
            Function<GitHubAcceptEnterpriseMemberInvitationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R acceptTopicSuggestion(
            GitHubAcceptTopicSuggestionInput input, Function<GitHubAcceptTopicSuggestionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R accessUserNamespaceRepository(
            GitHubAccessUserNamespaceRepositoryInput input,
            Function<GitHubAccessUserNamespaceRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addAssigneesToAssignable(
            GitHubAddAssigneesToAssignableInput input,
            Function<GitHubAddAssigneesToAssignablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addBlockedBy(
            GitHubAddBlockedByInput input, Function<GitHubAddBlockedByPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addCloseIssueReferences(
            GitHubAddCloseIssueReferencesInput input,
            Function<GitHubAddCloseIssueReferencesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addComment(
            GitHubAddCommentInput input, Function<GitHubAddCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addDiscussionComment(
            GitHubAddDiscussionCommentInput input, Function<GitHubAddDiscussionCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addDiscussionPollVote(
            GitHubAddDiscussionPollVoteInput input, Function<GitHubAddDiscussionPollVotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addEnterpriseOrganizationMember(
            GitHubAddEnterpriseOrganizationMemberInput input,
            Function<GitHubAddEnterpriseOrganizationMemberPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addEnterpriseSupportEntitlement(
            GitHubAddEnterpriseSupportEntitlementInput input,
            Function<GitHubAddEnterpriseSupportEntitlementPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addLabelsToLabelable(
            GitHubAddLabelsToLabelableInput input, Function<GitHubAddLabelsToLabelablePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R addProjectCard(
            GitHubAddProjectCardInput input, Function<GitHubAddProjectCardPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R addProjectColumn(
            GitHubAddProjectColumnInput input, Function<GitHubAddProjectColumnPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addProjectV2DraftIssue(
            GitHubAddProjectV2DraftIssueInput input,
            Function<GitHubAddProjectV2DraftIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addProjectV2ItemById(
            GitHubAddProjectV2ItemByIdInput input, Function<GitHubAddProjectV2ItemByIdPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addPullRequestCreationCapBypassUsers(
            GitHubAddPullRequestCreationCapBypassUsersInput input,
            Function<GitHubAddPullRequestCreationCapBypassUsersPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addPullRequestReview(
            GitHubAddPullRequestReviewInput input, Function<GitHubAddPullRequestReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addPullRequestReviewComment(
            GitHubAddPullRequestReviewCommentInput input,
            Function<GitHubAddPullRequestReviewCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addPullRequestReviewThread(
            GitHubAddPullRequestReviewThreadInput input,
            Function<GitHubAddPullRequestReviewThreadPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addPullRequestReviewThreadReply(
            GitHubAddPullRequestReviewThreadReplyInput input,
            Function<GitHubAddPullRequestReviewThreadReplyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addReaction(
            GitHubAddReactionInput input, Function<GitHubAddReactionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addRelatesTo(
            GitHubAddRelatesToInput input, Function<GitHubAddRelatesToPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addStar(
            GitHubAddStarInput input, Function<GitHubAddStarPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addSubIssue(
            GitHubAddSubIssueInput input, Function<GitHubAddSubIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addUpvote(
            GitHubAddUpvoteInput input, Function<GitHubAddUpvotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addVerifiableDomain(
            GitHubAddVerifiableDomainInput input, Function<GitHubAddVerifiableDomainPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R applyPendingIssueSuggestions(
            GitHubApplyPendingIssueSuggestionsInput input,
            Function<GitHubApplyPendingIssueSuggestionsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R approveDeployments(
            GitHubApproveDeploymentsInput input, Function<GitHubApproveDeploymentsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R approveVerifiableDomain(
            GitHubApproveVerifiableDomainInput input,
            Function<GitHubApproveVerifiableDomainPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R archiveProjectV2Item(
            GitHubArchiveProjectV2ItemInput input, Function<GitHubArchiveProjectV2ItemPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R archivePullRequest(
            GitHubArchivePullRequestInput input, Function<GitHubArchivePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R archiveRepository(
            GitHubArchiveRepositoryInput input, Function<GitHubArchiveRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cancelEnterpriseAdminInvitation(
            GitHubCancelEnterpriseAdminInvitationInput input,
            Function<GitHubCancelEnterpriseAdminInvitationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cancelEnterpriseMemberInvitation(
            GitHubCancelEnterpriseMemberInvitationInput input,
            Function<GitHubCancelEnterpriseMemberInvitationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cancelSponsorship(
            GitHubCancelSponsorshipInput input, Function<GitHubCancelSponsorshipPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R changeUserStatus(
            GitHubChangeUserStatusInput input, Function<GitHubChangeUserStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clearLabelsFromLabelable(
            GitHubClearLabelsFromLabelableInput input,
            Function<GitHubClearLabelsFromLabelablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clearProjectV2ItemFieldValue(
            GitHubClearProjectV2ItemFieldValueInput input,
            Function<GitHubClearProjectV2ItemFieldValuePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R cloneProject(
            GitHubCloneProjectInput input, Function<GitHubCloneProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cloneTemplateRepository(
            GitHubCloneTemplateRepositoryInput input,
            Function<GitHubCloneTemplateRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R closeDiscussion(
            GitHubCloseDiscussionInput input, Function<GitHubCloseDiscussionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R closeIssue(
            GitHubCloseIssueInput input, Function<GitHubCloseIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R closePullRequest(
            GitHubClosePullRequestInput input, Function<GitHubClosePullRequestPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R convertProjectCardNoteToIssue(
            GitHubConvertProjectCardNoteToIssueInput input,
            Function<GitHubConvertProjectCardNoteToIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R convertProjectV2DraftIssueItemToIssue(
            GitHubConvertProjectV2DraftIssueItemToIssueInput input,
            Function<GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R convertPullRequestToDraft(
            GitHubConvertPullRequestToDraftInput input,
            Function<GitHubConvertPullRequestToDraftPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R copyProjectV2(
            GitHubCopyProjectV2Input input, Function<GitHubCopyProjectV2PayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createAttributionInvitation(
            GitHubCreateAttributionInvitationInput input,
            Function<GitHubCreateAttributionInvitationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createBranchProtectionRule(
            GitHubCreateBranchProtectionRuleInput input,
            Function<GitHubCreateBranchProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createCheckRun(
            GitHubCreateCheckRunInput input, Function<GitHubCreateCheckRunPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createCheckSuite(
            GitHubCreateCheckSuiteInput input, Function<GitHubCreateCheckSuitePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createCommitOnBranch(
            GitHubCreateCommitOnBranchInput input, Function<GitHubCreateCommitOnBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createDeployment(
            GitHubCreateDeploymentInput input, Function<GitHubCreateDeploymentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createDeploymentStatus(
            GitHubCreateDeploymentStatusInput input,
            Function<GitHubCreateDeploymentStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createDiscussion(
            GitHubCreateDiscussionInput input, Function<GitHubCreateDiscussionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createEnterpriseOrganization(
            GitHubCreateEnterpriseOrganizationInput input,
            Function<GitHubCreateEnterpriseOrganizationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createEnvironment(
            GitHubCreateEnvironmentInput input, Function<GitHubCreateEnvironmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIpAllowListEntry(
            GitHubCreateIpAllowListEntryInput input,
            Function<GitHubCreateIpAllowListEntryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIssue(
            GitHubCreateIssueInput input, Function<GitHubCreateIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIssueField(
            GitHubCreateIssueFieldInput input, Function<GitHubCreateIssueFieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIssueFieldValue(
            GitHubCreateIssueFieldValueInput input, Function<GitHubCreateIssueFieldValuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIssueType(
            GitHubCreateIssueTypeInput input, Function<GitHubCreateIssueTypePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createLabel(
            GitHubCreateLabelInput input, Function<GitHubCreateLabelPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createLinkedBranch(
            GitHubCreateLinkedBranchInput input, Function<GitHubCreateLinkedBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createMigrationSource(
            GitHubCreateMigrationSourceInput input, Function<GitHubCreateMigrationSourcePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R createProject(
            GitHubCreateProjectInput input, Function<GitHubCreateProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createProjectV2(
            GitHubCreateProjectV2Input input, Function<GitHubCreateProjectV2PayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createProjectV2Field(
            GitHubCreateProjectV2FieldInput input, Function<GitHubCreateProjectV2FieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createProjectV2IssueField(
            GitHubCreateProjectV2IssueFieldInput input,
            Function<GitHubCreateProjectV2IssueFieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createProjectV2StatusUpdate(
            GitHubCreateProjectV2StatusUpdateInput input,
            Function<GitHubCreateProjectV2StatusUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createProjectV2View(
            GitHubCreateProjectV2ViewInput input, Function<GitHubCreateProjectV2ViewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createPullRequest(
            GitHubCreatePullRequestInput input, Function<GitHubCreatePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createRef(
            GitHubCreateRefInput input, Function<GitHubCreateRefPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createRepository(
            GitHubCreateRepositoryInput input, Function<GitHubCreateRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createRepositoryCustomProperty(
            GitHubCreateRepositoryCustomPropertyInput input,
            Function<GitHubCreateRepositoryCustomPropertyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createRepositoryRuleset(
            GitHubCreateRepositoryRulesetInput input,
            Function<GitHubCreateRepositoryRulesetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createSponsorsListing(
            GitHubCreateSponsorsListingInput input, Function<GitHubCreateSponsorsListingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createSponsorsTier(
            GitHubCreateSponsorsTierInput input, Function<GitHubCreateSponsorsTierPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createSponsorship(
            GitHubCreateSponsorshipInput input, Function<GitHubCreateSponsorshipPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createSponsorships(
            GitHubCreateSponsorshipsInput input, Function<GitHubCreateSponsorshipsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createUserList(
            GitHubCreateUserListInput input, Function<GitHubCreateUserListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R declineTopicSuggestion(
            GitHubDeclineTopicSuggestionInput input,
            Function<GitHubDeclineTopicSuggestionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteBranchProtectionRule(
            GitHubDeleteBranchProtectionRuleInput input,
            Function<GitHubDeleteBranchProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteDeployment(
            GitHubDeleteDeploymentInput input, Function<GitHubDeleteDeploymentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteDiscussion(
            GitHubDeleteDiscussionInput input, Function<GitHubDeleteDiscussionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteDiscussionComment(
            GitHubDeleteDiscussionCommentInput input,
            Function<GitHubDeleteDiscussionCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteEnvironment(
            GitHubDeleteEnvironmentInput input, Function<GitHubDeleteEnvironmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIpAllowListEntry(
            GitHubDeleteIpAllowListEntryInput input,
            Function<GitHubDeleteIpAllowListEntryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIssue(
            GitHubDeleteIssueInput input, Function<GitHubDeleteIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIssueComment(
            GitHubDeleteIssueCommentInput input, Function<GitHubDeleteIssueCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIssueField(
            GitHubDeleteIssueFieldInput input, Function<GitHubDeleteIssueFieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIssueFieldValue(
            GitHubDeleteIssueFieldValueInput input, Function<GitHubDeleteIssueFieldValuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteIssueType(
            GitHubDeleteIssueTypeInput input, Function<GitHubDeleteIssueTypePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteLabel(
            GitHubDeleteLabelInput input, Function<GitHubDeleteLabelPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteLinkedBranch(
            GitHubDeleteLinkedBranchInput input, Function<GitHubDeleteLinkedBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deletePackageVersion(
            GitHubDeletePackageVersionInput input, Function<GitHubDeletePackageVersionPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R deleteProject(
            GitHubDeleteProjectInput input, Function<GitHubDeleteProjectPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R deleteProjectCard(
            GitHubDeleteProjectCardInput input, Function<GitHubDeleteProjectCardPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R deleteProjectColumn(
            GitHubDeleteProjectColumnInput input, Function<GitHubDeleteProjectColumnPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2(
            GitHubDeleteProjectV2Input input, Function<GitHubDeleteProjectV2PayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2Field(
            GitHubDeleteProjectV2FieldInput input, Function<GitHubDeleteProjectV2FieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2Item(
            GitHubDeleteProjectV2ItemInput input, Function<GitHubDeleteProjectV2ItemPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2StatusUpdate(
            GitHubDeleteProjectV2StatusUpdateInput input,
            Function<GitHubDeleteProjectV2StatusUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2View(
            GitHubDeleteProjectV2ViewInput input, Function<GitHubDeleteProjectV2ViewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteProjectV2Workflow(
            GitHubDeleteProjectV2WorkflowInput input,
            Function<GitHubDeleteProjectV2WorkflowPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deletePullRequestReview(
            GitHubDeletePullRequestReviewInput input,
            Function<GitHubDeletePullRequestReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deletePullRequestReviewComment(
            GitHubDeletePullRequestReviewCommentInput input,
            Function<GitHubDeletePullRequestReviewCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteRef(
            GitHubDeleteRefInput input, Function<GitHubDeleteRefPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteRepositoryCustomProperty(
            GitHubDeleteRepositoryCustomPropertyInput input,
            Function<GitHubDeleteRepositoryCustomPropertyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteRepositoryRuleset(
            GitHubDeleteRepositoryRulesetInput input,
            Function<GitHubDeleteRepositoryRulesetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteUserList(
            GitHubDeleteUserListInput input, Function<GitHubDeleteUserListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteVerifiableDomain(
            GitHubDeleteVerifiableDomainInput input,
            Function<GitHubDeleteVerifiableDomainPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dequeuePullRequest(
            GitHubDequeuePullRequestInput input, Function<GitHubDequeuePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R disablePullRequestAutoMerge(
            GitHubDisablePullRequestAutoMergeInput input,
            Function<GitHubDisablePullRequestAutoMergePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dismissPullRequestReview(
            GitHubDismissPullRequestReviewInput input,
            Function<GitHubDismissPullRequestReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dismissRepositoryVulnerabilityAlert(
            GitHubDismissRepositoryVulnerabilityAlertInput input,
            Function<GitHubDismissRepositoryVulnerabilityAlertPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enablePullRequestAutoMerge(
            GitHubEnablePullRequestAutoMergeInput input,
            Function<GitHubEnablePullRequestAutoMergePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enqueuePullRequest(
            GitHubEnqueuePullRequestInput input, Function<GitHubEnqueuePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R followOrganization(
            GitHubFollowOrganizationInput input, Function<GitHubFollowOrganizationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R followUser(
            GitHubFollowUserInput input, Function<GitHubFollowUserPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R grantEnterpriseOrganizationsMigratorRole(
            GitHubGrantEnterpriseOrganizationsMigratorRoleInput input,
            Function<GitHubGrantEnterpriseOrganizationsMigratorRolePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R grantMigratorRole(
            GitHubGrantMigratorRoleInput input, Function<GitHubGrantMigratorRolePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R importProject(
            GitHubImportProjectInput input, Function<GitHubImportProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R inviteEnterpriseAdmin(
            GitHubInviteEnterpriseAdminInput input, Function<GitHubInviteEnterpriseAdminPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R inviteEnterpriseMember(
            GitHubInviteEnterpriseMemberInput input,
            Function<GitHubInviteEnterpriseMemberPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkProjectV2ToRepository(
            GitHubLinkProjectV2ToRepositoryInput input,
            Function<GitHubLinkProjectV2ToRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkProjectV2ToTeam(
            GitHubLinkProjectV2ToTeamInput input, Function<GitHubLinkProjectV2ToTeamPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R linkRepositoryToProject(
            GitHubLinkRepositoryToProjectInput input,
            Function<GitHubLinkRepositoryToProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R lockLockable(
            GitHubLockLockableInput input, Function<GitHubLockLockablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R markDiscussionCommentAsAnswer(
            GitHubMarkDiscussionCommentAsAnswerInput input,
            Function<GitHubMarkDiscussionCommentAsAnswerPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R markFileAsViewed(
            GitHubMarkFileAsViewedInput input, Function<GitHubMarkFileAsViewedPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R markProjectV2AsTemplate(
            GitHubMarkProjectV2AsTemplateInput input,
            Function<GitHubMarkProjectV2AsTemplatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R markPullRequestReadyForReview(
            GitHubMarkPullRequestReadyForReviewInput input,
            Function<GitHubMarkPullRequestReadyForReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeBranch(
            GitHubMergeBranchInput input, Function<GitHubMergeBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergePullRequest(
            GitHubMergePullRequestInput input, Function<GitHubMergePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R minimizeComment(
            GitHubMinimizeCommentInput input, Function<GitHubMinimizeCommentPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R moveProjectCard(
            GitHubMoveProjectCardInput input, Function<GitHubMoveProjectCardPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R moveProjectColumn(
            GitHubMoveProjectColumnInput input, Function<GitHubMoveProjectColumnPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pinEnvironment(
            GitHubPinEnvironmentInput input, Function<GitHubPinEnvironmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pinIssue(
            GitHubPinIssueInput input, Function<GitHubPinIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pinIssueComment(
            GitHubPinIssueCommentInput input, Function<GitHubPinIssueCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R promoteRepositoryCustomProperty(
            GitHubPromoteRepositoryCustomPropertyInput input,
            Function<GitHubPromoteRepositoryCustomPropertyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R publishSponsorsTier(
            GitHubPublishSponsorsTierInput input, Function<GitHubPublishSponsorsTierPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R regenerateEnterpriseIdentityProviderRecoveryCodes(
            GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput input,
            Function<GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R regenerateVerifiableDomainToken(
            GitHubRegenerateVerifiableDomainTokenInput input,
            Function<GitHubRegenerateVerifiableDomainTokenPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rejectDeployments(
            GitHubRejectDeploymentsInput input, Function<GitHubRejectDeploymentsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rejectPendingIssueSuggestions(
            GitHubRejectPendingIssueSuggestionsInput input,
            Function<GitHubRejectPendingIssueSuggestionsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeAssigneesFromAssignable(
            GitHubRemoveAssigneesFromAssignableInput input,
            Function<GitHubRemoveAssigneesFromAssignablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeBlockedBy(
            GitHubRemoveBlockedByInput input, Function<GitHubRemoveBlockedByPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeCloseIssueReferences(
            GitHubRemoveCloseIssueReferencesInput input,
            Function<GitHubRemoveCloseIssueReferencesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeEnterpriseAdmin(
            GitHubRemoveEnterpriseAdminInput input, Function<GitHubRemoveEnterpriseAdminPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeEnterpriseIdentityProvider(
            GitHubRemoveEnterpriseIdentityProviderInput input,
            Function<GitHubRemoveEnterpriseIdentityProviderPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeEnterpriseMember(
            GitHubRemoveEnterpriseMemberInput input,
            Function<GitHubRemoveEnterpriseMemberPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeEnterpriseOrganization(
            GitHubRemoveEnterpriseOrganizationInput input,
            Function<GitHubRemoveEnterpriseOrganizationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeEnterpriseSupportEntitlement(
            GitHubRemoveEnterpriseSupportEntitlementInput input,
            Function<GitHubRemoveEnterpriseSupportEntitlementPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeLabelsFromLabelable(
            GitHubRemoveLabelsFromLabelableInput input,
            Function<GitHubRemoveLabelsFromLabelablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeOutsideCollaborator(
            GitHubRemoveOutsideCollaboratorInput input,
            Function<GitHubRemoveOutsideCollaboratorPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removePullRequestCreationCapBypassUsers(
            GitHubRemovePullRequestCreationCapBypassUsersInput input,
            Function<GitHubRemovePullRequestCreationCapBypassUsersPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeReaction(
            GitHubRemoveReactionInput input, Function<GitHubRemoveReactionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeRelatesTo(
            GitHubRemoveRelatesToInput input, Function<GitHubRemoveRelatesToPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeStar(
            GitHubRemoveStarInput input, Function<GitHubRemoveStarPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeSubIssue(
            GitHubRemoveSubIssueInput input, Function<GitHubRemoveSubIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeUpvote(
            GitHubRemoveUpvoteInput input, Function<GitHubRemoveUpvotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reopenDiscussion(
            GitHubReopenDiscussionInput input, Function<GitHubReopenDiscussionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reopenIssue(
            GitHubReopenIssueInput input, Function<GitHubReopenIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reopenPullRequest(
            GitHubReopenPullRequestInput input, Function<GitHubReopenPullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reorderEnvironment(
            GitHubReorderEnvironmentInput input, Function<GitHubReorderEnvironmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R replaceActorsForAssignable(
            GitHubReplaceActorsForAssignableInput input,
            Function<GitHubReplaceActorsForAssignablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reprioritizeSubIssue(
            GitHubReprioritizeSubIssueInput input, Function<GitHubReprioritizeSubIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestCopilotCodeReview(
            GitHubRequestCopilotCodeReviewInput input,
            Function<GitHubRequestCopilotCodeReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestReviews(
            GitHubRequestReviewsInput input, Function<GitHubRequestReviewsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestReviewsByLogin(
            GitHubRequestReviewsByLoginInput input, Function<GitHubRequestReviewsByLoginPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rerequestCheckSuite(
            GitHubRerequestCheckSuiteInput input, Function<GitHubRerequestCheckSuitePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rerequestReviews(
            GitHubRerequestReviewsInput input, Function<GitHubRerequestReviewsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R resolveReviewThread(
            GitHubResolveReviewThreadInput input, Function<GitHubResolveReviewThreadPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R retireSponsorsTier(
            GitHubRetireSponsorsTierInput input, Function<GitHubRetireSponsorsTierPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R revertPullRequest(
            GitHubRevertPullRequestInput input, Function<GitHubRevertPullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R revokeEnterpriseOrganizationsMigratorRole(
            GitHubRevokeEnterpriseOrganizationsMigratorRoleInput input,
            Function<GitHubRevokeEnterpriseOrganizationsMigratorRolePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R revokeMigratorRole(
            GitHubRevokeMigratorRoleInput input, Function<GitHubRevokeMigratorRolePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setEnterpriseIdentityProvider(
            GitHubSetEnterpriseIdentityProviderInput input,
            Function<GitHubSetEnterpriseIdentityProviderPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setIssueFieldValue(
            GitHubSetIssueFieldValueInput input, Function<GitHubSetIssueFieldValuePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R setIssueStatus(
            GitHubSetIssueStatusInput input, Function<GitHubSetIssueStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setOrganizationInteractionLimit(
            GitHubSetOrganizationInteractionLimitInput input,
            Function<GitHubSetOrganizationInteractionLimitPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R setPullRequestStatus(
            GitHubSetPullRequestStatusInput input, Function<GitHubSetPullRequestStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setRepositoryCustomPropertyValues(
            GitHubSetRepositoryCustomPropertyValuesInput input,
            Function<GitHubSetRepositoryCustomPropertyValuesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setRepositoryInteractionLimit(
            GitHubSetRepositoryInteractionLimitInput input,
            Function<GitHubSetRepositoryInteractionLimitPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setUserInteractionLimit(
            GitHubSetUserInteractionLimitInput input,
            Function<GitHubSetUserInteractionLimitPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R startOrganizationMigration(
            GitHubStartOrganizationMigrationInput input,
            Function<GitHubStartOrganizationMigrationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R startRepositoryMigration(
            GitHubStartRepositoryMigrationInput input,
            Function<GitHubStartRepositoryMigrationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R submitPullRequestReview(
            GitHubSubmitPullRequestReviewInput input,
            Function<GitHubSubmitPullRequestReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R transferEnterpriseOrganization(
            GitHubTransferEnterpriseOrganizationInput input,
            Function<GitHubTransferEnterpriseOrganizationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R transferIssue(
            GitHubTransferIssueInput input, Function<GitHubTransferIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unarchiveProjectV2Item(
            GitHubUnarchiveProjectV2ItemInput input,
            Function<GitHubUnarchiveProjectV2ItemPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unarchivePullRequest(
            GitHubUnarchivePullRequestInput input, Function<GitHubUnarchivePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unarchiveRepository(
            GitHubUnarchiveRepositoryInput input, Function<GitHubUnarchiveRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unfollowOrganization(
            GitHubUnfollowOrganizationInput input, Function<GitHubUnfollowOrganizationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unfollowUser(
            GitHubUnfollowUserInput input, Function<GitHubUnfollowUserPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unlinkProjectV2FromRepository(
            GitHubUnlinkProjectV2FromRepositoryInput input,
            Function<GitHubUnlinkProjectV2FromRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unlinkProjectV2FromTeam(
            GitHubUnlinkProjectV2FromTeamInput input,
            Function<GitHubUnlinkProjectV2FromTeamPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R unlinkRepositoryFromProject(
            GitHubUnlinkRepositoryFromProjectInput input,
            Function<GitHubUnlinkRepositoryFromProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unlockLockable(
            GitHubUnlockLockableInput input, Function<GitHubUnlockLockablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unmarkDiscussionCommentAsAnswer(
            GitHubUnmarkDiscussionCommentAsAnswerInput input,
            Function<GitHubUnmarkDiscussionCommentAsAnswerPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unmarkFileAsViewed(
            GitHubUnmarkFileAsViewedInput input, Function<GitHubUnmarkFileAsViewedPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unmarkIssueAsDuplicate(
            GitHubUnmarkIssueAsDuplicateInput input,
            Function<GitHubUnmarkIssueAsDuplicatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unmarkProjectV2AsTemplate(
            GitHubUnmarkProjectV2AsTemplateInput input,
            Function<GitHubUnmarkProjectV2AsTemplatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unminimizeComment(
            GitHubUnminimizeCommentInput input, Function<GitHubUnminimizeCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unpinIssue(
            GitHubUnpinIssueInput input, Function<GitHubUnpinIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unpinIssueComment(
            GitHubUnpinIssueCommentInput input, Function<GitHubUnpinIssueCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unresolveReviewThread(
            GitHubUnresolveReviewThreadInput input, Function<GitHubUnresolveReviewThreadPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateBranchProtectionRule(
            GitHubUpdateBranchProtectionRuleInput input,
            Function<GitHubUpdateBranchProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateCheckRun(
            GitHubUpdateCheckRunInput input, Function<GitHubUpdateCheckRunPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateCheckSuitePreferences(
            GitHubUpdateCheckSuitePreferencesInput input,
            Function<GitHubUpdateCheckSuitePreferencesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateDiscussion(
            GitHubUpdateDiscussionInput input, Function<GitHubUpdateDiscussionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateDiscussionComment(
            GitHubUpdateDiscussionCommentInput input,
            Function<GitHubUpdateDiscussionCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseAdministratorRole(
            GitHubUpdateEnterpriseAdministratorRoleInput input,
            Function<GitHubUpdateEnterpriseAdministratorRolePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseAllowPrivateRepositoryForkingSetting(
            GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput input,
            Function<GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseCopilotCodeReviewPolicy(
            GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput input,
            Function<GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseDefaultRepositoryPermissionSetting(
            GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput input,
            Function<GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseDeployKeySetting(
            GitHubUpdateEnterpriseDeployKeySettingInput input,
            Function<GitHubUpdateEnterpriseDeployKeySettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanChangeRepositoryVisibilitySetting(
            GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanCreateRepositoriesSetting(
            GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanDeleteIssuesSetting(
            GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanDeleteRepositoriesSetting(
            GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanInviteCollaboratorsSetting(
            GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanMakePurchasesSetting(
            GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanMakePurchasesSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanUpdateProtectedBranchesSetting(
            GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseMembersCanViewDependencyInsightsSetting(
            GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput input,
            Function<GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseOrganizationProjectsSetting(
            GitHubUpdateEnterpriseOrganizationProjectsSettingInput input,
            Function<GitHubUpdateEnterpriseOrganizationProjectsSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseOwnerOrganizationRole(
            GitHubUpdateEnterpriseOwnerOrganizationRoleInput input,
            Function<GitHubUpdateEnterpriseOwnerOrganizationRolePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseProfile(
            GitHubUpdateEnterpriseProfileInput input,
            Function<GitHubUpdateEnterpriseProfilePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseRepositoryProjectsSetting(
            GitHubUpdateEnterpriseRepositoryProjectsSettingInput input,
            Function<GitHubUpdateEnterpriseRepositoryProjectsSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSetting(
            GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput input,
            Function<GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayloadSelector, R>
                    selection);

    <R extends @Nullable Object> @Nullable R updateEnterpriseTwoFactorAuthenticationRequiredSetting(
            GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput input,
            Function<GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateEnvironment(
            GitHubUpdateEnvironmentInput input, Function<GitHubUpdateEnvironmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIpAllowListEnabledSetting(
            GitHubUpdateIpAllowListEnabledSettingInput input,
            Function<GitHubUpdateIpAllowListEnabledSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIpAllowListEntry(
            GitHubUpdateIpAllowListEntryInput input,
            Function<GitHubUpdateIpAllowListEntryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIpAllowListForInstalledAppsEnabledSetting(
            GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput input,
            Function<GitHubUpdateIpAllowListForInstalledAppsEnabledSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIpAllowListUserLevelEnforcementEnabledSetting(
            GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput input,
            Function<GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssue(
            GitHubUpdateIssueInput input, Function<GitHubUpdateIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssueComment(
            GitHubUpdateIssueCommentInput input, Function<GitHubUpdateIssueCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssueField(
            GitHubUpdateIssueFieldInput input, Function<GitHubUpdateIssueFieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssueFieldValue(
            GitHubUpdateIssueFieldValueInput input, Function<GitHubUpdateIssueFieldValuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssueIssueType(
            GitHubUpdateIssueIssueTypeInput input, Function<GitHubUpdateIssueIssueTypePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssueType(
            GitHubUpdateIssueTypeInput input, Function<GitHubUpdateIssueTypePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateLabel(
            GitHubUpdateLabelInput input, Function<GitHubUpdateLabelPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateNotificationRestrictionSetting(
            GitHubUpdateNotificationRestrictionSettingInput input,
            Function<GitHubUpdateNotificationRestrictionSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateOrganizationAllowPrivateRepositoryForkingSetting(
            GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput input,
            Function<GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateOrganizationCopilotCodeReviewPolicy(
            GitHubUpdateOrganizationCopilotCodeReviewPolicyInput input,
            Function<GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateOrganizationCopilotCodeReviewRunnerConfiguration(
            GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput input,
            Function<GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateOrganizationCopilotCodeReviewSettings(
            GitHubUpdateOrganizationCopilotCodeReviewSettingsInput input,
            Function<GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateOrganizationWebCommitSignoffSetting(
            GitHubUpdateOrganizationWebCommitSignoffSettingInput input,
            Function<GitHubUpdateOrganizationWebCommitSignoffSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePatreonSponsorability(
            GitHubUpdatePatreonSponsorabilityInput input,
            Function<GitHubUpdatePatreonSponsorabilityPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R updateProject(
            GitHubUpdateProjectInput input, Function<GitHubUpdateProjectPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R updateProjectCard(
            GitHubUpdateProjectCardInput input, Function<GitHubUpdateProjectCardPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R updateProjectColumn(
            GitHubUpdateProjectColumnInput input, Function<GitHubUpdateProjectColumnPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2(
            GitHubUpdateProjectV2Input input, Function<GitHubUpdateProjectV2PayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2Collaborators(
            GitHubUpdateProjectV2CollaboratorsInput input,
            Function<GitHubUpdateProjectV2CollaboratorsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2DraftIssue(
            GitHubUpdateProjectV2DraftIssueInput input,
            Function<GitHubUpdateProjectV2DraftIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2Field(
            GitHubUpdateProjectV2FieldInput input, Function<GitHubUpdateProjectV2FieldPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2ItemFieldValue(
            GitHubUpdateProjectV2ItemFieldValueInput input,
            Function<GitHubUpdateProjectV2ItemFieldValuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2ItemPosition(
            GitHubUpdateProjectV2ItemPositionInput input,
            Function<GitHubUpdateProjectV2ItemPositionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2StatusUpdate(
            GitHubUpdateProjectV2StatusUpdateInput input,
            Function<GitHubUpdateProjectV2StatusUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectV2View(
            GitHubUpdateProjectV2ViewInput input, Function<GitHubUpdateProjectV2ViewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePullRequest(
            GitHubUpdatePullRequestInput input, Function<GitHubUpdatePullRequestPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePullRequestBranch(
            GitHubUpdatePullRequestBranchInput input,
            Function<GitHubUpdatePullRequestBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePullRequestReview(
            GitHubUpdatePullRequestReviewInput input,
            Function<GitHubUpdatePullRequestReviewPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePullRequestReviewComment(
            GitHubUpdatePullRequestReviewCommentInput input,
            Function<GitHubUpdatePullRequestReviewCommentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRef(
            GitHubUpdateRefInput input, Function<GitHubUpdateRefPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRefs(
            GitHubUpdateRefsInput input, Function<GitHubUpdateRefsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRepository(
            GitHubUpdateRepositoryInput input, Function<GitHubUpdateRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRepositoryCopilotCodeReviewSettings(
            GitHubUpdateRepositoryCopilotCodeReviewSettingsInput input,
            Function<GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRepositoryCustomProperty(
            GitHubUpdateRepositoryCustomPropertyInput input,
            Function<GitHubUpdateRepositoryCustomPropertyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRepositoryRuleset(
            GitHubUpdateRepositoryRulesetInput input,
            Function<GitHubUpdateRepositoryRulesetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRepositoryWebCommitSignoffSetting(
            GitHubUpdateRepositoryWebCommitSignoffSettingInput input,
            Function<GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateSponsorshipPreferences(
            GitHubUpdateSponsorshipPreferencesInput input,
            Function<GitHubUpdateSponsorshipPreferencesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateSubscription(
            GitHubUpdateSubscriptionInput input, Function<GitHubUpdateSubscriptionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateTeamReviewAssignment(
            GitHubUpdateTeamReviewAssignmentInput input,
            Function<GitHubUpdateTeamReviewAssignmentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateTeamsRepository(
            GitHubUpdateTeamsRepositoryInput input, Function<GitHubUpdateTeamsRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateTopics(
            GitHubUpdateTopicsInput input, Function<GitHubUpdateTopicsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateUserList(
            GitHubUpdateUserListInput input, Function<GitHubUpdateUserListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateUserListsForItem(
            GitHubUpdateUserListsForItemInput input,
            Function<GitHubUpdateUserListsForItemPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R verifyVerifiableDomain(
            GitHubVerifyVerifiableDomainInput input,
            Function<GitHubVerifyVerifiableDomainPayloadSelector, R> selection);
}
