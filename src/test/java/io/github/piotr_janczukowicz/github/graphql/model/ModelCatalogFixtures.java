package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;
import java.util.List;

final class ModelCatalogFixtures {

    private ModelCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubAbortQueuedMigrationsInput abortQueuedMigrationsInput() {
        return GitHubAbortQueuedMigrationsInputBuilder.builder().ownerId("x").build();
    }

    static GitHubAbortRepositoryMigrationInput abortRepositoryMigrationInput() {
        return GitHubAbortRepositoryMigrationInputBuilder.builder()
                .migrationId("x")
                .build();
    }

    static GitHubAcceptEnterpriseAdministratorInvitationInput acceptEnterpriseAdministratorInvitationInput() {
        return GitHubAcceptEnterpriseAdministratorInvitationInputBuilder.builder()
                .invitationId("x")
                .build();
    }

    static GitHubAcceptEnterpriseMemberInvitationInput acceptEnterpriseMemberInvitationInput() {
        return GitHubAcceptEnterpriseMemberInvitationInputBuilder.builder()
                .invitationId("x")
                .build();
    }

    static GitHubAcceptTopicSuggestionInput acceptTopicSuggestionInput() {
        return GitHubAcceptTopicSuggestionInputBuilder.builder().build();
    }

    static GitHubAccessUserNamespaceRepositoryInput accessUserNamespaceRepositoryInput() {
        return GitHubAccessUserNamespaceRepositoryInputBuilder.builder()
                .enterpriseId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubActorAvatarUrlFilter actorAvatarUrlFilter() {
        return GitHubActorAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubAddAssigneesToAssignableInput addAssigneesToAssignableInput() {
        return GitHubAddAssigneesToAssignableInputBuilder.builder()
                .assignableId("x")
                .build();
    }

    static GitHubAddBlockedByInput addBlockedByInput() {
        return GitHubAddBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();
    }

    static GitHubAddCloseIssueReferencesInput addCloseIssueReferencesInput() {
        return GitHubAddCloseIssueReferencesInputBuilder.builder()
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();
    }

    static GitHubAddCommentInput addCommentInput() {
        return GitHubAddCommentInputBuilder.builder().body("x").subjectId("x").build();
    }

    static GitHubAddDiscussionCommentInput addDiscussionCommentInput() {
        return GitHubAddDiscussionCommentInputBuilder.builder()
                .body("x")
                .discussionId("x")
                .build();
    }

    static GitHubAddDiscussionPollVoteInput addDiscussionPollVoteInput() {
        return GitHubAddDiscussionPollVoteInputBuilder.builder()
                .pollOptionId("x")
                .build();
    }

    static GitHubAddEnterpriseOrganizationMemberInput addEnterpriseOrganizationMemberInput() {
        return GitHubAddEnterpriseOrganizationMemberInputBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitHubAddEnterpriseSupportEntitlementInput addEnterpriseSupportEntitlementInput() {
        return GitHubAddEnterpriseSupportEntitlementInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GitHubAddLabelsToLabelableInput addLabelsToLabelableInput() {
        return GitHubAddLabelsToLabelableInputBuilder.builder().labelableId("x").build();
    }

    static GitHubAddProjectCardInput addProjectCardInput() {
        return GitHubAddProjectCardInputBuilder.builder().projectColumnId("x").build();
    }

    static GitHubAddProjectColumnInput addProjectColumnInput() {
        return GitHubAddProjectColumnInputBuilder.builder()
                .name("x")
                .projectId("x")
                .build();
    }

    static GitHubAddProjectV2DraftIssueInput addProjectV2DraftIssueInput() {
        return GitHubAddProjectV2DraftIssueInputBuilder.builder()
                .projectId("x")
                .title("x")
                .build();
    }

    static GitHubAddProjectV2ItemByIdInput addProjectV2ItemByIdInput() {
        return GitHubAddProjectV2ItemByIdInputBuilder.builder()
                .contentId("x")
                .projectId("x")
                .build();
    }

    static GitHubAddPullRequestCreationCapBypassUsersInput addPullRequestCreationCapBypassUsersInput() {
        return GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder()
                .repositoryId("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitHubAddPullRequestReviewCommentInput addPullRequestReviewCommentInput() {
        return GitHubAddPullRequestReviewCommentInputBuilder.builder().build();
    }

    static GitHubAddPullRequestReviewInput addPullRequestReviewInput() {
        return GitHubAddPullRequestReviewInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubAddPullRequestReviewThreadInput addPullRequestReviewThreadInput() {
        return GitHubAddPullRequestReviewThreadInputBuilder.builder().body("x").build();
    }

    static GitHubAddPullRequestReviewThreadReplyInput addPullRequestReviewThreadReplyInput() {
        return GitHubAddPullRequestReviewThreadReplyInputBuilder.builder()
                .body("x")
                .pullRequestReviewThreadId("x")
                .build();
    }

    static GitHubAddReactionInput addReactionInput() {
        return GitHubAddReactionInputBuilder.builder()
                .content(GitHubReactionContent.CONFUSED)
                .subjectId("x")
                .build();
    }

    static GitHubAddRelatesToInput addRelatesToInput() {
        return GitHubAddRelatesToInputBuilder.builder()
                .issueId("x")
                .relatedIssueId("x")
                .build();
    }

    static GitHubAddStarInput addStarInput() {
        return GitHubAddStarInputBuilder.builder().starrableId("x").build();
    }

    static GitHubAddSubIssueInput addSubIssueInput() {
        return GitHubAddSubIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubAddUpvoteInput addUpvoteInput() {
        return GitHubAddUpvoteInputBuilder.builder().subjectId("x").build();
    }

    static GitHubAddVerifiableDomainInput addVerifiableDomainInput() {
        return GitHubAddVerifiableDomainInputBuilder.builder()
                .domain("x")
                .ownerId("x")
                .build();
    }

    static GitHubAgentAssignmentInput agentAssignmentInput() {
        return GitHubAgentAssignmentInputBuilder.builder().build();
    }

    static GitHubAppIpAllowListEntriesFilter appIpAllowListEntriesFilter() {
        return GitHubAppIpAllowListEntriesFilterBuilder.builder().build();
    }

    static GitHubAppLogoUrlFilter appLogoUrlFilter() {
        return GitHubAppLogoUrlFilterBuilder.builder().build();
    }

    static GitHubApplyPendingIssueSuggestionsInput applyPendingIssueSuggestionsInput() {
        return GitHubApplyPendingIssueSuggestionsInputBuilder.builder()
                .actorId("x")
                .issueId("x")
                .suggestions(List.of(GitHubPendingIssueSuggestionRefBuilder.builder()
                        .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();
    }

    static GitHubApproveDeploymentsInput approveDeploymentsInput() {
        return GitHubApproveDeploymentsInputBuilder.builder()
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();
    }

    static GitHubApproveVerifiableDomainInput approveVerifiableDomainInput() {
        return GitHubApproveVerifiableDomainInputBuilder.builder().id("x").build();
    }

    static GitHubArchiveProjectV2ItemInput archiveProjectV2ItemInput() {
        return GitHubArchiveProjectV2ItemInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static GitHubArchivePullRequestInput archivePullRequestInput() {
        return GitHubArchivePullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubArchiveRepositoryInput archiveRepositoryInput() {
        return GitHubArchiveRepositoryInputBuilder.builder().repositoryId("x").build();
    }

    static GitHubAssignableSuggestedActorsFilter assignableSuggestedActorsFilter() {
        return GitHubAssignableSuggestedActorsFilterBuilder.builder().build();
    }

    static GitHubAssigneeUpdateInput assigneeUpdateInput() {
        return GitHubAssigneeUpdateInputBuilder.builder().actorId("x").build();
    }

    static GitHubAuditLogOrder auditLogOrder() {
        return GitHubAuditLogOrderBuilder.builder().build();
    }

    static GitHubBotAvatarUrlFilter botAvatarUrlFilter() {
        return GitHubBotAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubBranchNamePatternParametersInput branchNamePatternParametersInput() {
        return GitHubBranchNamePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static GitHubBranchProtectionRuleMatchingRefsFilter branchProtectionRuleMatchingRefsFilter() {
        return GitHubBranchProtectionRuleMatchingRefsFilterBuilder.builder().build();
    }

    static GitHubBulkSponsorship bulkSponsorship() {
        return GitHubBulkSponsorshipBuilder.builder().amount(1).build();
    }

    static GitHubCancelEnterpriseAdminInvitationInput cancelEnterpriseAdminInvitationInput() {
        return GitHubCancelEnterpriseAdminInvitationInputBuilder.builder()
                .invitationId("x")
                .build();
    }

    static GitHubCancelEnterpriseMemberInvitationInput cancelEnterpriseMemberInvitationInput() {
        return GitHubCancelEnterpriseMemberInvitationInputBuilder.builder()
                .invitationId("x")
                .build();
    }

    static GitHubCancelSponsorshipInput cancelSponsorshipInput() {
        return GitHubCancelSponsorshipInputBuilder.builder().build();
    }

    static GitHubChangeUserStatusInput changeUserStatusInput() {
        return GitHubChangeUserStatusInputBuilder.builder().build();
    }

    static GitHubCheckAnnotationData checkAnnotationData() {
        return GitHubCheckAnnotationDataBuilder.builder()
                .annotationLevel(GitHubCheckAnnotationLevel.FAILURE)
                .location(GitHubCheckAnnotationRangeBuilder.builder()
                        .endLine(1)
                        .startLine(1)
                        .build())
                .message("x")
                .path("x")
                .build();
    }

    static GitHubCheckAnnotationRange checkAnnotationRange() {
        return GitHubCheckAnnotationRangeBuilder.builder()
                .endLine(1)
                .startLine(1)
                .build();
    }

    static GitHubCheckRunAction checkRunAction() {
        return GitHubCheckRunActionBuilder.builder()
                .description("x")
                .identifier("x")
                .label("x")
                .build();
    }

    static GitHubCheckRunFilter checkRunFilter() {
        return GitHubCheckRunFilterBuilder.builder().build();
    }

    static GitHubCheckRunIsRequiredFilter checkRunIsRequiredFilter() {
        return GitHubCheckRunIsRequiredFilterBuilder.builder().build();
    }

    static GitHubCheckRunOutput checkRunOutput() {
        return GitHubCheckRunOutputBuilder.builder().summary("x").title("x").build();
    }

    static GitHubCheckRunOutputImage checkRunOutputImage() {
        return GitHubCheckRunOutputImageBuilder.builder().alt("x").imageUrl("x").build();
    }

    static GitHubCheckRunStepsFilter checkRunStepsFilter() {
        return GitHubCheckRunStepsFilterBuilder.builder().build();
    }

    static GitHubCheckSuiteAutoTriggerPreference checkSuiteAutoTriggerPreference() {
        return GitHubCheckSuiteAutoTriggerPreferenceBuilder.builder()
                .appId("x")
                .setting(true)
                .build();
    }

    static GitHubCheckSuiteCheckRunsFilter checkSuiteCheckRunsFilter() {
        return GitHubCheckSuiteCheckRunsFilterBuilder.builder().build();
    }

    static GitHubCheckSuiteFilter checkSuiteFilter() {
        return GitHubCheckSuiteFilterBuilder.builder().build();
    }

    static GitHubCheckSuiteMatchingPullRequestsFilter checkSuiteMatchingPullRequestsFilter() {
        return GitHubCheckSuiteMatchingPullRequestsFilterBuilder.builder().build();
    }

    static GitHubClearLabelsFromLabelableInput clearLabelsFromLabelableInput() {
        return GitHubClearLabelsFromLabelableInputBuilder.builder()
                .labelableId("x")
                .build();
    }

    static GitHubClearProjectV2ItemFieldValueInput clearProjectV2ItemFieldValueInput() {
        return GitHubClearProjectV2ItemFieldValueInputBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .build();
    }

    static GitHubCloneProjectInput cloneProjectInput() {
        return GitHubCloneProjectInputBuilder.builder()
                .includeWorkflows(true)
                .name("x")
                .sourceId("x")
                .targetOwnerId("x")
                .build();
    }

    static GitHubCloneTemplateRepositoryInput cloneTemplateRepositoryInput() {
        return GitHubCloneTemplateRepositoryInputBuilder.builder()
                .name("x")
                .ownerId("x")
                .repositoryId("x")
                .visibility(GitHubRepositoryVisibility.INTERNAL)
                .build();
    }

    static GitHubCloseDiscussionInput closeDiscussionInput() {
        return GitHubCloseDiscussionInputBuilder.builder().discussionId("x").build();
    }

    static GitHubCloseIssueInput closeIssueInput() {
        return GitHubCloseIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubClosePullRequestInput closePullRequestInput() {
        return GitHubClosePullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubCodeCoverageParametersInput codeCoverageParametersInput() {
        return GitHubCodeCoverageParametersInputBuilder.builder().build();
    }

    static GitHubCodeQualityParametersInput codeQualityParametersInput() {
        return GitHubCodeQualityParametersInputBuilder.builder()
                .severity(GitHubCodeQualitySeverity.ALL)
                .build();
    }

    static GitHubCodeScanningParametersInput codeScanningParametersInput() {
        return GitHubCodeScanningParametersInputBuilder.builder()
                .codeScanningTools(List.of(GitHubCodeScanningToolInputBuilder.builder()
                        .alertsThreshold("x")
                        .securityAlertsThreshold("x")
                        .tool("x")
                        .build()))
                .build();
    }

    static GitHubCodeScanningToolInput codeScanningToolInput() {
        return GitHubCodeScanningToolInputBuilder.builder()
                .alertsThreshold("x")
                .securityAlertsThreshold("x")
                .tool("x")
                .build();
    }

    static GitHubCommitAssociatedPullRequestsFilter commitAssociatedPullRequestsFilter() {
        return GitHubCommitAssociatedPullRequestsFilterBuilder.builder().build();
    }

    static GitHubCommitAuthor commitAuthor() {
        return GitHubCommitAuthorBuilder.builder().build();
    }

    static GitHubCommitAuthorEmailPatternParametersInput commitAuthorEmailPatternParametersInput() {
        return GitHubCommitAuthorEmailPatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static GitHubCommitCheckSuitesFilter commitCheckSuitesFilter() {
        return GitHubCommitCheckSuitesFilterBuilder.builder().build();
    }

    static GitHubCommitCommentReactionsFilter commitCommentReactionsFilter() {
        return GitHubCommitCommentReactionsFilterBuilder.builder().build();
    }

    static GitHubCommitContributionOrder commitContributionOrder() {
        return GitHubCommitContributionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubCommitContributionOrderField.COMMIT_COUNT)
                .build();
    }

    static GitHubCommitContributionsByRepositoryContributionsFilter
            commitContributionsByRepositoryContributionsFilter() {
        return GitHubCommitContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubCommitDeploymentsFilter commitDeploymentsFilter() {
        return GitHubCommitDeploymentsFilterBuilder.builder().build();
    }

    static GitHubCommitHistoryFilter commitHistoryFilter() {
        return GitHubCommitHistoryFilterBuilder.builder().build();
    }

    static GitHubCommitMessage commitMessage() {
        return GitHubCommitMessageBuilder.builder().headline("x").build();
    }

    static GitHubCommitMessagePatternParametersInput commitMessagePatternParametersInput() {
        return GitHubCommitMessagePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static GitHubCommittableBranch committableBranch() {
        return GitHubCommittableBranchBuilder.builder().build();
    }

    static GitHubCommitterEmailPatternParametersInput committerEmailPatternParametersInput() {
        return GitHubCommitterEmailPatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static GitHubContributionOrder contributionOrder() {
        return GitHubContributionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .build();
    }

    static GitHubContributionsCollectionCommitContributionsByRepositoryFilter
            contributionsCollectionCommitContributionsByRepositoryFilter() {
        return GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionIssueContributionsByRepositoryFilter
            contributionsCollectionIssueContributionsByRepositoryFilter() {
        return GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionIssueContributionsFilter contributionsCollectionIssueContributionsFilter() {
        return GitHubContributionsCollectionIssueContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter
            contributionsCollectionPullRequestContributionsByRepositoryFilter() {
        return GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionPullRequestContributionsFilter
            contributionsCollectionPullRequestContributionsFilter() {
        return GitHubContributionsCollectionPullRequestContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter
            contributionsCollectionPullRequestReviewContributionsByRepositoryFilter() {
        return GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionPullRequestReviewContributionsFilter
            contributionsCollectionPullRequestReviewContributionsFilter() {
        return GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionRepositoryContributionsFilter
            contributionsCollectionRepositoryContributionsFilter() {
        return GitHubContributionsCollectionRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionTotalIssueContributionsFilter
            contributionsCollectionTotalIssueContributionsFilter() {
        return GitHubContributionsCollectionTotalIssueContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionTotalPullRequestContributionsFilter
            contributionsCollectionTotalPullRequestContributionsFilter() {
        return GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter
            contributionsCollectionTotalRepositoriesWithContributedIssuesFilter() {
        return GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter
            contributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter() {
        return GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder()
                .build();
    }

    static GitHubContributionsCollectionTotalRepositoryContributionsFilter
            contributionsCollectionTotalRepositoryContributionsFilter() {
        return GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubConvertProjectCardNoteToIssueInput convertProjectCardNoteToIssueInput() {
        return GitHubConvertProjectCardNoteToIssueInputBuilder.builder()
                .projectCardId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubConvertProjectV2DraftIssueItemToIssueInput convertProjectV2DraftIssueItemToIssueInput() {
        return GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder()
                .itemId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubConvertPullRequestToDraftInput convertPullRequestToDraftInput() {
        return GitHubConvertPullRequestToDraftInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubCopilotCodeReviewParametersInput copilotCodeReviewParametersInput() {
        return GitHubCopilotCodeReviewParametersInputBuilder.builder().build();
    }

    static GitHubCopyProjectV2Input copyProjectV2Input() {
        return GitHubCopyProjectV2InputBuilder.builder()
                .ownerId("x")
                .projectId("x")
                .title("x")
                .build();
    }

    static GitHubCreateAttributionInvitationInput createAttributionInvitationInput() {
        return GitHubCreateAttributionInvitationInputBuilder.builder()
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();
    }

    static GitHubCreateBranchProtectionRuleInput createBranchProtectionRuleInput() {
        return GitHubCreateBranchProtectionRuleInputBuilder.builder()
                .pattern("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateCheckRunInput createCheckRunInput() {
        return GitHubCreateCheckRunInputBuilder.builder()
                .headSha("x")
                .name("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateCheckSuiteInput createCheckSuiteInput() {
        return GitHubCreateCheckSuiteInputBuilder.builder()
                .headSha("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateCommitOnBranchInput createCommitOnBranchInput() {
        return GitHubCreateCommitOnBranchInputBuilder.builder()
                .branch(GitHubCommittableBranchBuilder.builder().build())
                .expectedHeadOid("x")
                .message(GitHubCommitMessageBuilder.builder().headline("x").build())
                .build();
    }

    static GitHubCreateDeploymentInput createDeploymentInput() {
        return GitHubCreateDeploymentInputBuilder.builder()
                .refId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateDeploymentStatusInput createDeploymentStatusInput() {
        return GitHubCreateDeploymentStatusInputBuilder.builder()
                .deploymentId("x")
                .state(GitHubDeploymentStatusState.ERROR)
                .build();
    }

    static GitHubCreateDiscussionInput createDiscussionInput() {
        return GitHubCreateDiscussionInputBuilder.builder()
                .body("x")
                .categoryId("x")
                .repositoryId("x")
                .title("x")
                .build();
    }

    static GitHubCreateEnterpriseOrganizationInput createEnterpriseOrganizationInput() {
        return GitHubCreateEnterpriseOrganizationInputBuilder.builder()
                .adminLogins(List.of("x"))
                .billingEmail("x")
                .enterpriseId("x")
                .login("x")
                .profileName("x")
                .build();
    }

    static GitHubCreateEnvironmentInput createEnvironmentInput() {
        return GitHubCreateEnvironmentInputBuilder.builder()
                .name("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateIpAllowListEntryInput createIpAllowListEntryInput() {
        return GitHubCreateIpAllowListEntryInputBuilder.builder()
                .allowListValue("x")
                .isActive(true)
                .ownerId("x")
                .build();
    }

    static GitHubCreateIssueFieldInput createIssueFieldInput() {
        return GitHubCreateIssueFieldInputBuilder.builder()
                .dataType(GitHubIssueFieldDataType.DATE)
                .name("x")
                .ownerId("x")
                .build();
    }

    static GitHubCreateIssueFieldValueInput createIssueFieldValueInput() {
        return GitHubCreateIssueFieldValueInputBuilder.builder()
                .issueField(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();
    }

    static GitHubCreateIssueInput createIssueInput() {
        return GitHubCreateIssueInputBuilder.builder()
                .repositoryId("x")
                .title("x")
                .build();
    }

    static GitHubCreateIssueTypeInput createIssueTypeInput() {
        return GitHubCreateIssueTypeInputBuilder.builder()
                .isEnabled(true)
                .name("x")
                .ownerId("x")
                .build();
    }

    static GitHubCreateLabelInput createLabelInput() {
        return GitHubCreateLabelInputBuilder.builder()
                .color("x")
                .name("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateLinkedBranchInput createLinkedBranchInput() {
        return GitHubCreateLinkedBranchInputBuilder.builder()
                .issueId("x")
                .oid("x")
                .build();
    }

    static GitHubCreateMigrationSourceInput createMigrationSourceInput() {
        return GitHubCreateMigrationSourceInputBuilder.builder()
                .name("x")
                .ownerId("x")
                .type(GitHubMigrationSourceType.AZURE_DEVOPS)
                .build();
    }

    static GitHubCreateProjectInput createProjectInput() {
        return GitHubCreateProjectInputBuilder.builder().name("x").ownerId("x").build();
    }

    static GitHubCreateProjectV2FieldInput createProjectV2FieldInput() {
        return GitHubCreateProjectV2FieldInputBuilder.builder()
                .dataType(GitHubProjectV2CustomFieldType.DATE)
                .name("x")
                .projectId("x")
                .build();
    }

    static GitHubCreateProjectV2Input createProjectV2Input() {
        return GitHubCreateProjectV2InputBuilder.builder()
                .ownerId("x")
                .title("x")
                .build();
    }

    static GitHubCreateProjectV2IssueFieldInput createProjectV2IssueFieldInput() {
        return GitHubCreateProjectV2IssueFieldInputBuilder.builder()
                .issueFieldId("x")
                .projectId("x")
                .build();
    }

    static GitHubCreateProjectV2StatusUpdateInput createProjectV2StatusUpdateInput() {
        return GitHubCreateProjectV2StatusUpdateInputBuilder.builder()
                .projectId("x")
                .build();
    }

    static GitHubCreateProjectV2ViewInput createProjectV2ViewInput() {
        return GitHubCreateProjectV2ViewInputBuilder.builder()
                .layout(GitHubProjectV2ViewLayout.BOARD_LAYOUT)
                .name("x")
                .projectId("x")
                .build();
    }

    static GitHubCreatePullRequestInput createPullRequestInput() {
        return GitHubCreatePullRequestInputBuilder.builder()
                .baseRefName("x")
                .headRefName("x")
                .repositoryId("x")
                .title("x")
                .build();
    }

    static GitHubCreateRefInput createRefInput() {
        return GitHubCreateRefInputBuilder.builder()
                .name("x")
                .oid("x")
                .repositoryId("x")
                .build();
    }

    static GitHubCreateRepositoryCustomPropertyInput createRepositoryCustomPropertyInput() {
        return GitHubCreateRepositoryCustomPropertyInputBuilder.builder()
                .propertyName("x")
                .sourceId("x")
                .valueType(GitHubCustomPropertyValueType.MULTI_SELECT)
                .build();
    }

    static GitHubCreateRepositoryInput createRepositoryInput() {
        return GitHubCreateRepositoryInputBuilder.builder()
                .name("x")
                .visibility(GitHubRepositoryVisibility.INTERNAL)
                .build();
    }

    static GitHubCreateRepositoryRulesetInput createRepositoryRulesetInput() {
        return GitHubCreateRepositoryRulesetInputBuilder.builder()
                .conditions(GitHubRepositoryRuleConditionsInputBuilder.builder().build())
                .enforcement(GitHubRuleEnforcement.ACTIVE)
                .name("x")
                .sourceId("x")
                .build();
    }

    static GitHubCreateSponsorsListingInput createSponsorsListingInput() {
        return GitHubCreateSponsorsListingInputBuilder.builder().build();
    }

    static GitHubCreateSponsorsTierInput createSponsorsTierInput() {
        return GitHubCreateSponsorsTierInputBuilder.builder()
                .amount(1)
                .description("x")
                .build();
    }

    static GitHubCreateSponsorshipInput createSponsorshipInput() {
        return GitHubCreateSponsorshipInputBuilder.builder().build();
    }

    static GitHubCreateSponsorshipsInput createSponsorshipsInput() {
        return GitHubCreateSponsorshipsInputBuilder.builder()
                .sponsorLogin("x")
                .sponsorships(
                        List.of(GitHubBulkSponsorshipBuilder.builder().amount(1).build()))
                .build();
    }

    static GitHubCreateUserListInput createUserListInput() {
        return GitHubCreateUserListInputBuilder.builder().name("x").build();
    }

    static GitHubCustomPropertyValueInput customPropertyValueInput() {
        return GitHubCustomPropertyValueInputBuilder.builder().propertyName("x").build();
    }

    static GitHubDeclineTopicSuggestionInput declineTopicSuggestionInput() {
        return GitHubDeclineTopicSuggestionInputBuilder.builder().build();
    }

    static GitHubDeleteBranchProtectionRuleInput deleteBranchProtectionRuleInput() {
        return GitHubDeleteBranchProtectionRuleInputBuilder.builder()
                .branchProtectionRuleId("x")
                .build();
    }

    static GitHubDeleteDeploymentInput deleteDeploymentInput() {
        return GitHubDeleteDeploymentInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteDiscussionCommentInput deleteDiscussionCommentInput() {
        return GitHubDeleteDiscussionCommentInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteDiscussionInput deleteDiscussionInput() {
        return GitHubDeleteDiscussionInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteEnvironmentInput deleteEnvironmentInput() {
        return GitHubDeleteEnvironmentInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteIpAllowListEntryInput deleteIpAllowListEntryInput() {
        return GitHubDeleteIpAllowListEntryInputBuilder.builder()
                .ipAllowListEntryId("x")
                .build();
    }

    static GitHubDeleteIssueCommentInput deleteIssueCommentInput() {
        return GitHubDeleteIssueCommentInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteIssueFieldInput deleteIssueFieldInput() {
        return GitHubDeleteIssueFieldInputBuilder.builder().fieldId("x").build();
    }

    static GitHubDeleteIssueFieldValueInput deleteIssueFieldValueInput() {
        return GitHubDeleteIssueFieldValueInputBuilder.builder()
                .fieldId("x")
                .issueId("x")
                .build();
    }

    static GitHubDeleteIssueInput deleteIssueInput() {
        return GitHubDeleteIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubDeleteIssueTypeInput deleteIssueTypeInput() {
        return GitHubDeleteIssueTypeInputBuilder.builder().issueTypeId("x").build();
    }

    static GitHubDeleteLabelInput deleteLabelInput() {
        return GitHubDeleteLabelInputBuilder.builder().id("x").build();
    }

    static GitHubDeleteLinkedBranchInput deleteLinkedBranchInput() {
        return GitHubDeleteLinkedBranchInputBuilder.builder()
                .linkedBranchId("x")
                .build();
    }

    static GitHubDeletePackageVersionInput deletePackageVersionInput() {
        return GitHubDeletePackageVersionInputBuilder.builder()
                .packageVersionId("x")
                .build();
    }

    static GitHubDeleteProjectCardInput deleteProjectCardInput() {
        return GitHubDeleteProjectCardInputBuilder.builder().cardId("x").build();
    }

    static GitHubDeleteProjectColumnInput deleteProjectColumnInput() {
        return GitHubDeleteProjectColumnInputBuilder.builder().columnId("x").build();
    }

    static GitHubDeleteProjectInput deleteProjectInput() {
        return GitHubDeleteProjectInputBuilder.builder().projectId("x").build();
    }

    static GitHubDeleteProjectV2FieldInput deleteProjectV2FieldInput() {
        return GitHubDeleteProjectV2FieldInputBuilder.builder().fieldId("x").build();
    }

    static GitHubDeleteProjectV2Input deleteProjectV2Input() {
        return GitHubDeleteProjectV2InputBuilder.builder().projectId("x").build();
    }

    static GitHubDeleteProjectV2ItemInput deleteProjectV2ItemInput() {
        return GitHubDeleteProjectV2ItemInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static GitHubDeleteProjectV2StatusUpdateInput deleteProjectV2StatusUpdateInput() {
        return GitHubDeleteProjectV2StatusUpdateInputBuilder.builder()
                .statusUpdateId("x")
                .build();
    }

    static GitHubDeleteProjectV2ViewInput deleteProjectV2ViewInput() {
        return GitHubDeleteProjectV2ViewInputBuilder.builder().viewId("x").build();
    }

    static GitHubDeleteProjectV2WorkflowInput deleteProjectV2WorkflowInput() {
        return GitHubDeleteProjectV2WorkflowInputBuilder.builder()
                .workflowId("x")
                .build();
    }

    static GitHubDeletePullRequestReviewCommentInput deletePullRequestReviewCommentInput() {
        return GitHubDeletePullRequestReviewCommentInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitHubDeletePullRequestReviewInput deletePullRequestReviewInput() {
        return GitHubDeletePullRequestReviewInputBuilder.builder()
                .pullRequestReviewId("x")
                .build();
    }

    static GitHubDeleteRefInput deleteRefInput() {
        return GitHubDeleteRefInputBuilder.builder().refId("x").build();
    }

    static GitHubDeleteRepositoryCustomPropertyInput deleteRepositoryCustomPropertyInput() {
        return GitHubDeleteRepositoryCustomPropertyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitHubDeleteRepositoryRulesetInput deleteRepositoryRulesetInput() {
        return GitHubDeleteRepositoryRulesetInputBuilder.builder()
                .repositoryRulesetId("x")
                .build();
    }

    static GitHubDeleteUserListInput deleteUserListInput() {
        return GitHubDeleteUserListInputBuilder.builder().listId("x").build();
    }

    static GitHubDeleteVerifiableDomainInput deleteVerifiableDomainInput() {
        return GitHubDeleteVerifiableDomainInputBuilder.builder().id("x").build();
    }

    static GitHubDeploymentOrder deploymentOrder() {
        return GitHubDeploymentOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubDeploymentOrderField.CREATED_AT)
                .build();
    }

    static GitHubDequeuePullRequestInput dequeuePullRequestInput() {
        return GitHubDequeuePullRequestInputBuilder.builder().id("x").build();
    }

    static GitHubDisablePullRequestAutoMergeInput disablePullRequestAutoMergeInput() {
        return GitHubDisablePullRequestAutoMergeInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubDiscussionCommentReactionsFilter discussionCommentReactionsFilter() {
        return GitHubDiscussionCommentReactionsFilterBuilder.builder().build();
    }

    static GitHubDiscussionLabelsFilter discussionLabelsFilter() {
        return GitHubDiscussionLabelsFilterBuilder.builder().build();
    }

    static GitHubDiscussionOrder discussionOrder() {
        return GitHubDiscussionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubDiscussionOrderField.CREATED_AT)
                .build();
    }

    static GitHubDiscussionPollOptionOrder discussionPollOptionOrder() {
        return GitHubDiscussionPollOptionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubDiscussionPollOptionOrderField.AUTHORED_ORDER)
                .build();
    }

    static GitHubDiscussionPollOptionsFilter discussionPollOptionsFilter() {
        return GitHubDiscussionPollOptionsFilterBuilder.builder().build();
    }

    static GitHubDiscussionReactionsFilter discussionReactionsFilter() {
        return GitHubDiscussionReactionsFilterBuilder.builder().build();
    }

    static GitHubDismissPullRequestReviewInput dismissPullRequestReviewInput() {
        return GitHubDismissPullRequestReviewInputBuilder.builder()
                .message("x")
                .pullRequestReviewId("x")
                .build();
    }

    static GitHubDismissRepositoryVulnerabilityAlertInput dismissRepositoryVulnerabilityAlertInput() {
        return GitHubDismissRepositoryVulnerabilityAlertInputBuilder.builder()
                .dismissReason(GitHubDismissReason.FIX_STARTED)
                .repositoryVulnerabilityAlertId("x")
                .build();
    }

    static GitHubDismissalRestrictionInput dismissalRestrictionInput() {
        return GitHubDismissalRestrictionInputBuilder.builder().enabled(true).build();
    }

    static GitHubDraftPullRequestReviewComment draftPullRequestReviewComment() {
        return GitHubDraftPullRequestReviewCommentBuilder.builder()
                .body("x")
                .path("x")
                .position(1)
                .build();
    }

    static GitHubDraftPullRequestReviewThread draftPullRequestReviewThread() {
        return GitHubDraftPullRequestReviewThreadBuilder.builder().body("x").build();
    }

    static GitHubEnablePullRequestAutoMergeInput enablePullRequestAutoMergeInput() {
        return GitHubEnablePullRequestAutoMergeInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubEnqueuePullRequestInput enqueuePullRequestInput() {
        return GitHubEnqueuePullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubEnterpriseAdministratorInvitationOrder enterpriseAdministratorInvitationOrder() {
        return GitHubEnterpriseAdministratorInvitationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseAdministratorInvitationOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseAvatarUrlFilter enterpriseAvatarUrlFilter() {
        return GitHubEnterpriseAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubEnterpriseEnterpriseTeamsFilter enterpriseEnterpriseTeamsFilter() {
        return GitHubEnterpriseEnterpriseTeamsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseIdentityProviderExternalIdentitiesFilter
            enterpriseIdentityProviderExternalIdentitiesFilter() {
        return GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseInnersourceVulnerabilitiesFilter enterpriseInnersourceVulnerabilitiesFilter() {
        return GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitHubEnterpriseMemberInvitationOrder enterpriseMemberInvitationOrder() {
        return GitHubEnterpriseMemberInvitationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseMemberInvitationOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseMemberOrder enterpriseMemberOrder() {
        return GitHubEnterpriseMemberOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseMemberOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseMembersFilter enterpriseMembersFilter() {
        return GitHubEnterpriseMembersFilterBuilder.builder().build();
    }

    static GitHubEnterpriseOrder enterpriseOrder() {
        return GitHubEnterpriseOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseOrderField.NAME)
                .build();
    }

    static GitHubEnterpriseOrganizationsFilter enterpriseOrganizationsFilter() {
        return GitHubEnterpriseOrganizationsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseOwnerInfoAdminsFilter enterpriseOwnerInfoAdminsFilter() {
        return GitHubEnterpriseOwnerInfoAdminsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter
            enterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter
            enterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoDomainsFilter enterpriseOwnerInfoDomainsFilter() {
        return GitHubEnterpriseOwnerInfoDomainsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter
            enterpriseOwnerInfoEnterpriseServerInstallationsFilter() {
        return GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoFailedInvitationsFilter enterpriseOwnerInfoFailedInvitationsFilter() {
        return GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter enterpriseOwnerInfoIpAllowListEntriesFilter() {
        return GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter
            enterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter enterpriseOwnerInfoOutsideCollaboratorsFilter() {
        return GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter enterpriseOwnerInfoPendingAdminInvitationsFilter() {
        return GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter
            enterpriseOwnerInfoPendingCollaboratorInvitationsFilter() {
        return GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter enterpriseOwnerInfoPendingMemberInvitationsFilter() {
        return GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter
            enterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter() {
        return GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter
            enterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter
            enterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter
            enterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoSupportEntitlementsFilter enterpriseOwnerInfoSupportEntitlementsFilter() {
        return GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter
            enterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter() {
        return GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseServerInstallationOrder enterpriseServerInstallationOrder() {
        return GitHubEnterpriseServerInstallationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseServerInstallationOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseServerInstallationUserAccountsFilter enterpriseServerInstallationUserAccountsFilter() {
        return GitHubEnterpriseServerInstallationUserAccountsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseServerInstallationUserAccountsUploadsFilter
            enterpriseServerInstallationUserAccountsUploadsFilter() {
        return GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseServerUserAccountEmailOrder enterpriseServerUserAccountEmailOrder() {
        return GitHubEnterpriseServerUserAccountEmailOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseServerUserAccountEmailOrderField.EMAIL)
                .build();
    }

    static GitHubEnterpriseServerUserAccountEmailsFilter enterpriseServerUserAccountEmailsFilter() {
        return GitHubEnterpriseServerUserAccountEmailsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseServerUserAccountOrder enterpriseServerUserAccountOrder() {
        return GitHubEnterpriseServerUserAccountOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseServerUserAccountOrderField.LOGIN)
                .build();
    }

    static GitHubEnterpriseServerUserAccountsUploadOrder enterpriseServerUserAccountsUploadOrder() {
        return GitHubEnterpriseServerUserAccountsUploadOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseServerUserAccountsUploadOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseTeamAssignedOrganizationsFilter enterpriseTeamAssignedOrganizationsFilter() {
        return GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseTeamEnterpriseTeamMembersFilter enterpriseTeamEnterpriseTeamMembersFilter() {
        return GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder().build();
    }

    static GitHubEnterpriseTeamMemberOrder enterpriseTeamMemberOrder() {
        return GitHubEnterpriseTeamMemberOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseTeamMemberOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseTeamOrder enterpriseTeamOrder() {
        return GitHubEnterpriseTeamOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseTeamOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseTeamOrganizationOrder enterpriseTeamOrganizationOrder() {
        return GitHubEnterpriseTeamOrganizationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnterpriseTeamOrganizationOrderField.CREATED_AT)
                .build();
    }

    static GitHubEnterpriseUserAccountAvatarUrlFilter enterpriseUserAccountAvatarUrlFilter() {
        return GitHubEnterpriseUserAccountAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubEnterpriseUserAccountEnterpriseInstallationsFilter
            enterpriseUserAccountEnterpriseInstallationsFilter() {
        return GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder()
                .build();
    }

    static GitHubEnterpriseUserAccountOrganizationsFilter enterpriseUserAccountOrganizationsFilter() {
        return GitHubEnterpriseUserAccountOrganizationsFilterBuilder.builder().build();
    }

    static GitHubEnterpriseUserNamespaceRepositoriesFilter enterpriseUserNamespaceRepositoriesFilter() {
        return GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder.builder().build();
    }

    static GitHubEnvironments environments() {
        return GitHubEnvironmentsBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubEnvironmentOrderField.NAME)
                .build();
    }

    static GitHubFileAddition fileAddition() {
        return GitHubFileAdditionBuilder.builder().contents("x").path("x").build();
    }

    static GitHubFileChanges fileChanges() {
        return GitHubFileChangesBuilder.builder().build();
    }

    static GitHubFileDeletion fileDeletion() {
        return GitHubFileDeletionBuilder.builder().path("x").build();
    }

    static GitHubFileExtensionRestrictionParametersInput fileExtensionRestrictionParametersInput() {
        return GitHubFileExtensionRestrictionParametersInputBuilder.builder()
                .restrictedFileExtensions(List.of("x"))
                .build();
    }

    static GitHubFilePathRestrictionParametersInput filePathRestrictionParametersInput() {
        return GitHubFilePathRestrictionParametersInputBuilder.builder()
                .restrictedFilePaths(List.of("x"))
                .build();
    }

    static GitHubFollowOrganizationInput followOrganizationInput() {
        return GitHubFollowOrganizationInputBuilder.builder()
                .organizationId("x")
                .build();
    }

    static GitHubFollowUserInput followUserInput() {
        return GitHubFollowUserInputBuilder.builder().userId("x").build();
    }

    static GitHubGistFileTextFilter gistFileTextFilter() {
        return GitHubGistFileTextFilterBuilder.builder().build();
    }

    static GitHubGistFilesFilter gistFilesFilter() {
        return GitHubGistFilesFilterBuilder.builder().build();
    }

    static GitHubGistForksFilter gistForksFilter() {
        return GitHubGistForksFilterBuilder.builder().build();
    }

    static GitHubGistOrder gistOrder() {
        return GitHubGistOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubGistOrderField.CREATED_AT)
                .build();
    }

    static GitHubGistStargazersFilter gistStargazersFilter() {
        return GitHubGistStargazersFilterBuilder.builder().build();
    }

    static GitHubGitActorAvatarUrlFilter gitActorAvatarUrlFilter() {
        return GitHubGitActorAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubGrantEnterpriseOrganizationsMigratorRoleInput grantEnterpriseOrganizationsMigratorRoleInput() {
        return GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GitHubGrantMigratorRoleInput grantMigratorRoleInput() {
        return GitHubGrantMigratorRoleInputBuilder.builder()
                .actor("x")
                .actorType(GitHubActorType.TEAM)
                .organizationId("x")
                .build();
    }

    static GitHubImportProjectInput importProjectInput() {
        return GitHubImportProjectInputBuilder.builder()
                .columnImports(List.of(GitHubProjectColumnImportBuilder.builder()
                        .columnName("x")
                        .position(1)
                        .build()))
                .name("x")
                .ownerName("x")
                .build();
    }

    static GitHubInviteEnterpriseAdminInput inviteEnterpriseAdminInput() {
        return GitHubInviteEnterpriseAdminInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubInviteEnterpriseMemberInput inviteEnterpriseMemberInput() {
        return GitHubInviteEnterpriseMemberInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubIpAllowListEntryOrder ipAllowListEntryOrder() {
        return GitHubIpAllowListEntryOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                .build();
    }

    static GitHubIssueBlockedByFilter issueBlockedByFilter() {
        return GitHubIssueBlockedByFilterBuilder.builder().build();
    }

    static GitHubIssueBlockingFilter issueBlockingFilter() {
        return GitHubIssueBlockingFilterBuilder.builder().build();
    }

    static GitHubIssueClosedByPullRequestsReferencesFilter issueClosedByPullRequestsReferencesFilter() {
        return GitHubIssueClosedByPullRequestsReferencesFilterBuilder.builder().build();
    }

    static GitHubIssueCommentOrder issueCommentOrder() {
        return GitHubIssueCommentOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueCommentOrderField.UPDATED_AT)
                .build();
    }

    static GitHubIssueCommentReactionsFilter issueCommentReactionsFilter() {
        return GitHubIssueCommentReactionsFilterBuilder.builder().build();
    }

    static GitHubIssueCommentsFilter issueCommentsFilter() {
        return GitHubIssueCommentsFilterBuilder.builder().build();
    }

    static GitHubIssueContributionsByRepositoryContributionsFilter issueContributionsByRepositoryContributionsFilter() {
        return GitHubIssueContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubIssueDependencyOrder issueDependencyOrder() {
        return GitHubIssueDependencyOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueDependencyOrderField.CREATED_AT)
                .build();
    }

    static GitHubIssueFieldCreateOrUpdateInput issueFieldCreateOrUpdateInput() {
        return GitHubIssueFieldCreateOrUpdateInputBuilder.builder().fieldId("x").build();
    }

    static GitHubIssueFieldOrder issueFieldOrder() {
        return GitHubIssueFieldOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueFieldOrderField.CREATED_AT)
                .build();
    }

    static GitHubIssueFieldSingleSelectOptionInput issueFieldSingleSelectOptionInput() {
        return GitHubIssueFieldSingleSelectOptionInputBuilder.builder()
                .color(GitHubIssueFieldSingleSelectOptionColor.BLUE)
                .name("x")
                .priority(1)
                .build();
    }

    static GitHubIssueFieldUpdateInput issueFieldUpdateInput() {
        return GitHubIssueFieldUpdateInputBuilder.builder()
                .fieldName("x")
                .operation(GitHubIssueFieldUpdateOperation.ADD)
                .build();
    }

    static GitHubIssueFieldValueFilter issueFieldValueFilter() {
        return GitHubIssueFieldValueFilterBuilder.builder().build();
    }

    static GitHubIssueFilters issueFilters() {
        return GitHubIssueFiltersBuilder.builder().build();
    }

    static GitHubIssueHovercardFilter issueHovercardFilter() {
        return GitHubIssueHovercardFilterBuilder.builder().build();
    }

    static GitHubIssueLabelsFilter issueLabelsFilter() {
        return GitHubIssueLabelsFilterBuilder.builder().build();
    }

    static GitHubIssueOrder issueOrder() {
        return GitHubIssueOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueOrderField.COMMENTS)
                .build();
    }

    static GitHubIssueProjectCardsFilter issueProjectCardsFilter() {
        return GitHubIssueProjectCardsFilterBuilder.builder().build();
    }

    static GitHubIssueProjectItemsFilter issueProjectItemsFilter() {
        return GitHubIssueProjectItemsFilterBuilder.builder().build();
    }

    static GitHubIssueProjectsV2Filter issueProjectsV2Filter() {
        return GitHubIssueProjectsV2FilterBuilder.builder().build();
    }

    static GitHubIssueReactionsFilter issueReactionsFilter() {
        return GitHubIssueReactionsFilterBuilder.builder().build();
    }

    static GitHubIssueRelatesToFilter issueRelatesToFilter() {
        return GitHubIssueRelatesToFilterBuilder.builder().build();
    }

    static GitHubIssueRelatesToOrder issueRelatesToOrder() {
        return GitHubIssueRelatesToOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueRelatesToOrderField.CREATED_AT)
                .build();
    }

    static GitHubIssueStateReasonFilter issueStateReasonFilter() {
        return GitHubIssueStateReasonFilterBuilder.builder().build();
    }

    static GitHubIssueStateUpdateInput issueStateUpdateInput() {
        return GitHubIssueStateUpdateInputBuilder.builder()
                .value(GitHubIssueState.CLOSED)
                .build();
    }

    static GitHubIssueSuggestedActorsFilter issueSuggestedActorsFilter() {
        return GitHubIssueSuggestedActorsFilterBuilder.builder().build();
    }

    static GitHubIssueTemplateLabelsFilter issueTemplateLabelsFilter() {
        return GitHubIssueTemplateLabelsFilterBuilder.builder().build();
    }

    static GitHubIssueTimelineFilter issueTimelineFilter() {
        return GitHubIssueTimelineFilterBuilder.builder().build();
    }

    static GitHubIssueTimelineItemsFilter issueTimelineItemsFilter() {
        return GitHubIssueTimelineItemsFilterBuilder.builder().build();
    }

    static GitHubIssueTrackedIssuesCountFilter issueTrackedIssuesCountFilter() {
        return GitHubIssueTrackedIssuesCountFilterBuilder.builder().build();
    }

    static GitHubIssueTypeIssuesFilter issueTypeIssuesFilter() {
        return GitHubIssueTypeIssuesFilterBuilder.builder().build();
    }

    static GitHubIssueTypeOrder issueTypeOrder() {
        return GitHubIssueTypeOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubIssueTypeOrderField.CREATED_AT)
                .build();
    }

    static GitHubIssueTypeUpdateInput issueTypeUpdateInput() {
        return GitHubIssueTypeUpdateInputBuilder.builder().build();
    }

    static GitHubLabelIssuesFilter labelIssuesFilter() {
        return GitHubLabelIssuesFilterBuilder.builder().build();
    }

    static GitHubLabelOrder labelOrder() {
        return GitHubLabelOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubLabelOrderField.CREATED_AT)
                .build();
    }

    static GitHubLabelPullRequestsFilter labelPullRequestsFilter() {
        return GitHubLabelPullRequestsFilterBuilder.builder().build();
    }

    static GitHubLabelUpdateInput labelUpdateInput() {
        return GitHubLabelUpdateInputBuilder.builder().labelId("x").build();
    }

    static GitHubLabelableLabelsFilter labelableLabelsFilter() {
        return GitHubLabelableLabelsFilterBuilder.builder().build();
    }

    static GitHubLanguageOrder languageOrder() {
        return GitHubLanguageOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubLanguageOrderField.SIZE)
                .build();
    }

    static GitHubLinkProjectV2ToRepositoryInput linkProjectV2ToRepositoryInput() {
        return GitHubLinkProjectV2ToRepositoryInputBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubLinkProjectV2ToTeamInput linkProjectV2ToTeamInput() {
        return GitHubLinkProjectV2ToTeamInputBuilder.builder()
                .projectId("x")
                .teamId("x")
                .build();
    }

    static GitHubLinkRepositoryToProjectInput linkRepositoryToProjectInput() {
        return GitHubLinkRepositoryToProjectInputBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubLockLockableInput lockLockableInput() {
        return GitHubLockLockableInputBuilder.builder().lockableId("x").build();
    }

    static GitHubMannequinAvatarUrlFilter mannequinAvatarUrlFilter() {
        return GitHubMannequinAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubMannequinOrder mannequinOrder() {
        return GitHubMannequinOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubMannequinOrderField.CREATED_AT)
                .build();
    }

    static GitHubMarkDiscussionCommentAsAnswerInput markDiscussionCommentAsAnswerInput() {
        return GitHubMarkDiscussionCommentAsAnswerInputBuilder.builder().id("x").build();
    }

    static GitHubMarkFileAsViewedInput markFileAsViewedInput() {
        return GitHubMarkFileAsViewedInputBuilder.builder()
                .path("x")
                .pullRequestId("x")
                .build();
    }

    static GitHubMarkProjectV2AsTemplateInput markProjectV2AsTemplateInput() {
        return GitHubMarkProjectV2AsTemplateInputBuilder.builder()
                .projectId("x")
                .build();
    }

    static GitHubMarkPullRequestReadyForReviewInput markPullRequestReadyForReviewInput() {
        return GitHubMarkPullRequestReadyForReviewInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubMarketplaceListingLogoUrlFilter marketplaceListingLogoUrlFilter() {
        return GitHubMarketplaceListingLogoUrlFilterBuilder.builder().build();
    }

    static GitHubMaxFilePathLengthParametersInput maxFilePathLengthParametersInput() {
        return GitHubMaxFilePathLengthParametersInputBuilder.builder()
                .maxFilePathLength(1)
                .build();
    }

    static GitHubMaxFileSizeParametersInput maxFileSizeParametersInput() {
        return GitHubMaxFileSizeParametersInputBuilder.builder().maxFileSize(1).build();
    }

    static GitHubMergeBranchInput mergeBranchInput() {
        return GitHubMergeBranchInputBuilder.builder()
                .base("x")
                .head("x")
                .repositoryId("x")
                .build();
    }

    static GitHubMergePullRequestInput mergePullRequestInput() {
        return GitHubMergePullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubMergeQueueParametersInput mergeQueueParametersInput() {
        return GitHubMergeQueueParametersInputBuilder.builder()
                .checkResponseTimeoutMinutes(1)
                .groupingStrategy(GitHubMergeQueueGroupingStrategy.ALLGREEN)
                .maxEntriesToBuild(1)
                .maxEntriesToMerge(1)
                .mergeMethod(GitHubMergeQueueMergeMethod.MERGE)
                .minEntriesToMerge(1)
                .minEntriesToMergeWaitMinutes(1)
                .build();
    }

    static GitHubMilestoneIssuesFilter milestoneIssuesFilter() {
        return GitHubMilestoneIssuesFilterBuilder.builder().build();
    }

    static GitHubMilestoneOrder milestoneOrder() {
        return GitHubMilestoneOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubMilestoneOrderField.CREATED_AT)
                .build();
    }

    static GitHubMilestonePullRequestsFilter milestonePullRequestsFilter() {
        return GitHubMilestonePullRequestsFilterBuilder.builder().build();
    }

    static GitHubMinimizeCommentInput minimizeCommentInput() {
        return GitHubMinimizeCommentInputBuilder.builder()
                .classifier(GitHubReportedContentClassifiers.ABUSE)
                .subjectId("x")
                .build();
    }

    static GitHubMoveProjectCardInput moveProjectCardInput() {
        return GitHubMoveProjectCardInputBuilder.builder()
                .cardId("x")
                .columnId("x")
                .build();
    }

    static GitHubMoveProjectColumnInput moveProjectColumnInput() {
        return GitHubMoveProjectColumnInputBuilder.builder().columnId("x").build();
    }

    static GitHubOidcProviderExternalIdentitiesFilter oidcProviderExternalIdentitiesFilter() {
        return GitHubOidcProviderExternalIdentitiesFilterBuilder.builder().build();
    }

    static GitHubOrgEnterpriseOwnerOrder orgEnterpriseOwnerOrder() {
        return GitHubOrgEnterpriseOwnerOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubOrgEnterpriseOwnerOrderField.LOGIN)
                .build();
    }

    static GitHubOrganizationAnyPinnableItemsFilter organizationAnyPinnableItemsFilter() {
        return GitHubOrganizationAnyPinnableItemsFilterBuilder.builder().build();
    }

    static GitHubOrganizationAuditLogFilter organizationAuditLogFilter() {
        return GitHubOrganizationAuditLogFilterBuilder.builder().build();
    }

    static GitHubOrganizationAvatarUrlFilter organizationAvatarUrlFilter() {
        return GitHubOrganizationAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubOrganizationDomainsFilter organizationDomainsFilter() {
        return GitHubOrganizationDomainsFilterBuilder.builder().build();
    }

    static GitHubOrganizationEnterpriseOwnersFilter organizationEnterpriseOwnersFilter() {
        return GitHubOrganizationEnterpriseOwnersFilterBuilder.builder().build();
    }

    static GitHubOrganizationIdentityProviderExternalIdentitiesFilter
            organizationIdentityProviderExternalIdentitiesFilter() {
        return GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationInnersourceVulnerabilitiesFilter organizationInnersourceVulnerabilitiesFilter() {
        return GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationIpAllowListEntriesFilter organizationIpAllowListEntriesFilter() {
        return GitHubOrganizationIpAllowListEntriesFilterBuilder.builder().build();
    }

    static GitHubOrganizationIssueFieldsFilter organizationIssueFieldsFilter() {
        return GitHubOrganizationIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubOrganizationIssueTypesFilter organizationIssueTypesFilter() {
        return GitHubOrganizationIssueTypesFilterBuilder.builder().build();
    }

    static GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter
            organizationLifetimeReceivedSponsorshipValuesFilter() {
        return GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationMannequinsFilter organizationMannequinsFilter() {
        return GitHubOrganizationMannequinsFilterBuilder.builder().build();
    }

    static GitHubOrganizationMemberStatusesFilter organizationMemberStatusesFilter() {
        return GitHubOrganizationMemberStatusesFilterBuilder.builder().build();
    }

    static GitHubOrganizationOrder organizationOrder() {
        return GitHubOrganizationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubOrganizationOrderField.CREATED_AT)
                .build();
    }

    static GitHubOrganizationPackagesFilter organizationPackagesFilter() {
        return GitHubOrganizationPackagesFilterBuilder.builder().build();
    }

    static GitHubOrganizationPinnableItemsFilter organizationPinnableItemsFilter() {
        return GitHubOrganizationPinnableItemsFilterBuilder.builder().build();
    }

    static GitHubOrganizationPinnedIssueFieldsFilter organizationPinnedIssueFieldsFilter() {
        return GitHubOrganizationPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubOrganizationPinnedItemsFilter organizationPinnedItemsFilter() {
        return GitHubOrganizationPinnedItemsFilterBuilder.builder().build();
    }

    static GitHubOrganizationProjectsFilter organizationProjectsFilter() {
        return GitHubOrganizationProjectsFilterBuilder.builder().build();
    }

    static GitHubOrganizationProjectsV2Filter organizationProjectsV2Filter() {
        return GitHubOrganizationProjectsV2FilterBuilder.builder().build();
    }

    static GitHubOrganizationPropertyConditionTargetInput organizationPropertyConditionTargetInput() {
        return GitHubOrganizationPropertyConditionTargetInputBuilder.builder()
                .exclude(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .include(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .build();
    }

    static GitHubOrganizationPropertyTargetDefinitionInput organizationPropertyTargetDefinitionInput() {
        return GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .build();
    }

    static GitHubOrganizationRepositoriesFilter organizationRepositoriesFilter() {
        return GitHubOrganizationRepositoriesFilterBuilder.builder().build();
    }

    static GitHubOrganizationRepositoryDiscussionCommentsFilter organizationRepositoryDiscussionCommentsFilter() {
        return GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationRepositoryDiscussionsFilter organizationRepositoryDiscussionsFilter() {
        return GitHubOrganizationRepositoryDiscussionsFilterBuilder.builder().build();
    }

    static GitHubOrganizationRepositoryFilter organizationRepositoryFilter() {
        return GitHubOrganizationRepositoryFilterBuilder.builder().build();
    }

    static GitHubOrganizationRepositoryMigrationsFilter organizationRepositoryMigrationsFilter() {
        return GitHubOrganizationRepositoryMigrationsFilterBuilder.builder().build();
    }

    static GitHubOrganizationRulesetFilter organizationRulesetFilter() {
        return GitHubOrganizationRulesetFilterBuilder.builder().build();
    }

    static GitHubOrganizationRulesetsFilter organizationRulesetsFilter() {
        return GitHubOrganizationRulesetsFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsoringFilter organizationSponsoringFilter() {
        return GitHubOrganizationSponsoringFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsorsActivitiesFilter organizationSponsorsActivitiesFilter() {
        return GitHubOrganizationSponsorsActivitiesFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsorsFilter organizationSponsorsFilter() {
        return GitHubOrganizationSponsorsFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsorshipForViewerAsSponsorFilter organizationSponsorshipForViewerAsSponsorFilter() {
        return GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationSponsorshipForViewerAsSponsorableFilter
            organizationSponsorshipForViewerAsSponsorableFilter() {
        return GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationSponsorshipNewslettersFilter organizationSponsorshipNewslettersFilter() {
        return GitHubOrganizationSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsorshipsAsMaintainerFilter organizationSponsorshipsAsMaintainerFilter() {
        return GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static GitHubOrganizationSponsorshipsAsSponsorFilter organizationSponsorshipsAsSponsorFilter() {
        return GitHubOrganizationSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static GitHubOrganizationTeamsFilter organizationTeamsFilter() {
        return GitHubOrganizationTeamsFilterBuilder.builder().build();
    }

    static GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter
            organizationTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                .build();
    }

    static GitHubOrganizationsHovercardContextRelevantOrganizationsFilter
            organizationsHovercardContextRelevantOrganizationsFilter() {
        return GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder()
                .build();
    }

    static GitHubPackageFileOrder packageFileOrder() {
        return GitHubPackageFileOrderBuilder.builder().build();
    }

    static GitHubPackageOrder packageOrder() {
        return GitHubPackageOrderBuilder.builder().build();
    }

    static GitHubPackageVersionFilesFilter packageVersionFilesFilter() {
        return GitHubPackageVersionFilesFilterBuilder.builder().build();
    }

    static GitHubPackageVersionOrder packageVersionOrder() {
        return GitHubPackageVersionOrderBuilder.builder().build();
    }

    static GitHubPackageVersionsFilter packageVersionsFilter() {
        return GitHubPackageVersionsFilterBuilder.builder().build();
    }

    static GitHubPendingIssueSuggestionRef pendingIssueSuggestionRef() {
        return GitHubPendingIssueSuggestionRefBuilder.builder()
                .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                .build();
    }

    static GitHubPinEnvironmentInput pinEnvironmentInput() {
        return GitHubPinEnvironmentInputBuilder.builder()
                .environmentId("x")
                .pinned(true)
                .build();
    }

    static GitHubPinIssueCommentInput pinIssueCommentInput() {
        return GitHubPinIssueCommentInputBuilder.builder().issueCommentId("x").build();
    }

    static GitHubPinIssueInput pinIssueInput() {
        return GitHubPinIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubPinnedEnvironmentOrder pinnedEnvironmentOrder() {
        return GitHubPinnedEnvironmentOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubPinnedEnvironmentOrderField.POSITION)
                .build();
    }

    static GitHubPinnedIssueFieldOrder pinnedIssueFieldOrder() {
        return GitHubPinnedIssueFieldOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubPinnedIssueFieldOrderField.POSITION)
                .build();
    }

    static GitHubProjectCardImport projectCardImport() {
        return GitHubProjectCardImportBuilder.builder()
                .number(1)
                .repository("x")
                .build();
    }

    static GitHubProjectColumnCardsFilter projectColumnCardsFilter() {
        return GitHubProjectColumnCardsFilterBuilder.builder().build();
    }

    static GitHubProjectColumnImport projectColumnImport() {
        return GitHubProjectColumnImportBuilder.builder()
                .columnName("x")
                .position(1)
                .build();
    }

    static GitHubProjectOrder projectOrder() {
        return GitHubProjectOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectOrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectOwnerProjectsFilter projectOwnerProjectsFilter() {
        return GitHubProjectOwnerProjectsFilterBuilder.builder().build();
    }

    static GitHubProjectPendingCardsFilter projectPendingCardsFilter() {
        return GitHubProjectPendingCardsFilterBuilder.builder().build();
    }

    static GitHubProjectV2Collaborator projectV2Collaborator() {
        return GitHubProjectV2CollaboratorBuilder.builder()
                .role(GitHubProjectV2Roles.ADMIN)
                .build();
    }

    static GitHubProjectV2FieldOrder projectV2FieldOrder() {
        return GitHubProjectV2FieldOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2FieldOrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectV2FieldValue projectV2FieldValue() {
        return GitHubProjectV2FieldValueBuilder.builder().build();
    }

    static GitHubProjectV2FieldsFilter projectV2FieldsFilter() {
        return GitHubProjectV2FieldsFilterBuilder.builder().build();
    }

    static GitHubProjectV2Filters projectV2Filters() {
        return GitHubProjectV2FiltersBuilder.builder().build();
    }

    static GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter
            projectV2ItemFieldPullRequestValuePullRequestsFilter() {
        return GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder()
                .build();
    }

    static GitHubProjectV2ItemFieldValueOrder projectV2ItemFieldValueOrder() {
        return GitHubProjectV2ItemFieldValueOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2ItemFieldValueOrderField.POSITION)
                .build();
    }

    static GitHubProjectV2ItemFieldValuesFilter projectV2ItemFieldValuesFilter() {
        return GitHubProjectV2ItemFieldValuesFilterBuilder.builder().build();
    }

    static GitHubProjectV2ItemOrder projectV2ItemOrder() {
        return GitHubProjectV2ItemOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2ItemOrderField.POSITION)
                .build();
    }

    static GitHubProjectV2ItemsFilter projectV2ItemsFilter() {
        return GitHubProjectV2ItemsFilterBuilder.builder().build();
    }

    static GitHubProjectV2Iteration projectV2Iteration() {
        return GitHubProjectV2IterationBuilder.builder()
                .duration(1)
                .startDate(LocalDate.of(2024, 5, 1))
                .title("x")
                .build();
    }

    static GitHubProjectV2IterationFieldConfigurationInput projectV2IterationFieldConfigurationInput() {
        return GitHubProjectV2IterationFieldConfigurationInputBuilder.builder()
                .duration(1)
                .iterations(List.of(GitHubProjectV2IterationBuilder.builder()
                        .duration(1)
                        .startDate(LocalDate.of(2024, 5, 1))
                        .title("x")
                        .build()))
                .startDate(LocalDate.of(2024, 5, 1))
                .build();
    }

    static GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter projectV2MultiSelectFieldMultiSelectOptionsFilter() {
        return GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder()
                .build();
    }

    static GitHubProjectV2MultiSelectFieldOptionInput projectV2MultiSelectFieldOptionInput() {
        return GitHubProjectV2MultiSelectFieldOptionInputBuilder.builder()
                .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                .description("x")
                .name("x")
                .build();
    }

    static GitHubProjectV2Order projectV2Order() {
        return GitHubProjectV2OrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2OrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectV2OwnerProjectsV2Filter projectV2OwnerProjectsV2Filter() {
        return GitHubProjectV2OwnerProjectsV2FilterBuilder.builder().build();
    }

    static GitHubProjectV2RepositoriesFilter projectV2RepositoriesFilter() {
        return GitHubProjectV2RepositoriesFilterBuilder.builder().build();
    }

    static GitHubProjectV2SingleSelectFieldOptionInput projectV2SingleSelectFieldOptionInput() {
        return GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder()
                .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                .description("x")
                .name("x")
                .build();
    }

    static GitHubProjectV2SingleSelectFieldOptionsFilter projectV2SingleSelectFieldOptionsFilter() {
        return GitHubProjectV2SingleSelectFieldOptionsFilterBuilder.builder().build();
    }

    static GitHubProjectV2StatusOrder projectV2StatusOrder() {
        return GitHubProjectV2StatusOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2StatusUpdateOrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectV2StatusUpdatesFilter projectV2StatusUpdatesFilter() {
        return GitHubProjectV2StatusUpdatesFilterBuilder.builder().build();
    }

    static GitHubProjectV2TeamsFilter projectV2TeamsFilter() {
        return GitHubProjectV2TeamsFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewConfigurationInput projectV2ViewConfigurationInput() {
        return GitHubProjectV2ViewConfigurationInputBuilder.builder().build();
    }

    static GitHubProjectV2ViewFieldsFilter projectV2ViewFieldsFilter() {
        return GitHubProjectV2ViewFieldsFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewGroupByFieldsFilter projectV2ViewGroupByFieldsFilter() {
        return GitHubProjectV2ViewGroupByFieldsFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewGroupByFilter projectV2ViewGroupByFilter() {
        return GitHubProjectV2ViewGroupByFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewOrder projectV2ViewOrder() {
        return GitHubProjectV2ViewOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2ViewOrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectV2ViewVerticalGroupByFieldsFilter projectV2ViewVerticalGroupByFieldsFilter() {
        return GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewVerticalGroupByFilter projectV2ViewVerticalGroupByFilter() {
        return GitHubProjectV2ViewVerticalGroupByFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewVisibleFieldsFilter projectV2ViewVisibleFieldsFilter() {
        return GitHubProjectV2ViewVisibleFieldsFilterBuilder.builder().build();
    }

    static GitHubProjectV2ViewsFilter projectV2ViewsFilter() {
        return GitHubProjectV2ViewsFilterBuilder.builder().build();
    }

    static GitHubProjectV2WorkflowOrder projectV2WorkflowOrder() {
        return GitHubProjectV2WorkflowOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubProjectV2WorkflowsOrderField.CREATED_AT)
                .build();
    }

    static GitHubProjectV2WorkflowsFilter projectV2WorkflowsFilter() {
        return GitHubProjectV2WorkflowsFilterBuilder.builder().build();
    }

    static GitHubPromoteRepositoryCustomPropertyInput promoteRepositoryCustomPropertyInput() {
        return GitHubPromoteRepositoryCustomPropertyInputBuilder.builder()
                .repositoryCustomPropertyId("x")
                .build();
    }

    static GitHubPropertyTargetDefinitionInput propertyTargetDefinitionInput() {
        return GitHubPropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .build();
    }

    static GitHubPublishSponsorsTierInput publishSponsorsTierInput() {
        return GitHubPublishSponsorsTierInputBuilder.builder().tierId("x").build();
    }

    static GitHubPullRequestAutoMergeRequestFilter pullRequestAutoMergeRequestFilter() {
        return GitHubPullRequestAutoMergeRequestFilterBuilder.builder().build();
    }

    static GitHubPullRequestClosingIssuesReferencesFilter pullRequestClosingIssuesReferencesFilter() {
        return GitHubPullRequestClosingIssuesReferencesFilterBuilder.builder().build();
    }

    static GitHubPullRequestCommentsFilter pullRequestCommentsFilter() {
        return GitHubPullRequestCommentsFilterBuilder.builder().build();
    }

    static GitHubPullRequestContributionsByRepositoryContributionsFilter
            pullRequestContributionsByRepositoryContributionsFilter() {
        return GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubPullRequestHovercardFilter pullRequestHovercardFilter() {
        return GitHubPullRequestHovercardFilterBuilder.builder().build();
    }

    static GitHubPullRequestLabelsFilter pullRequestLabelsFilter() {
        return GitHubPullRequestLabelsFilterBuilder.builder().build();
    }

    static GitHubPullRequestLatestOpinionatedReviewsFilter pullRequestLatestOpinionatedReviewsFilter() {
        return GitHubPullRequestLatestOpinionatedReviewsFilterBuilder.builder().build();
    }

    static GitHubPullRequestOrder pullRequestOrder() {
        return GitHubPullRequestOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubPullRequestOrderField.CREATED_AT)
                .build();
    }

    static GitHubPullRequestParametersInput pullRequestParametersInput() {
        return GitHubPullRequestParametersInputBuilder.builder()
                .dismissStaleReviewsOnPush(true)
                .requireCodeOwnerReview(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .build();
    }

    static GitHubPullRequestProjectCardsFilter pullRequestProjectCardsFilter() {
        return GitHubPullRequestProjectCardsFilterBuilder.builder().build();
    }

    static GitHubPullRequestProjectItemsFilter pullRequestProjectItemsFilter() {
        return GitHubPullRequestProjectItemsFilterBuilder.builder().build();
    }

    static GitHubPullRequestProjectsV2Filter pullRequestProjectsV2Filter() {
        return GitHubPullRequestProjectsV2FilterBuilder.builder().build();
    }

    static GitHubPullRequestReactionsFilter pullRequestReactionsFilter() {
        return GitHubPullRequestReactionsFilterBuilder.builder().build();
    }

    static GitHubPullRequestReviewCommentReactionsFilter pullRequestReviewCommentReactionsFilter() {
        return GitHubPullRequestReviewCommentReactionsFilterBuilder.builder().build();
    }

    static GitHubPullRequestReviewContributionsByRepositoryContributionsFilter
            pullRequestReviewContributionsByRepositoryContributionsFilter() {
        return GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static GitHubPullRequestReviewReactionsFilter pullRequestReviewReactionsFilter() {
        return GitHubPullRequestReviewReactionsFilterBuilder.builder().build();
    }

    static GitHubPullRequestReviewThreadCommentsFilter pullRequestReviewThreadCommentsFilter() {
        return GitHubPullRequestReviewThreadCommentsFilterBuilder.builder().build();
    }

    static GitHubPullRequestReviewsFilter pullRequestReviewsFilter() {
        return GitHubPullRequestReviewsFilterBuilder.builder().build();
    }

    static GitHubPullRequestSuggestedActorsFilter pullRequestSuggestedActorsFilter() {
        return GitHubPullRequestSuggestedActorsFilterBuilder.builder().build();
    }

    static GitHubPullRequestSuggestedReviewerActorsFilter pullRequestSuggestedReviewerActorsFilter() {
        return GitHubPullRequestSuggestedReviewerActorsFilterBuilder.builder().build();
    }

    static GitHubPullRequestThreadCommentsFilter pullRequestThreadCommentsFilter() {
        return GitHubPullRequestThreadCommentsFilterBuilder.builder().build();
    }

    static GitHubPullRequestTimelineFilter pullRequestTimelineFilter() {
        return GitHubPullRequestTimelineFilterBuilder.builder().build();
    }

    static GitHubPullRequestTimelineItemsFilter pullRequestTimelineItemsFilter() {
        return GitHubPullRequestTimelineItemsFilterBuilder.builder().build();
    }

    static GitHubPullRequestViewerCanDisableAutoMergeFilter pullRequestViewerCanDisableAutoMergeFilter() {
        return GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder.builder().build();
    }

    static GitHubPullRequestViewerCanEnableAutoMergeFilter pullRequestViewerCanEnableAutoMergeFilter() {
        return GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder.builder().build();
    }

    static GitHubPullRequestViewerMergeBodyTextFilter pullRequestViewerMergeBodyTextFilter() {
        return GitHubPullRequestViewerMergeBodyTextFilterBuilder.builder().build();
    }

    static GitHubPullRequestViewerMergeHeadlineTextFilter pullRequestViewerMergeHeadlineTextFilter() {
        return GitHubPullRequestViewerMergeHeadlineTextFilterBuilder.builder().build();
    }

    static GitHubQueryEnterpriseFilter queryEnterpriseFilter() {
        return GitHubQueryEnterpriseFilterBuilder.builder().build();
    }

    static GitHubQueryMarketplaceCategoriesFilter queryMarketplaceCategoriesFilter() {
        return GitHubQueryMarketplaceCategoriesFilterBuilder.builder().build();
    }

    static GitHubQueryMarketplaceCategoryFilter queryMarketplaceCategoryFilter() {
        return GitHubQueryMarketplaceCategoryFilterBuilder.builder().build();
    }

    static GitHubQueryMarketplaceListingsFilter queryMarketplaceListingsFilter() {
        return GitHubQueryMarketplaceListingsFilterBuilder.builder().build();
    }

    static GitHubQueryRateLimitFilter queryRateLimitFilter() {
        return GitHubQueryRateLimitFilterBuilder.builder().build();
    }

    static GitHubQueryRepositoryFilter queryRepositoryFilter() {
        return GitHubQueryRepositoryFilterBuilder.builder().build();
    }

    static GitHubQuerySecurityAdvisoriesFilter querySecurityAdvisoriesFilter() {
        return GitHubQuerySecurityAdvisoriesFilterBuilder.builder().build();
    }

    static GitHubQuerySecurityVulnerabilitiesFilter querySecurityVulnerabilitiesFilter() {
        return GitHubQuerySecurityVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitHubQuerySponsorablesFilter querySponsorablesFilter() {
        return GitHubQuerySponsorablesFilterBuilder.builder().build();
    }

    static GitHubReactableReactionsFilter reactableReactionsFilter() {
        return GitHubReactableReactionsFilterBuilder.builder().build();
    }

    static GitHubReactionOrder reactionOrder() {
        return GitHubReactionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubReactionOrderField.CREATED_AT)
                .build();
    }

    static GitHubRefAssociatedPullRequestsFilter refAssociatedPullRequestsFilter() {
        return GitHubRefAssociatedPullRequestsFilterBuilder.builder().build();
    }

    static GitHubRefNameConditionTargetInput refNameConditionTargetInput() {
        return GitHubRefNameConditionTargetInputBuilder.builder()
                .exclude(List.of("x"))
                .include(List.of("x"))
                .build();
    }

    static GitHubRefOrder refOrder() {
        return GitHubRefOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubRefOrderField.ALPHABETICAL)
                .build();
    }

    static GitHubRefRulesFilter refRulesFilter() {
        return GitHubRefRulesFilterBuilder.builder().build();
    }

    static GitHubRefUpdate refUpdate() {
        return GitHubRefUpdateBuilder.builder().afterOid("x").name("x").build();
    }

    static GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput
            regenerateEnterpriseIdentityProviderRecoveryCodesInput() {
        return GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubRegenerateVerifiableDomainTokenInput regenerateVerifiableDomainTokenInput() {
        return GitHubRegenerateVerifiableDomainTokenInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitHubRejectDeploymentsInput rejectDeploymentsInput() {
        return GitHubRejectDeploymentsInputBuilder.builder()
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();
    }

    static GitHubRejectPendingIssueSuggestionsInput rejectPendingIssueSuggestionsInput() {
        return GitHubRejectPendingIssueSuggestionsInputBuilder.builder()
                .actorId("x")
                .issueId("x")
                .suggestions(List.of(GitHubPendingIssueSuggestionRefBuilder.builder()
                        .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();
    }

    static GitHubReleaseOrder releaseOrder() {
        return GitHubReleaseOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubReleaseOrderField.CREATED_AT)
                .build();
    }

    static GitHubReleaseReactionsFilter releaseReactionsFilter() {
        return GitHubReleaseReactionsFilterBuilder.builder().build();
    }

    static GitHubReleaseReleaseAssetsFilter releaseReleaseAssetsFilter() {
        return GitHubReleaseReleaseAssetsFilterBuilder.builder().build();
    }

    static GitHubReleaseShortDescriptionHTMLFilter releaseShortDescriptionHTMLFilter() {
        return GitHubReleaseShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static GitHubRemoveAssigneesFromAssignableInput removeAssigneesFromAssignableInput() {
        return GitHubRemoveAssigneesFromAssignableInputBuilder.builder()
                .assignableId("x")
                .assigneeIds(List.of("x"))
                .build();
    }

    static GitHubRemoveBlockedByInput removeBlockedByInput() {
        return GitHubRemoveBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();
    }

    static GitHubRemoveCloseIssueReferencesInput removeCloseIssueReferencesInput() {
        return GitHubRemoveCloseIssueReferencesInputBuilder.builder()
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();
    }

    static GitHubRemoveEnterpriseAdminInput removeEnterpriseAdminInput() {
        return GitHubRemoveEnterpriseAdminInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GitHubRemoveEnterpriseIdentityProviderInput removeEnterpriseIdentityProviderInput() {
        return GitHubRemoveEnterpriseIdentityProviderInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubRemoveEnterpriseMemberInput removeEnterpriseMemberInput() {
        return GitHubRemoveEnterpriseMemberInputBuilder.builder()
                .enterpriseId("x")
                .userId("x")
                .build();
    }

    static GitHubRemoveEnterpriseOrganizationInput removeEnterpriseOrganizationInput() {
        return GitHubRemoveEnterpriseOrganizationInputBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .build();
    }

    static GitHubRemoveEnterpriseSupportEntitlementInput removeEnterpriseSupportEntitlementInput() {
        return GitHubRemoveEnterpriseSupportEntitlementInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GitHubRemoveLabelsFromLabelableInput removeLabelsFromLabelableInput() {
        return GitHubRemoveLabelsFromLabelableInputBuilder.builder()
                .labelIds(List.of("x"))
                .labelableId("x")
                .build();
    }

    static GitHubRemoveOutsideCollaboratorInput removeOutsideCollaboratorInput() {
        return GitHubRemoveOutsideCollaboratorInputBuilder.builder()
                .organizationId("x")
                .userId("x")
                .build();
    }

    static GitHubRemovePullRequestCreationCapBypassUsersInput removePullRequestCreationCapBypassUsersInput() {
        return GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder()
                .repositoryId("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitHubRemoveReactionInput removeReactionInput() {
        return GitHubRemoveReactionInputBuilder.builder()
                .content(GitHubReactionContent.CONFUSED)
                .subjectId("x")
                .build();
    }

    static GitHubRemoveRelatesToInput removeRelatesToInput() {
        return GitHubRemoveRelatesToInputBuilder.builder()
                .issueId("x")
                .relatedIssueId("x")
                .build();
    }

    static GitHubRemoveStarInput removeStarInput() {
        return GitHubRemoveStarInputBuilder.builder().starrableId("x").build();
    }

    static GitHubRemoveSubIssueInput removeSubIssueInput() {
        return GitHubRemoveSubIssueInputBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();
    }

    static GitHubRemoveUpvoteInput removeUpvoteInput() {
        return GitHubRemoveUpvoteInputBuilder.builder().subjectId("x").build();
    }

    static GitHubReopenDiscussionInput reopenDiscussionInput() {
        return GitHubReopenDiscussionInputBuilder.builder().discussionId("x").build();
    }

    static GitHubReopenIssueInput reopenIssueInput() {
        return GitHubReopenIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubReopenPullRequestInput reopenPullRequestInput() {
        return GitHubReopenPullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubReorderEnvironmentInput reorderEnvironmentInput() {
        return GitHubReorderEnvironmentInputBuilder.builder()
                .environmentId("x")
                .position(1)
                .build();
    }

    static GitHubReplaceActorsForAssignableInput replaceActorsForAssignableInput() {
        return GitHubReplaceActorsForAssignableInputBuilder.builder()
                .assignableId("x")
                .build();
    }

    static GitHubRepositoryAssignableUsersFilter repositoryAssignableUsersFilter() {
        return GitHubRepositoryAssignableUsersFilterBuilder.builder().build();
    }

    static GitHubRepositoryCodeownersFilter repositoryCodeownersFilter() {
        return GitHubRepositoryCodeownersFilterBuilder.builder().build();
    }

    static GitHubRepositoryCollaboratorsFilter repositoryCollaboratorsFilter() {
        return GitHubRepositoryCollaboratorsFilterBuilder.builder().build();
    }

    static GitHubRepositoryDependencyGraphManifestsFilter repositoryDependencyGraphManifestsFilter() {
        return GitHubRepositoryDependencyGraphManifestsFilterBuilder.builder().build();
    }

    static GitHubRepositoryDeploymentsFilter repositoryDeploymentsFilter() {
        return GitHubRepositoryDeploymentsFilterBuilder.builder().build();
    }

    static GitHubRepositoryDiscussionCategoriesFilter repositoryDiscussionCategoriesFilter() {
        return GitHubRepositoryDiscussionCategoriesFilterBuilder.builder().build();
    }

    static GitHubRepositoryDiscussionsFilter repositoryDiscussionsFilter() {
        return GitHubRepositoryDiscussionsFilterBuilder.builder().build();
    }

    static GitHubRepositoryEnvironmentsFilter repositoryEnvironmentsFilter() {
        return GitHubRepositoryEnvironmentsFilterBuilder.builder().build();
    }

    static GitHubRepositoryForksFilter repositoryForksFilter() {
        return GitHubRepositoryForksFilterBuilder.builder().build();
    }

    static GitHubRepositoryIdConditionTargetInput repositoryIdConditionTargetInput() {
        return GitHubRepositoryIdConditionTargetInputBuilder.builder()
                .repositoryIds(List.of("x"))
                .build();
    }

    static GitHubRepositoryInfoShortDescriptionHTMLFilter repositoryInfoShortDescriptionHTMLFilter() {
        return GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static GitHubRepositoryInvitationOrder repositoryInvitationOrder() {
        return GitHubRepositoryInvitationOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubRepositoryInvitationOrderField.CREATED_AT)
                .build();
    }

    static GitHubRepositoryIssueFieldsFilter repositoryIssueFieldsFilter() {
        return GitHubRepositoryIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubRepositoryIssueTypesFilter repositoryIssueTypesFilter() {
        return GitHubRepositoryIssueTypesFilterBuilder.builder().build();
    }

    static GitHubRepositoryIssuesFilter repositoryIssuesFilter() {
        return GitHubRepositoryIssuesFilterBuilder.builder().build();
    }

    static GitHubRepositoryLabelsFilter repositoryLabelsFilter() {
        return GitHubRepositoryLabelsFilterBuilder.builder().build();
    }

    static GitHubRepositoryLanguagesFilter repositoryLanguagesFilter() {
        return GitHubRepositoryLanguagesFilterBuilder.builder().build();
    }

    static GitHubRepositoryMentionableUsersFilter repositoryMentionableUsersFilter() {
        return GitHubRepositoryMentionableUsersFilterBuilder.builder().build();
    }

    static GitHubRepositoryMergeQueueFilter repositoryMergeQueueFilter() {
        return GitHubRepositoryMergeQueueFilterBuilder.builder().build();
    }

    static GitHubRepositoryMigrationOrder repositoryMigrationOrder() {
        return GitHubRepositoryMigrationOrderBuilder.builder()
                .direction(GitHubRepositoryMigrationOrderDirection.ASC)
                .field(GitHubRepositoryMigrationOrderField.CREATED_AT)
                .build();
    }

    static GitHubRepositoryMilestonesFilter repositoryMilestonesFilter() {
        return GitHubRepositoryMilestonesFilterBuilder.builder().build();
    }

    static GitHubRepositoryNameConditionTargetInput repositoryNameConditionTargetInput() {
        return GitHubRepositoryNameConditionTargetInputBuilder.builder()
                .exclude(List.of("x"))
                .include(List.of("x"))
                .build();
    }

    static GitHubRepositoryObjectFilter repositoryObjectFilter() {
        return GitHubRepositoryObjectFilterBuilder.builder().build();
    }

    static GitHubRepositoryOrder repositoryOrder() {
        return GitHubRepositoryOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubRepositoryOrderField.CREATED_AT)
                .build();
    }

    static GitHubRepositoryOwnerAvatarUrlFilter repositoryOwnerAvatarUrlFilter() {
        return GitHubRepositoryOwnerAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubRepositoryOwnerRepositoriesFilter repositoryOwnerRepositoriesFilter() {
        return GitHubRepositoryOwnerRepositoriesFilterBuilder.builder().build();
    }

    static GitHubRepositoryOwnerRepositoryFilter repositoryOwnerRepositoryFilter() {
        return GitHubRepositoryOwnerRepositoryFilterBuilder.builder().build();
    }

    static GitHubRepositoryPackagesFilter repositoryPackagesFilter() {
        return GitHubRepositoryPackagesFilterBuilder.builder().build();
    }

    static GitHubRepositoryPinnedEnvironmentsFilter repositoryPinnedEnvironmentsFilter() {
        return GitHubRepositoryPinnedEnvironmentsFilterBuilder.builder().build();
    }

    static GitHubRepositoryPinnedIssueFieldsFilter repositoryPinnedIssueFieldsFilter() {
        return GitHubRepositoryPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubRepositoryProjectsFilter repositoryProjectsFilter() {
        return GitHubRepositoryProjectsFilterBuilder.builder().build();
    }

    static GitHubRepositoryProjectsV2Filter repositoryProjectsV2Filter() {
        return GitHubRepositoryProjectsV2FilterBuilder.builder().build();
    }

    static GitHubRepositoryPropertyConditionTargetInput repositoryPropertyConditionTargetInput() {
        return GitHubRepositoryPropertyConditionTargetInputBuilder.builder()
                .exclude(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .include(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .build();
    }

    static GitHubRepositoryPullRequestsFilter repositoryPullRequestsFilter() {
        return GitHubRepositoryPullRequestsFilterBuilder.builder().build();
    }

    static GitHubRepositoryRefsFilter repositoryRefsFilter() {
        return GitHubRepositoryRefsFilterBuilder.builder().build();
    }

    static GitHubRepositoryReleasesFilter repositoryReleasesFilter() {
        return GitHubRepositoryReleasesFilterBuilder.builder().build();
    }

    static GitHubRepositoryRuleConditionsInput repositoryRuleConditionsInput() {
        return GitHubRepositoryRuleConditionsInputBuilder.builder().build();
    }

    static GitHubRepositoryRuleInput repositoryRuleInput() {
        return GitHubRepositoryRuleInputBuilder.builder()
                .type(GitHubRepositoryRuleType.AUTHORIZATION)
                .build();
    }

    static GitHubRepositoryRuleOrder repositoryRuleOrder() {
        return GitHubRepositoryRuleOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubRepositoryRuleOrderField.CREATED_AT)
                .build();
    }

    static GitHubRepositoryRulesetBypassActorInput repositoryRulesetBypassActorInput() {
        return GitHubRepositoryRulesetBypassActorInputBuilder.builder()
                .bypassMode(GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS)
                .build();
    }

    static GitHubRepositoryRulesetFilter repositoryRulesetFilter() {
        return GitHubRepositoryRulesetFilterBuilder.builder().build();
    }

    static GitHubRepositoryRulesetRulesFilter repositoryRulesetRulesFilter() {
        return GitHubRepositoryRulesetRulesFilterBuilder.builder().build();
    }

    static GitHubRepositoryRulesetsFilter repositoryRulesetsFilter() {
        return GitHubRepositoryRulesetsFilterBuilder.builder().build();
    }

    static GitHubRepositoryShortDescriptionHTMLFilter repositoryShortDescriptionHTMLFilter() {
        return GitHubRepositoryShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static GitHubRepositoryStargazersFilter repositoryStargazersFilter() {
        return GitHubRepositoryStargazersFilterBuilder.builder().build();
    }

    static GitHubRepositorySuggestedActorsFilter repositorySuggestedActorsFilter() {
        return GitHubRepositorySuggestedActorsFilterBuilder.builder().build();
    }

    static GitHubRepositoryVulnerabilityAlertsFilter repositoryVulnerabilityAlertsFilter() {
        return GitHubRepositoryVulnerabilityAlertsFilterBuilder.builder().build();
    }

    static GitHubReprioritizeSubIssueInput reprioritizeSubIssueInput() {
        return GitHubReprioritizeSubIssueInputBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();
    }

    static GitHubRequestCopilotCodeReviewInput requestCopilotCodeReviewInput() {
        return GitHubRequestCopilotCodeReviewInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubRequestReviewsByLoginInput requestReviewsByLoginInput() {
        return GitHubRequestReviewsByLoginInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubRequestReviewsInput requestReviewsInput() {
        return GitHubRequestReviewsInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubRequiredDeploymentsParametersInput requiredDeploymentsParametersInput() {
        return GitHubRequiredDeploymentsParametersInputBuilder.builder()
                .requiredDeploymentEnvironments(List.of("x"))
                .build();
    }

    static GitHubRequiredReviewerConfigurationInput requiredReviewerConfigurationInput() {
        return GitHubRequiredReviewerConfigurationInputBuilder.builder()
                .filePatterns(List.of("x"))
                .minimumApprovals(1)
                .reviewerId("x")
                .build();
    }

    static GitHubRequiredStatusCheckInput requiredStatusCheckInput() {
        return GitHubRequiredStatusCheckInputBuilder.builder().context("x").build();
    }

    static GitHubRequiredStatusChecksParametersInput requiredStatusChecksParametersInput() {
        return GitHubRequiredStatusChecksParametersInputBuilder.builder()
                .requiredStatusChecks(List.of(GitHubStatusCheckConfigurationInputBuilder.builder()
                        .context("x")
                        .build()))
                .strictRequiredStatusChecksPolicy(true)
                .build();
    }

    static GitHubRerequestCheckSuiteInput rerequestCheckSuiteInput() {
        return GitHubRerequestCheckSuiteInputBuilder.builder()
                .checkSuiteId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubRerequestReviewsInput rerequestReviewsInput() {
        return GitHubRerequestReviewsInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubResolveReviewThreadInput resolveReviewThreadInput() {
        return GitHubResolveReviewThreadInputBuilder.builder().threadId("x").build();
    }

    static GitHubRetireSponsorsTierInput retireSponsorsTierInput() {
        return GitHubRetireSponsorsTierInputBuilder.builder().tierId("x").build();
    }

    static GitHubRevertPullRequestInput revertPullRequestInput() {
        return GitHubRevertPullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubRevokeEnterpriseOrganizationsMigratorRoleInput revokeEnterpriseOrganizationsMigratorRoleInput() {
        return GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GitHubRevokeMigratorRoleInput revokeMigratorRoleInput() {
        return GitHubRevokeMigratorRoleInputBuilder.builder()
                .actor("x")
                .actorType(GitHubActorType.TEAM)
                .organizationId("x")
                .build();
    }

    static GitHubRuleParametersInput ruleParametersInput() {
        return GitHubRuleParametersInputBuilder.builder().build();
    }

    static GitHubSavedReplyOrder savedReplyOrder() {
        return GitHubSavedReplyOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSavedReplyOrderField.UPDATED_AT)
                .build();
    }

    static GitHubSecurityAdvisoryIdentifierFilter securityAdvisoryIdentifierFilter() {
        return GitHubSecurityAdvisoryIdentifierFilterBuilder.builder()
                .type(GitHubSecurityAdvisoryIdentifierType.CVE)
                .value("x")
                .build();
    }

    static GitHubSecurityAdvisoryOrder securityAdvisoryOrder() {
        return GitHubSecurityAdvisoryOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSecurityAdvisoryOrderField.EPSS_PERCENTAGE)
                .build();
    }

    static GitHubSecurityAdvisoryVulnerabilitiesFilter securityAdvisoryVulnerabilitiesFilter() {
        return GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitHubSecurityVulnerabilityOrder securityVulnerabilityOrder() {
        return GitHubSecurityVulnerabilityOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSecurityVulnerabilityOrderField.UPDATED_AT)
                .build();
    }

    static GitHubSetEnterpriseIdentityProviderInput setEnterpriseIdentityProviderInput() {
        return GitHubSetEnterpriseIdentityProviderInputBuilder.builder()
                .digestMethod(GitHubSamlDigestAlgorithm.SHA1)
                .enterpriseId("x")
                .idpCertificate("x")
                .signatureMethod(GitHubSamlSignatureAlgorithm.RSA_SHA1)
                .ssoUrl("x")
                .build();
    }

    static GitHubSetIssueFieldValueInput setIssueFieldValueInput() {
        return GitHubSetIssueFieldValueInputBuilder.builder()
                .issueFields(List.of(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build()))
                .issueId("x")
                .build();
    }

    static GitHubSetIssueStatusInput setIssueStatusInput() {
        return GitHubSetIssueStatusInputBuilder.builder()
                .issueId("x")
                .statusId("x")
                .build();
    }

    static GitHubSetOrganizationInteractionLimitInput setOrganizationInteractionLimitInput() {
        return GitHubSetOrganizationInteractionLimitInputBuilder.builder()
                .limit(GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY)
                .organizationId("x")
                .build();
    }

    static GitHubSetPullRequestStatusInput setPullRequestStatusInput() {
        return GitHubSetPullRequestStatusInputBuilder.builder()
                .pullRequestId("x")
                .statusId("x")
                .build();
    }

    static GitHubSetRepositoryCustomPropertyValuesInput setRepositoryCustomPropertyValuesInput() {
        return GitHubSetRepositoryCustomPropertyValuesInputBuilder.builder()
                .properties(List.of(GitHubCustomPropertyValueInputBuilder.builder()
                        .propertyName("x")
                        .build()))
                .repositoryId("x")
                .build();
    }

    static GitHubSetRepositoryInteractionLimitInput setRepositoryInteractionLimitInput() {
        return GitHubSetRepositoryInteractionLimitInputBuilder.builder()
                .limit(GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY)
                .repositoryId("x")
                .build();
    }

    static GitHubSetUserInteractionLimitInput setUserInteractionLimitInput() {
        return GitHubSetUserInteractionLimitInputBuilder.builder()
                .limit(GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY)
                .userId("x")
                .build();
    }

    static GitHubSponsorAndLifetimeValueOrder sponsorAndLifetimeValueOrder() {
        return GitHubSponsorAndLifetimeValueOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                .build();
    }

    static GitHubSponsorOrder sponsorOrder() {
        return GitHubSponsorOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorOrderField.LOGIN)
                .build();
    }

    static GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter
            sponsorableLifetimeReceivedSponsorshipValuesFilter() {
        return GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                .build();
    }

    static GitHubSponsorableOrder sponsorableOrder() {
        return GitHubSponsorableOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorableOrderField.LOGIN)
                .build();
    }

    static GitHubSponsorableSponsoringFilter sponsorableSponsoringFilter() {
        return GitHubSponsorableSponsoringFilterBuilder.builder().build();
    }

    static GitHubSponsorableSponsorsActivitiesFilter sponsorableSponsorsActivitiesFilter() {
        return GitHubSponsorableSponsorsActivitiesFilterBuilder.builder().build();
    }

    static GitHubSponsorableSponsorsFilter sponsorableSponsorsFilter() {
        return GitHubSponsorableSponsorsFilterBuilder.builder().build();
    }

    static GitHubSponsorableSponsorshipForViewerAsSponsorFilter sponsorableSponsorshipForViewerAsSponsorFilter() {
        return GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder()
                .build();
    }

    static GitHubSponsorableSponsorshipForViewerAsSponsorableFilter
            sponsorableSponsorshipForViewerAsSponsorableFilter() {
        return GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                .build();
    }

    static GitHubSponsorableSponsorshipNewslettersFilter sponsorableSponsorshipNewslettersFilter() {
        return GitHubSponsorableSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static GitHubSponsorableSponsorshipsAsMaintainerFilter sponsorableSponsorshipsAsMaintainerFilter() {
        return GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static GitHubSponsorableSponsorshipsAsSponsorFilter sponsorableSponsorshipsAsSponsorFilter() {
        return GitHubSponsorableSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter
            sponsorableTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                .build();
    }

    static GitHubSponsorsActivityOrder sponsorsActivityOrder() {
        return GitHubSponsorsActivityOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorsActivityOrderField.TIMESTAMP)
                .build();
    }

    static GitHubSponsorsListingFeaturedItemsFilter sponsorsListingFeaturedItemsFilter() {
        return GitHubSponsorsListingFeaturedItemsFilterBuilder.builder().build();
    }

    static GitHubSponsorsListingTiersFilter sponsorsListingTiersFilter() {
        return GitHubSponsorsListingTiersFilterBuilder.builder().build();
    }

    static GitHubSponsorsTierAdminInfoSponsorshipsFilter sponsorsTierAdminInfoSponsorshipsFilter() {
        return GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder.builder().build();
    }

    static GitHubSponsorsTierOrder sponsorsTierOrder() {
        return GitHubSponsorsTierOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorsTierOrderField.CREATED_AT)
                .build();
    }

    static GitHubSponsorshipNewsletterOrder sponsorshipNewsletterOrder() {
        return GitHubSponsorshipNewsletterOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorshipNewsletterOrderField.CREATED_AT)
                .build();
    }

    static GitHubSponsorshipOrder sponsorshipOrder() {
        return GitHubSponsorshipOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubSponsorshipOrderField.CREATED_AT)
                .build();
    }

    static GitHubStarOrder starOrder() {
        return GitHubStarOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubStarOrderField.STARRED_AT)
                .build();
    }

    static GitHubStarrableStargazersFilter starrableStargazersFilter() {
        return GitHubStarrableStargazersFilterBuilder.builder().build();
    }

    static GitHubStartOrganizationMigrationInput startOrganizationMigrationInput() {
        return GitHubStartOrganizationMigrationInputBuilder.builder()
                .sourceAccessToken("x")
                .sourceOrgUrl("x")
                .targetEnterpriseId("x")
                .targetOrgName("x")
                .build();
    }

    static GitHubStartRepositoryMigrationInput startRepositoryMigrationInput() {
        return GitHubStartRepositoryMigrationInputBuilder.builder()
                .ownerId("x")
                .repositoryName("x")
                .sourceId("x")
                .sourceRepositoryUrl("x")
                .build();
    }

    static GitHubStatusCheckConfigurationInput statusCheckConfigurationInput() {
        return GitHubStatusCheckConfigurationInputBuilder.builder().context("x").build();
    }

    static GitHubStatusContextAvatarUrlFilter statusContextAvatarUrlFilter() {
        return GitHubStatusContextAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubStatusContextIsRequiredFilter statusContextIsRequiredFilter() {
        return GitHubStatusContextIsRequiredFilterBuilder.builder().build();
    }

    static GitHubSubmitPullRequestReviewInput submitPullRequestReviewInput() {
        return GitHubSubmitPullRequestReviewInputBuilder.builder()
                .event(GitHubPullRequestReviewEvent.APPROVE)
                .build();
    }

    static GitHubTagNamePatternParametersInput tagNamePatternParametersInput() {
        return GitHubTagNamePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static GitHubTeamAvatarUrlFilter teamAvatarUrlFilter() {
        return GitHubTeamAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubTeamChildTeamsFilter teamChildTeamsFilter() {
        return GitHubTeamChildTeamsFilterBuilder.builder().build();
    }

    static GitHubTeamMemberOrder teamMemberOrder() {
        return GitHubTeamMemberOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubTeamMemberOrderField.CREATED_AT)
                .build();
    }

    static GitHubTeamMemberStatusesFilter teamMemberStatusesFilter() {
        return GitHubTeamMemberStatusesFilterBuilder.builder().build();
    }

    static GitHubTeamMembersFilter teamMembersFilter() {
        return GitHubTeamMembersFilterBuilder.builder().build();
    }

    static GitHubTeamOrder teamOrder() {
        return GitHubTeamOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubTeamOrderField.NAME)
                .build();
    }

    static GitHubTeamProjectsV2Filter teamProjectsV2Filter() {
        return GitHubTeamProjectsV2FilterBuilder.builder().build();
    }

    static GitHubTeamRepositoriesFilter teamRepositoriesFilter() {
        return GitHubTeamRepositoriesFilterBuilder.builder().build();
    }

    static GitHubTeamRepositoryOrder teamRepositoryOrder() {
        return GitHubTeamRepositoryOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubTeamRepositoryOrderField.CREATED_AT)
                .build();
    }

    static GitHubTopicRelatedTopicsFilter topicRelatedTopicsFilter() {
        return GitHubTopicRelatedTopicsFilterBuilder.builder().build();
    }

    static GitHubTopicRepositoriesFilter topicRepositoriesFilter() {
        return GitHubTopicRepositoriesFilterBuilder.builder().build();
    }

    static GitHubTopicStargazersFilter topicStargazersFilter() {
        return GitHubTopicStargazersFilterBuilder.builder().build();
    }

    static GitHubTransferEnterpriseOrganizationInput transferEnterpriseOrganizationInput() {
        return GitHubTransferEnterpriseOrganizationInputBuilder.builder()
                .destinationEnterpriseId("x")
                .organizationId("x")
                .build();
    }

    static GitHubTransferIssueInput transferIssueInput() {
        return GitHubTransferIssueInputBuilder.builder()
                .issueId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubUnarchiveProjectV2ItemInput unarchiveProjectV2ItemInput() {
        return GitHubUnarchiveProjectV2ItemInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static GitHubUnarchivePullRequestInput unarchivePullRequestInput() {
        return GitHubUnarchivePullRequestInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubUnarchiveRepositoryInput unarchiveRepositoryInput() {
        return GitHubUnarchiveRepositoryInputBuilder.builder().repositoryId("x").build();
    }

    static GitHubUnfollowOrganizationInput unfollowOrganizationInput() {
        return GitHubUnfollowOrganizationInputBuilder.builder()
                .organizationId("x")
                .build();
    }

    static GitHubUnfollowUserInput unfollowUserInput() {
        return GitHubUnfollowUserInputBuilder.builder().userId("x").build();
    }

    static GitHubUnlinkProjectV2FromRepositoryInput unlinkProjectV2FromRepositoryInput() {
        return GitHubUnlinkProjectV2FromRepositoryInputBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubUnlinkProjectV2FromTeamInput unlinkProjectV2FromTeamInput() {
        return GitHubUnlinkProjectV2FromTeamInputBuilder.builder()
                .projectId("x")
                .teamId("x")
                .build();
    }

    static GitHubUnlinkRepositoryFromProjectInput unlinkRepositoryFromProjectInput() {
        return GitHubUnlinkRepositoryFromProjectInputBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubUnlockLockableInput unlockLockableInput() {
        return GitHubUnlockLockableInputBuilder.builder().lockableId("x").build();
    }

    static GitHubUnmarkDiscussionCommentAsAnswerInput unmarkDiscussionCommentAsAnswerInput() {
        return GitHubUnmarkDiscussionCommentAsAnswerInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitHubUnmarkFileAsViewedInput unmarkFileAsViewedInput() {
        return GitHubUnmarkFileAsViewedInputBuilder.builder()
                .path("x")
                .pullRequestId("x")
                .build();
    }

    static GitHubUnmarkIssueAsDuplicateInput unmarkIssueAsDuplicateInput() {
        return GitHubUnmarkIssueAsDuplicateInputBuilder.builder()
                .canonicalId("x")
                .duplicateId("x")
                .build();
    }

    static GitHubUnmarkProjectV2AsTemplateInput unmarkProjectV2AsTemplateInput() {
        return GitHubUnmarkProjectV2AsTemplateInputBuilder.builder()
                .projectId("x")
                .build();
    }

    static GitHubUnminimizeCommentInput unminimizeCommentInput() {
        return GitHubUnminimizeCommentInputBuilder.builder().subjectId("x").build();
    }

    static GitHubUnpinIssueCommentInput unpinIssueCommentInput() {
        return GitHubUnpinIssueCommentInputBuilder.builder().issueCommentId("x").build();
    }

    static GitHubUnpinIssueInput unpinIssueInput() {
        return GitHubUnpinIssueInputBuilder.builder().issueId("x").build();
    }

    static GitHubUnresolveReviewThreadInput unresolveReviewThreadInput() {
        return GitHubUnresolveReviewThreadInputBuilder.builder().threadId("x").build();
    }

    static GitHubUpdateBranchProtectionRuleInput updateBranchProtectionRuleInput() {
        return GitHubUpdateBranchProtectionRuleInputBuilder.builder()
                .branchProtectionRuleId("x")
                .build();
    }

    static GitHubUpdateCheckRunInput updateCheckRunInput() {
        return GitHubUpdateCheckRunInputBuilder.builder()
                .checkRunId("x")
                .repositoryId("x")
                .build();
    }

    static GitHubUpdateCheckSuitePreferencesInput updateCheckSuitePreferencesInput() {
        return GitHubUpdateCheckSuitePreferencesInputBuilder.builder()
                .autoTriggerPreferences(List.of(GitHubCheckSuiteAutoTriggerPreferenceBuilder.builder()
                        .appId("x")
                        .setting(true)
                        .build()))
                .repositoryId("x")
                .build();
    }

    static GitHubUpdateDiscussionCommentInput updateDiscussionCommentInput() {
        return GitHubUpdateDiscussionCommentInputBuilder.builder()
                .body("x")
                .commentId("x")
                .build();
    }

    static GitHubUpdateDiscussionInput updateDiscussionInput() {
        return GitHubUpdateDiscussionInputBuilder.builder().discussionId("x").build();
    }

    static GitHubUpdateEnterpriseAdministratorRoleInput updateEnterpriseAdministratorRoleInput() {
        return GitHubUpdateEnterpriseAdministratorRoleInputBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .role(GitHubEnterpriseAdministratorRole.BILLING_MANAGER)
                .build();
    }

    static GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput
            updateEnterpriseAllowPrivateRepositoryForkingSettingInput() {
        return GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput updateEnterpriseCopilotCodeReviewPolicyInput() {
        return GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder()
                .enterpriseId("x")
                .policyState(GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS)
                .build();
    }

    static GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput
            updateEnterpriseDefaultRepositoryPermissionSettingInput() {
        return GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseDefaultRepositoryPermissionSettingValue.ADMIN)
                .build();
    }

    static GitHubUpdateEnterpriseDeployKeySettingInput updateEnterpriseDeployKeySettingInput() {
        return GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput
            updateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput() {
        return GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput
            updateEnterpriseMembersCanCreateRepositoriesSettingInput() {
        return GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput
            updateEnterpriseMembersCanDeleteIssuesSettingInput() {
        return GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput
            updateEnterpriseMembersCanDeleteRepositoriesSettingInput() {
        return GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput
            updateEnterpriseMembersCanInviteCollaboratorsSettingInput() {
        return GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput
            updateEnterpriseMembersCanMakePurchasesSettingInput() {
        return GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseMembersCanMakePurchasesSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput
            updateEnterpriseMembersCanUpdateProtectedBranchesSettingInput() {
        return GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput
            updateEnterpriseMembersCanViewDependencyInsightsSettingInput() {
        return GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseOrganizationProjectsSettingInput updateEnterpriseOrganizationProjectsSettingInput() {
        return GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseOwnerOrganizationRoleInput updateEnterpriseOwnerOrganizationRoleInput() {
        return GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .organizationRole(GitHubRoleInOrganization.DIRECT_MEMBER)
                .build();
    }

    static GitHubUpdateEnterpriseProfileInput updateEnterpriseProfileInput() {
        return GitHubUpdateEnterpriseProfileInputBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static GitHubUpdateEnterpriseRepositoryProjectsSettingInput updateEnterpriseRepositoryProjectsSettingInput() {
        return GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput
            updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput() {
        return GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseDisallowedMethodsSettingValue.INSECURE)
                .build();
    }

    static GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput
            updateEnterpriseTwoFactorAuthenticationRequiredSettingInput() {
        return GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder.builder()
                .enterpriseId("x")
                .settingValue(GitHubEnterpriseEnabledSettingValue.ENABLED)
                .build();
    }

    static GitHubUpdateEnvironmentInput updateEnvironmentInput() {
        return GitHubUpdateEnvironmentInputBuilder.builder().environmentId("x").build();
    }

    static GitHubUpdateIpAllowListEnabledSettingInput updateIpAllowListEnabledSettingInput() {
        return GitHubUpdateIpAllowListEnabledSettingInputBuilder.builder()
                .ownerId("x")
                .settingValue(GitHubIpAllowListEnabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateIpAllowListEntryInput updateIpAllowListEntryInput() {
        return GitHubUpdateIpAllowListEntryInputBuilder.builder()
                .allowListValue("x")
                .ipAllowListEntryId("x")
                .isActive(true)
                .build();
    }

    static GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput
            updateIpAllowListForInstalledAppsEnabledSettingInput() {
        return GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder()
                .ownerId("x")
                .settingValue(GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput
            updateIpAllowListUserLevelEnforcementEnabledSettingInput() {
        return GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder.builder()
                .ownerId("x")
                .settingValue(GitHubIpAllowListUserLevelEnforcementEnabledSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateIssueCommentInput updateIssueCommentInput() {
        return GitHubUpdateIssueCommentInputBuilder.builder().body("x").id("x").build();
    }

    static GitHubUpdateIssueFieldInput updateIssueFieldInput() {
        return GitHubUpdateIssueFieldInputBuilder.builder().id("x").build();
    }

    static GitHubUpdateIssueFieldValueInput updateIssueFieldValueInput() {
        return GitHubUpdateIssueFieldValueInputBuilder.builder()
                .issueField(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();
    }

    static GitHubUpdateIssueInput updateIssueInput() {
        return GitHubUpdateIssueInputBuilder.builder().id("x").build();
    }

    static GitHubUpdateIssueIssueTypeInput updateIssueIssueTypeInput() {
        return GitHubUpdateIssueIssueTypeInputBuilder.builder().issueId("x").build();
    }

    static GitHubUpdateIssueTypeInput updateIssueTypeInput() {
        return GitHubUpdateIssueTypeInputBuilder.builder().issueTypeId("x").build();
    }

    static GitHubUpdateLabelInput updateLabelInput() {
        return GitHubUpdateLabelInputBuilder.builder().id("x").build();
    }

    static GitHubUpdateNotificationRestrictionSettingInput updateNotificationRestrictionSettingInput() {
        return GitHubUpdateNotificationRestrictionSettingInputBuilder.builder()
                .ownerId("x")
                .settingValue(GitHubNotificationRestrictionSettingValue.DISABLED)
                .build();
    }

    static GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput
            updateOrganizationAllowPrivateRepositoryForkingSettingInput() {
        return GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder()
                .forkingEnabled(true)
                .organizationId("x")
                .build();
    }

    static GitHubUpdateOrganizationCopilotCodeReviewPolicyInput updateOrganizationCopilotCodeReviewPolicyInput() {
        return GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder()
                .organizationId("x")
                .state(GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED)
                .build();
    }

    static GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput
            updateOrganizationCopilotCodeReviewRunnerConfigurationInput() {
        return GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder()
                .organizationId("x")
                .runnerType(GitHubCopilotCodeReviewRunnerType.LABELED)
                .build();
    }

    static GitHubUpdateOrganizationCopilotCodeReviewSettingsInput updateOrganizationCopilotCodeReviewSettingsInput() {
        return GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder.builder()
                .organizationId("x")
                .build();
    }

    static GitHubUpdateOrganizationWebCommitSignoffSettingInput updateOrganizationWebCommitSignoffSettingInput() {
        return GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder()
                .organizationId("x")
                .webCommitSignoffRequired(true)
                .build();
    }

    static GitHubUpdateParametersInput updateParametersInput() {
        return GitHubUpdateParametersInputBuilder.builder()
                .updateAllowsFetchAndMerge(true)
                .build();
    }

    static GitHubUpdatePatreonSponsorabilityInput updatePatreonSponsorabilityInput() {
        return GitHubUpdatePatreonSponsorabilityInputBuilder.builder()
                .enablePatreonSponsorships(true)
                .build();
    }

    static GitHubUpdateProjectCardInput updateProjectCardInput() {
        return GitHubUpdateProjectCardInputBuilder.builder().projectCardId("x").build();
    }

    static GitHubUpdateProjectColumnInput updateProjectColumnInput() {
        return GitHubUpdateProjectColumnInputBuilder.builder()
                .name("x")
                .projectColumnId("x")
                .build();
    }

    static GitHubUpdateProjectInput updateProjectInput() {
        return GitHubUpdateProjectInputBuilder.builder().projectId("x").build();
    }

    static GitHubUpdateProjectV2CollaboratorsInput updateProjectV2CollaboratorsInput() {
        return GitHubUpdateProjectV2CollaboratorsInputBuilder.builder()
                .collaborators(List.of(GitHubProjectV2CollaboratorBuilder.builder()
                        .role(GitHubProjectV2Roles.ADMIN)
                        .build()))
                .projectId("x")
                .build();
    }

    static GitHubUpdateProjectV2DraftIssueInput updateProjectV2DraftIssueInput() {
        return GitHubUpdateProjectV2DraftIssueInputBuilder.builder()
                .draftIssueId("x")
                .build();
    }

    static GitHubUpdateProjectV2FieldInput updateProjectV2FieldInput() {
        return GitHubUpdateProjectV2FieldInputBuilder.builder().fieldId("x").build();
    }

    static GitHubUpdateProjectV2Input updateProjectV2Input() {
        return GitHubUpdateProjectV2InputBuilder.builder().projectId("x").build();
    }

    static GitHubUpdateProjectV2ItemFieldValueInput updateProjectV2ItemFieldValueInput() {
        return GitHubUpdateProjectV2ItemFieldValueInputBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(GitHubProjectV2FieldValueBuilder.builder().build())
                .build();
    }

    static GitHubUpdateProjectV2ItemPositionInput updateProjectV2ItemPositionInput() {
        return GitHubUpdateProjectV2ItemPositionInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static GitHubUpdateProjectV2StatusUpdateInput updateProjectV2StatusUpdateInput() {
        return GitHubUpdateProjectV2StatusUpdateInputBuilder.builder()
                .statusUpdateId("x")
                .build();
    }

    static GitHubUpdateProjectV2ViewInput updateProjectV2ViewInput() {
        return GitHubUpdateProjectV2ViewInputBuilder.builder().viewId("x").build();
    }

    static GitHubUpdatePullRequestBranchInput updatePullRequestBranchInput() {
        return GitHubUpdatePullRequestBranchInputBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static GitHubUpdatePullRequestInput updatePullRequestInput() {
        return GitHubUpdatePullRequestInputBuilder.builder().pullRequestId("x").build();
    }

    static GitHubUpdatePullRequestReviewCommentInput updatePullRequestReviewCommentInput() {
        return GitHubUpdatePullRequestReviewCommentInputBuilder.builder()
                .body("x")
                .pullRequestReviewCommentId("x")
                .build();
    }

    static GitHubUpdatePullRequestReviewInput updatePullRequestReviewInput() {
        return GitHubUpdatePullRequestReviewInputBuilder.builder()
                .body("x")
                .pullRequestReviewId("x")
                .build();
    }

    static GitHubUpdateRefInput updateRefInput() {
        return GitHubUpdateRefInputBuilder.builder().oid("x").refId("x").build();
    }

    static GitHubUpdateRefsInput updateRefsInput() {
        return GitHubUpdateRefsInputBuilder.builder()
                .refUpdates(List.of(
                        GitHubRefUpdateBuilder.builder().afterOid("x").name("x").build()))
                .repositoryId("x")
                .build();
    }

    static GitHubUpdateRepositoryCopilotCodeReviewSettingsInput updateRepositoryCopilotCodeReviewSettingsInput() {
        return GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder.builder()
                .repositoryId("x")
                .build();
    }

    static GitHubUpdateRepositoryCustomPropertyInput updateRepositoryCustomPropertyInput() {
        return GitHubUpdateRepositoryCustomPropertyInputBuilder.builder()
                .repositoryCustomPropertyId("x")
                .build();
    }

    static GitHubUpdateRepositoryInput updateRepositoryInput() {
        return GitHubUpdateRepositoryInputBuilder.builder().repositoryId("x").build();
    }

    static GitHubUpdateRepositoryRulesetInput updateRepositoryRulesetInput() {
        return GitHubUpdateRepositoryRulesetInputBuilder.builder()
                .repositoryRulesetId("x")
                .build();
    }

    static GitHubUpdateRepositoryWebCommitSignoffSettingInput updateRepositoryWebCommitSignoffSettingInput() {
        return GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder.builder()
                .repositoryId("x")
                .webCommitSignoffRequired(true)
                .build();
    }

    static GitHubUpdateSponsorshipPreferencesInput updateSponsorshipPreferencesInput() {
        return GitHubUpdateSponsorshipPreferencesInputBuilder.builder().build();
    }

    static GitHubUpdateSubscriptionInput updateSubscriptionInput() {
        return GitHubUpdateSubscriptionInputBuilder.builder()
                .state(GitHubSubscriptionState.IGNORED)
                .subscribableId("x")
                .build();
    }

    static GitHubUpdateTeamReviewAssignmentInput updateTeamReviewAssignmentInput() {
        return GitHubUpdateTeamReviewAssignmentInputBuilder.builder()
                .enabled(true)
                .id("x")
                .build();
    }

    static GitHubUpdateTeamsRepositoryInput updateTeamsRepositoryInput() {
        return GitHubUpdateTeamsRepositoryInputBuilder.builder()
                .permission(GitHubRepositoryPermission.ADMIN)
                .repositoryId("x")
                .teamIds(List.of("x"))
                .build();
    }

    static GitHubUpdateTopicsInput updateTopicsInput() {
        return GitHubUpdateTopicsInputBuilder.builder()
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();
    }

    static GitHubUpdateUserListInput updateUserListInput() {
        return GitHubUpdateUserListInputBuilder.builder().listId("x").build();
    }

    static GitHubUpdateUserListsForItemInput updateUserListsForItemInput() {
        return GitHubUpdateUserListsForItemInputBuilder.builder()
                .itemId("x")
                .listIds(List.of("x"))
                .build();
    }

    static GitHubUserAnyPinnableItemsFilter userAnyPinnableItemsFilter() {
        return GitHubUserAnyPinnableItemsFilterBuilder.builder().build();
    }

    static GitHubUserAvatarUrlFilter userAvatarUrlFilter() {
        return GitHubUserAvatarUrlFilterBuilder.builder().build();
    }

    static GitHubUserContributionsCollectionFilter userContributionsCollectionFilter() {
        return GitHubUserContributionsCollectionFilterBuilder.builder().build();
    }

    static GitHubUserEnterprisesFilter userEnterprisesFilter() {
        return GitHubUserEnterprisesFilterBuilder.builder().build();
    }

    static GitHubUserGistsFilter userGistsFilter() {
        return GitHubUserGistsFilterBuilder.builder().build();
    }

    static GitHubUserHovercardFilter userHovercardFilter() {
        return GitHubUserHovercardFilterBuilder.builder().build();
    }

    static GitHubUserIssueCommentsFilter userIssueCommentsFilter() {
        return GitHubUserIssueCommentsFilterBuilder.builder().build();
    }

    static GitHubUserIssueFieldsFilter userIssueFieldsFilter() {
        return GitHubUserIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubUserIssueTypesFilter userIssueTypesFilter() {
        return GitHubUserIssueTypesFilterBuilder.builder().build();
    }

    static GitHubUserIssuesFilter userIssuesFilter() {
        return GitHubUserIssuesFilterBuilder.builder().build();
    }

    static GitHubUserLifetimeReceivedSponsorshipValuesFilter userLifetimeReceivedSponsorshipValuesFilter() {
        return GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                .build();
    }

    static GitHubUserOrganizationsFilter userOrganizationsFilter() {
        return GitHubUserOrganizationsFilterBuilder.builder().build();
    }

    static GitHubUserPackagesFilter userPackagesFilter() {
        return GitHubUserPackagesFilterBuilder.builder().build();
    }

    static GitHubUserPinnableItemsFilter userPinnableItemsFilter() {
        return GitHubUserPinnableItemsFilterBuilder.builder().build();
    }

    static GitHubUserPinnedIssueFieldsFilter userPinnedIssueFieldsFilter() {
        return GitHubUserPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static GitHubUserPinnedItemsFilter userPinnedItemsFilter() {
        return GitHubUserPinnedItemsFilterBuilder.builder().build();
    }

    static GitHubUserProjectsFilter userProjectsFilter() {
        return GitHubUserProjectsFilterBuilder.builder().build();
    }

    static GitHubUserProjectsV2Filter userProjectsV2Filter() {
        return GitHubUserProjectsV2FilterBuilder.builder().build();
    }

    static GitHubUserPullRequestsFilter userPullRequestsFilter() {
        return GitHubUserPullRequestsFilterBuilder.builder().build();
    }

    static GitHubUserRepositoriesContributedToFilter userRepositoriesContributedToFilter() {
        return GitHubUserRepositoriesContributedToFilterBuilder.builder().build();
    }

    static GitHubUserRepositoriesFilter userRepositoriesFilter() {
        return GitHubUserRepositoriesFilterBuilder.builder().build();
    }

    static GitHubUserRepositoryDiscussionCommentsFilter userRepositoryDiscussionCommentsFilter() {
        return GitHubUserRepositoryDiscussionCommentsFilterBuilder.builder().build();
    }

    static GitHubUserRepositoryDiscussionsFilter userRepositoryDiscussionsFilter() {
        return GitHubUserRepositoryDiscussionsFilterBuilder.builder().build();
    }

    static GitHubUserRepositoryFilter userRepositoryFilter() {
        return GitHubUserRepositoryFilterBuilder.builder().build();
    }

    static GitHubUserSavedRepliesFilter userSavedRepliesFilter() {
        return GitHubUserSavedRepliesFilterBuilder.builder().build();
    }

    static GitHubUserSponsoringFilter userSponsoringFilter() {
        return GitHubUserSponsoringFilterBuilder.builder().build();
    }

    static GitHubUserSponsorsActivitiesFilter userSponsorsActivitiesFilter() {
        return GitHubUserSponsorsActivitiesFilterBuilder.builder().build();
    }

    static GitHubUserSponsorsFilter userSponsorsFilter() {
        return GitHubUserSponsorsFilterBuilder.builder().build();
    }

    static GitHubUserSponsorshipForViewerAsSponsorFilter userSponsorshipForViewerAsSponsorFilter() {
        return GitHubUserSponsorshipForViewerAsSponsorFilterBuilder.builder().build();
    }

    static GitHubUserSponsorshipForViewerAsSponsorableFilter userSponsorshipForViewerAsSponsorableFilter() {
        return GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                .build();
    }

    static GitHubUserSponsorshipNewslettersFilter userSponsorshipNewslettersFilter() {
        return GitHubUserSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static GitHubUserSponsorshipsAsMaintainerFilter userSponsorshipsAsMaintainerFilter() {
        return GitHubUserSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static GitHubUserSponsorshipsAsSponsorFilter userSponsorshipsAsSponsorFilter() {
        return GitHubUserSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static GitHubUserStarredRepositoriesFilter userStarredRepositoriesFilter() {
        return GitHubUserStarredRepositoriesFilterBuilder.builder().build();
    }

    static GitHubUserStatusOrder userStatusOrder() {
        return GitHubUserStatusOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubUserStatusOrderField.UPDATED_AT)
                .build();
    }

    static GitHubUserTopRepositoriesFilter userTopRepositoriesFilter() {
        return GitHubUserTopRepositoriesFilterBuilder.builder().build();
    }

    static GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter userTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                .build();
    }

    static GitHubUserWatchingFilter userWatchingFilter() {
        return GitHubUserWatchingFilterBuilder.builder().build();
    }

    static GitHubVerifiableDomainOrder verifiableDomainOrder() {
        return GitHubVerifiableDomainOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubVerifiableDomainOrderField.CREATED_AT)
                .build();
    }

    static GitHubVerifyVerifiableDomainInput verifyVerifiableDomainInput() {
        return GitHubVerifyVerifiableDomainInputBuilder.builder().id("x").build();
    }

    static GitHubWorkflowFileReferenceInput workflowFileReferenceInput() {
        return GitHubWorkflowFileReferenceInputBuilder.builder()
                .path("x")
                .repositoryId(1)
                .build();
    }

    static GitHubWorkflowRunOrder workflowRunOrder() {
        return GitHubWorkflowRunOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubWorkflowRunOrderField.CREATED_AT)
                .build();
    }

    static GitHubWorkflowRunsFilter workflowRunsFilter() {
        return GitHubWorkflowRunsFilterBuilder.builder().build();
    }

    static GitHubWorkflowsParametersInput workflowsParametersInput() {
        return GitHubWorkflowsParametersInputBuilder.builder()
                .workflows(List.of(GitHubWorkflowFileReferenceInputBuilder.builder()
                        .path("x")
                        .repositoryId(1)
                        .build()))
                .build();
    }
}
