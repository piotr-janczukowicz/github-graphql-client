package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.LocalDate;
import java.util.List;

final class ModelCatalogFixtures {

    private ModelCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static AbortQueuedMigrationsPayload abortQueuedMigrationsPayload() {
        return AbortQueuedMigrationsPayloadBuilder.builder().ownerId("x").build();
    }

    static AbortRepositoryMigrationPayload abortRepositoryMigrationPayload() {
        return AbortRepositoryMigrationPayloadBuilder.builder().migrationId("x").build();
    }

    static AcceptEnterpriseAdministratorInvitationPayload acceptEnterpriseAdministratorInvitationPayload() {
        return AcceptEnterpriseAdministratorInvitationPayloadBuilder.builder()
                .invitationId("x")
                .build();
    }

    static AcceptEnterpriseMemberInvitationPayload acceptEnterpriseMemberInvitationPayload() {
        return AcceptEnterpriseMemberInvitationPayloadBuilder.builder()
                .invitationId("x")
                .build();
    }

    static AcceptTopicSuggestionPayload acceptTopicSuggestionPayload() {
        return AcceptTopicSuggestionPayloadBuilder.builder().build();
    }

    static AccessUserNamespaceRepositoryPayload accessUserNamespaceRepositoryPayload() {
        return AccessUserNamespaceRepositoryPayloadBuilder.builder()
                .enterpriseId("x")
                .repositoryId("x")
                .build();
    }

    static ActorAvatarUrlFilter actorAvatarUrlFilter() {
        return ActorAvatarUrlFilterBuilder.builder().build();
    }

    static AddAssigneesToAssignablePayload addAssigneesToAssignablePayload() {
        return AddAssigneesToAssignablePayloadBuilder.builder()
                .assignableId("x")
                .build();
    }

    static AddBlockedByPayload addBlockedByPayload() {
        return AddBlockedByPayloadBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();
    }

    static AddCloseIssueReferencesPayload addCloseIssueReferencesPayload() {
        return AddCloseIssueReferencesPayloadBuilder.builder()
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();
    }

    static AddCommentPayload addCommentPayload() {
        return AddCommentPayloadBuilder.builder().body("x").subjectId("x").build();
    }

    static AddDiscussionCommentPayload addDiscussionCommentPayload() {
        return AddDiscussionCommentPayloadBuilder.builder()
                .body("x")
                .discussionId("x")
                .build();
    }

    static AddDiscussionPollVotePayload addDiscussionPollVotePayload() {
        return AddDiscussionPollVotePayloadBuilder.builder().pollOptionId("x").build();
    }

    static AddEnterpriseOrganizationMemberPayload addEnterpriseOrganizationMemberPayload() {
        return AddEnterpriseOrganizationMemberPayloadBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .userIds(List.of("x"))
                .build();
    }

    static AddEnterpriseSupportEntitlementPayload addEnterpriseSupportEntitlementPayload() {
        return AddEnterpriseSupportEntitlementPayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static AddLabelsToLabelablePayload addLabelsToLabelablePayload() {
        return AddLabelsToLabelablePayloadBuilder.builder().labelableId("x").build();
    }

    static AddProjectCardPayload addProjectCardPayload() {
        return AddProjectCardPayloadBuilder.builder().projectColumnId("x").build();
    }

    static AddProjectColumnPayload addProjectColumnPayload() {
        return AddProjectColumnPayloadBuilder.builder().name("x").projectId("x").build();
    }

    static AddProjectV2DraftIssuePayload addProjectV2DraftIssuePayload() {
        return AddProjectV2DraftIssuePayloadBuilder.builder()
                .projectId("x")
                .title("x")
                .build();
    }

    static AddProjectV2ItemByIdPayload addProjectV2ItemByIdPayload() {
        return AddProjectV2ItemByIdPayloadBuilder.builder()
                .contentId("x")
                .projectId("x")
                .build();
    }

    static AddPullRequestCreationCapBypassUsersPayload addPullRequestCreationCapBypassUsersPayload() {
        return AddPullRequestCreationCapBypassUsersPayloadBuilder.builder()
                .repositoryId("x")
                .userIds(List.of("x"))
                .build();
    }

    static AddPullRequestReviewCommentPayload addPullRequestReviewCommentPayload() {
        return AddPullRequestReviewCommentPayloadBuilder.builder().build();
    }

    static AddPullRequestReviewPayload addPullRequestReviewPayload() {
        return AddPullRequestReviewPayloadBuilder.builder().pullRequestId("x").build();
    }

    static AddPullRequestReviewThreadPayload addPullRequestReviewThreadPayload() {
        return AddPullRequestReviewThreadPayloadBuilder.builder().body("x").build();
    }

    static AddPullRequestReviewThreadReplyPayload addPullRequestReviewThreadReplyPayload() {
        return AddPullRequestReviewThreadReplyPayloadBuilder.builder()
                .body("x")
                .pullRequestReviewThreadId("x")
                .build();
    }

    static AddReactionPayload addReactionPayload() {
        return AddReactionPayloadBuilder.builder()
                .content(ReactionContent.CONFUSED)
                .subjectId("x")
                .build();
    }

    static AddRelatesToPayload addRelatesToPayload() {
        return AddRelatesToPayloadBuilder.builder()
                .issueId("x")
                .relatedIssueId("x")
                .build();
    }

    static AddStarPayload addStarPayload() {
        return AddStarPayloadBuilder.builder().starrableId("x").build();
    }

    static AddSubIssuePayload addSubIssuePayload() {
        return AddSubIssuePayloadBuilder.builder().issueId("x").build();
    }

    static AddUpvotePayload addUpvotePayload() {
        return AddUpvotePayloadBuilder.builder().subjectId("x").build();
    }

    static AddVerifiableDomainPayload addVerifiableDomainPayload() {
        return AddVerifiableDomainPayloadBuilder.builder()
                .domain("x")
                .ownerId("x")
                .build();
    }

    static AgentAssignmentInput agentAssignmentInput() {
        return AgentAssignmentInputBuilder.builder().build();
    }

    static AppIpAllowListEntriesFilter appIpAllowListEntriesFilter() {
        return AppIpAllowListEntriesFilterBuilder.builder().build();
    }

    static AppLogoUrlFilter appLogoUrlFilter() {
        return AppLogoUrlFilterBuilder.builder().build();
    }

    static ApplyPendingIssueSuggestionsPayload applyPendingIssueSuggestionsPayload() {
        return ApplyPendingIssueSuggestionsPayloadBuilder.builder()
                .actorId("x")
                .issueId("x")
                .suggestions(List.of(PendingIssueSuggestionRefBuilder.builder()
                        .kind(PendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();
    }

    static ApproveDeploymentsPayload approveDeploymentsPayload() {
        return ApproveDeploymentsPayloadBuilder.builder()
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();
    }

    static ApproveVerifiableDomainPayload approveVerifiableDomainPayload() {
        return ApproveVerifiableDomainPayloadBuilder.builder().id("x").build();
    }

    static ArchiveProjectV2ItemPayload archiveProjectV2ItemPayload() {
        return ArchiveProjectV2ItemPayloadBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static ArchivePullRequestPayload archivePullRequestPayload() {
        return ArchivePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static ArchiveRepositoryPayload archiveRepositoryPayload() {
        return ArchiveRepositoryPayloadBuilder.builder().repositoryId("x").build();
    }

    static AssignableSuggestedActorsFilter assignableSuggestedActorsFilter() {
        return AssignableSuggestedActorsFilterBuilder.builder().build();
    }

    static AssigneeUpdateInput assigneeUpdateInput() {
        return AssigneeUpdateInputBuilder.builder().actorId("x").build();
    }

    static AuditLogOrder auditLogOrder() {
        return AuditLogOrderBuilder.builder().build();
    }

    static BotAvatarUrlFilter botAvatarUrlFilter() {
        return BotAvatarUrlFilterBuilder.builder().build();
    }

    static BranchNamePatternParametersInput branchNamePatternParametersInput() {
        return BranchNamePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static BranchProtectionRuleMatchingRefsFilter branchProtectionRuleMatchingRefsFilter() {
        return BranchProtectionRuleMatchingRefsFilterBuilder.builder().build();
    }

    static BulkSponsorship bulkSponsorship() {
        return BulkSponsorshipBuilder.builder().amount(1).build();
    }

    static CancelEnterpriseAdminInvitationPayload cancelEnterpriseAdminInvitationPayload() {
        return CancelEnterpriseAdminInvitationPayloadBuilder.builder()
                .invitationId("x")
                .build();
    }

    static CancelEnterpriseMemberInvitationPayload cancelEnterpriseMemberInvitationPayload() {
        return CancelEnterpriseMemberInvitationPayloadBuilder.builder()
                .invitationId("x")
                .build();
    }

    static CancelSponsorshipPayload cancelSponsorshipPayload() {
        return CancelSponsorshipPayloadBuilder.builder().build();
    }

    static ChangeUserStatusPayload changeUserStatusPayload() {
        return ChangeUserStatusPayloadBuilder.builder().build();
    }

    static CheckAnnotationData checkAnnotationData() {
        return CheckAnnotationDataBuilder.builder()
                .annotationLevel(CheckAnnotationLevel.FAILURE)
                .location(CheckAnnotationRangeBuilder.builder()
                        .endLine(1)
                        .startLine(1)
                        .build())
                .message("x")
                .path("x")
                .build();
    }

    static CheckAnnotationRange checkAnnotationRange() {
        return CheckAnnotationRangeBuilder.builder().endLine(1).startLine(1).build();
    }

    static CheckRunAction checkRunAction() {
        return CheckRunActionBuilder.builder()
                .description("x")
                .identifier("x")
                .label("x")
                .build();
    }

    static CheckRunFilter checkRunFilter() {
        return CheckRunFilterBuilder.builder().build();
    }

    static CheckRunIsRequiredFilter checkRunIsRequiredFilter() {
        return CheckRunIsRequiredFilterBuilder.builder().build();
    }

    static CheckRunOutput checkRunOutput() {
        return CheckRunOutputBuilder.builder().summary("x").title("x").build();
    }

    static CheckRunOutputImage checkRunOutputImage() {
        return CheckRunOutputImageBuilder.builder().alt("x").imageUrl("x").build();
    }

    static CheckRunStepsFilter checkRunStepsFilter() {
        return CheckRunStepsFilterBuilder.builder().build();
    }

    static CheckSuiteAutoTriggerPreference checkSuiteAutoTriggerPreference() {
        return CheckSuiteAutoTriggerPreferenceBuilder.builder()
                .appId("x")
                .setting(true)
                .build();
    }

    static CheckSuiteCheckRunsFilter checkSuiteCheckRunsFilter() {
        return CheckSuiteCheckRunsFilterBuilder.builder().build();
    }

    static CheckSuiteFilter checkSuiteFilter() {
        return CheckSuiteFilterBuilder.builder().build();
    }

    static CheckSuiteMatchingPullRequestsFilter checkSuiteMatchingPullRequestsFilter() {
        return CheckSuiteMatchingPullRequestsFilterBuilder.builder().build();
    }

    static ClearLabelsFromLabelablePayload clearLabelsFromLabelablePayload() {
        return ClearLabelsFromLabelablePayloadBuilder.builder().labelableId("x").build();
    }

    static ClearProjectV2ItemFieldValuePayload clearProjectV2ItemFieldValuePayload() {
        return ClearProjectV2ItemFieldValuePayloadBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .build();
    }

    static CloneProjectPayload cloneProjectPayload() {
        return CloneProjectPayloadBuilder.builder()
                .includeWorkflows(true)
                .name("x")
                .sourceId("x")
                .targetOwnerId("x")
                .build();
    }

    static CloneTemplateRepositoryPayload cloneTemplateRepositoryPayload() {
        return CloneTemplateRepositoryPayloadBuilder.builder()
                .name("x")
                .ownerId("x")
                .repositoryId("x")
                .visibility(RepositoryVisibility.INTERNAL)
                .build();
    }

    static CloseDiscussionPayload closeDiscussionPayload() {
        return CloseDiscussionPayloadBuilder.builder().discussionId("x").build();
    }

    static CloseIssuePayload closeIssuePayload() {
        return CloseIssuePayloadBuilder.builder().issueId("x").build();
    }

    static ClosePullRequestPayload closePullRequestPayload() {
        return ClosePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static CodeCoverageParametersInput codeCoverageParametersInput() {
        return CodeCoverageParametersInputBuilder.builder().build();
    }

    static CodeQualityParametersInput codeQualityParametersInput() {
        return CodeQualityParametersInputBuilder.builder()
                .severity(CodeQualitySeverity.ALL)
                .build();
    }

    static CodeScanningParametersInput codeScanningParametersInput() {
        return CodeScanningParametersInputBuilder.builder()
                .codeScanningTools(List.of(CodeScanningToolInputBuilder.builder()
                        .alertsThreshold("x")
                        .securityAlertsThreshold("x")
                        .tool("x")
                        .build()))
                .build();
    }

    static CodeScanningToolInput codeScanningToolInput() {
        return CodeScanningToolInputBuilder.builder()
                .alertsThreshold("x")
                .securityAlertsThreshold("x")
                .tool("x")
                .build();
    }

    static CommitAssociatedPullRequestsFilter commitAssociatedPullRequestsFilter() {
        return CommitAssociatedPullRequestsFilterBuilder.builder().build();
    }

    static CommitAuthor commitAuthor() {
        return CommitAuthorBuilder.builder().build();
    }

    static CommitAuthorEmailPatternParametersInput commitAuthorEmailPatternParametersInput() {
        return CommitAuthorEmailPatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static CommitCheckSuitesFilter commitCheckSuitesFilter() {
        return CommitCheckSuitesFilterBuilder.builder().build();
    }

    static CommitCommentReactionsFilter commitCommentReactionsFilter() {
        return CommitCommentReactionsFilterBuilder.builder().build();
    }

    static CommitContributionOrder commitContributionOrder() {
        return CommitContributionOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(CommitContributionOrderField.COMMIT_COUNT)
                .build();
    }

    static CommitContributionsByRepositoryContributionsFilter commitContributionsByRepositoryContributionsFilter() {
        return CommitContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static CommitDeploymentsFilter commitDeploymentsFilter() {
        return CommitDeploymentsFilterBuilder.builder().build();
    }

    static CommitHistoryFilter commitHistoryFilter() {
        return CommitHistoryFilterBuilder.builder().build();
    }

    static CommitMessage commitMessage() {
        return CommitMessageBuilder.builder().headline("x").build();
    }

    static CommitMessagePatternParametersInput commitMessagePatternParametersInput() {
        return CommitMessagePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static CommittableBranch committableBranch() {
        return CommittableBranchBuilder.builder().build();
    }

    static CommitterEmailPatternParametersInput committerEmailPatternParametersInput() {
        return CommitterEmailPatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static ContributionOrder contributionOrder() {
        return ContributionOrderBuilder.builder().direction(OrderDirection.ASC).build();
    }

    static ContributionsCollectionCommitContributionsByRepositoryFilter
            contributionsCollectionCommitContributionsByRepositoryFilter() {
        return ContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionIssueContributionsByRepositoryFilter
            contributionsCollectionIssueContributionsByRepositoryFilter() {
        return ContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionIssueContributionsFilter contributionsCollectionIssueContributionsFilter() {
        return ContributionsCollectionIssueContributionsFilterBuilder.builder().build();
    }

    static ContributionsCollectionPullRequestContributionsByRepositoryFilter
            contributionsCollectionPullRequestContributionsByRepositoryFilter() {
        return ContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionPullRequestContributionsFilter
            contributionsCollectionPullRequestContributionsFilter() {
        return ContributionsCollectionPullRequestContributionsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionPullRequestReviewContributionsByRepositoryFilter
            contributionsCollectionPullRequestReviewContributionsByRepositoryFilter() {
        return ContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionPullRequestReviewContributionsFilter
            contributionsCollectionPullRequestReviewContributionsFilter() {
        return ContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionRepositoryContributionsFilter contributionsCollectionRepositoryContributionsFilter() {
        return ContributionsCollectionRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionTotalIssueContributionsFilter contributionsCollectionTotalIssueContributionsFilter() {
        return ContributionsCollectionTotalIssueContributionsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionTotalPullRequestContributionsFilter
            contributionsCollectionTotalPullRequestContributionsFilter() {
        return ContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionTotalRepositoriesWithContributedIssuesFilter
            contributionsCollectionTotalRepositoriesWithContributedIssuesFilter() {
        return ContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter
            contributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter() {
        return ContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder()
                .build();
    }

    static ContributionsCollectionTotalRepositoryContributionsFilter
            contributionsCollectionTotalRepositoryContributionsFilter() {
        return ContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static ConvertProjectCardNoteToIssuePayload convertProjectCardNoteToIssuePayload() {
        return ConvertProjectCardNoteToIssuePayloadBuilder.builder()
                .projectCardId("x")
                .repositoryId("x")
                .build();
    }

    static ConvertProjectV2DraftIssueItemToIssuePayload convertProjectV2DraftIssueItemToIssuePayload() {
        return ConvertProjectV2DraftIssueItemToIssuePayloadBuilder.builder()
                .itemId("x")
                .repositoryId("x")
                .build();
    }

    static ConvertPullRequestToDraftPayload convertPullRequestToDraftPayload() {
        return ConvertPullRequestToDraftPayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static CopilotCodeReviewParametersInput copilotCodeReviewParametersInput() {
        return CopilotCodeReviewParametersInputBuilder.builder().build();
    }

    static CopyProjectV2Payload copyProjectV2Payload() {
        return CopyProjectV2PayloadBuilder.builder()
                .ownerId("x")
                .projectId("x")
                .title("x")
                .build();
    }

    static CreateAttributionInvitationPayload createAttributionInvitationPayload() {
        return CreateAttributionInvitationPayloadBuilder.builder()
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();
    }

    static CreateBranchProtectionRulePayload createBranchProtectionRulePayload() {
        return CreateBranchProtectionRulePayloadBuilder.builder()
                .pattern("x")
                .repositoryId("x")
                .build();
    }

    static CreateCheckRunPayload createCheckRunPayload() {
        return CreateCheckRunPayloadBuilder.builder()
                .headSha("x")
                .name("x")
                .repositoryId("x")
                .build();
    }

    static CreateCheckSuitePayload createCheckSuitePayload() {
        return CreateCheckSuitePayloadBuilder.builder()
                .headSha("x")
                .repositoryId("x")
                .build();
    }

    static CreateCommitOnBranchPayload createCommitOnBranchPayload() {
        return CreateCommitOnBranchPayloadBuilder.builder()
                .branch(CommittableBranchBuilder.builder().build())
                .expectedHeadOid("x")
                .message(CommitMessageBuilder.builder().headline("x").build())
                .build();
    }

    static CreateDeploymentPayload createDeploymentPayload() {
        return CreateDeploymentPayloadBuilder.builder()
                .refId("x")
                .repositoryId("x")
                .build();
    }

    static CreateDeploymentStatusPayload createDeploymentStatusPayload() {
        return CreateDeploymentStatusPayloadBuilder.builder()
                .deploymentId("x")
                .state(DeploymentStatusState.ERROR)
                .build();
    }

    static CreateDiscussionPayload createDiscussionPayload() {
        return CreateDiscussionPayloadBuilder.builder()
                .body("x")
                .categoryId("x")
                .repositoryId("x")
                .title("x")
                .build();
    }

    static CreateEnterpriseOrganizationPayload createEnterpriseOrganizationPayload() {
        return CreateEnterpriseOrganizationPayloadBuilder.builder()
                .adminLogins(List.of("x"))
                .billingEmail("x")
                .enterpriseId("x")
                .login("x")
                .profileName("x")
                .build();
    }

    static CreateEnvironmentPayload createEnvironmentPayload() {
        return CreateEnvironmentPayloadBuilder.builder()
                .name("x")
                .repositoryId("x")
                .build();
    }

    static CreateIpAllowListEntryPayload createIpAllowListEntryPayload() {
        return CreateIpAllowListEntryPayloadBuilder.builder()
                .allowListValue("x")
                .isActive(true)
                .ownerId("x")
                .build();
    }

    static CreateIssueFieldPayload createIssueFieldPayload() {
        return CreateIssueFieldPayloadBuilder.builder()
                .dataType(IssueFieldDataType.DATE)
                .name("x")
                .ownerId("x")
                .build();
    }

    static CreateIssueFieldValuePayload createIssueFieldValuePayload() {
        return CreateIssueFieldValuePayloadBuilder.builder()
                .issueField(IssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();
    }

    static CreateIssuePayload createIssuePayload() {
        return CreateIssuePayloadBuilder.builder().repositoryId("x").title("x").build();
    }

    static CreateIssueTypePayload createIssueTypePayload() {
        return CreateIssueTypePayloadBuilder.builder()
                .isEnabled(true)
                .name("x")
                .ownerId("x")
                .build();
    }

    static CreateLabelPayload createLabelPayload() {
        return CreateLabelPayloadBuilder.builder()
                .color("x")
                .name("x")
                .repositoryId("x")
                .build();
    }

    static CreateLinkedBranchPayload createLinkedBranchPayload() {
        return CreateLinkedBranchPayloadBuilder.builder().issueId("x").oid("x").build();
    }

    static CreateMigrationSourcePayload createMigrationSourcePayload() {
        return CreateMigrationSourcePayloadBuilder.builder()
                .name("x")
                .ownerId("x")
                .type(MigrationSourceType.AZURE_DEVOPS)
                .build();
    }

    static CreateProjectPayload createProjectPayload() {
        return CreateProjectPayloadBuilder.builder().name("x").ownerId("x").build();
    }

    static CreateProjectV2FieldPayload createProjectV2FieldPayload() {
        return CreateProjectV2FieldPayloadBuilder.builder()
                .dataType(ProjectV2CustomFieldType.DATE)
                .name("x")
                .projectId("x")
                .build();
    }

    static CreateProjectV2IssueFieldPayload createProjectV2IssueFieldPayload() {
        return CreateProjectV2IssueFieldPayloadBuilder.builder()
                .issueFieldId("x")
                .projectId("x")
                .build();
    }

    static CreateProjectV2Payload createProjectV2Payload() {
        return CreateProjectV2PayloadBuilder.builder().ownerId("x").title("x").build();
    }

    static CreateProjectV2StatusUpdatePayload createProjectV2StatusUpdatePayload() {
        return CreateProjectV2StatusUpdatePayloadBuilder.builder()
                .projectId("x")
                .build();
    }

    static CreateProjectV2ViewPayload createProjectV2ViewPayload() {
        return CreateProjectV2ViewPayloadBuilder.builder()
                .layout(ProjectV2ViewLayout.BOARD_LAYOUT)
                .name("x")
                .projectId("x")
                .build();
    }

    static CreatePullRequestPayload createPullRequestPayload() {
        return CreatePullRequestPayloadBuilder.builder()
                .baseRefName("x")
                .headRefName("x")
                .repositoryId("x")
                .title("x")
                .build();
    }

    static CreateRefPayload createRefPayload() {
        return CreateRefPayloadBuilder.builder()
                .name("x")
                .oid("x")
                .repositoryId("x")
                .build();
    }

    static CreateRepositoryCustomPropertyPayload createRepositoryCustomPropertyPayload() {
        return CreateRepositoryCustomPropertyPayloadBuilder.builder()
                .propertyName("x")
                .sourceId("x")
                .valueType(CustomPropertyValueType.MULTI_SELECT)
                .build();
    }

    static CreateRepositoryPayload createRepositoryPayload() {
        return CreateRepositoryPayloadBuilder.builder()
                .name("x")
                .visibility(RepositoryVisibility.INTERNAL)
                .build();
    }

    static CreateRepositoryRulesetPayload createRepositoryRulesetPayload() {
        return CreateRepositoryRulesetPayloadBuilder.builder()
                .conditions(RepositoryRuleConditionsInputBuilder.builder().build())
                .enforcement(RuleEnforcement.ACTIVE)
                .name("x")
                .sourceId("x")
                .build();
    }

    static CreateSponsorsListingPayload createSponsorsListingPayload() {
        return CreateSponsorsListingPayloadBuilder.builder().build();
    }

    static CreateSponsorsTierPayload createSponsorsTierPayload() {
        return CreateSponsorsTierPayloadBuilder.builder()
                .amount(1)
                .description("x")
                .build();
    }

    static CreateSponsorshipPayload createSponsorshipPayload() {
        return CreateSponsorshipPayloadBuilder.builder().build();
    }

    static CreateSponsorshipsPayload createSponsorshipsPayload() {
        return CreateSponsorshipsPayloadBuilder.builder()
                .sponsorLogin("x")
                .sponsorships(List.of(BulkSponsorshipBuilder.builder().amount(1).build()))
                .build();
    }

    static CreateUserListPayload createUserListPayload() {
        return CreateUserListPayloadBuilder.builder().name("x").build();
    }

    static CustomPropertyValueInput customPropertyValueInput() {
        return CustomPropertyValueInputBuilder.builder().propertyName("x").build();
    }

    static DeclineTopicSuggestionPayload declineTopicSuggestionPayload() {
        return DeclineTopicSuggestionPayloadBuilder.builder().build();
    }

    static DeleteBranchProtectionRulePayload deleteBranchProtectionRulePayload() {
        return DeleteBranchProtectionRulePayloadBuilder.builder()
                .branchProtectionRuleId("x")
                .build();
    }

    static DeleteDeploymentPayload deleteDeploymentPayload() {
        return DeleteDeploymentPayloadBuilder.builder().id("x").build();
    }

    static DeleteDiscussionCommentPayload deleteDiscussionCommentPayload() {
        return DeleteDiscussionCommentPayloadBuilder.builder().id("x").build();
    }

    static DeleteDiscussionPayload deleteDiscussionPayload() {
        return DeleteDiscussionPayloadBuilder.builder().id("x").build();
    }

    static DeleteEnvironmentPayload deleteEnvironmentPayload() {
        return DeleteEnvironmentPayloadBuilder.builder().id("x").build();
    }

    static DeleteIpAllowListEntryPayload deleteIpAllowListEntryPayload() {
        return DeleteIpAllowListEntryPayloadBuilder.builder()
                .ipAllowListEntryId("x")
                .build();
    }

    static DeleteIssueCommentPayload deleteIssueCommentPayload() {
        return DeleteIssueCommentPayloadBuilder.builder().id("x").build();
    }

    static DeleteIssueFieldPayload deleteIssueFieldPayload() {
        return DeleteIssueFieldPayloadBuilder.builder().fieldId("x").build();
    }

    static DeleteIssueFieldValuePayload deleteIssueFieldValuePayload() {
        return DeleteIssueFieldValuePayloadBuilder.builder()
                .fieldId("x")
                .issueId("x")
                .build();
    }

    static DeleteIssuePayload deleteIssuePayload() {
        return DeleteIssuePayloadBuilder.builder().issueId("x").build();
    }

    static DeleteIssueTypePayload deleteIssueTypePayload() {
        return DeleteIssueTypePayloadBuilder.builder().issueTypeId("x").build();
    }

    static DeleteLabelPayload deleteLabelPayload() {
        return DeleteLabelPayloadBuilder.builder().id("x").build();
    }

    static DeleteLinkedBranchPayload deleteLinkedBranchPayload() {
        return DeleteLinkedBranchPayloadBuilder.builder().linkedBranchId("x").build();
    }

    static DeletePackageVersionPayload deletePackageVersionPayload() {
        return DeletePackageVersionPayloadBuilder.builder()
                .packageVersionId("x")
                .build();
    }

    static DeleteProjectCardPayload deleteProjectCardPayload() {
        return DeleteProjectCardPayloadBuilder.builder().cardId("x").build();
    }

    static DeleteProjectColumnPayload deleteProjectColumnPayload() {
        return DeleteProjectColumnPayloadBuilder.builder().columnId("x").build();
    }

    static DeleteProjectPayload deleteProjectPayload() {
        return DeleteProjectPayloadBuilder.builder().projectId("x").build();
    }

    static DeleteProjectV2FieldPayload deleteProjectV2FieldPayload() {
        return DeleteProjectV2FieldPayloadBuilder.builder().fieldId("x").build();
    }

    static DeleteProjectV2ItemPayload deleteProjectV2ItemPayload() {
        return DeleteProjectV2ItemPayloadBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static DeleteProjectV2Payload deleteProjectV2Payload() {
        return DeleteProjectV2PayloadBuilder.builder().projectId("x").build();
    }

    static DeleteProjectV2StatusUpdatePayload deleteProjectV2StatusUpdatePayload() {
        return DeleteProjectV2StatusUpdatePayloadBuilder.builder()
                .statusUpdateId("x")
                .build();
    }

    static DeleteProjectV2ViewPayload deleteProjectV2ViewPayload() {
        return DeleteProjectV2ViewPayloadBuilder.builder().viewId("x").build();
    }

    static DeleteProjectV2WorkflowPayload deleteProjectV2WorkflowPayload() {
        return DeleteProjectV2WorkflowPayloadBuilder.builder().workflowId("x").build();
    }

    static DeletePullRequestReviewCommentPayload deletePullRequestReviewCommentPayload() {
        return DeletePullRequestReviewCommentPayloadBuilder.builder().id("x").build();
    }

    static DeletePullRequestReviewPayload deletePullRequestReviewPayload() {
        return DeletePullRequestReviewPayloadBuilder.builder()
                .pullRequestReviewId("x")
                .build();
    }

    static DeleteRefPayload deleteRefPayload() {
        return DeleteRefPayloadBuilder.builder().refId("x").build();
    }

    static DeleteRepositoryCustomPropertyPayload deleteRepositoryCustomPropertyPayload() {
        return DeleteRepositoryCustomPropertyPayloadBuilder.builder().id("x").build();
    }

    static DeleteRepositoryRulesetPayload deleteRepositoryRulesetPayload() {
        return DeleteRepositoryRulesetPayloadBuilder.builder()
                .repositoryRulesetId("x")
                .build();
    }

    static DeleteUserListPayload deleteUserListPayload() {
        return DeleteUserListPayloadBuilder.builder().listId("x").build();
    }

    static DeleteVerifiableDomainPayload deleteVerifiableDomainPayload() {
        return DeleteVerifiableDomainPayloadBuilder.builder().id("x").build();
    }

    static DeploymentOrder deploymentOrder() {
        return DeploymentOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(DeploymentOrderField.CREATED_AT)
                .build();
    }

    static DequeuePullRequestPayload dequeuePullRequestPayload() {
        return DequeuePullRequestPayloadBuilder.builder().id("x").build();
    }

    static DisablePullRequestAutoMergePayload disablePullRequestAutoMergePayload() {
        return DisablePullRequestAutoMergePayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static DiscussionCommentReactionsFilter discussionCommentReactionsFilter() {
        return DiscussionCommentReactionsFilterBuilder.builder().build();
    }

    static DiscussionLabelsFilter discussionLabelsFilter() {
        return DiscussionLabelsFilterBuilder.builder().build();
    }

    static DiscussionOrder discussionOrder() {
        return DiscussionOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(DiscussionOrderField.CREATED_AT)
                .build();
    }

    static DiscussionPollOptionOrder discussionPollOptionOrder() {
        return DiscussionPollOptionOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(DiscussionPollOptionOrderField.AUTHORED_ORDER)
                .build();
    }

    static DiscussionPollOptionsFilter discussionPollOptionsFilter() {
        return DiscussionPollOptionsFilterBuilder.builder().build();
    }

    static DiscussionReactionsFilter discussionReactionsFilter() {
        return DiscussionReactionsFilterBuilder.builder().build();
    }

    static DismissPullRequestReviewPayload dismissPullRequestReviewPayload() {
        return DismissPullRequestReviewPayloadBuilder.builder()
                .message("x")
                .pullRequestReviewId("x")
                .build();
    }

    static DismissRepositoryVulnerabilityAlertPayload dismissRepositoryVulnerabilityAlertPayload() {
        return DismissRepositoryVulnerabilityAlertPayloadBuilder.builder()
                .dismissReason(DismissReason.FIX_STARTED)
                .repositoryVulnerabilityAlertId("x")
                .build();
    }

    static DismissalRestrictionInput dismissalRestrictionInput() {
        return DismissalRestrictionInputBuilder.builder().enabled(true).build();
    }

    static DraftPullRequestReviewComment draftPullRequestReviewComment() {
        return DraftPullRequestReviewCommentBuilder.builder()
                .body("x")
                .path("x")
                .position(1)
                .build();
    }

    static DraftPullRequestReviewThread draftPullRequestReviewThread() {
        return DraftPullRequestReviewThreadBuilder.builder().body("x").build();
    }

    static EnablePullRequestAutoMergePayload enablePullRequestAutoMergePayload() {
        return EnablePullRequestAutoMergePayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static EnqueuePullRequestPayload enqueuePullRequestPayload() {
        return EnqueuePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static EnterpriseAdministratorInvitationOrder enterpriseAdministratorInvitationOrder() {
        return EnterpriseAdministratorInvitationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseAdministratorInvitationOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseAvatarUrlFilter enterpriseAvatarUrlFilter() {
        return EnterpriseAvatarUrlFilterBuilder.builder().build();
    }

    static EnterpriseEnterpriseTeamsFilter enterpriseEnterpriseTeamsFilter() {
        return EnterpriseEnterpriseTeamsFilterBuilder.builder().build();
    }

    static EnterpriseIdentityProviderExternalIdentitiesFilter enterpriseIdentityProviderExternalIdentitiesFilter() {
        return EnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder()
                .build();
    }

    static EnterpriseInnersourceVulnerabilitiesFilter enterpriseInnersourceVulnerabilitiesFilter() {
        return EnterpriseInnersourceVulnerabilitiesFilterBuilder.builder().build();
    }

    static EnterpriseMemberInvitationOrder enterpriseMemberInvitationOrder() {
        return EnterpriseMemberInvitationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseMemberInvitationOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseMemberOrder enterpriseMemberOrder() {
        return EnterpriseMemberOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseMemberOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseMembersFilter enterpriseMembersFilter() {
        return EnterpriseMembersFilterBuilder.builder().build();
    }

    static EnterpriseOrder enterpriseOrder() {
        return EnterpriseOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseOrderField.NAME)
                .build();
    }

    static EnterpriseOrganizationsFilter enterpriseOrganizationsFilter() {
        return EnterpriseOrganizationsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoAdminsFilter enterpriseOwnerInfoAdminsFilter() {
        return EnterpriseOwnerInfoAdminsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter
            enterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter
            enterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoDomainsFilter enterpriseOwnerInfoDomainsFilter() {
        return EnterpriseOwnerInfoDomainsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoEnterpriseServerInstallationsFilter
            enterpriseOwnerInfoEnterpriseServerInstallationsFilter() {
        return EnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoFailedInvitationsFilter enterpriseOwnerInfoFailedInvitationsFilter() {
        return EnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoIpAllowListEntriesFilter enterpriseOwnerInfoIpAllowListEntriesFilter() {
        return EnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter
            enterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter
            enterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoOutsideCollaboratorsFilter enterpriseOwnerInfoOutsideCollaboratorsFilter() {
        return EnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoPendingAdminInvitationsFilter enterpriseOwnerInfoPendingAdminInvitationsFilter() {
        return EnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoPendingCollaboratorInvitationsFilter
            enterpriseOwnerInfoPendingCollaboratorInvitationsFilter() {
        return EnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoPendingMemberInvitationsFilter enterpriseOwnerInfoPendingMemberInvitationsFilter() {
        return EnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter
            enterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter() {
        return EnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter
            enterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter() {
        return EnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter
            enterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter
            enterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseOwnerInfoSupportEntitlementsFilter enterpriseOwnerInfoSupportEntitlementsFilter() {
        return EnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder().build();
    }

    static EnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter
            enterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter() {
        return EnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseServerInstallationOrder enterpriseServerInstallationOrder() {
        return EnterpriseServerInstallationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseServerInstallationOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseServerInstallationUserAccountsFilter enterpriseServerInstallationUserAccountsFilter() {
        return EnterpriseServerInstallationUserAccountsFilterBuilder.builder().build();
    }

    static EnterpriseServerInstallationUserAccountsUploadsFilter
            enterpriseServerInstallationUserAccountsUploadsFilter() {
        return EnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder()
                .build();
    }

    static EnterpriseServerUserAccountEmailOrder enterpriseServerUserAccountEmailOrder() {
        return EnterpriseServerUserAccountEmailOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseServerUserAccountEmailOrderField.EMAIL)
                .build();
    }

    static EnterpriseServerUserAccountEmailsFilter enterpriseServerUserAccountEmailsFilter() {
        return EnterpriseServerUserAccountEmailsFilterBuilder.builder().build();
    }

    static EnterpriseServerUserAccountOrder enterpriseServerUserAccountOrder() {
        return EnterpriseServerUserAccountOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseServerUserAccountOrderField.LOGIN)
                .build();
    }

    static EnterpriseServerUserAccountsUploadOrder enterpriseServerUserAccountsUploadOrder() {
        return EnterpriseServerUserAccountsUploadOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseServerUserAccountsUploadOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseTeamAssignedOrganizationsFilter enterpriseTeamAssignedOrganizationsFilter() {
        return EnterpriseTeamAssignedOrganizationsFilterBuilder.builder().build();
    }

    static EnterpriseTeamEnterpriseTeamMembersFilter enterpriseTeamEnterpriseTeamMembersFilter() {
        return EnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder().build();
    }

    static EnterpriseTeamMemberOrder enterpriseTeamMemberOrder() {
        return EnterpriseTeamMemberOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseTeamMemberOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseTeamOrder enterpriseTeamOrder() {
        return EnterpriseTeamOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseTeamOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseTeamOrganizationOrder enterpriseTeamOrganizationOrder() {
        return EnterpriseTeamOrganizationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnterpriseTeamOrganizationOrderField.CREATED_AT)
                .build();
    }

    static EnterpriseUserAccountAvatarUrlFilter enterpriseUserAccountAvatarUrlFilter() {
        return EnterpriseUserAccountAvatarUrlFilterBuilder.builder().build();
    }

    static EnterpriseUserAccountEnterpriseInstallationsFilter enterpriseUserAccountEnterpriseInstallationsFilter() {
        return EnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder()
                .build();
    }

    static EnterpriseUserAccountOrganizationsFilter enterpriseUserAccountOrganizationsFilter() {
        return EnterpriseUserAccountOrganizationsFilterBuilder.builder().build();
    }

    static EnterpriseUserNamespaceRepositoriesFilter enterpriseUserNamespaceRepositoriesFilter() {
        return EnterpriseUserNamespaceRepositoriesFilterBuilder.builder().build();
    }

    static Environments environments() {
        return EnvironmentsBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(EnvironmentOrderField.NAME)
                .build();
    }

    static FileAddition fileAddition() {
        return FileAdditionBuilder.builder().contents("x").path("x").build();
    }

    static FileChanges fileChanges() {
        return FileChangesBuilder.builder().build();
    }

    static FileDeletion fileDeletion() {
        return FileDeletionBuilder.builder().path("x").build();
    }

    static FileExtensionRestrictionParametersInput fileExtensionRestrictionParametersInput() {
        return FileExtensionRestrictionParametersInputBuilder.builder()
                .restrictedFileExtensions(List.of("x"))
                .build();
    }

    static FilePathRestrictionParametersInput filePathRestrictionParametersInput() {
        return FilePathRestrictionParametersInputBuilder.builder()
                .restrictedFilePaths(List.of("x"))
                .build();
    }

    static FollowOrganizationPayload followOrganizationPayload() {
        return FollowOrganizationPayloadBuilder.builder().organizationId("x").build();
    }

    static FollowUserPayload followUserPayload() {
        return FollowUserPayloadBuilder.builder().userId("x").build();
    }

    static GistFileTextFilter gistFileTextFilter() {
        return GistFileTextFilterBuilder.builder().build();
    }

    static GistFilesFilter gistFilesFilter() {
        return GistFilesFilterBuilder.builder().build();
    }

    static GistForksFilter gistForksFilter() {
        return GistForksFilterBuilder.builder().build();
    }

    static GistOrder gistOrder() {
        return GistOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(GistOrderField.CREATED_AT)
                .build();
    }

    static GistStargazersFilter gistStargazersFilter() {
        return GistStargazersFilterBuilder.builder().build();
    }

    static GitActorAvatarUrlFilter gitActorAvatarUrlFilter() {
        return GitActorAvatarUrlFilterBuilder.builder().build();
    }

    static GrantEnterpriseOrganizationsMigratorRolePayload grantEnterpriseOrganizationsMigratorRolePayload() {
        return GrantEnterpriseOrganizationsMigratorRolePayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static GrantMigratorRolePayload grantMigratorRolePayload() {
        return GrantMigratorRolePayloadBuilder.builder()
                .actor("x")
                .actorType(ActorType.TEAM)
                .organizationId("x")
                .build();
    }

    static ImportProjectPayload importProjectPayload() {
        return ImportProjectPayloadBuilder.builder()
                .columnImports(List.of(ProjectColumnImportBuilder.builder()
                        .columnName("x")
                        .position(1)
                        .build()))
                .name("x")
                .ownerName("x")
                .build();
    }

    static InviteEnterpriseAdminPayload inviteEnterpriseAdminPayload() {
        return InviteEnterpriseAdminPayloadBuilder.builder().enterpriseId("x").build();
    }

    static InviteEnterpriseMemberPayload inviteEnterpriseMemberPayload() {
        return InviteEnterpriseMemberPayloadBuilder.builder().enterpriseId("x").build();
    }

    static IpAllowListEntryOrder ipAllowListEntryOrder() {
        return IpAllowListEntryOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                .build();
    }

    static IssueBlockedByFilter issueBlockedByFilter() {
        return IssueBlockedByFilterBuilder.builder().build();
    }

    static IssueBlockingFilter issueBlockingFilter() {
        return IssueBlockingFilterBuilder.builder().build();
    }

    static IssueClosedByPullRequestsReferencesFilter issueClosedByPullRequestsReferencesFilter() {
        return IssueClosedByPullRequestsReferencesFilterBuilder.builder().build();
    }

    static IssueCommentOrder issueCommentOrder() {
        return IssueCommentOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueCommentOrderField.UPDATED_AT)
                .build();
    }

    static IssueCommentReactionsFilter issueCommentReactionsFilter() {
        return IssueCommentReactionsFilterBuilder.builder().build();
    }

    static IssueCommentsFilter issueCommentsFilter() {
        return IssueCommentsFilterBuilder.builder().build();
    }

    static IssueContributionsByRepositoryContributionsFilter issueContributionsByRepositoryContributionsFilter() {
        return IssueContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static IssueDependencyOrder issueDependencyOrder() {
        return IssueDependencyOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueDependencyOrderField.CREATED_AT)
                .build();
    }

    static IssueFieldCreateOrUpdateInput issueFieldCreateOrUpdateInput() {
        return IssueFieldCreateOrUpdateInputBuilder.builder().fieldId("x").build();
    }

    static IssueFieldOrder issueFieldOrder() {
        return IssueFieldOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueFieldOrderField.CREATED_AT)
                .build();
    }

    static IssueFieldSingleSelectOptionInput issueFieldSingleSelectOptionInput() {
        return IssueFieldSingleSelectOptionInputBuilder.builder()
                .color(IssueFieldSingleSelectOptionColor.BLUE)
                .name("x")
                .priority(1)
                .build();
    }

    static IssueFieldUpdateInput issueFieldUpdateInput() {
        return IssueFieldUpdateInputBuilder.builder()
                .fieldName("x")
                .operation(IssueFieldUpdateOperation.ADD)
                .build();
    }

    static IssueFieldValueFilter issueFieldValueFilter() {
        return IssueFieldValueFilterBuilder.builder().build();
    }

    static IssueFilters issueFilters() {
        return IssueFiltersBuilder.builder().build();
    }

    static IssueHovercardFilter issueHovercardFilter() {
        return IssueHovercardFilterBuilder.builder().build();
    }

    static IssueLabelsFilter issueLabelsFilter() {
        return IssueLabelsFilterBuilder.builder().build();
    }

    static IssueOrder issueOrder() {
        return IssueOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueOrderField.COMMENTS)
                .build();
    }

    static IssueProjectCardsFilter issueProjectCardsFilter() {
        return IssueProjectCardsFilterBuilder.builder().build();
    }

    static IssueProjectItemsFilter issueProjectItemsFilter() {
        return IssueProjectItemsFilterBuilder.builder().build();
    }

    static IssueProjectsV2Filter issueProjectsV2Filter() {
        return IssueProjectsV2FilterBuilder.builder().build();
    }

    static IssueReactionsFilter issueReactionsFilter() {
        return IssueReactionsFilterBuilder.builder().build();
    }

    static IssueRelatesToFilter issueRelatesToFilter() {
        return IssueRelatesToFilterBuilder.builder().build();
    }

    static IssueRelatesToOrder issueRelatesToOrder() {
        return IssueRelatesToOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueRelatesToOrderField.CREATED_AT)
                .build();
    }

    static IssueStateReasonFilter issueStateReasonFilter() {
        return IssueStateReasonFilterBuilder.builder().build();
    }

    static IssueStateUpdateInput issueStateUpdateInput() {
        return IssueStateUpdateInputBuilder.builder().value(IssueState.CLOSED).build();
    }

    static IssueSuggestedActorsFilter issueSuggestedActorsFilter() {
        return IssueSuggestedActorsFilterBuilder.builder().build();
    }

    static IssueTemplateLabelsFilter issueTemplateLabelsFilter() {
        return IssueTemplateLabelsFilterBuilder.builder().build();
    }

    static IssueTimelineFilter issueTimelineFilter() {
        return IssueTimelineFilterBuilder.builder().build();
    }

    static IssueTimelineItemsFilter issueTimelineItemsFilter() {
        return IssueTimelineItemsFilterBuilder.builder().build();
    }

    static IssueTrackedIssuesCountFilter issueTrackedIssuesCountFilter() {
        return IssueTrackedIssuesCountFilterBuilder.builder().build();
    }

    static IssueTypeIssuesFilter issueTypeIssuesFilter() {
        return IssueTypeIssuesFilterBuilder.builder().build();
    }

    static IssueTypeOrder issueTypeOrder() {
        return IssueTypeOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IssueTypeOrderField.CREATED_AT)
                .build();
    }

    static IssueTypeUpdateInput issueTypeUpdateInput() {
        return IssueTypeUpdateInputBuilder.builder().build();
    }

    static LabelIssuesFilter labelIssuesFilter() {
        return LabelIssuesFilterBuilder.builder().build();
    }

    static LabelOrder labelOrder() {
        return LabelOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(LabelOrderField.CREATED_AT)
                .build();
    }

    static LabelPullRequestsFilter labelPullRequestsFilter() {
        return LabelPullRequestsFilterBuilder.builder().build();
    }

    static LabelUpdateInput labelUpdateInput() {
        return LabelUpdateInputBuilder.builder().labelId("x").build();
    }

    static LabelableLabelsFilter labelableLabelsFilter() {
        return LabelableLabelsFilterBuilder.builder().build();
    }

    static LanguageOrder languageOrder() {
        return LanguageOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(LanguageOrderField.SIZE)
                .build();
    }

    static LinkProjectV2ToRepositoryPayload linkProjectV2ToRepositoryPayload() {
        return LinkProjectV2ToRepositoryPayloadBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static LinkProjectV2ToTeamPayload linkProjectV2ToTeamPayload() {
        return LinkProjectV2ToTeamPayloadBuilder.builder()
                .projectId("x")
                .teamId("x")
                .build();
    }

    static LinkRepositoryToProjectPayload linkRepositoryToProjectPayload() {
        return LinkRepositoryToProjectPayloadBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static LockLockablePayload lockLockablePayload() {
        return LockLockablePayloadBuilder.builder().lockableId("x").build();
    }

    static MannequinAvatarUrlFilter mannequinAvatarUrlFilter() {
        return MannequinAvatarUrlFilterBuilder.builder().build();
    }

    static MannequinOrder mannequinOrder() {
        return MannequinOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(MannequinOrderField.CREATED_AT)
                .build();
    }

    static MarkDiscussionCommentAsAnswerPayload markDiscussionCommentAsAnswerPayload() {
        return MarkDiscussionCommentAsAnswerPayloadBuilder.builder().id("x").build();
    }

    static MarkFileAsViewedPayload markFileAsViewedPayload() {
        return MarkFileAsViewedPayloadBuilder.builder()
                .path("x")
                .pullRequestId("x")
                .build();
    }

    static MarkProjectV2AsTemplatePayload markProjectV2AsTemplatePayload() {
        return MarkProjectV2AsTemplatePayloadBuilder.builder().projectId("x").build();
    }

    static MarkPullRequestReadyForReviewPayload markPullRequestReadyForReviewPayload() {
        return MarkPullRequestReadyForReviewPayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static MarketplaceListingLogoUrlFilter marketplaceListingLogoUrlFilter() {
        return MarketplaceListingLogoUrlFilterBuilder.builder().build();
    }

    static MaxFilePathLengthParametersInput maxFilePathLengthParametersInput() {
        return MaxFilePathLengthParametersInputBuilder.builder()
                .maxFilePathLength(1)
                .build();
    }

    static MaxFileSizeParametersInput maxFileSizeParametersInput() {
        return MaxFileSizeParametersInputBuilder.builder().maxFileSize(1).build();
    }

    static MergeBranchPayload mergeBranchPayload() {
        return MergeBranchPayloadBuilder.builder()
                .base("x")
                .head("x")
                .repositoryId("x")
                .build();
    }

    static MergePullRequestPayload mergePullRequestPayload() {
        return MergePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static MergeQueueParametersInput mergeQueueParametersInput() {
        return MergeQueueParametersInputBuilder.builder()
                .checkResponseTimeoutMinutes(1)
                .groupingStrategy(MergeQueueGroupingStrategy.ALLGREEN)
                .maxEntriesToBuild(1)
                .maxEntriesToMerge(1)
                .mergeMethod(MergeQueueMergeMethod.MERGE)
                .minEntriesToMerge(1)
                .minEntriesToMergeWaitMinutes(1)
                .build();
    }

    static MilestoneIssuesFilter milestoneIssuesFilter() {
        return MilestoneIssuesFilterBuilder.builder().build();
    }

    static MilestoneOrder milestoneOrder() {
        return MilestoneOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(MilestoneOrderField.CREATED_AT)
                .build();
    }

    static MilestonePullRequestsFilter milestonePullRequestsFilter() {
        return MilestonePullRequestsFilterBuilder.builder().build();
    }

    static MinimizeCommentPayload minimizeCommentPayload() {
        return MinimizeCommentPayloadBuilder.builder()
                .classifier(ReportedContentClassifiers.ABUSE)
                .subjectId("x")
                .build();
    }

    static MoveProjectCardPayload moveProjectCardPayload() {
        return MoveProjectCardPayloadBuilder.builder().cardId("x").columnId("x").build();
    }

    static MoveProjectColumnPayload moveProjectColumnPayload() {
        return MoveProjectColumnPayloadBuilder.builder().columnId("x").build();
    }

    static OIDCProviderExternalIdentitiesFilter oIDCProviderExternalIdentitiesFilter() {
        return OIDCProviderExternalIdentitiesFilterBuilder.builder().build();
    }

    static OrgEnterpriseOwnerOrder orgEnterpriseOwnerOrder() {
        return OrgEnterpriseOwnerOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(OrgEnterpriseOwnerOrderField.LOGIN)
                .build();
    }

    static OrganizationAnyPinnableItemsFilter organizationAnyPinnableItemsFilter() {
        return OrganizationAnyPinnableItemsFilterBuilder.builder().build();
    }

    static OrganizationAuditLogFilter organizationAuditLogFilter() {
        return OrganizationAuditLogFilterBuilder.builder().build();
    }

    static OrganizationAvatarUrlFilter organizationAvatarUrlFilter() {
        return OrganizationAvatarUrlFilterBuilder.builder().build();
    }

    static OrganizationDomainsFilter organizationDomainsFilter() {
        return OrganizationDomainsFilterBuilder.builder().build();
    }

    static OrganizationEnterpriseOwnersFilter organizationEnterpriseOwnersFilter() {
        return OrganizationEnterpriseOwnersFilterBuilder.builder().build();
    }

    static OrganizationIdentityProviderExternalIdentitiesFilter organizationIdentityProviderExternalIdentitiesFilter() {
        return OrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder()
                .build();
    }

    static OrganizationInnersourceVulnerabilitiesFilter organizationInnersourceVulnerabilitiesFilter() {
        return OrganizationInnersourceVulnerabilitiesFilterBuilder.builder().build();
    }

    static OrganizationIpAllowListEntriesFilter organizationIpAllowListEntriesFilter() {
        return OrganizationIpAllowListEntriesFilterBuilder.builder().build();
    }

    static OrganizationIssueFieldsFilter organizationIssueFieldsFilter() {
        return OrganizationIssueFieldsFilterBuilder.builder().build();
    }

    static OrganizationIssueTypesFilter organizationIssueTypesFilter() {
        return OrganizationIssueTypesFilterBuilder.builder().build();
    }

    static OrganizationLifetimeReceivedSponsorshipValuesFilter organizationLifetimeReceivedSponsorshipValuesFilter() {
        return OrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                .build();
    }

    static OrganizationMannequinsFilter organizationMannequinsFilter() {
        return OrganizationMannequinsFilterBuilder.builder().build();
    }

    static OrganizationMemberStatusesFilter organizationMemberStatusesFilter() {
        return OrganizationMemberStatusesFilterBuilder.builder().build();
    }

    static OrganizationOrder organizationOrder() {
        return OrganizationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(OrganizationOrderField.CREATED_AT)
                .build();
    }

    static OrganizationPackagesFilter organizationPackagesFilter() {
        return OrganizationPackagesFilterBuilder.builder().build();
    }

    static OrganizationPinnableItemsFilter organizationPinnableItemsFilter() {
        return OrganizationPinnableItemsFilterBuilder.builder().build();
    }

    static OrganizationPinnedIssueFieldsFilter organizationPinnedIssueFieldsFilter() {
        return OrganizationPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static OrganizationPinnedItemsFilter organizationPinnedItemsFilter() {
        return OrganizationPinnedItemsFilterBuilder.builder().build();
    }

    static OrganizationProjectsFilter organizationProjectsFilter() {
        return OrganizationProjectsFilterBuilder.builder().build();
    }

    static OrganizationProjectsV2Filter organizationProjectsV2Filter() {
        return OrganizationProjectsV2FilterBuilder.builder().build();
    }

    static OrganizationPropertyConditionTargetInput organizationPropertyConditionTargetInput() {
        return OrganizationPropertyConditionTargetInputBuilder.builder()
                .exclude(List.of(OrganizationPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .include(List.of(OrganizationPropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .build();
    }

    static OrganizationPropertyTargetDefinitionInput organizationPropertyTargetDefinitionInput() {
        return OrganizationPropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .build();
    }

    static OrganizationRepositoriesFilter organizationRepositoriesFilter() {
        return OrganizationRepositoriesFilterBuilder.builder().build();
    }

    static OrganizationRepositoryDiscussionCommentsFilter organizationRepositoryDiscussionCommentsFilter() {
        return OrganizationRepositoryDiscussionCommentsFilterBuilder.builder().build();
    }

    static OrganizationRepositoryDiscussionsFilter organizationRepositoryDiscussionsFilter() {
        return OrganizationRepositoryDiscussionsFilterBuilder.builder().build();
    }

    static OrganizationRepositoryFilter organizationRepositoryFilter() {
        return OrganizationRepositoryFilterBuilder.builder().build();
    }

    static OrganizationRepositoryMigrationsFilter organizationRepositoryMigrationsFilter() {
        return OrganizationRepositoryMigrationsFilterBuilder.builder().build();
    }

    static OrganizationRulesetFilter organizationRulesetFilter() {
        return OrganizationRulesetFilterBuilder.builder().build();
    }

    static OrganizationRulesetsFilter organizationRulesetsFilter() {
        return OrganizationRulesetsFilterBuilder.builder().build();
    }

    static OrganizationSponsoringFilter organizationSponsoringFilter() {
        return OrganizationSponsoringFilterBuilder.builder().build();
    }

    static OrganizationSponsorsActivitiesFilter organizationSponsorsActivitiesFilter() {
        return OrganizationSponsorsActivitiesFilterBuilder.builder().build();
    }

    static OrganizationSponsorsFilter organizationSponsorsFilter() {
        return OrganizationSponsorsFilterBuilder.builder().build();
    }

    static OrganizationSponsorshipForViewerAsSponsorFilter organizationSponsorshipForViewerAsSponsorFilter() {
        return OrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder().build();
    }

    static OrganizationSponsorshipForViewerAsSponsorableFilter organizationSponsorshipForViewerAsSponsorableFilter() {
        return OrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                .build();
    }

    static OrganizationSponsorshipNewslettersFilter organizationSponsorshipNewslettersFilter() {
        return OrganizationSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static OrganizationSponsorshipsAsMaintainerFilter organizationSponsorshipsAsMaintainerFilter() {
        return OrganizationSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static OrganizationSponsorshipsAsSponsorFilter organizationSponsorshipsAsSponsorFilter() {
        return OrganizationSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static OrganizationTeamsFilter organizationTeamsFilter() {
        return OrganizationTeamsFilterBuilder.builder().build();
    }

    static OrganizationTotalSponsorshipAmountAsSponsorInCentsFilter
            organizationTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return OrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                .build();
    }

    static OrganizationsHovercardContextRelevantOrganizationsFilter
            organizationsHovercardContextRelevantOrganizationsFilter() {
        return OrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder()
                .build();
    }

    static PackageFileOrder packageFileOrder() {
        return PackageFileOrderBuilder.builder().build();
    }

    static PackageOrder packageOrder() {
        return PackageOrderBuilder.builder().build();
    }

    static PackageVersionFilesFilter packageVersionFilesFilter() {
        return PackageVersionFilesFilterBuilder.builder().build();
    }

    static PackageVersionOrder packageVersionOrder() {
        return PackageVersionOrderBuilder.builder().build();
    }

    static PackageVersionsFilter packageVersionsFilter() {
        return PackageVersionsFilterBuilder.builder().build();
    }

    static PendingIssueSuggestionRef pendingIssueSuggestionRef() {
        return PendingIssueSuggestionRefBuilder.builder()
                .kind(PendingIssueSuggestionKind.ASSIGNEE)
                .build();
    }

    static PinEnvironmentPayload pinEnvironmentPayload() {
        return PinEnvironmentPayloadBuilder.builder()
                .environmentId("x")
                .pinned(true)
                .build();
    }

    static PinIssueCommentPayload pinIssueCommentPayload() {
        return PinIssueCommentPayloadBuilder.builder().issueCommentId("x").build();
    }

    static PinIssuePayload pinIssuePayload() {
        return PinIssuePayloadBuilder.builder().issueId("x").build();
    }

    static PinnedEnvironmentOrder pinnedEnvironmentOrder() {
        return PinnedEnvironmentOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(PinnedEnvironmentOrderField.POSITION)
                .build();
    }

    static PinnedIssueFieldOrder pinnedIssueFieldOrder() {
        return PinnedIssueFieldOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(PinnedIssueFieldOrderField.POSITION)
                .build();
    }

    static ProjectCardImport projectCardImport() {
        return ProjectCardImportBuilder.builder().number(1).repository("x").build();
    }

    static ProjectColumnCardsFilter projectColumnCardsFilter() {
        return ProjectColumnCardsFilterBuilder.builder().build();
    }

    static ProjectColumnImport projectColumnImport() {
        return ProjectColumnImportBuilder.builder().columnName("x").position(1).build();
    }

    static ProjectOrder projectOrder() {
        return ProjectOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectOrderField.CREATED_AT)
                .build();
    }

    static ProjectOwnerProjectsFilter projectOwnerProjectsFilter() {
        return ProjectOwnerProjectsFilterBuilder.builder().build();
    }

    static ProjectPendingCardsFilter projectPendingCardsFilter() {
        return ProjectPendingCardsFilterBuilder.builder().build();
    }

    static ProjectV2Collaborator projectV2Collaborator() {
        return ProjectV2CollaboratorBuilder.builder().role(ProjectV2Roles.ADMIN).build();
    }

    static ProjectV2FieldOrder projectV2FieldOrder() {
        return ProjectV2FieldOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2FieldOrderField.CREATED_AT)
                .build();
    }

    static ProjectV2FieldValue projectV2FieldValue() {
        return ProjectV2FieldValueBuilder.builder().build();
    }

    static ProjectV2FieldsFilter projectV2FieldsFilter() {
        return ProjectV2FieldsFilterBuilder.builder().build();
    }

    static ProjectV2Filters projectV2Filters() {
        return ProjectV2FiltersBuilder.builder().build();
    }

    static ProjectV2ItemFieldPullRequestValuePullRequestsFilter projectV2ItemFieldPullRequestValuePullRequestsFilter() {
        return ProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder()
                .build();
    }

    static ProjectV2ItemFieldValueOrder projectV2ItemFieldValueOrder() {
        return ProjectV2ItemFieldValueOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2ItemFieldValueOrderField.POSITION)
                .build();
    }

    static ProjectV2ItemFieldValuesFilter projectV2ItemFieldValuesFilter() {
        return ProjectV2ItemFieldValuesFilterBuilder.builder().build();
    }

    static ProjectV2ItemOrder projectV2ItemOrder() {
        return ProjectV2ItemOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2ItemOrderField.POSITION)
                .build();
    }

    static ProjectV2ItemsFilter projectV2ItemsFilter() {
        return ProjectV2ItemsFilterBuilder.builder().build();
    }

    static ProjectV2Iteration projectV2Iteration() {
        return ProjectV2IterationBuilder.builder()
                .duration(1)
                .startDate(LocalDate.of(2024, 5, 1))
                .title("x")
                .build();
    }

    static ProjectV2IterationFieldConfigurationInput projectV2IterationFieldConfigurationInput() {
        return ProjectV2IterationFieldConfigurationInputBuilder.builder()
                .duration(1)
                .iterations(List.of(ProjectV2IterationBuilder.builder()
                        .duration(1)
                        .startDate(LocalDate.of(2024, 5, 1))
                        .title("x")
                        .build()))
                .startDate(LocalDate.of(2024, 5, 1))
                .build();
    }

    static ProjectV2MultiSelectFieldMultiSelectOptionsFilter projectV2MultiSelectFieldMultiSelectOptionsFilter() {
        return ProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder()
                .build();
    }

    static ProjectV2MultiSelectFieldOptionInput projectV2MultiSelectFieldOptionInput() {
        return ProjectV2MultiSelectFieldOptionInputBuilder.builder()
                .color(ProjectV2SingleSelectFieldOptionColor.BLUE)
                .description("x")
                .name("x")
                .build();
    }

    static ProjectV2Order projectV2Order() {
        return ProjectV2OrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2OrderField.CREATED_AT)
                .build();
    }

    static ProjectV2OwnerProjectsV2Filter projectV2OwnerProjectsV2Filter() {
        return ProjectV2OwnerProjectsV2FilterBuilder.builder().build();
    }

    static ProjectV2RepositoriesFilter projectV2RepositoriesFilter() {
        return ProjectV2RepositoriesFilterBuilder.builder().build();
    }

    static ProjectV2SingleSelectFieldOptionInput projectV2SingleSelectFieldOptionInput() {
        return ProjectV2SingleSelectFieldOptionInputBuilder.builder()
                .color(ProjectV2SingleSelectFieldOptionColor.BLUE)
                .description("x")
                .name("x")
                .build();
    }

    static ProjectV2SingleSelectFieldOptionsFilter projectV2SingleSelectFieldOptionsFilter() {
        return ProjectV2SingleSelectFieldOptionsFilterBuilder.builder().build();
    }

    static ProjectV2StatusOrder projectV2StatusOrder() {
        return ProjectV2StatusOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2StatusUpdateOrderField.CREATED_AT)
                .build();
    }

    static ProjectV2StatusUpdatesFilter projectV2StatusUpdatesFilter() {
        return ProjectV2StatusUpdatesFilterBuilder.builder().build();
    }

    static ProjectV2TeamsFilter projectV2TeamsFilter() {
        return ProjectV2TeamsFilterBuilder.builder().build();
    }

    static ProjectV2ViewConfigurationInput projectV2ViewConfigurationInput() {
        return ProjectV2ViewConfigurationInputBuilder.builder().build();
    }

    static ProjectV2ViewFieldsFilter projectV2ViewFieldsFilter() {
        return ProjectV2ViewFieldsFilterBuilder.builder().build();
    }

    static ProjectV2ViewGroupByFieldsFilter projectV2ViewGroupByFieldsFilter() {
        return ProjectV2ViewGroupByFieldsFilterBuilder.builder().build();
    }

    static ProjectV2ViewGroupByFilter projectV2ViewGroupByFilter() {
        return ProjectV2ViewGroupByFilterBuilder.builder().build();
    }

    static ProjectV2ViewOrder projectV2ViewOrder() {
        return ProjectV2ViewOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2ViewOrderField.CREATED_AT)
                .build();
    }

    static ProjectV2ViewVerticalGroupByFieldsFilter projectV2ViewVerticalGroupByFieldsFilter() {
        return ProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder().build();
    }

    static ProjectV2ViewVerticalGroupByFilter projectV2ViewVerticalGroupByFilter() {
        return ProjectV2ViewVerticalGroupByFilterBuilder.builder().build();
    }

    static ProjectV2ViewVisibleFieldsFilter projectV2ViewVisibleFieldsFilter() {
        return ProjectV2ViewVisibleFieldsFilterBuilder.builder().build();
    }

    static ProjectV2ViewsFilter projectV2ViewsFilter() {
        return ProjectV2ViewsFilterBuilder.builder().build();
    }

    static ProjectV2WorkflowOrder projectV2WorkflowOrder() {
        return ProjectV2WorkflowOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ProjectV2WorkflowsOrderField.CREATED_AT)
                .build();
    }

    static ProjectV2WorkflowsFilter projectV2WorkflowsFilter() {
        return ProjectV2WorkflowsFilterBuilder.builder().build();
    }

    static PromoteRepositoryCustomPropertyPayload promoteRepositoryCustomPropertyPayload() {
        return PromoteRepositoryCustomPropertyPayloadBuilder.builder()
                .repositoryCustomPropertyId("x")
                .build();
    }

    static PropertyTargetDefinitionInput propertyTargetDefinitionInput() {
        return PropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .build();
    }

    static PublishSponsorsTierPayload publishSponsorsTierPayload() {
        return PublishSponsorsTierPayloadBuilder.builder().tierId("x").build();
    }

    static PullRequestAutoMergeRequestFilter pullRequestAutoMergeRequestFilter() {
        return PullRequestAutoMergeRequestFilterBuilder.builder().build();
    }

    static PullRequestClosingIssuesReferencesFilter pullRequestClosingIssuesReferencesFilter() {
        return PullRequestClosingIssuesReferencesFilterBuilder.builder().build();
    }

    static PullRequestCommentsFilter pullRequestCommentsFilter() {
        return PullRequestCommentsFilterBuilder.builder().build();
    }

    static PullRequestContributionsByRepositoryContributionsFilter
            pullRequestContributionsByRepositoryContributionsFilter() {
        return PullRequestContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static PullRequestHovercardFilter pullRequestHovercardFilter() {
        return PullRequestHovercardFilterBuilder.builder().build();
    }

    static PullRequestLabelsFilter pullRequestLabelsFilter() {
        return PullRequestLabelsFilterBuilder.builder().build();
    }

    static PullRequestLatestOpinionatedReviewsFilter pullRequestLatestOpinionatedReviewsFilter() {
        return PullRequestLatestOpinionatedReviewsFilterBuilder.builder().build();
    }

    static PullRequestOrder pullRequestOrder() {
        return PullRequestOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(PullRequestOrderField.CREATED_AT)
                .build();
    }

    static PullRequestParametersInput pullRequestParametersInput() {
        return PullRequestParametersInputBuilder.builder()
                .dismissStaleReviewsOnPush(true)
                .requireCodeOwnerReview(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .build();
    }

    static PullRequestProjectCardsFilter pullRequestProjectCardsFilter() {
        return PullRequestProjectCardsFilterBuilder.builder().build();
    }

    static PullRequestProjectItemsFilter pullRequestProjectItemsFilter() {
        return PullRequestProjectItemsFilterBuilder.builder().build();
    }

    static PullRequestProjectsV2Filter pullRequestProjectsV2Filter() {
        return PullRequestProjectsV2FilterBuilder.builder().build();
    }

    static PullRequestReactionsFilter pullRequestReactionsFilter() {
        return PullRequestReactionsFilterBuilder.builder().build();
    }

    static PullRequestReviewCommentReactionsFilter pullRequestReviewCommentReactionsFilter() {
        return PullRequestReviewCommentReactionsFilterBuilder.builder().build();
    }

    static PullRequestReviewContributionsByRepositoryContributionsFilter
            pullRequestReviewContributionsByRepositoryContributionsFilter() {
        return PullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder()
                .build();
    }

    static PullRequestReviewReactionsFilter pullRequestReviewReactionsFilter() {
        return PullRequestReviewReactionsFilterBuilder.builder().build();
    }

    static PullRequestReviewThreadCommentsFilter pullRequestReviewThreadCommentsFilter() {
        return PullRequestReviewThreadCommentsFilterBuilder.builder().build();
    }

    static PullRequestReviewsFilter pullRequestReviewsFilter() {
        return PullRequestReviewsFilterBuilder.builder().build();
    }

    static PullRequestSuggestedActorsFilter pullRequestSuggestedActorsFilter() {
        return PullRequestSuggestedActorsFilterBuilder.builder().build();
    }

    static PullRequestSuggestedReviewerActorsFilter pullRequestSuggestedReviewerActorsFilter() {
        return PullRequestSuggestedReviewerActorsFilterBuilder.builder().build();
    }

    static PullRequestThreadCommentsFilter pullRequestThreadCommentsFilter() {
        return PullRequestThreadCommentsFilterBuilder.builder().build();
    }

    static PullRequestTimelineFilter pullRequestTimelineFilter() {
        return PullRequestTimelineFilterBuilder.builder().build();
    }

    static PullRequestTimelineItemsFilter pullRequestTimelineItemsFilter() {
        return PullRequestTimelineItemsFilterBuilder.builder().build();
    }

    static PullRequestViewerCanDisableAutoMergeFilter pullRequestViewerCanDisableAutoMergeFilter() {
        return PullRequestViewerCanDisableAutoMergeFilterBuilder.builder().build();
    }

    static PullRequestViewerCanEnableAutoMergeFilter pullRequestViewerCanEnableAutoMergeFilter() {
        return PullRequestViewerCanEnableAutoMergeFilterBuilder.builder().build();
    }

    static PullRequestViewerMergeBodyTextFilter pullRequestViewerMergeBodyTextFilter() {
        return PullRequestViewerMergeBodyTextFilterBuilder.builder().build();
    }

    static PullRequestViewerMergeHeadlineTextFilter pullRequestViewerMergeHeadlineTextFilter() {
        return PullRequestViewerMergeHeadlineTextFilterBuilder.builder().build();
    }

    static QueryEnterpriseFilter queryEnterpriseFilter() {
        return QueryEnterpriseFilterBuilder.builder().build();
    }

    static QueryMarketplaceCategoriesFilter queryMarketplaceCategoriesFilter() {
        return QueryMarketplaceCategoriesFilterBuilder.builder().build();
    }

    static QueryMarketplaceCategoryFilter queryMarketplaceCategoryFilter() {
        return QueryMarketplaceCategoryFilterBuilder.builder().build();
    }

    static QueryMarketplaceListingsFilter queryMarketplaceListingsFilter() {
        return QueryMarketplaceListingsFilterBuilder.builder().build();
    }

    static QueryRateLimitFilter queryRateLimitFilter() {
        return QueryRateLimitFilterBuilder.builder().build();
    }

    static QueryRepositoryFilter queryRepositoryFilter() {
        return QueryRepositoryFilterBuilder.builder().build();
    }

    static QuerySecurityAdvisoriesFilter querySecurityAdvisoriesFilter() {
        return QuerySecurityAdvisoriesFilterBuilder.builder().build();
    }

    static QuerySecurityVulnerabilitiesFilter querySecurityVulnerabilitiesFilter() {
        return QuerySecurityVulnerabilitiesFilterBuilder.builder().build();
    }

    static QuerySponsorablesFilter querySponsorablesFilter() {
        return QuerySponsorablesFilterBuilder.builder().build();
    }

    static ReactableReactionsFilter reactableReactionsFilter() {
        return ReactableReactionsFilterBuilder.builder().build();
    }

    static ReactionOrder reactionOrder() {
        return ReactionOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ReactionOrderField.CREATED_AT)
                .build();
    }

    static RefAssociatedPullRequestsFilter refAssociatedPullRequestsFilter() {
        return RefAssociatedPullRequestsFilterBuilder.builder().build();
    }

    static RefNameConditionTargetInput refNameConditionTargetInput() {
        return RefNameConditionTargetInputBuilder.builder()
                .exclude(List.of("x"))
                .include(List.of("x"))
                .build();
    }

    static RefOrder refOrder() {
        return RefOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(RefOrderField.ALPHABETICAL)
                .build();
    }

    static RefRulesFilter refRulesFilter() {
        return RefRulesFilterBuilder.builder().build();
    }

    static RefUpdate refUpdate() {
        return RefUpdateBuilder.builder().afterOid("x").name("x").build();
    }

    static RegenerateEnterpriseIdentityProviderRecoveryCodesPayload
            regenerateEnterpriseIdentityProviderRecoveryCodesPayload() {
        return RegenerateEnterpriseIdentityProviderRecoveryCodesPayloadBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static RegenerateVerifiableDomainTokenPayload regenerateVerifiableDomainTokenPayload() {
        return RegenerateVerifiableDomainTokenPayloadBuilder.builder().id("x").build();
    }

    static RejectDeploymentsPayload rejectDeploymentsPayload() {
        return RejectDeploymentsPayloadBuilder.builder()
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();
    }

    static RejectPendingIssueSuggestionsPayload rejectPendingIssueSuggestionsPayload() {
        return RejectPendingIssueSuggestionsPayloadBuilder.builder()
                .actorId("x")
                .issueId("x")
                .suggestions(List.of(PendingIssueSuggestionRefBuilder.builder()
                        .kind(PendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();
    }

    static ReleaseOrder releaseOrder() {
        return ReleaseOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(ReleaseOrderField.CREATED_AT)
                .build();
    }

    static ReleaseReactionsFilter releaseReactionsFilter() {
        return ReleaseReactionsFilterBuilder.builder().build();
    }

    static ReleaseReleaseAssetsFilter releaseReleaseAssetsFilter() {
        return ReleaseReleaseAssetsFilterBuilder.builder().build();
    }

    static ReleaseShortDescriptionHTMLFilter releaseShortDescriptionHTMLFilter() {
        return ReleaseShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static RemoveAssigneesFromAssignablePayload removeAssigneesFromAssignablePayload() {
        return RemoveAssigneesFromAssignablePayloadBuilder.builder()
                .assignableId("x")
                .assigneeIds(List.of("x"))
                .build();
    }

    static RemoveBlockedByPayload removeBlockedByPayload() {
        return RemoveBlockedByPayloadBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();
    }

    static RemoveCloseIssueReferencesPayload removeCloseIssueReferencesPayload() {
        return RemoveCloseIssueReferencesPayloadBuilder.builder()
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();
    }

    static RemoveEnterpriseAdminPayload removeEnterpriseAdminPayload() {
        return RemoveEnterpriseAdminPayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static RemoveEnterpriseIdentityProviderPayload removeEnterpriseIdentityProviderPayload() {
        return RemoveEnterpriseIdentityProviderPayloadBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static RemoveEnterpriseMemberPayload removeEnterpriseMemberPayload() {
        return RemoveEnterpriseMemberPayloadBuilder.builder()
                .enterpriseId("x")
                .userId("x")
                .build();
    }

    static RemoveEnterpriseOrganizationPayload removeEnterpriseOrganizationPayload() {
        return RemoveEnterpriseOrganizationPayloadBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .build();
    }

    static RemoveEnterpriseSupportEntitlementPayload removeEnterpriseSupportEntitlementPayload() {
        return RemoveEnterpriseSupportEntitlementPayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static RemoveLabelsFromLabelablePayload removeLabelsFromLabelablePayload() {
        return RemoveLabelsFromLabelablePayloadBuilder.builder()
                .labelIds(List.of("x"))
                .labelableId("x")
                .build();
    }

    static RemoveOutsideCollaboratorPayload removeOutsideCollaboratorPayload() {
        return RemoveOutsideCollaboratorPayloadBuilder.builder()
                .organizationId("x")
                .userId("x")
                .build();
    }

    static RemovePullRequestCreationCapBypassUsersPayload removePullRequestCreationCapBypassUsersPayload() {
        return RemovePullRequestCreationCapBypassUsersPayloadBuilder.builder()
                .repositoryId("x")
                .userIds(List.of("x"))
                .build();
    }

    static RemoveReactionPayload removeReactionPayload() {
        return RemoveReactionPayloadBuilder.builder()
                .content(ReactionContent.CONFUSED)
                .subjectId("x")
                .build();
    }

    static RemoveRelatesToPayload removeRelatesToPayload() {
        return RemoveRelatesToPayloadBuilder.builder()
                .issueId("x")
                .relatedIssueId("x")
                .build();
    }

    static RemoveStarPayload removeStarPayload() {
        return RemoveStarPayloadBuilder.builder().starrableId("x").build();
    }

    static RemoveSubIssuePayload removeSubIssuePayload() {
        return RemoveSubIssuePayloadBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();
    }

    static RemoveUpvotePayload removeUpvotePayload() {
        return RemoveUpvotePayloadBuilder.builder().subjectId("x").build();
    }

    static ReopenDiscussionPayload reopenDiscussionPayload() {
        return ReopenDiscussionPayloadBuilder.builder().discussionId("x").build();
    }

    static ReopenIssuePayload reopenIssuePayload() {
        return ReopenIssuePayloadBuilder.builder().issueId("x").build();
    }

    static ReopenPullRequestPayload reopenPullRequestPayload() {
        return ReopenPullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static ReorderEnvironmentPayload reorderEnvironmentPayload() {
        return ReorderEnvironmentPayloadBuilder.builder()
                .environmentId("x")
                .position(1)
                .build();
    }

    static ReplaceActorsForAssignablePayload replaceActorsForAssignablePayload() {
        return ReplaceActorsForAssignablePayloadBuilder.builder()
                .assignableId("x")
                .build();
    }

    static RepositoryAssignableUsersFilter repositoryAssignableUsersFilter() {
        return RepositoryAssignableUsersFilterBuilder.builder().build();
    }

    static RepositoryCodeownersFilter repositoryCodeownersFilter() {
        return RepositoryCodeownersFilterBuilder.builder().build();
    }

    static RepositoryCollaboratorsFilter repositoryCollaboratorsFilter() {
        return RepositoryCollaboratorsFilterBuilder.builder().build();
    }

    static RepositoryDependencyGraphManifestsFilter repositoryDependencyGraphManifestsFilter() {
        return RepositoryDependencyGraphManifestsFilterBuilder.builder().build();
    }

    static RepositoryDeploymentsFilter repositoryDeploymentsFilter() {
        return RepositoryDeploymentsFilterBuilder.builder().build();
    }

    static RepositoryDiscussionCategoriesFilter repositoryDiscussionCategoriesFilter() {
        return RepositoryDiscussionCategoriesFilterBuilder.builder().build();
    }

    static RepositoryDiscussionsFilter repositoryDiscussionsFilter() {
        return RepositoryDiscussionsFilterBuilder.builder().build();
    }

    static RepositoryEnvironmentsFilter repositoryEnvironmentsFilter() {
        return RepositoryEnvironmentsFilterBuilder.builder().build();
    }

    static RepositoryForksFilter repositoryForksFilter() {
        return RepositoryForksFilterBuilder.builder().build();
    }

    static RepositoryIdConditionTargetInput repositoryIdConditionTargetInput() {
        return RepositoryIdConditionTargetInputBuilder.builder()
                .repositoryIds(List.of("x"))
                .build();
    }

    static RepositoryInfoShortDescriptionHTMLFilter repositoryInfoShortDescriptionHTMLFilter() {
        return RepositoryInfoShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static RepositoryInvitationOrder repositoryInvitationOrder() {
        return RepositoryInvitationOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(RepositoryInvitationOrderField.CREATED_AT)
                .build();
    }

    static RepositoryIssueFieldsFilter repositoryIssueFieldsFilter() {
        return RepositoryIssueFieldsFilterBuilder.builder().build();
    }

    static RepositoryIssueTypesFilter repositoryIssueTypesFilter() {
        return RepositoryIssueTypesFilterBuilder.builder().build();
    }

    static RepositoryIssuesFilter repositoryIssuesFilter() {
        return RepositoryIssuesFilterBuilder.builder().build();
    }

    static RepositoryLabelsFilter repositoryLabelsFilter() {
        return RepositoryLabelsFilterBuilder.builder().build();
    }

    static RepositoryLanguagesFilter repositoryLanguagesFilter() {
        return RepositoryLanguagesFilterBuilder.builder().build();
    }

    static RepositoryMentionableUsersFilter repositoryMentionableUsersFilter() {
        return RepositoryMentionableUsersFilterBuilder.builder().build();
    }

    static RepositoryMergeQueueFilter repositoryMergeQueueFilter() {
        return RepositoryMergeQueueFilterBuilder.builder().build();
    }

    static RepositoryMigrationOrder repositoryMigrationOrder() {
        return RepositoryMigrationOrderBuilder.builder()
                .direction(RepositoryMigrationOrderDirection.ASC)
                .field(RepositoryMigrationOrderField.CREATED_AT)
                .build();
    }

    static RepositoryMilestonesFilter repositoryMilestonesFilter() {
        return RepositoryMilestonesFilterBuilder.builder().build();
    }

    static RepositoryNameConditionTargetInput repositoryNameConditionTargetInput() {
        return RepositoryNameConditionTargetInputBuilder.builder()
                .exclude(List.of("x"))
                .include(List.of("x"))
                .build();
    }

    static RepositoryObjectFilter repositoryObjectFilter() {
        return RepositoryObjectFilterBuilder.builder().build();
    }

    static RepositoryOrder repositoryOrder() {
        return RepositoryOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(RepositoryOrderField.CREATED_AT)
                .build();
    }

    static RepositoryOwnerAvatarUrlFilter repositoryOwnerAvatarUrlFilter() {
        return RepositoryOwnerAvatarUrlFilterBuilder.builder().build();
    }

    static RepositoryOwnerRepositoriesFilter repositoryOwnerRepositoriesFilter() {
        return RepositoryOwnerRepositoriesFilterBuilder.builder().build();
    }

    static RepositoryOwnerRepositoryFilter repositoryOwnerRepositoryFilter() {
        return RepositoryOwnerRepositoryFilterBuilder.builder().build();
    }

    static RepositoryPackagesFilter repositoryPackagesFilter() {
        return RepositoryPackagesFilterBuilder.builder().build();
    }

    static RepositoryPinnedEnvironmentsFilter repositoryPinnedEnvironmentsFilter() {
        return RepositoryPinnedEnvironmentsFilterBuilder.builder().build();
    }

    static RepositoryPinnedIssueFieldsFilter repositoryPinnedIssueFieldsFilter() {
        return RepositoryPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static RepositoryProjectsFilter repositoryProjectsFilter() {
        return RepositoryProjectsFilterBuilder.builder().build();
    }

    static RepositoryProjectsV2Filter repositoryProjectsV2Filter() {
        return RepositoryProjectsV2FilterBuilder.builder().build();
    }

    static RepositoryPropertyConditionTargetInput repositoryPropertyConditionTargetInput() {
        return RepositoryPropertyConditionTargetInputBuilder.builder()
                .exclude(List.of(PropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .include(List.of(PropertyTargetDefinitionInputBuilder.builder()
                        .name("x")
                        .propertyValues(List.of("x"))
                        .build()))
                .build();
    }

    static RepositoryPullRequestsFilter repositoryPullRequestsFilter() {
        return RepositoryPullRequestsFilterBuilder.builder().build();
    }

    static RepositoryRefsFilter repositoryRefsFilter() {
        return RepositoryRefsFilterBuilder.builder().build();
    }

    static RepositoryReleasesFilter repositoryReleasesFilter() {
        return RepositoryReleasesFilterBuilder.builder().build();
    }

    static RepositoryRuleConditionsInput repositoryRuleConditionsInput() {
        return RepositoryRuleConditionsInputBuilder.builder().build();
    }

    static RepositoryRuleInput repositoryRuleInput() {
        return RepositoryRuleInputBuilder.builder()
                .type(RepositoryRuleType.AUTHORIZATION)
                .build();
    }

    static RepositoryRuleOrder repositoryRuleOrder() {
        return RepositoryRuleOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(RepositoryRuleOrderField.CREATED_AT)
                .build();
    }

    static RepositoryRulesetBypassActorInput repositoryRulesetBypassActorInput() {
        return RepositoryRulesetBypassActorInputBuilder.builder()
                .bypassMode(RepositoryRulesetBypassActorBypassMode.ALWAYS)
                .build();
    }

    static RepositoryRulesetFilter repositoryRulesetFilter() {
        return RepositoryRulesetFilterBuilder.builder().build();
    }

    static RepositoryRulesetRulesFilter repositoryRulesetRulesFilter() {
        return RepositoryRulesetRulesFilterBuilder.builder().build();
    }

    static RepositoryRulesetsFilter repositoryRulesetsFilter() {
        return RepositoryRulesetsFilterBuilder.builder().build();
    }

    static RepositoryShortDescriptionHTMLFilter repositoryShortDescriptionHTMLFilter() {
        return RepositoryShortDescriptionHTMLFilterBuilder.builder().build();
    }

    static RepositoryStargazersFilter repositoryStargazersFilter() {
        return RepositoryStargazersFilterBuilder.builder().build();
    }

    static RepositorySuggestedActorsFilter repositorySuggestedActorsFilter() {
        return RepositorySuggestedActorsFilterBuilder.builder().build();
    }

    static RepositoryVulnerabilityAlertsFilter repositoryVulnerabilityAlertsFilter() {
        return RepositoryVulnerabilityAlertsFilterBuilder.builder().build();
    }

    static ReprioritizeSubIssuePayload reprioritizeSubIssuePayload() {
        return ReprioritizeSubIssuePayloadBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();
    }

    static RequestCopilotCodeReviewPayload requestCopilotCodeReviewPayload() {
        return RequestCopilotCodeReviewPayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static RequestReviewsByLoginPayload requestReviewsByLoginPayload() {
        return RequestReviewsByLoginPayloadBuilder.builder().pullRequestId("x").build();
    }

    static RequestReviewsPayload requestReviewsPayload() {
        return RequestReviewsPayloadBuilder.builder().pullRequestId("x").build();
    }

    static RequiredDeploymentsParametersInput requiredDeploymentsParametersInput() {
        return RequiredDeploymentsParametersInputBuilder.builder()
                .requiredDeploymentEnvironments(List.of("x"))
                .build();
    }

    static RequiredReviewerConfigurationInput requiredReviewerConfigurationInput() {
        return RequiredReviewerConfigurationInputBuilder.builder()
                .filePatterns(List.of("x"))
                .minimumApprovals(1)
                .reviewerId("x")
                .build();
    }

    static RequiredStatusCheckInput requiredStatusCheckInput() {
        return RequiredStatusCheckInputBuilder.builder().context("x").build();
    }

    static RequiredStatusChecksParametersInput requiredStatusChecksParametersInput() {
        return RequiredStatusChecksParametersInputBuilder.builder()
                .requiredStatusChecks(List.of(StatusCheckConfigurationInputBuilder.builder()
                        .context("x")
                        .build()))
                .strictRequiredStatusChecksPolicy(true)
                .build();
    }

    static RerequestCheckSuitePayload rerequestCheckSuitePayload() {
        return RerequestCheckSuitePayloadBuilder.builder()
                .checkSuiteId("x")
                .repositoryId("x")
                .build();
    }

    static RerequestReviewsPayload rerequestReviewsPayload() {
        return RerequestReviewsPayloadBuilder.builder().pullRequestId("x").build();
    }

    static ResolveReviewThreadPayload resolveReviewThreadPayload() {
        return ResolveReviewThreadPayloadBuilder.builder().threadId("x").build();
    }

    static RetireSponsorsTierPayload retireSponsorsTierPayload() {
        return RetireSponsorsTierPayloadBuilder.builder().tierId("x").build();
    }

    static RevertPullRequestPayload revertPullRequestPayload() {
        return RevertPullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static RevokeEnterpriseOrganizationsMigratorRolePayload revokeEnterpriseOrganizationsMigratorRolePayload() {
        return RevokeEnterpriseOrganizationsMigratorRolePayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .build();
    }

    static RevokeMigratorRolePayload revokeMigratorRolePayload() {
        return RevokeMigratorRolePayloadBuilder.builder()
                .actor("x")
                .actorType(ActorType.TEAM)
                .organizationId("x")
                .build();
    }

    static RuleParametersInput ruleParametersInput() {
        return RuleParametersInputBuilder.builder().build();
    }

    static SavedReplyOrder savedReplyOrder() {
        return SavedReplyOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SavedReplyOrderField.UPDATED_AT)
                .build();
    }

    static SecurityAdvisoryIdentifierFilter securityAdvisoryIdentifierFilter() {
        return SecurityAdvisoryIdentifierFilterBuilder.builder()
                .type(SecurityAdvisoryIdentifierType.CVE)
                .value("x")
                .build();
    }

    static SecurityAdvisoryOrder securityAdvisoryOrder() {
        return SecurityAdvisoryOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SecurityAdvisoryOrderField.EPSS_PERCENTAGE)
                .build();
    }

    static SecurityAdvisoryVulnerabilitiesFilter securityAdvisoryVulnerabilitiesFilter() {
        return SecurityAdvisoryVulnerabilitiesFilterBuilder.builder().build();
    }

    static SecurityVulnerabilityOrder securityVulnerabilityOrder() {
        return SecurityVulnerabilityOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SecurityVulnerabilityOrderField.UPDATED_AT)
                .build();
    }

    static SetEnterpriseIdentityProviderPayload setEnterpriseIdentityProviderPayload() {
        return SetEnterpriseIdentityProviderPayloadBuilder.builder()
                .digestMethod(SamlDigestAlgorithm.SHA1)
                .enterpriseId("x")
                .idpCertificate("x")
                .signatureMethod(SamlSignatureAlgorithm.RSA_SHA1)
                .ssoUrl("x")
                .build();
    }

    static SetIssueFieldValuePayload setIssueFieldValuePayload() {
        return SetIssueFieldValuePayloadBuilder.builder()
                .issueFields(List.of(IssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build()))
                .issueId("x")
                .build();
    }

    static SetIssueStatusPayload setIssueStatusPayload() {
        return SetIssueStatusPayloadBuilder.builder().issueId("x").statusId("x").build();
    }

    static SetOrganizationInteractionLimitPayload setOrganizationInteractionLimitPayload() {
        return SetOrganizationInteractionLimitPayloadBuilder.builder()
                .limit(RepositoryInteractionLimit.COLLABORATORS_ONLY)
                .organizationId("x")
                .build();
    }

    static SetRepositoryCustomPropertyValuesPayload setRepositoryCustomPropertyValuesPayload() {
        return SetRepositoryCustomPropertyValuesPayloadBuilder.builder()
                .properties(List.of(CustomPropertyValueInputBuilder.builder()
                        .propertyName("x")
                        .build()))
                .repositoryId("x")
                .build();
    }

    static SetRepositoryInteractionLimitPayload setRepositoryInteractionLimitPayload() {
        return SetRepositoryInteractionLimitPayloadBuilder.builder()
                .limit(RepositoryInteractionLimit.COLLABORATORS_ONLY)
                .repositoryId("x")
                .build();
    }

    static SetUserInteractionLimitPayload setUserInteractionLimitPayload() {
        return SetUserInteractionLimitPayloadBuilder.builder()
                .limit(RepositoryInteractionLimit.COLLABORATORS_ONLY)
                .userId("x")
                .build();
    }

    static SponsorAndLifetimeValueOrder sponsorAndLifetimeValueOrder() {
        return SponsorAndLifetimeValueOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                .build();
    }

    static SponsorOrder sponsorOrder() {
        return SponsorOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorOrderField.LOGIN)
                .build();
    }

    static SponsorableLifetimeReceivedSponsorshipValuesFilter sponsorableLifetimeReceivedSponsorshipValuesFilter() {
        return SponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                .build();
    }

    static SponsorableOrder sponsorableOrder() {
        return SponsorableOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorableOrderField.LOGIN)
                .build();
    }

    static SponsorableSponsoringFilter sponsorableSponsoringFilter() {
        return SponsorableSponsoringFilterBuilder.builder().build();
    }

    static SponsorableSponsorsActivitiesFilter sponsorableSponsorsActivitiesFilter() {
        return SponsorableSponsorsActivitiesFilterBuilder.builder().build();
    }

    static SponsorableSponsorsFilter sponsorableSponsorsFilter() {
        return SponsorableSponsorsFilterBuilder.builder().build();
    }

    static SponsorableSponsorshipForViewerAsSponsorFilter sponsorableSponsorshipForViewerAsSponsorFilter() {
        return SponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder().build();
    }

    static SponsorableSponsorshipForViewerAsSponsorableFilter sponsorableSponsorshipForViewerAsSponsorableFilter() {
        return SponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                .build();
    }

    static SponsorableSponsorshipNewslettersFilter sponsorableSponsorshipNewslettersFilter() {
        return SponsorableSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static SponsorableSponsorshipsAsMaintainerFilter sponsorableSponsorshipsAsMaintainerFilter() {
        return SponsorableSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static SponsorableSponsorshipsAsSponsorFilter sponsorableSponsorshipsAsSponsorFilter() {
        return SponsorableSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static SponsorableTotalSponsorshipAmountAsSponsorInCentsFilter
            sponsorableTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return SponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                .build();
    }

    static SponsorsActivityOrder sponsorsActivityOrder() {
        return SponsorsActivityOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorsActivityOrderField.TIMESTAMP)
                .build();
    }

    static SponsorsListingFeaturedItemsFilter sponsorsListingFeaturedItemsFilter() {
        return SponsorsListingFeaturedItemsFilterBuilder.builder().build();
    }

    static SponsorsListingTiersFilter sponsorsListingTiersFilter() {
        return SponsorsListingTiersFilterBuilder.builder().build();
    }

    static SponsorsTierAdminInfoSponsorshipsFilter sponsorsTierAdminInfoSponsorshipsFilter() {
        return SponsorsTierAdminInfoSponsorshipsFilterBuilder.builder().build();
    }

    static SponsorsTierOrder sponsorsTierOrder() {
        return SponsorsTierOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorsTierOrderField.CREATED_AT)
                .build();
    }

    static SponsorshipNewsletterOrder sponsorshipNewsletterOrder() {
        return SponsorshipNewsletterOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorshipNewsletterOrderField.CREATED_AT)
                .build();
    }

    static SponsorshipOrder sponsorshipOrder() {
        return SponsorshipOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorshipOrderField.CREATED_AT)
                .build();
    }

    static StarOrder starOrder() {
        return StarOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(StarOrderField.STARRED_AT)
                .build();
    }

    static StarrableStargazersFilter starrableStargazersFilter() {
        return StarrableStargazersFilterBuilder.builder().build();
    }

    static StartOrganizationMigrationPayload startOrganizationMigrationPayload() {
        return StartOrganizationMigrationPayloadBuilder.builder()
                .sourceAccessToken("x")
                .sourceOrgUrl("x")
                .targetEnterpriseId("x")
                .targetOrgName("x")
                .build();
    }

    static StartRepositoryMigrationPayload startRepositoryMigrationPayload() {
        return StartRepositoryMigrationPayloadBuilder.builder()
                .ownerId("x")
                .repositoryName("x")
                .sourceId("x")
                .sourceRepositoryUrl("x")
                .build();
    }

    static StatusCheckConfigurationInput statusCheckConfigurationInput() {
        return StatusCheckConfigurationInputBuilder.builder().context("x").build();
    }

    static StatusContextAvatarUrlFilter statusContextAvatarUrlFilter() {
        return StatusContextAvatarUrlFilterBuilder.builder().build();
    }

    static StatusContextIsRequiredFilter statusContextIsRequiredFilter() {
        return StatusContextIsRequiredFilterBuilder.builder().build();
    }

    static SubmitPullRequestReviewPayload submitPullRequestReviewPayload() {
        return SubmitPullRequestReviewPayloadBuilder.builder()
                .event(PullRequestReviewEvent.APPROVE)
                .build();
    }

    static TagNamePatternParametersInput tagNamePatternParametersInput() {
        return TagNamePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();
    }

    static TeamAvatarUrlFilter teamAvatarUrlFilter() {
        return TeamAvatarUrlFilterBuilder.builder().build();
    }

    static TeamChildTeamsFilter teamChildTeamsFilter() {
        return TeamChildTeamsFilterBuilder.builder().build();
    }

    static TeamMemberOrder teamMemberOrder() {
        return TeamMemberOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(TeamMemberOrderField.CREATED_AT)
                .build();
    }

    static TeamMemberStatusesFilter teamMemberStatusesFilter() {
        return TeamMemberStatusesFilterBuilder.builder().build();
    }

    static TeamMembersFilter teamMembersFilter() {
        return TeamMembersFilterBuilder.builder().build();
    }

    static TeamOrder teamOrder() {
        return TeamOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(TeamOrderField.NAME)
                .build();
    }

    static TeamProjectsV2Filter teamProjectsV2Filter() {
        return TeamProjectsV2FilterBuilder.builder().build();
    }

    static TeamRepositoriesFilter teamRepositoriesFilter() {
        return TeamRepositoriesFilterBuilder.builder().build();
    }

    static TeamRepositoryOrder teamRepositoryOrder() {
        return TeamRepositoryOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(TeamRepositoryOrderField.CREATED_AT)
                .build();
    }

    static TopicRelatedTopicsFilter topicRelatedTopicsFilter() {
        return TopicRelatedTopicsFilterBuilder.builder().build();
    }

    static TopicRepositoriesFilter topicRepositoriesFilter() {
        return TopicRepositoriesFilterBuilder.builder().build();
    }

    static TopicStargazersFilter topicStargazersFilter() {
        return TopicStargazersFilterBuilder.builder().build();
    }

    static TransferEnterpriseOrganizationPayload transferEnterpriseOrganizationPayload() {
        return TransferEnterpriseOrganizationPayloadBuilder.builder()
                .destinationEnterpriseId("x")
                .organizationId("x")
                .build();
    }

    static TransferIssuePayload transferIssuePayload() {
        return TransferIssuePayloadBuilder.builder()
                .issueId("x")
                .repositoryId("x")
                .build();
    }

    static UnarchiveProjectV2ItemPayload unarchiveProjectV2ItemPayload() {
        return UnarchiveProjectV2ItemPayloadBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static UnarchivePullRequestPayload unarchivePullRequestPayload() {
        return UnarchivePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static UnarchiveRepositoryPayload unarchiveRepositoryPayload() {
        return UnarchiveRepositoryPayloadBuilder.builder().repositoryId("x").build();
    }

    static UnfollowOrganizationPayload unfollowOrganizationPayload() {
        return UnfollowOrganizationPayloadBuilder.builder().organizationId("x").build();
    }

    static UnfollowUserPayload unfollowUserPayload() {
        return UnfollowUserPayloadBuilder.builder().userId("x").build();
    }

    static UnlinkProjectV2FromRepositoryPayload unlinkProjectV2FromRepositoryPayload() {
        return UnlinkProjectV2FromRepositoryPayloadBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static UnlinkProjectV2FromTeamPayload unlinkProjectV2FromTeamPayload() {
        return UnlinkProjectV2FromTeamPayloadBuilder.builder()
                .projectId("x")
                .teamId("x")
                .build();
    }

    static UnlinkRepositoryFromProjectPayload unlinkRepositoryFromProjectPayload() {
        return UnlinkRepositoryFromProjectPayloadBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();
    }

    static UnlockLockablePayload unlockLockablePayload() {
        return UnlockLockablePayloadBuilder.builder().lockableId("x").build();
    }

    static UnmarkDiscussionCommentAsAnswerPayload unmarkDiscussionCommentAsAnswerPayload() {
        return UnmarkDiscussionCommentAsAnswerPayloadBuilder.builder().id("x").build();
    }

    static UnmarkFileAsViewedPayload unmarkFileAsViewedPayload() {
        return UnmarkFileAsViewedPayloadBuilder.builder()
                .path("x")
                .pullRequestId("x")
                .build();
    }

    static UnmarkIssueAsDuplicatePayload unmarkIssueAsDuplicatePayload() {
        return UnmarkIssueAsDuplicatePayloadBuilder.builder()
                .canonicalId("x")
                .duplicateId("x")
                .build();
    }

    static UnmarkProjectV2AsTemplatePayload unmarkProjectV2AsTemplatePayload() {
        return UnmarkProjectV2AsTemplatePayloadBuilder.builder().projectId("x").build();
    }

    static UnminimizeCommentPayload unminimizeCommentPayload() {
        return UnminimizeCommentPayloadBuilder.builder().subjectId("x").build();
    }

    static UnpinIssueCommentPayload unpinIssueCommentPayload() {
        return UnpinIssueCommentPayloadBuilder.builder().issueCommentId("x").build();
    }

    static UnpinIssuePayload unpinIssuePayload() {
        return UnpinIssuePayloadBuilder.builder().issueId("x").build();
    }

    static UnresolveReviewThreadPayload unresolveReviewThreadPayload() {
        return UnresolveReviewThreadPayloadBuilder.builder().threadId("x").build();
    }

    static UpdateBranchProtectionRulePayload updateBranchProtectionRulePayload() {
        return UpdateBranchProtectionRulePayloadBuilder.builder()
                .branchProtectionRuleId("x")
                .build();
    }

    static UpdateCheckRunPayload updateCheckRunPayload() {
        return UpdateCheckRunPayloadBuilder.builder()
                .checkRunId("x")
                .repositoryId("x")
                .build();
    }

    static UpdateCheckSuitePreferencesPayload updateCheckSuitePreferencesPayload() {
        return UpdateCheckSuitePreferencesPayloadBuilder.builder()
                .autoTriggerPreferences(List.of(CheckSuiteAutoTriggerPreferenceBuilder.builder()
                        .appId("x")
                        .setting(true)
                        .build()))
                .repositoryId("x")
                .build();
    }

    static UpdateDiscussionCommentPayload updateDiscussionCommentPayload() {
        return UpdateDiscussionCommentPayloadBuilder.builder()
                .body("x")
                .commentId("x")
                .build();
    }

    static UpdateDiscussionPayload updateDiscussionPayload() {
        return UpdateDiscussionPayloadBuilder.builder().discussionId("x").build();
    }

    static UpdateEnterpriseAdministratorRolePayload updateEnterpriseAdministratorRolePayload() {
        return UpdateEnterpriseAdministratorRolePayloadBuilder.builder()
                .enterpriseId("x")
                .login("x")
                .role(EnterpriseAdministratorRole.BILLING_MANAGER)
                .build();
    }

    static UpdateEnterpriseAllowPrivateRepositoryForkingSettingPayload
            updateEnterpriseAllowPrivateRepositoryForkingSettingPayload() {
        return UpdateEnterpriseAllowPrivateRepositoryForkingSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseCopilotCodeReviewPolicyPayload updateEnterpriseCopilotCodeReviewPolicyPayload() {
        return UpdateEnterpriseCopilotCodeReviewPolicyPayloadBuilder.builder()
                .enterpriseId("x")
                .policyState(EnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS)
                .build();
    }

    static UpdateEnterpriseDefaultRepositoryPermissionSettingPayload
            updateEnterpriseDefaultRepositoryPermissionSettingPayload() {
        return UpdateEnterpriseDefaultRepositoryPermissionSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseDefaultRepositoryPermissionSettingValue.ADMIN)
                .build();
    }

    static UpdateEnterpriseDeployKeySettingPayload updateEnterpriseDeployKeySettingPayload() {
        return UpdateEnterpriseDeployKeySettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayload
            updateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayload() {
        return UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanCreateRepositoriesSettingPayload
            updateEnterpriseMembersCanCreateRepositoriesSettingPayload() {
        return UpdateEnterpriseMembersCanCreateRepositoriesSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .build();
    }

    static UpdateEnterpriseMembersCanDeleteIssuesSettingPayload updateEnterpriseMembersCanDeleteIssuesSettingPayload() {
        return UpdateEnterpriseMembersCanDeleteIssuesSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanDeleteRepositoriesSettingPayload
            updateEnterpriseMembersCanDeleteRepositoriesSettingPayload() {
        return UpdateEnterpriseMembersCanDeleteRepositoriesSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayload
            updateEnterpriseMembersCanInviteCollaboratorsSettingPayload() {
        return UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanMakePurchasesSettingPayload
            updateEnterpriseMembersCanMakePurchasesSettingPayload() {
        return UpdateEnterpriseMembersCanMakePurchasesSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseMembersCanMakePurchasesSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload
            updateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload() {
        return UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseMembersCanViewDependencyInsightsSettingPayload
            updateEnterpriseMembersCanViewDependencyInsightsSettingPayload() {
        return UpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseOrganizationProjectsSettingPayload updateEnterpriseOrganizationProjectsSettingPayload() {
        return UpdateEnterpriseOrganizationProjectsSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseOwnerOrganizationRolePayload updateEnterpriseOwnerOrganizationRolePayload() {
        return UpdateEnterpriseOwnerOrganizationRolePayloadBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .organizationRole(RoleInOrganization.DIRECT_MEMBER)
                .build();
    }

    static UpdateEnterpriseProfilePayload updateEnterpriseProfilePayload() {
        return UpdateEnterpriseProfilePayloadBuilder.builder().enterpriseId("x").build();
    }

    static UpdateEnterpriseRepositoryProjectsSettingPayload updateEnterpriseRepositoryProjectsSettingPayload() {
        return UpdateEnterpriseRepositoryProjectsSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                .build();
    }

    static UpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayload
            updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayload() {
        return UpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseDisallowedMethodsSettingValue.INSECURE)
                .build();
    }

    static UpdateEnterpriseTwoFactorAuthenticationRequiredSettingPayload
            updateEnterpriseTwoFactorAuthenticationRequiredSettingPayload() {
        return UpdateEnterpriseTwoFactorAuthenticationRequiredSettingPayloadBuilder.builder()
                .enterpriseId("x")
                .settingValue(EnterpriseEnabledSettingValue.ENABLED)
                .build();
    }

    static UpdateEnvironmentPayload updateEnvironmentPayload() {
        return UpdateEnvironmentPayloadBuilder.builder().environmentId("x").build();
    }

    static UpdateIpAllowListEnabledSettingPayload updateIpAllowListEnabledSettingPayload() {
        return UpdateIpAllowListEnabledSettingPayloadBuilder.builder()
                .ownerId("x")
                .settingValue(IpAllowListEnabledSettingValue.DISABLED)
                .build();
    }

    static UpdateIpAllowListEntryPayload updateIpAllowListEntryPayload() {
        return UpdateIpAllowListEntryPayloadBuilder.builder()
                .allowListValue("x")
                .ipAllowListEntryId("x")
                .isActive(true)
                .build();
    }

    static UpdateIpAllowListForInstalledAppsEnabledSettingPayload
            updateIpAllowListForInstalledAppsEnabledSettingPayload() {
        return UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder()
                .ownerId("x")
                .settingValue(IpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                .build();
    }

    static UpdateIpAllowListUserLevelEnforcementEnabledSettingPayload
            updateIpAllowListUserLevelEnforcementEnabledSettingPayload() {
        return UpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadBuilder.builder()
                .ownerId("x")
                .settingValue(IpAllowListUserLevelEnforcementEnabledSettingValue.DISABLED)
                .build();
    }

    static UpdateIssueCommentPayload updateIssueCommentPayload() {
        return UpdateIssueCommentPayloadBuilder.builder().body("x").id("x").build();
    }

    static UpdateIssueFieldPayload updateIssueFieldPayload() {
        return UpdateIssueFieldPayloadBuilder.builder().id("x").build();
    }

    static UpdateIssueFieldValuePayload updateIssueFieldValuePayload() {
        return UpdateIssueFieldValuePayloadBuilder.builder()
                .issueField(IssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();
    }

    static UpdateIssueIssueTypePayload updateIssueIssueTypePayload() {
        return UpdateIssueIssueTypePayloadBuilder.builder().issueId("x").build();
    }

    static UpdateIssuePayload updateIssuePayload() {
        return UpdateIssuePayloadBuilder.builder().id("x").build();
    }

    static UpdateIssueTypePayload updateIssueTypePayload() {
        return UpdateIssueTypePayloadBuilder.builder().issueTypeId("x").build();
    }

    static UpdateLabelPayload updateLabelPayload() {
        return UpdateLabelPayloadBuilder.builder().id("x").build();
    }

    static UpdateNotificationRestrictionSettingPayload updateNotificationRestrictionSettingPayload() {
        return UpdateNotificationRestrictionSettingPayloadBuilder.builder()
                .ownerId("x")
                .settingValue(NotificationRestrictionSettingValue.DISABLED)
                .build();
    }

    static UpdateOrganizationAllowPrivateRepositoryForkingSettingPayload
            updateOrganizationAllowPrivateRepositoryForkingSettingPayload() {
        return UpdateOrganizationAllowPrivateRepositoryForkingSettingPayloadBuilder.builder()
                .forkingEnabled(true)
                .organizationId("x")
                .build();
    }

    static UpdateOrganizationCopilotCodeReviewPolicyPayload updateOrganizationCopilotCodeReviewPolicyPayload() {
        return UpdateOrganizationCopilotCodeReviewPolicyPayloadBuilder.builder()
                .organizationId("x")
                .state(OrganizationCopilotCodeReviewPolicyState.DISABLED)
                .build();
    }

    static UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayload
            updateOrganizationCopilotCodeReviewRunnerConfigurationPayload() {
        return UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadBuilder.builder()
                .organizationId("x")
                .runnerType(CopilotCodeReviewRunnerType.LABELED)
                .build();
    }

    static UpdateOrganizationCopilotCodeReviewSettingsPayload updateOrganizationCopilotCodeReviewSettingsPayload() {
        return UpdateOrganizationCopilotCodeReviewSettingsPayloadBuilder.builder()
                .organizationId("x")
                .build();
    }

    static UpdateOrganizationWebCommitSignoffSettingPayload updateOrganizationWebCommitSignoffSettingPayload() {
        return UpdateOrganizationWebCommitSignoffSettingPayloadBuilder.builder()
                .organizationId("x")
                .webCommitSignoffRequired(true)
                .build();
    }

    static UpdateParametersInput updateParametersInput() {
        return UpdateParametersInputBuilder.builder()
                .updateAllowsFetchAndMerge(true)
                .build();
    }

    static UpdatePatreonSponsorabilityPayload updatePatreonSponsorabilityPayload() {
        return UpdatePatreonSponsorabilityPayloadBuilder.builder()
                .enablePatreonSponsorships(true)
                .build();
    }

    static UpdateProjectCardPayload updateProjectCardPayload() {
        return UpdateProjectCardPayloadBuilder.builder().projectCardId("x").build();
    }

    static UpdateProjectColumnPayload updateProjectColumnPayload() {
        return UpdateProjectColumnPayloadBuilder.builder()
                .name("x")
                .projectColumnId("x")
                .build();
    }

    static UpdateProjectPayload updateProjectPayload() {
        return UpdateProjectPayloadBuilder.builder().projectId("x").build();
    }

    static UpdateProjectV2CollaboratorsPayload updateProjectV2CollaboratorsPayload() {
        return UpdateProjectV2CollaboratorsPayloadBuilder.builder()
                .collaborators(List.of(ProjectV2CollaboratorBuilder.builder()
                        .role(ProjectV2Roles.ADMIN)
                        .build()))
                .projectId("x")
                .build();
    }

    static UpdateProjectV2DraftIssuePayload updateProjectV2DraftIssuePayload() {
        return UpdateProjectV2DraftIssuePayloadBuilder.builder()
                .draftIssueId("x")
                .build();
    }

    static UpdateProjectV2FieldPayload updateProjectV2FieldPayload() {
        return UpdateProjectV2FieldPayloadBuilder.builder().fieldId("x").build();
    }

    static UpdateProjectV2ItemFieldValuePayload updateProjectV2ItemFieldValuePayload() {
        return UpdateProjectV2ItemFieldValuePayloadBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(ProjectV2FieldValueBuilder.builder().build())
                .build();
    }

    static UpdateProjectV2ItemPositionPayload updateProjectV2ItemPositionPayload() {
        return UpdateProjectV2ItemPositionPayloadBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();
    }

    static UpdateProjectV2Payload updateProjectV2Payload() {
        return UpdateProjectV2PayloadBuilder.builder().projectId("x").build();
    }

    static UpdateProjectV2StatusUpdatePayload updateProjectV2StatusUpdatePayload() {
        return UpdateProjectV2StatusUpdatePayloadBuilder.builder()
                .statusUpdateId("x")
                .build();
    }

    static UpdateProjectV2ViewPayload updateProjectV2ViewPayload() {
        return UpdateProjectV2ViewPayloadBuilder.builder().viewId("x").build();
    }

    static UpdatePullRequestBranchPayload updatePullRequestBranchPayload() {
        return UpdatePullRequestBranchPayloadBuilder.builder()
                .pullRequestId("x")
                .build();
    }

    static UpdatePullRequestPayload updatePullRequestPayload() {
        return UpdatePullRequestPayloadBuilder.builder().pullRequestId("x").build();
    }

    static UpdatePullRequestReviewCommentPayload updatePullRequestReviewCommentPayload() {
        return UpdatePullRequestReviewCommentPayloadBuilder.builder()
                .body("x")
                .pullRequestReviewCommentId("x")
                .build();
    }

    static UpdatePullRequestReviewPayload updatePullRequestReviewPayload() {
        return UpdatePullRequestReviewPayloadBuilder.builder()
                .body("x")
                .pullRequestReviewId("x")
                .build();
    }

    static UpdateRefPayload updateRefPayload() {
        return UpdateRefPayloadBuilder.builder().oid("x").refId("x").build();
    }

    static UpdateRefsPayload updateRefsPayload() {
        return UpdateRefsPayloadBuilder.builder()
                .refUpdates(List.of(
                        RefUpdateBuilder.builder().afterOid("x").name("x").build()))
                .repositoryId("x")
                .build();
    }

    static UpdateRepositoryCopilotCodeReviewSettingsPayload updateRepositoryCopilotCodeReviewSettingsPayload() {
        return UpdateRepositoryCopilotCodeReviewSettingsPayloadBuilder.builder()
                .repositoryId("x")
                .build();
    }

    static UpdateRepositoryCustomPropertyPayload updateRepositoryCustomPropertyPayload() {
        return UpdateRepositoryCustomPropertyPayloadBuilder.builder()
                .repositoryCustomPropertyId("x")
                .build();
    }

    static UpdateRepositoryPayload updateRepositoryPayload() {
        return UpdateRepositoryPayloadBuilder.builder().repositoryId("x").build();
    }

    static UpdateRepositoryRulesetPayload updateRepositoryRulesetPayload() {
        return UpdateRepositoryRulesetPayloadBuilder.builder()
                .repositoryRulesetId("x")
                .build();
    }

    static UpdateRepositoryWebCommitSignoffSettingPayload updateRepositoryWebCommitSignoffSettingPayload() {
        return UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder()
                .repositoryId("x")
                .webCommitSignoffRequired(true)
                .build();
    }

    static UpdateSponsorshipPreferencesPayload updateSponsorshipPreferencesPayload() {
        return UpdateSponsorshipPreferencesPayloadBuilder.builder().build();
    }

    static UpdateSubscriptionPayload updateSubscriptionPayload() {
        return UpdateSubscriptionPayloadBuilder.builder()
                .state(SubscriptionState.IGNORED)
                .subscribableId("x")
                .build();
    }

    static UpdateTeamReviewAssignmentPayload updateTeamReviewAssignmentPayload() {
        return UpdateTeamReviewAssignmentPayloadBuilder.builder()
                .enabled(true)
                .id("x")
                .build();
    }

    static UpdateTeamsRepositoryPayload updateTeamsRepositoryPayload() {
        return UpdateTeamsRepositoryPayloadBuilder.builder()
                .permission(RepositoryPermission.ADMIN)
                .repositoryId("x")
                .teamIds(List.of("x"))
                .build();
    }

    static UpdateTopicsPayload updateTopicsPayload() {
        return UpdateTopicsPayloadBuilder.builder()
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();
    }

    static UpdateUserListPayload updateUserListPayload() {
        return UpdateUserListPayloadBuilder.builder().listId("x").build();
    }

    static UpdateUserListsForItemPayload updateUserListsForItemPayload() {
        return UpdateUserListsForItemPayloadBuilder.builder()
                .itemId("x")
                .listIds(List.of("x"))
                .build();
    }

    static UserAnyPinnableItemsFilter userAnyPinnableItemsFilter() {
        return UserAnyPinnableItemsFilterBuilder.builder().build();
    }

    static UserAvatarUrlFilter userAvatarUrlFilter() {
        return UserAvatarUrlFilterBuilder.builder().build();
    }

    static UserContributionsCollectionFilter userContributionsCollectionFilter() {
        return UserContributionsCollectionFilterBuilder.builder().build();
    }

    static UserEnterprisesFilter userEnterprisesFilter() {
        return UserEnterprisesFilterBuilder.builder().build();
    }

    static UserGistsFilter userGistsFilter() {
        return UserGistsFilterBuilder.builder().build();
    }

    static UserHovercardFilter userHovercardFilter() {
        return UserHovercardFilterBuilder.builder().build();
    }

    static UserIssueCommentsFilter userIssueCommentsFilter() {
        return UserIssueCommentsFilterBuilder.builder().build();
    }

    static UserIssueFieldsFilter userIssueFieldsFilter() {
        return UserIssueFieldsFilterBuilder.builder().build();
    }

    static UserIssueTypesFilter userIssueTypesFilter() {
        return UserIssueTypesFilterBuilder.builder().build();
    }

    static UserIssuesFilter userIssuesFilter() {
        return UserIssuesFilterBuilder.builder().build();
    }

    static UserLifetimeReceivedSponsorshipValuesFilter userLifetimeReceivedSponsorshipValuesFilter() {
        return UserLifetimeReceivedSponsorshipValuesFilterBuilder.builder().build();
    }

    static UserOrganizationsFilter userOrganizationsFilter() {
        return UserOrganizationsFilterBuilder.builder().build();
    }

    static UserPackagesFilter userPackagesFilter() {
        return UserPackagesFilterBuilder.builder().build();
    }

    static UserPinnableItemsFilter userPinnableItemsFilter() {
        return UserPinnableItemsFilterBuilder.builder().build();
    }

    static UserPinnedIssueFieldsFilter userPinnedIssueFieldsFilter() {
        return UserPinnedIssueFieldsFilterBuilder.builder().build();
    }

    static UserPinnedItemsFilter userPinnedItemsFilter() {
        return UserPinnedItemsFilterBuilder.builder().build();
    }

    static UserProjectsFilter userProjectsFilter() {
        return UserProjectsFilterBuilder.builder().build();
    }

    static UserProjectsV2Filter userProjectsV2Filter() {
        return UserProjectsV2FilterBuilder.builder().build();
    }

    static UserPullRequestsFilter userPullRequestsFilter() {
        return UserPullRequestsFilterBuilder.builder().build();
    }

    static UserRepositoriesContributedToFilter userRepositoriesContributedToFilter() {
        return UserRepositoriesContributedToFilterBuilder.builder().build();
    }

    static UserRepositoriesFilter userRepositoriesFilter() {
        return UserRepositoriesFilterBuilder.builder().build();
    }

    static UserRepositoryDiscussionCommentsFilter userRepositoryDiscussionCommentsFilter() {
        return UserRepositoryDiscussionCommentsFilterBuilder.builder().build();
    }

    static UserRepositoryDiscussionsFilter userRepositoryDiscussionsFilter() {
        return UserRepositoryDiscussionsFilterBuilder.builder().build();
    }

    static UserRepositoryFilter userRepositoryFilter() {
        return UserRepositoryFilterBuilder.builder().build();
    }

    static UserSavedRepliesFilter userSavedRepliesFilter() {
        return UserSavedRepliesFilterBuilder.builder().build();
    }

    static UserSponsoringFilter userSponsoringFilter() {
        return UserSponsoringFilterBuilder.builder().build();
    }

    static UserSponsorsActivitiesFilter userSponsorsActivitiesFilter() {
        return UserSponsorsActivitiesFilterBuilder.builder().build();
    }

    static UserSponsorsFilter userSponsorsFilter() {
        return UserSponsorsFilterBuilder.builder().build();
    }

    static UserSponsorshipForViewerAsSponsorFilter userSponsorshipForViewerAsSponsorFilter() {
        return UserSponsorshipForViewerAsSponsorFilterBuilder.builder().build();
    }

    static UserSponsorshipForViewerAsSponsorableFilter userSponsorshipForViewerAsSponsorableFilter() {
        return UserSponsorshipForViewerAsSponsorableFilterBuilder.builder().build();
    }

    static UserSponsorshipNewslettersFilter userSponsorshipNewslettersFilter() {
        return UserSponsorshipNewslettersFilterBuilder.builder().build();
    }

    static UserSponsorshipsAsMaintainerFilter userSponsorshipsAsMaintainerFilter() {
        return UserSponsorshipsAsMaintainerFilterBuilder.builder().build();
    }

    static UserSponsorshipsAsSponsorFilter userSponsorshipsAsSponsorFilter() {
        return UserSponsorshipsAsSponsorFilterBuilder.builder().build();
    }

    static UserStarredRepositoriesFilter userStarredRepositoriesFilter() {
        return UserStarredRepositoriesFilterBuilder.builder().build();
    }

    static UserStatusOrder userStatusOrder() {
        return UserStatusOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(UserStatusOrderField.UPDATED_AT)
                .build();
    }

    static UserTopRepositoriesFilter userTopRepositoriesFilter() {
        return UserTopRepositoriesFilterBuilder.builder().build();
    }

    static UserTotalSponsorshipAmountAsSponsorInCentsFilter userTotalSponsorshipAmountAsSponsorInCentsFilter() {
        return UserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder().build();
    }

    static UserWatchingFilter userWatchingFilter() {
        return UserWatchingFilterBuilder.builder().build();
    }

    static VerifiableDomainOrder verifiableDomainOrder() {
        return VerifiableDomainOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(VerifiableDomainOrderField.CREATED_AT)
                .build();
    }

    static VerifyVerifiableDomainPayload verifyVerifiableDomainPayload() {
        return VerifyVerifiableDomainPayloadBuilder.builder().id("x").build();
    }

    static WorkflowFileReferenceInput workflowFileReferenceInput() {
        return WorkflowFileReferenceInputBuilder.builder()
                .path("x")
                .repositoryId(1)
                .build();
    }

    static WorkflowRunOrder workflowRunOrder() {
        return WorkflowRunOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(WorkflowRunOrderField.CREATED_AT)
                .build();
    }

    static WorkflowRunsFilter workflowRunsFilter() {
        return WorkflowRunsFilterBuilder.builder().build();
    }

    static WorkflowsParametersInput workflowsParametersInput() {
        return WorkflowsParametersInputBuilder.builder()
                .workflows(List.of(WorkflowFileReferenceInputBuilder.builder()
                        .path("x")
                        .repositoryId(1)
                        .build()))
                .build();
    }
}
