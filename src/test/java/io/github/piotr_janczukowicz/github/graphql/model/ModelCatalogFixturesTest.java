package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@SuppressWarnings("PMD.NcssCount")
@UnitTest
class ModelCatalogFixturesTest {

    @Test
    void abortQueuedMigrationsPayload_shouldEqualItsBuilderCopy() {
        final AbortQueuedMigrationsPayload fixture = ModelCatalogFixtures.abortQueuedMigrationsPayload();

        assertThat(AbortQueuedMigrationsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void abortRepositoryMigrationPayload_shouldEqualItsBuilderCopy() {
        final AbortRepositoryMigrationPayload fixture = ModelCatalogFixtures.abortRepositoryMigrationPayload();

        assertThat(AbortRepositoryMigrationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void acceptEnterpriseAdministratorInvitationPayload_shouldEqualItsBuilderCopy() {
        final AcceptEnterpriseAdministratorInvitationPayload fixture =
                ModelCatalogFixtures.acceptEnterpriseAdministratorInvitationPayload();

        assertThat(AcceptEnterpriseAdministratorInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void acceptEnterpriseMemberInvitationPayload_shouldEqualItsBuilderCopy() {
        final AcceptEnterpriseMemberInvitationPayload fixture =
                ModelCatalogFixtures.acceptEnterpriseMemberInvitationPayload();

        assertThat(AcceptEnterpriseMemberInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void acceptTopicSuggestionPayload_shouldEqualItsBuilderCopy() {
        final AcceptTopicSuggestionPayload fixture = ModelCatalogFixtures.acceptTopicSuggestionPayload();

        assertThat(AcceptTopicSuggestionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void accessUserNamespaceRepositoryPayload_shouldEqualItsBuilderCopy() {
        final AccessUserNamespaceRepositoryPayload fixture =
                ModelCatalogFixtures.accessUserNamespaceRepositoryPayload();

        assertThat(AccessUserNamespaceRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actorAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final ActorAvatarUrlFilter fixture = ModelCatalogFixtures.actorAvatarUrlFilter();

        assertThat(ActorAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addAssigneesToAssignablePayload_shouldEqualItsBuilderCopy() {
        final AddAssigneesToAssignablePayload fixture = ModelCatalogFixtures.addAssigneesToAssignablePayload();

        assertThat(AddAssigneesToAssignablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addBlockedByPayload_shouldEqualItsBuilderCopy() {
        final AddBlockedByPayload fixture = ModelCatalogFixtures.addBlockedByPayload();

        assertThat(AddBlockedByPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addCloseIssueReferencesPayload_shouldEqualItsBuilderCopy() {
        final AddCloseIssueReferencesPayload fixture = ModelCatalogFixtures.addCloseIssueReferencesPayload();

        assertThat(AddCloseIssueReferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addCommentPayload_shouldEqualItsBuilderCopy() {
        final AddCommentPayload fixture = ModelCatalogFixtures.addCommentPayload();

        assertThat(AddCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addDiscussionCommentPayload_shouldEqualItsBuilderCopy() {
        final AddDiscussionCommentPayload fixture = ModelCatalogFixtures.addDiscussionCommentPayload();

        assertThat(AddDiscussionCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addDiscussionPollVotePayload_shouldEqualItsBuilderCopy() {
        final AddDiscussionPollVotePayload fixture = ModelCatalogFixtures.addDiscussionPollVotePayload();

        assertThat(AddDiscussionPollVotePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addEnterpriseOrganizationMemberPayload_shouldEqualItsBuilderCopy() {
        final AddEnterpriseOrganizationMemberPayload fixture =
                ModelCatalogFixtures.addEnterpriseOrganizationMemberPayload();

        assertThat(AddEnterpriseOrganizationMemberPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addEnterpriseSupportEntitlementPayload_shouldEqualItsBuilderCopy() {
        final AddEnterpriseSupportEntitlementPayload fixture =
                ModelCatalogFixtures.addEnterpriseSupportEntitlementPayload();

        assertThat(AddEnterpriseSupportEntitlementPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addLabelsToLabelablePayload_shouldEqualItsBuilderCopy() {
        final AddLabelsToLabelablePayload fixture = ModelCatalogFixtures.addLabelsToLabelablePayload();

        assertThat(AddLabelsToLabelablePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addProjectCardPayload_shouldEqualItsBuilderCopy() {
        final AddProjectCardPayload fixture = ModelCatalogFixtures.addProjectCardPayload();

        assertThat(AddProjectCardPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addProjectColumnPayload_shouldEqualItsBuilderCopy() {
        final AddProjectColumnPayload fixture = ModelCatalogFixtures.addProjectColumnPayload();

        assertThat(AddProjectColumnPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addProjectV2DraftIssuePayload_shouldEqualItsBuilderCopy() {
        final AddProjectV2DraftIssuePayload fixture = ModelCatalogFixtures.addProjectV2DraftIssuePayload();

        assertThat(AddProjectV2DraftIssuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addProjectV2ItemByIdPayload_shouldEqualItsBuilderCopy() {
        final AddProjectV2ItemByIdPayload fixture = ModelCatalogFixtures.addProjectV2ItemByIdPayload();

        assertThat(AddProjectV2ItemByIdPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addPullRequestCreationCapBypassUsersPayload_shouldEqualItsBuilderCopy() {
        final AddPullRequestCreationCapBypassUsersPayload fixture =
                ModelCatalogFixtures.addPullRequestCreationCapBypassUsersPayload();

        assertThat(AddPullRequestCreationCapBypassUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addPullRequestReviewCommentPayload_shouldEqualItsBuilderCopy() {
        final AddPullRequestReviewCommentPayload fixture = ModelCatalogFixtures.addPullRequestReviewCommentPayload();

        assertThat(AddPullRequestReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addPullRequestReviewPayload_shouldEqualItsBuilderCopy() {
        final AddPullRequestReviewPayload fixture = ModelCatalogFixtures.addPullRequestReviewPayload();

        assertThat(AddPullRequestReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addPullRequestReviewThreadPayload_shouldEqualItsBuilderCopy() {
        final AddPullRequestReviewThreadPayload fixture = ModelCatalogFixtures.addPullRequestReviewThreadPayload();

        assertThat(AddPullRequestReviewThreadPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addPullRequestReviewThreadReplyPayload_shouldEqualItsBuilderCopy() {
        final AddPullRequestReviewThreadReplyPayload fixture =
                ModelCatalogFixtures.addPullRequestReviewThreadReplyPayload();

        assertThat(AddPullRequestReviewThreadReplyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addReactionPayload_shouldEqualItsBuilderCopy() {
        final AddReactionPayload fixture = ModelCatalogFixtures.addReactionPayload();

        assertThat(AddReactionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addRelatesToPayload_shouldEqualItsBuilderCopy() {
        final AddRelatesToPayload fixture = ModelCatalogFixtures.addRelatesToPayload();

        assertThat(AddRelatesToPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addStarPayload_shouldEqualItsBuilderCopy() {
        final AddStarPayload fixture = ModelCatalogFixtures.addStarPayload();

        assertThat(AddStarPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addSubIssuePayload_shouldEqualItsBuilderCopy() {
        final AddSubIssuePayload fixture = ModelCatalogFixtures.addSubIssuePayload();

        assertThat(AddSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addUpvotePayload_shouldEqualItsBuilderCopy() {
        final AddUpvotePayload fixture = ModelCatalogFixtures.addUpvotePayload();

        assertThat(AddUpvotePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addVerifiableDomainPayload_shouldEqualItsBuilderCopy() {
        final AddVerifiableDomainPayload fixture = ModelCatalogFixtures.addVerifiableDomainPayload();

        assertThat(AddVerifiableDomainPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void agentAssignmentInput_shouldEqualItsBuilderCopy() {
        final AgentAssignmentInput fixture = ModelCatalogFixtures.agentAssignmentInput();

        assertThat(AgentAssignmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void appIpAllowListEntriesFilter_shouldEqualItsBuilderCopy() {
        final AppIpAllowListEntriesFilter fixture = ModelCatalogFixtures.appIpAllowListEntriesFilter();

        assertThat(AppIpAllowListEntriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void appLogoUrlFilter_shouldEqualItsBuilderCopy() {
        final AppLogoUrlFilter fixture = ModelCatalogFixtures.appLogoUrlFilter();

        assertThat(AppLogoUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void applyPendingIssueSuggestionsPayload_shouldEqualItsBuilderCopy() {
        final ApplyPendingIssueSuggestionsPayload fixture = ModelCatalogFixtures.applyPendingIssueSuggestionsPayload();

        assertThat(ApplyPendingIssueSuggestionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void approveDeploymentsPayload_shouldEqualItsBuilderCopy() {
        final ApproveDeploymentsPayload fixture = ModelCatalogFixtures.approveDeploymentsPayload();

        assertThat(ApproveDeploymentsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void approveVerifiableDomainPayload_shouldEqualItsBuilderCopy() {
        final ApproveVerifiableDomainPayload fixture = ModelCatalogFixtures.approveVerifiableDomainPayload();

        assertThat(ApproveVerifiableDomainPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void archiveProjectV2ItemPayload_shouldEqualItsBuilderCopy() {
        final ArchiveProjectV2ItemPayload fixture = ModelCatalogFixtures.archiveProjectV2ItemPayload();

        assertThat(ArchiveProjectV2ItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void archivePullRequestPayload_shouldEqualItsBuilderCopy() {
        final ArchivePullRequestPayload fixture = ModelCatalogFixtures.archivePullRequestPayload();

        assertThat(ArchivePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void archiveRepositoryPayload_shouldEqualItsBuilderCopy() {
        final ArchiveRepositoryPayload fixture = ModelCatalogFixtures.archiveRepositoryPayload();

        assertThat(ArchiveRepositoryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void assignableSuggestedActorsFilter_shouldEqualItsBuilderCopy() {
        final AssignableSuggestedActorsFilter fixture = ModelCatalogFixtures.assignableSuggestedActorsFilter();

        assertThat(AssignableSuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void assigneeUpdateInput_shouldEqualItsBuilderCopy() {
        final AssigneeUpdateInput fixture = ModelCatalogFixtures.assigneeUpdateInput();

        assertThat(AssigneeUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void auditLogOrder_shouldEqualItsBuilderCopy() {
        final AuditLogOrder fixture = ModelCatalogFixtures.auditLogOrder();

        assertThat(AuditLogOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void botAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final BotAvatarUrlFilter fixture = ModelCatalogFixtures.botAvatarUrlFilter();

        assertThat(BotAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void branchNamePatternParametersInput_shouldEqualItsBuilderCopy() {
        final BranchNamePatternParametersInput fixture = ModelCatalogFixtures.branchNamePatternParametersInput();

        assertThat(BranchNamePatternParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchProtectionRuleMatchingRefsFilter_shouldEqualItsBuilderCopy() {
        final BranchProtectionRuleMatchingRefsFilter fixture =
                ModelCatalogFixtures.branchProtectionRuleMatchingRefsFilter();

        assertThat(BranchProtectionRuleMatchingRefsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkSponsorship_shouldEqualItsBuilderCopy() {
        final BulkSponsorship fixture = ModelCatalogFixtures.bulkSponsorship();

        assertThat(BulkSponsorshipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void cancelEnterpriseAdminInvitationPayload_shouldEqualItsBuilderCopy() {
        final CancelEnterpriseAdminInvitationPayload fixture =
                ModelCatalogFixtures.cancelEnterpriseAdminInvitationPayload();

        assertThat(CancelEnterpriseAdminInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelEnterpriseMemberInvitationPayload_shouldEqualItsBuilderCopy() {
        final CancelEnterpriseMemberInvitationPayload fixture =
                ModelCatalogFixtures.cancelEnterpriseMemberInvitationPayload();

        assertThat(CancelEnterpriseMemberInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelSponsorshipPayload_shouldEqualItsBuilderCopy() {
        final CancelSponsorshipPayload fixture = ModelCatalogFixtures.cancelSponsorshipPayload();

        assertThat(CancelSponsorshipPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void changeUserStatusPayload_shouldEqualItsBuilderCopy() {
        final ChangeUserStatusPayload fixture = ModelCatalogFixtures.changeUserStatusPayload();

        assertThat(ChangeUserStatusPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkAnnotationData_shouldEqualItsBuilderCopy() {
        final CheckAnnotationData fixture = ModelCatalogFixtures.checkAnnotationData();

        assertThat(CheckAnnotationDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkAnnotationRange_shouldEqualItsBuilderCopy() {
        final CheckAnnotationRange fixture = ModelCatalogFixtures.checkAnnotationRange();

        assertThat(CheckAnnotationRangeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunAction_shouldEqualItsBuilderCopy() {
        final CheckRunAction fixture = ModelCatalogFixtures.checkRunAction();

        assertThat(CheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunFilter_shouldEqualItsBuilderCopy() {
        final CheckRunFilter fixture = ModelCatalogFixtures.checkRunFilter();

        assertThat(CheckRunFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunIsRequiredFilter_shouldEqualItsBuilderCopy() {
        final CheckRunIsRequiredFilter fixture = ModelCatalogFixtures.checkRunIsRequiredFilter();

        assertThat(CheckRunIsRequiredFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunOutput_shouldEqualItsBuilderCopy() {
        final CheckRunOutput fixture = ModelCatalogFixtures.checkRunOutput();

        assertThat(CheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunOutputImage_shouldEqualItsBuilderCopy() {
        final CheckRunOutputImage fixture = ModelCatalogFixtures.checkRunOutputImage();

        assertThat(CheckRunOutputImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunStepsFilter_shouldEqualItsBuilderCopy() {
        final CheckRunStepsFilter fixture = ModelCatalogFixtures.checkRunStepsFilter();

        assertThat(CheckRunStepsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuiteAutoTriggerPreference_shouldEqualItsBuilderCopy() {
        final CheckSuiteAutoTriggerPreference fixture = ModelCatalogFixtures.checkSuiteAutoTriggerPreference();

        assertThat(CheckSuiteAutoTriggerPreferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void checkSuiteCheckRunsFilter_shouldEqualItsBuilderCopy() {
        final CheckSuiteCheckRunsFilter fixture = ModelCatalogFixtures.checkSuiteCheckRunsFilter();

        assertThat(CheckSuiteCheckRunsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuiteFilter_shouldEqualItsBuilderCopy() {
        final CheckSuiteFilter fixture = ModelCatalogFixtures.checkSuiteFilter();

        assertThat(CheckSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuiteMatchingPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final CheckSuiteMatchingPullRequestsFilter fixture =
                ModelCatalogFixtures.checkSuiteMatchingPullRequestsFilter();

        assertThat(CheckSuiteMatchingPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void clearLabelsFromLabelablePayload_shouldEqualItsBuilderCopy() {
        final ClearLabelsFromLabelablePayload fixture = ModelCatalogFixtures.clearLabelsFromLabelablePayload();

        assertThat(ClearLabelsFromLabelablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void clearProjectV2ItemFieldValuePayload_shouldEqualItsBuilderCopy() {
        final ClearProjectV2ItemFieldValuePayload fixture = ModelCatalogFixtures.clearProjectV2ItemFieldValuePayload();

        assertThat(ClearProjectV2ItemFieldValuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void cloneProjectPayload_shouldEqualItsBuilderCopy() {
        final CloneProjectPayload fixture = ModelCatalogFixtures.cloneProjectPayload();

        assertThat(CloneProjectPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void cloneTemplateRepositoryPayload_shouldEqualItsBuilderCopy() {
        final CloneTemplateRepositoryPayload fixture = ModelCatalogFixtures.cloneTemplateRepositoryPayload();

        assertThat(CloneTemplateRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void closeDiscussionPayload_shouldEqualItsBuilderCopy() {
        final CloseDiscussionPayload fixture = ModelCatalogFixtures.closeDiscussionPayload();

        assertThat(CloseDiscussionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void closeIssuePayload_shouldEqualItsBuilderCopy() {
        final CloseIssuePayload fixture = ModelCatalogFixtures.closeIssuePayload();

        assertThat(CloseIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void closePullRequestPayload_shouldEqualItsBuilderCopy() {
        final ClosePullRequestPayload fixture = ModelCatalogFixtures.closePullRequestPayload();

        assertThat(ClosePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeCoverageParametersInput_shouldEqualItsBuilderCopy() {
        final CodeCoverageParametersInput fixture = ModelCatalogFixtures.codeCoverageParametersInput();

        assertThat(CodeCoverageParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeQualityParametersInput_shouldEqualItsBuilderCopy() {
        final CodeQualityParametersInput fixture = ModelCatalogFixtures.codeQualityParametersInput();

        assertThat(CodeQualityParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningParametersInput_shouldEqualItsBuilderCopy() {
        final CodeScanningParametersInput fixture = ModelCatalogFixtures.codeScanningParametersInput();

        assertThat(CodeScanningParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningToolInput_shouldEqualItsBuilderCopy() {
        final CodeScanningToolInput fixture = ModelCatalogFixtures.codeScanningToolInput();

        assertThat(CodeScanningToolInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitAssociatedPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final CommitAssociatedPullRequestsFilter fixture = ModelCatalogFixtures.commitAssociatedPullRequestsFilter();

        assertThat(CommitAssociatedPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void commitAuthor_shouldEqualItsBuilderCopy() {
        final CommitAuthor fixture = ModelCatalogFixtures.commitAuthor();

        assertThat(CommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitAuthorEmailPatternParametersInput_shouldEqualItsBuilderCopy() {
        final CommitAuthorEmailPatternParametersInput fixture =
                ModelCatalogFixtures.commitAuthorEmailPatternParametersInput();

        assertThat(CommitAuthorEmailPatternParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void commitCheckSuitesFilter_shouldEqualItsBuilderCopy() {
        final CommitCheckSuitesFilter fixture = ModelCatalogFixtures.commitCheckSuitesFilter();

        assertThat(CommitCheckSuitesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitCommentReactionsFilter_shouldEqualItsBuilderCopy() {
        final CommitCommentReactionsFilter fixture = ModelCatalogFixtures.commitCommentReactionsFilter();

        assertThat(CommitCommentReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitContributionOrder_shouldEqualItsBuilderCopy() {
        final CommitContributionOrder fixture = ModelCatalogFixtures.commitContributionOrder();

        assertThat(CommitContributionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitContributionsByRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final CommitContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.commitContributionsByRepositoryContributionsFilter();

        assertThat(CommitContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void commitDeploymentsFilter_shouldEqualItsBuilderCopy() {
        final CommitDeploymentsFilter fixture = ModelCatalogFixtures.commitDeploymentsFilter();

        assertThat(CommitDeploymentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitHistoryFilter_shouldEqualItsBuilderCopy() {
        final CommitHistoryFilter fixture = ModelCatalogFixtures.commitHistoryFilter();

        assertThat(CommitHistoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitMessage_shouldEqualItsBuilderCopy() {
        final CommitMessage fixture = ModelCatalogFixtures.commitMessage();

        assertThat(CommitMessageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitMessagePatternParametersInput_shouldEqualItsBuilderCopy() {
        final CommitMessagePatternParametersInput fixture = ModelCatalogFixtures.commitMessagePatternParametersInput();

        assertThat(CommitMessagePatternParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void committableBranch_shouldEqualItsBuilderCopy() {
        final CommittableBranch fixture = ModelCatalogFixtures.committableBranch();

        assertThat(CommittableBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void committerEmailPatternParametersInput_shouldEqualItsBuilderCopy() {
        final CommitterEmailPatternParametersInput fixture =
                ModelCatalogFixtures.committerEmailPatternParametersInput();

        assertThat(CommitterEmailPatternParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionOrder_shouldEqualItsBuilderCopy() {
        final ContributionOrder fixture = ModelCatalogFixtures.contributionOrder();

        assertThat(ContributionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionCommitContributionsByRepositoryFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionCommitContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionCommitContributionsByRepositoryFilter();

        assertThat(ContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionIssueContributionsByRepositoryFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionIssueContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionIssueContributionsByRepositoryFilter();

        assertThat(ContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionIssueContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionIssueContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionIssueContributionsFilter();

        assertThat(ContributionsCollectionIssueContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionPullRequestContributionsByRepositoryFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionPullRequestContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestContributionsByRepositoryFilter();

        assertThat(ContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionPullRequestContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionPullRequestContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestContributionsFilter();

        assertThat(ContributionsCollectionPullRequestContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionPullRequestReviewContributionsByRepositoryFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionPullRequestReviewContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestReviewContributionsByRepositoryFilter();

        assertThat(ContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionPullRequestReviewContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionPullRequestReviewContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestReviewContributionsFilter();

        assertThat(ContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionRepositoryContributionsFilter();

        assertThat(ContributionsCollectionRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionTotalIssueContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionTotalIssueContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalIssueContributionsFilter();

        assertThat(ContributionsCollectionTotalIssueContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionTotalPullRequestContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionTotalPullRequestContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalPullRequestContributionsFilter();

        assertThat(ContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionTotalRepositoriesWithContributedIssuesFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionTotalRepositoriesWithContributedIssuesFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoriesWithContributedIssuesFilter();

        assertThat(ContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter();

        assertThat(ContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void contributionsCollectionTotalRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final ContributionsCollectionTotalRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoryContributionsFilter();

        assertThat(ContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void convertProjectCardNoteToIssuePayload_shouldEqualItsBuilderCopy() {
        final ConvertProjectCardNoteToIssuePayload fixture =
                ModelCatalogFixtures.convertProjectCardNoteToIssuePayload();

        assertThat(ConvertProjectCardNoteToIssuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void convertProjectV2DraftIssueItemToIssuePayload_shouldEqualItsBuilderCopy() {
        final ConvertProjectV2DraftIssueItemToIssuePayload fixture =
                ModelCatalogFixtures.convertProjectV2DraftIssueItemToIssuePayload();

        assertThat(ConvertProjectV2DraftIssueItemToIssuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void convertPullRequestToDraftPayload_shouldEqualItsBuilderCopy() {
        final ConvertPullRequestToDraftPayload fixture = ModelCatalogFixtures.convertPullRequestToDraftPayload();

        assertThat(ConvertPullRequestToDraftPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotCodeReviewParametersInput_shouldEqualItsBuilderCopy() {
        final CopilotCodeReviewParametersInput fixture = ModelCatalogFixtures.copilotCodeReviewParametersInput();

        assertThat(CopilotCodeReviewParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copyProjectV2Payload_shouldEqualItsBuilderCopy() {
        final CopyProjectV2Payload fixture = ModelCatalogFixtures.copyProjectV2Payload();

        assertThat(CopyProjectV2PayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createAttributionInvitationPayload_shouldEqualItsBuilderCopy() {
        final CreateAttributionInvitationPayload fixture = ModelCatalogFixtures.createAttributionInvitationPayload();

        assertThat(CreateAttributionInvitationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createBranchProtectionRulePayload_shouldEqualItsBuilderCopy() {
        final CreateBranchProtectionRulePayload fixture = ModelCatalogFixtures.createBranchProtectionRulePayload();

        assertThat(CreateBranchProtectionRulePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCheckRunPayload_shouldEqualItsBuilderCopy() {
        final CreateCheckRunPayload fixture = ModelCatalogFixtures.createCheckRunPayload();

        assertThat(CreateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCheckSuitePayload_shouldEqualItsBuilderCopy() {
        final CreateCheckSuitePayload fixture = ModelCatalogFixtures.createCheckSuitePayload();

        assertThat(CreateCheckSuitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommitOnBranchPayload_shouldEqualItsBuilderCopy() {
        final CreateCommitOnBranchPayload fixture = ModelCatalogFixtures.createCommitOnBranchPayload();

        assertThat(CreateCommitOnBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createDeploymentPayload_shouldEqualItsBuilderCopy() {
        final CreateDeploymentPayload fixture = ModelCatalogFixtures.createDeploymentPayload();

        assertThat(CreateDeploymentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createDeploymentStatusPayload_shouldEqualItsBuilderCopy() {
        final CreateDeploymentStatusPayload fixture = ModelCatalogFixtures.createDeploymentStatusPayload();

        assertThat(CreateDeploymentStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createDiscussionPayload_shouldEqualItsBuilderCopy() {
        final CreateDiscussionPayload fixture = ModelCatalogFixtures.createDiscussionPayload();

        assertThat(CreateDiscussionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createEnterpriseOrganizationPayload_shouldEqualItsBuilderCopy() {
        final CreateEnterpriseOrganizationPayload fixture = ModelCatalogFixtures.createEnterpriseOrganizationPayload();

        assertThat(CreateEnterpriseOrganizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final CreateEnvironmentPayload fixture = ModelCatalogFixtures.createEnvironmentPayload();

        assertThat(CreateEnvironmentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIpAllowListEntryPayload_shouldEqualItsBuilderCopy() {
        final CreateIpAllowListEntryPayload fixture = ModelCatalogFixtures.createIpAllowListEntryPayload();

        assertThat(CreateIpAllowListEntryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final CreateIssueFieldPayload fixture = ModelCatalogFixtures.createIssueFieldPayload();

        assertThat(CreateIssueFieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssueFieldValuePayload_shouldEqualItsBuilderCopy() {
        final CreateIssueFieldValuePayload fixture = ModelCatalogFixtures.createIssueFieldValuePayload();

        assertThat(CreateIssueFieldValuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssuePayload_shouldEqualItsBuilderCopy() {
        final CreateIssuePayload fixture = ModelCatalogFixtures.createIssuePayload();

        assertThat(CreateIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssueTypePayload_shouldEqualItsBuilderCopy() {
        final CreateIssueTypePayload fixture = ModelCatalogFixtures.createIssueTypePayload();

        assertThat(CreateIssueTypePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createLabelPayload_shouldEqualItsBuilderCopy() {
        final CreateLabelPayload fixture = ModelCatalogFixtures.createLabelPayload();

        assertThat(CreateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createLinkedBranchPayload_shouldEqualItsBuilderCopy() {
        final CreateLinkedBranchPayload fixture = ModelCatalogFixtures.createLinkedBranchPayload();

        assertThat(CreateLinkedBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createMigrationSourcePayload_shouldEqualItsBuilderCopy() {
        final CreateMigrationSourcePayload fixture = ModelCatalogFixtures.createMigrationSourcePayload();

        assertThat(CreateMigrationSourcePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createProjectPayload_shouldEqualItsBuilderCopy() {
        final CreateProjectPayload fixture = ModelCatalogFixtures.createProjectPayload();

        assertThat(CreateProjectPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createProjectV2FieldPayload_shouldEqualItsBuilderCopy() {
        final CreateProjectV2FieldPayload fixture = ModelCatalogFixtures.createProjectV2FieldPayload();

        assertThat(CreateProjectV2FieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createProjectV2IssueFieldPayload_shouldEqualItsBuilderCopy() {
        final CreateProjectV2IssueFieldPayload fixture = ModelCatalogFixtures.createProjectV2IssueFieldPayload();

        assertThat(CreateProjectV2IssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createProjectV2Payload_shouldEqualItsBuilderCopy() {
        final CreateProjectV2Payload fixture = ModelCatalogFixtures.createProjectV2Payload();

        assertThat(CreateProjectV2PayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createProjectV2StatusUpdatePayload_shouldEqualItsBuilderCopy() {
        final CreateProjectV2StatusUpdatePayload fixture = ModelCatalogFixtures.createProjectV2StatusUpdatePayload();

        assertThat(CreateProjectV2StatusUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createProjectV2ViewPayload_shouldEqualItsBuilderCopy() {
        final CreateProjectV2ViewPayload fixture = ModelCatalogFixtures.createProjectV2ViewPayload();

        assertThat(CreateProjectV2ViewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPullRequestPayload_shouldEqualItsBuilderCopy() {
        final CreatePullRequestPayload fixture = ModelCatalogFixtures.createPullRequestPayload();

        assertThat(CreatePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createRefPayload_shouldEqualItsBuilderCopy() {
        final CreateRefPayload fixture = ModelCatalogFixtures.createRefPayload();

        assertThat(CreateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createRepositoryCustomPropertyPayload_shouldEqualItsBuilderCopy() {
        final CreateRepositoryCustomPropertyPayload fixture =
                ModelCatalogFixtures.createRepositoryCustomPropertyPayload();

        assertThat(CreateRepositoryCustomPropertyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepositoryPayload_shouldEqualItsBuilderCopy() {
        final CreateRepositoryPayload fixture = ModelCatalogFixtures.createRepositoryPayload();

        assertThat(CreateRepositoryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createRepositoryRulesetPayload_shouldEqualItsBuilderCopy() {
        final CreateRepositoryRulesetPayload fixture = ModelCatalogFixtures.createRepositoryRulesetPayload();

        assertThat(CreateRepositoryRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createSponsorsListingPayload_shouldEqualItsBuilderCopy() {
        final CreateSponsorsListingPayload fixture = ModelCatalogFixtures.createSponsorsListingPayload();

        assertThat(CreateSponsorsListingPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createSponsorsTierPayload_shouldEqualItsBuilderCopy() {
        final CreateSponsorsTierPayload fixture = ModelCatalogFixtures.createSponsorsTierPayload();

        assertThat(CreateSponsorsTierPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createSponsorshipPayload_shouldEqualItsBuilderCopy() {
        final CreateSponsorshipPayload fixture = ModelCatalogFixtures.createSponsorshipPayload();

        assertThat(CreateSponsorshipPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createSponsorshipsPayload_shouldEqualItsBuilderCopy() {
        final CreateSponsorshipsPayload fixture = ModelCatalogFixtures.createSponsorshipsPayload();

        assertThat(CreateSponsorshipsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createUserListPayload_shouldEqualItsBuilderCopy() {
        final CreateUserListPayload fixture = ModelCatalogFixtures.createUserListPayload();

        assertThat(CreateUserListPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void customPropertyValueInput_shouldEqualItsBuilderCopy() {
        final CustomPropertyValueInput fixture = ModelCatalogFixtures.customPropertyValueInput();

        assertThat(CustomPropertyValueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void declineTopicSuggestionPayload_shouldEqualItsBuilderCopy() {
        final DeclineTopicSuggestionPayload fixture = ModelCatalogFixtures.declineTopicSuggestionPayload();

        assertThat(DeclineTopicSuggestionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteBranchProtectionRulePayload_shouldEqualItsBuilderCopy() {
        final DeleteBranchProtectionRulePayload fixture = ModelCatalogFixtures.deleteBranchProtectionRulePayload();

        assertThat(DeleteBranchProtectionRulePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteDeploymentPayload_shouldEqualItsBuilderCopy() {
        final DeleteDeploymentPayload fixture = ModelCatalogFixtures.deleteDeploymentPayload();

        assertThat(DeleteDeploymentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteDiscussionCommentPayload_shouldEqualItsBuilderCopy() {
        final DeleteDiscussionCommentPayload fixture = ModelCatalogFixtures.deleteDiscussionCommentPayload();

        assertThat(DeleteDiscussionCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteDiscussionPayload_shouldEqualItsBuilderCopy() {
        final DeleteDiscussionPayload fixture = ModelCatalogFixtures.deleteDiscussionPayload();

        assertThat(DeleteDiscussionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final DeleteEnvironmentPayload fixture = ModelCatalogFixtures.deleteEnvironmentPayload();

        assertThat(DeleteEnvironmentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteIpAllowListEntryPayload_shouldEqualItsBuilderCopy() {
        final DeleteIpAllowListEntryPayload fixture = ModelCatalogFixtures.deleteIpAllowListEntryPayload();

        assertThat(DeleteIpAllowListEntryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteIssueCommentPayload_shouldEqualItsBuilderCopy() {
        final DeleteIssueCommentPayload fixture = ModelCatalogFixtures.deleteIssueCommentPayload();

        assertThat(DeleteIssueCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final DeleteIssueFieldPayload fixture = ModelCatalogFixtures.deleteIssueFieldPayload();

        assertThat(DeleteIssueFieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteIssueFieldValuePayload_shouldEqualItsBuilderCopy() {
        final DeleteIssueFieldValuePayload fixture = ModelCatalogFixtures.deleteIssueFieldValuePayload();

        assertThat(DeleteIssueFieldValuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteIssuePayload_shouldEqualItsBuilderCopy() {
        final DeleteIssuePayload fixture = ModelCatalogFixtures.deleteIssuePayload();

        assertThat(DeleteIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteIssueTypePayload_shouldEqualItsBuilderCopy() {
        final DeleteIssueTypePayload fixture = ModelCatalogFixtures.deleteIssueTypePayload();

        assertThat(DeleteIssueTypePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteLabelPayload_shouldEqualItsBuilderCopy() {
        final DeleteLabelPayload fixture = ModelCatalogFixtures.deleteLabelPayload();

        assertThat(DeleteLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteLinkedBranchPayload_shouldEqualItsBuilderCopy() {
        final DeleteLinkedBranchPayload fixture = ModelCatalogFixtures.deleteLinkedBranchPayload();

        assertThat(DeleteLinkedBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deletePackageVersionPayload_shouldEqualItsBuilderCopy() {
        final DeletePackageVersionPayload fixture = ModelCatalogFixtures.deletePackageVersionPayload();

        assertThat(DeletePackageVersionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectCardPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectCardPayload fixture = ModelCatalogFixtures.deleteProjectCardPayload();

        assertThat(DeleteProjectCardPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectColumnPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectColumnPayload fixture = ModelCatalogFixtures.deleteProjectColumnPayload();

        assertThat(DeleteProjectColumnPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectPayload fixture = ModelCatalogFixtures.deleteProjectPayload();

        assertThat(DeleteProjectPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2FieldPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2FieldPayload fixture = ModelCatalogFixtures.deleteProjectV2FieldPayload();

        assertThat(DeleteProjectV2FieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2ItemPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2ItemPayload fixture = ModelCatalogFixtures.deleteProjectV2ItemPayload();

        assertThat(DeleteProjectV2ItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2Payload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2Payload fixture = ModelCatalogFixtures.deleteProjectV2Payload();

        assertThat(DeleteProjectV2PayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2StatusUpdatePayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2StatusUpdatePayload fixture = ModelCatalogFixtures.deleteProjectV2StatusUpdatePayload();

        assertThat(DeleteProjectV2StatusUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2ViewPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2ViewPayload fixture = ModelCatalogFixtures.deleteProjectV2ViewPayload();

        assertThat(DeleteProjectV2ViewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteProjectV2WorkflowPayload_shouldEqualItsBuilderCopy() {
        final DeleteProjectV2WorkflowPayload fixture = ModelCatalogFixtures.deleteProjectV2WorkflowPayload();

        assertThat(DeleteProjectV2WorkflowPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deletePullRequestReviewCommentPayload_shouldEqualItsBuilderCopy() {
        final DeletePullRequestReviewCommentPayload fixture =
                ModelCatalogFixtures.deletePullRequestReviewCommentPayload();

        assertThat(DeletePullRequestReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deletePullRequestReviewPayload_shouldEqualItsBuilderCopy() {
        final DeletePullRequestReviewPayload fixture = ModelCatalogFixtures.deletePullRequestReviewPayload();

        assertThat(DeletePullRequestReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteRefPayload_shouldEqualItsBuilderCopy() {
        final DeleteRefPayload fixture = ModelCatalogFixtures.deleteRefPayload();

        assertThat(DeleteRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteRepositoryCustomPropertyPayload_shouldEqualItsBuilderCopy() {
        final DeleteRepositoryCustomPropertyPayload fixture =
                ModelCatalogFixtures.deleteRepositoryCustomPropertyPayload();

        assertThat(DeleteRepositoryCustomPropertyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteRepositoryRulesetPayload_shouldEqualItsBuilderCopy() {
        final DeleteRepositoryRulesetPayload fixture = ModelCatalogFixtures.deleteRepositoryRulesetPayload();

        assertThat(DeleteRepositoryRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteUserListPayload_shouldEqualItsBuilderCopy() {
        final DeleteUserListPayload fixture = ModelCatalogFixtures.deleteUserListPayload();

        assertThat(DeleteUserListPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteVerifiableDomainPayload_shouldEqualItsBuilderCopy() {
        final DeleteVerifiableDomainPayload fixture = ModelCatalogFixtures.deleteVerifiableDomainPayload();

        assertThat(DeleteVerifiableDomainPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentOrder_shouldEqualItsBuilderCopy() {
        final DeploymentOrder fixture = ModelCatalogFixtures.deploymentOrder();

        assertThat(DeploymentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dequeuePullRequestPayload_shouldEqualItsBuilderCopy() {
        final DequeuePullRequestPayload fixture = ModelCatalogFixtures.dequeuePullRequestPayload();

        assertThat(DequeuePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void disablePullRequestAutoMergePayload_shouldEqualItsBuilderCopy() {
        final DisablePullRequestAutoMergePayload fixture = ModelCatalogFixtures.disablePullRequestAutoMergePayload();

        assertThat(DisablePullRequestAutoMergePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void discussionCommentReactionsFilter_shouldEqualItsBuilderCopy() {
        final DiscussionCommentReactionsFilter fixture = ModelCatalogFixtures.discussionCommentReactionsFilter();

        assertThat(DiscussionCommentReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void discussionLabelsFilter_shouldEqualItsBuilderCopy() {
        final DiscussionLabelsFilter fixture = ModelCatalogFixtures.discussionLabelsFilter();

        assertThat(DiscussionLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionOrder_shouldEqualItsBuilderCopy() {
        final DiscussionOrder fixture = ModelCatalogFixtures.discussionOrder();

        assertThat(DiscussionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionPollOptionOrder_shouldEqualItsBuilderCopy() {
        final DiscussionPollOptionOrder fixture = ModelCatalogFixtures.discussionPollOptionOrder();

        assertThat(DiscussionPollOptionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionPollOptionsFilter_shouldEqualItsBuilderCopy() {
        final DiscussionPollOptionsFilter fixture = ModelCatalogFixtures.discussionPollOptionsFilter();

        assertThat(DiscussionPollOptionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionReactionsFilter_shouldEqualItsBuilderCopy() {
        final DiscussionReactionsFilter fixture = ModelCatalogFixtures.discussionReactionsFilter();

        assertThat(DiscussionReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dismissPullRequestReviewPayload_shouldEqualItsBuilderCopy() {
        final DismissPullRequestReviewPayload fixture = ModelCatalogFixtures.dismissPullRequestReviewPayload();

        assertThat(DismissPullRequestReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dismissRepositoryVulnerabilityAlertPayload_shouldEqualItsBuilderCopy() {
        final DismissRepositoryVulnerabilityAlertPayload fixture =
                ModelCatalogFixtures.dismissRepositoryVulnerabilityAlertPayload();

        assertThat(DismissRepositoryVulnerabilityAlertPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void dismissalRestrictionInput_shouldEqualItsBuilderCopy() {
        final DismissalRestrictionInput fixture = ModelCatalogFixtures.dismissalRestrictionInput();

        assertThat(DismissalRestrictionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void draftPullRequestReviewComment_shouldEqualItsBuilderCopy() {
        final DraftPullRequestReviewComment fixture = ModelCatalogFixtures.draftPullRequestReviewComment();

        assertThat(DraftPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void draftPullRequestReviewThread_shouldEqualItsBuilderCopy() {
        final DraftPullRequestReviewThread fixture = ModelCatalogFixtures.draftPullRequestReviewThread();

        assertThat(DraftPullRequestReviewThreadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enablePullRequestAutoMergePayload_shouldEqualItsBuilderCopy() {
        final EnablePullRequestAutoMergePayload fixture = ModelCatalogFixtures.enablePullRequestAutoMergePayload();

        assertThat(EnablePullRequestAutoMergePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enqueuePullRequestPayload_shouldEqualItsBuilderCopy() {
        final EnqueuePullRequestPayload fixture = ModelCatalogFixtures.enqueuePullRequestPayload();

        assertThat(EnqueuePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseAdministratorInvitationOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseAdministratorInvitationOrder fixture =
                ModelCatalogFixtures.enterpriseAdministratorInvitationOrder();

        assertThat(EnterpriseAdministratorInvitationOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseAvatarUrlFilter fixture = ModelCatalogFixtures.enterpriseAvatarUrlFilter();

        assertThat(EnterpriseAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseEnterpriseTeamsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseEnterpriseTeamsFilter fixture = ModelCatalogFixtures.enterpriseEnterpriseTeamsFilter();

        assertThat(EnterpriseEnterpriseTeamsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseIdentityProviderExternalIdentitiesFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseIdentityProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.enterpriseIdentityProviderExternalIdentitiesFilter();

        assertThat(EnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseInnersourceVulnerabilitiesFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseInnersourceVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.enterpriseInnersourceVulnerabilitiesFilter();

        assertThat(EnterpriseInnersourceVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseMemberInvitationOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseMemberInvitationOrder fixture = ModelCatalogFixtures.enterpriseMemberInvitationOrder();

        assertThat(EnterpriseMemberInvitationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseMemberOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseMemberOrder fixture = ModelCatalogFixtures.enterpriseMemberOrder();

        assertThat(EnterpriseMemberOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseMembersFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseMembersFilter fixture = ModelCatalogFixtures.enterpriseMembersFilter();

        assertThat(EnterpriseMembersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseOrder fixture = ModelCatalogFixtures.enterpriseOrder();

        assertThat(EnterpriseOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOrganizationsFilter fixture = ModelCatalogFixtures.enterpriseOrganizationsFilter();

        assertThat(EnterpriseOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoAdminsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoAdminsFilter fixture = ModelCatalogFixtures.enterpriseOwnerInfoAdminsFilter();

        assertThat(EnterpriseOwnerInfoAdminsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoDomainsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoDomainsFilter fixture = ModelCatalogFixtures.enterpriseOwnerInfoDomainsFilter();

        assertThat(EnterpriseOwnerInfoDomainsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoEnterpriseServerInstallationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoEnterpriseServerInstallationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoEnterpriseServerInstallationsFilter();

        assertThat(EnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoFailedInvitationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoFailedInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoFailedInvitationsFilter();

        assertThat(EnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoIpAllowListEntriesFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoIpAllowListEntriesFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoIpAllowListEntriesFilter();

        assertThat(EnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter fixture =
                ModelCatalogFixtures
                        .enterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoOutsideCollaboratorsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoOutsideCollaboratorsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoOutsideCollaboratorsFilter();

        assertThat(EnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoPendingAdminInvitationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoPendingAdminInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingAdminInvitationsFilter();

        assertThat(EnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoPendingCollaboratorInvitationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoPendingCollaboratorInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingCollaboratorInvitationsFilter();

        assertThat(EnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoPendingMemberInvitationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoPendingMemberInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingMemberInvitationsFilter();

        assertThat(EnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter();

        assertThat(EnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoSupportEntitlementsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoSupportEntitlementsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoSupportEntitlementsFilter();

        assertThat(EnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter();

        assertThat(EnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerInstallationOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseServerInstallationOrder fixture = ModelCatalogFixtures.enterpriseServerInstallationOrder();

        assertThat(EnterpriseServerInstallationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerInstallationUserAccountsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseServerInstallationUserAccountsFilter fixture =
                ModelCatalogFixtures.enterpriseServerInstallationUserAccountsFilter();

        assertThat(EnterpriseServerInstallationUserAccountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerInstallationUserAccountsUploadsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseServerInstallationUserAccountsUploadsFilter fixture =
                ModelCatalogFixtures.enterpriseServerInstallationUserAccountsUploadsFilter();

        assertThat(EnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerUserAccountEmailOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseServerUserAccountEmailOrder fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountEmailOrder();

        assertThat(EnterpriseServerUserAccountEmailOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerUserAccountEmailsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseServerUserAccountEmailsFilter fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountEmailsFilter();

        assertThat(EnterpriseServerUserAccountEmailsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerUserAccountOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseServerUserAccountOrder fixture = ModelCatalogFixtures.enterpriseServerUserAccountOrder();

        assertThat(EnterpriseServerUserAccountOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseServerUserAccountsUploadOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseServerUserAccountsUploadOrder fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountsUploadOrder();

        assertThat(EnterpriseServerUserAccountsUploadOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamAssignedOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseTeamAssignedOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseTeamAssignedOrganizationsFilter();

        assertThat(EnterpriseTeamAssignedOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamEnterpriseTeamMembersFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseTeamEnterpriseTeamMembersFilter fixture =
                ModelCatalogFixtures.enterpriseTeamEnterpriseTeamMembersFilter();

        assertThat(EnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamMemberOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseTeamMemberOrder fixture = ModelCatalogFixtures.enterpriseTeamMemberOrder();

        assertThat(EnterpriseTeamMemberOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseTeamOrder fixture = ModelCatalogFixtures.enterpriseTeamOrder();

        assertThat(EnterpriseTeamOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamOrganizationOrder_shouldEqualItsBuilderCopy() {
        final EnterpriseTeamOrganizationOrder fixture = ModelCatalogFixtures.enterpriseTeamOrganizationOrder();

        assertThat(EnterpriseTeamOrganizationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseUserAccountAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseUserAccountAvatarUrlFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountAvatarUrlFilter();

        assertThat(EnterpriseUserAccountAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseUserAccountEnterpriseInstallationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseUserAccountEnterpriseInstallationsFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountEnterpriseInstallationsFilter();

        assertThat(EnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseUserAccountOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseUserAccountOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountOrganizationsFilter();

        assertThat(EnterpriseUserAccountOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseUserNamespaceRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final EnterpriseUserNamespaceRepositoriesFilter fixture =
                ModelCatalogFixtures.enterpriseUserNamespaceRepositoriesFilter();

        assertThat(EnterpriseUserNamespaceRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void environments_shouldEqualItsBuilderCopy() {
        final Environments fixture = ModelCatalogFixtures.environments();

        assertThat(EnvironmentsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileAddition_shouldEqualItsBuilderCopy() {
        final FileAddition fixture = ModelCatalogFixtures.fileAddition();

        assertThat(FileAdditionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileChanges_shouldEqualItsBuilderCopy() {
        final FileChanges fixture = ModelCatalogFixtures.fileChanges();

        assertThat(FileChangesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileDeletion_shouldEqualItsBuilderCopy() {
        final FileDeletion fixture = ModelCatalogFixtures.fileDeletion();

        assertThat(FileDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileExtensionRestrictionParametersInput_shouldEqualItsBuilderCopy() {
        final FileExtensionRestrictionParametersInput fixture =
                ModelCatalogFixtures.fileExtensionRestrictionParametersInput();

        assertThat(FileExtensionRestrictionParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void filePathRestrictionParametersInput_shouldEqualItsBuilderCopy() {
        final FilePathRestrictionParametersInput fixture = ModelCatalogFixtures.filePathRestrictionParametersInput();

        assertThat(FilePathRestrictionParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void followOrganizationPayload_shouldEqualItsBuilderCopy() {
        final FollowOrganizationPayload fixture = ModelCatalogFixtures.followOrganizationPayload();

        assertThat(FollowOrganizationPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void followUserPayload_shouldEqualItsBuilderCopy() {
        final FollowUserPayload fixture = ModelCatalogFixtures.followUserPayload();

        assertThat(FollowUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistFileTextFilter_shouldEqualItsBuilderCopy() {
        final GistFileTextFilter fixture = ModelCatalogFixtures.gistFileTextFilter();

        assertThat(GistFileTextFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistFilesFilter_shouldEqualItsBuilderCopy() {
        final GistFilesFilter fixture = ModelCatalogFixtures.gistFilesFilter();

        assertThat(GistFilesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistForksFilter_shouldEqualItsBuilderCopy() {
        final GistForksFilter fixture = ModelCatalogFixtures.gistForksFilter();

        assertThat(GistForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistOrder_shouldEqualItsBuilderCopy() {
        final GistOrder fixture = ModelCatalogFixtures.gistOrder();

        assertThat(GistOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistStargazersFilter_shouldEqualItsBuilderCopy() {
        final GistStargazersFilter fixture = ModelCatalogFixtures.gistStargazersFilter();

        assertThat(GistStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitActorAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final GitActorAvatarUrlFilter fixture = ModelCatalogFixtures.gitActorAvatarUrlFilter();

        assertThat(GitActorAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void grantEnterpriseOrganizationsMigratorRolePayload_shouldEqualItsBuilderCopy() {
        final GrantEnterpriseOrganizationsMigratorRolePayload fixture =
                ModelCatalogFixtures.grantEnterpriseOrganizationsMigratorRolePayload();

        assertThat(GrantEnterpriseOrganizationsMigratorRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void grantMigratorRolePayload_shouldEqualItsBuilderCopy() {
        final GrantMigratorRolePayload fixture = ModelCatalogFixtures.grantMigratorRolePayload();

        assertThat(GrantMigratorRolePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void importProjectPayload_shouldEqualItsBuilderCopy() {
        final ImportProjectPayload fixture = ModelCatalogFixtures.importProjectPayload();

        assertThat(ImportProjectPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void inviteEnterpriseAdminPayload_shouldEqualItsBuilderCopy() {
        final InviteEnterpriseAdminPayload fixture = ModelCatalogFixtures.inviteEnterpriseAdminPayload();

        assertThat(InviteEnterpriseAdminPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void inviteEnterpriseMemberPayload_shouldEqualItsBuilderCopy() {
        final InviteEnterpriseMemberPayload fixture = ModelCatalogFixtures.inviteEnterpriseMemberPayload();

        assertThat(InviteEnterpriseMemberPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ipAllowListEntryOrder_shouldEqualItsBuilderCopy() {
        final IpAllowListEntryOrder fixture = ModelCatalogFixtures.ipAllowListEntryOrder();

        assertThat(IpAllowListEntryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueBlockedByFilter_shouldEqualItsBuilderCopy() {
        final IssueBlockedByFilter fixture = ModelCatalogFixtures.issueBlockedByFilter();

        assertThat(IssueBlockedByFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueBlockingFilter_shouldEqualItsBuilderCopy() {
        final IssueBlockingFilter fixture = ModelCatalogFixtures.issueBlockingFilter();

        assertThat(IssueBlockingFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueClosedByPullRequestsReferencesFilter_shouldEqualItsBuilderCopy() {
        final IssueClosedByPullRequestsReferencesFilter fixture =
                ModelCatalogFixtures.issueClosedByPullRequestsReferencesFilter();

        assertThat(IssueClosedByPullRequestsReferencesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void issueCommentOrder_shouldEqualItsBuilderCopy() {
        final IssueCommentOrder fixture = ModelCatalogFixtures.issueCommentOrder();

        assertThat(IssueCommentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueCommentReactionsFilter_shouldEqualItsBuilderCopy() {
        final IssueCommentReactionsFilter fixture = ModelCatalogFixtures.issueCommentReactionsFilter();

        assertThat(IssueCommentReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueCommentsFilter_shouldEqualItsBuilderCopy() {
        final IssueCommentsFilter fixture = ModelCatalogFixtures.issueCommentsFilter();

        assertThat(IssueCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueContributionsByRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final IssueContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.issueContributionsByRepositoryContributionsFilter();

        assertThat(IssueContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void issueDependencyOrder_shouldEqualItsBuilderCopy() {
        final IssueDependencyOrder fixture = ModelCatalogFixtures.issueDependencyOrder();

        assertThat(IssueDependencyOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFieldCreateOrUpdateInput_shouldEqualItsBuilderCopy() {
        final IssueFieldCreateOrUpdateInput fixture = ModelCatalogFixtures.issueFieldCreateOrUpdateInput();

        assertThat(IssueFieldCreateOrUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueFieldOrder_shouldEqualItsBuilderCopy() {
        final IssueFieldOrder fixture = ModelCatalogFixtures.issueFieldOrder();

        assertThat(IssueFieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFieldSingleSelectOptionInput_shouldEqualItsBuilderCopy() {
        final IssueFieldSingleSelectOptionInput fixture = ModelCatalogFixtures.issueFieldSingleSelectOptionInput();

        assertThat(IssueFieldSingleSelectOptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueFieldUpdateInput_shouldEqualItsBuilderCopy() {
        final IssueFieldUpdateInput fixture = ModelCatalogFixtures.issueFieldUpdateInput();

        assertThat(IssueFieldUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFieldValueFilter_shouldEqualItsBuilderCopy() {
        final IssueFieldValueFilter fixture = ModelCatalogFixtures.issueFieldValueFilter();

        assertThat(IssueFieldValueFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFilters_shouldEqualItsBuilderCopy() {
        final IssueFilters fixture = ModelCatalogFixtures.issueFilters();

        assertThat(IssueFiltersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueHovercardFilter_shouldEqualItsBuilderCopy() {
        final IssueHovercardFilter fixture = ModelCatalogFixtures.issueHovercardFilter();

        assertThat(IssueHovercardFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueLabelsFilter_shouldEqualItsBuilderCopy() {
        final IssueLabelsFilter fixture = ModelCatalogFixtures.issueLabelsFilter();

        assertThat(IssueLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueOrder_shouldEqualItsBuilderCopy() {
        final IssueOrder fixture = ModelCatalogFixtures.issueOrder();

        assertThat(IssueOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueProjectCardsFilter_shouldEqualItsBuilderCopy() {
        final IssueProjectCardsFilter fixture = ModelCatalogFixtures.issueProjectCardsFilter();

        assertThat(IssueProjectCardsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueProjectItemsFilter_shouldEqualItsBuilderCopy() {
        final IssueProjectItemsFilter fixture = ModelCatalogFixtures.issueProjectItemsFilter();

        assertThat(IssueProjectItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final IssueProjectsV2Filter fixture = ModelCatalogFixtures.issueProjectsV2Filter();

        assertThat(IssueProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueReactionsFilter_shouldEqualItsBuilderCopy() {
        final IssueReactionsFilter fixture = ModelCatalogFixtures.issueReactionsFilter();

        assertThat(IssueReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueRelatesToFilter_shouldEqualItsBuilderCopy() {
        final IssueRelatesToFilter fixture = ModelCatalogFixtures.issueRelatesToFilter();

        assertThat(IssueRelatesToFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueRelatesToOrder_shouldEqualItsBuilderCopy() {
        final IssueRelatesToOrder fixture = ModelCatalogFixtures.issueRelatesToOrder();

        assertThat(IssueRelatesToOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueStateReasonFilter_shouldEqualItsBuilderCopy() {
        final IssueStateReasonFilter fixture = ModelCatalogFixtures.issueStateReasonFilter();

        assertThat(IssueStateReasonFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueStateUpdateInput_shouldEqualItsBuilderCopy() {
        final IssueStateUpdateInput fixture = ModelCatalogFixtures.issueStateUpdateInput();

        assertThat(IssueStateUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueSuggestedActorsFilter_shouldEqualItsBuilderCopy() {
        final IssueSuggestedActorsFilter fixture = ModelCatalogFixtures.issueSuggestedActorsFilter();

        assertThat(IssueSuggestedActorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTemplateLabelsFilter_shouldEqualItsBuilderCopy() {
        final IssueTemplateLabelsFilter fixture = ModelCatalogFixtures.issueTemplateLabelsFilter();

        assertThat(IssueTemplateLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTimelineFilter_shouldEqualItsBuilderCopy() {
        final IssueTimelineFilter fixture = ModelCatalogFixtures.issueTimelineFilter();

        assertThat(IssueTimelineFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTimelineItemsFilter_shouldEqualItsBuilderCopy() {
        final IssueTimelineItemsFilter fixture = ModelCatalogFixtures.issueTimelineItemsFilter();

        assertThat(IssueTimelineItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTrackedIssuesCountFilter_shouldEqualItsBuilderCopy() {
        final IssueTrackedIssuesCountFilter fixture = ModelCatalogFixtures.issueTrackedIssuesCountFilter();

        assertThat(IssueTrackedIssuesCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueTypeIssuesFilter_shouldEqualItsBuilderCopy() {
        final IssueTypeIssuesFilter fixture = ModelCatalogFixtures.issueTypeIssuesFilter();

        assertThat(IssueTypeIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTypeOrder_shouldEqualItsBuilderCopy() {
        final IssueTypeOrder fixture = ModelCatalogFixtures.issueTypeOrder();

        assertThat(IssueTypeOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTypeUpdateInput_shouldEqualItsBuilderCopy() {
        final IssueTypeUpdateInput fixture = ModelCatalogFixtures.issueTypeUpdateInput();

        assertThat(IssueTypeUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelIssuesFilter_shouldEqualItsBuilderCopy() {
        final LabelIssuesFilter fixture = ModelCatalogFixtures.labelIssuesFilter();

        assertThat(LabelIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelOrder_shouldEqualItsBuilderCopy() {
        final LabelOrder fixture = ModelCatalogFixtures.labelOrder();

        assertThat(LabelOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final LabelPullRequestsFilter fixture = ModelCatalogFixtures.labelPullRequestsFilter();

        assertThat(LabelPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelUpdateInput_shouldEqualItsBuilderCopy() {
        final LabelUpdateInput fixture = ModelCatalogFixtures.labelUpdateInput();

        assertThat(LabelUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelableLabelsFilter_shouldEqualItsBuilderCopy() {
        final LabelableLabelsFilter fixture = ModelCatalogFixtures.labelableLabelsFilter();

        assertThat(LabelableLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void languageOrder_shouldEqualItsBuilderCopy() {
        final LanguageOrder fixture = ModelCatalogFixtures.languageOrder();

        assertThat(LanguageOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void linkProjectV2ToRepositoryPayload_shouldEqualItsBuilderCopy() {
        final LinkProjectV2ToRepositoryPayload fixture = ModelCatalogFixtures.linkProjectV2ToRepositoryPayload();

        assertThat(LinkProjectV2ToRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void linkProjectV2ToTeamPayload_shouldEqualItsBuilderCopy() {
        final LinkProjectV2ToTeamPayload fixture = ModelCatalogFixtures.linkProjectV2ToTeamPayload();

        assertThat(LinkProjectV2ToTeamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void linkRepositoryToProjectPayload_shouldEqualItsBuilderCopy() {
        final LinkRepositoryToProjectPayload fixture = ModelCatalogFixtures.linkRepositoryToProjectPayload();

        assertThat(LinkRepositoryToProjectPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void lockLockablePayload_shouldEqualItsBuilderCopy() {
        final LockLockablePayload fixture = ModelCatalogFixtures.lockLockablePayload();

        assertThat(LockLockablePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mannequinAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final MannequinAvatarUrlFilter fixture = ModelCatalogFixtures.mannequinAvatarUrlFilter();

        assertThat(MannequinAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mannequinOrder_shouldEqualItsBuilderCopy() {
        final MannequinOrder fixture = ModelCatalogFixtures.mannequinOrder();

        assertThat(MannequinOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void markDiscussionCommentAsAnswerPayload_shouldEqualItsBuilderCopy() {
        final MarkDiscussionCommentAsAnswerPayload fixture =
                ModelCatalogFixtures.markDiscussionCommentAsAnswerPayload();

        assertThat(MarkDiscussionCommentAsAnswerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void markFileAsViewedPayload_shouldEqualItsBuilderCopy() {
        final MarkFileAsViewedPayload fixture = ModelCatalogFixtures.markFileAsViewedPayload();

        assertThat(MarkFileAsViewedPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void markProjectV2AsTemplatePayload_shouldEqualItsBuilderCopy() {
        final MarkProjectV2AsTemplatePayload fixture = ModelCatalogFixtures.markProjectV2AsTemplatePayload();

        assertThat(MarkProjectV2AsTemplatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void markPullRequestReadyForReviewPayload_shouldEqualItsBuilderCopy() {
        final MarkPullRequestReadyForReviewPayload fixture =
                ModelCatalogFixtures.markPullRequestReadyForReviewPayload();

        assertThat(MarkPullRequestReadyForReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void marketplaceListingLogoUrlFilter_shouldEqualItsBuilderCopy() {
        final MarketplaceListingLogoUrlFilter fixture = ModelCatalogFixtures.marketplaceListingLogoUrlFilter();

        assertThat(MarketplaceListingLogoUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void maxFilePathLengthParametersInput_shouldEqualItsBuilderCopy() {
        final MaxFilePathLengthParametersInput fixture = ModelCatalogFixtures.maxFilePathLengthParametersInput();

        assertThat(MaxFilePathLengthParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void maxFileSizeParametersInput_shouldEqualItsBuilderCopy() {
        final MaxFileSizeParametersInput fixture = ModelCatalogFixtures.maxFileSizeParametersInput();

        assertThat(MaxFileSizeParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergeBranchPayload_shouldEqualItsBuilderCopy() {
        final MergeBranchPayload fixture = ModelCatalogFixtures.mergeBranchPayload();

        assertThat(MergeBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergePullRequestPayload_shouldEqualItsBuilderCopy() {
        final MergePullRequestPayload fixture = ModelCatalogFixtures.mergePullRequestPayload();

        assertThat(MergePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergeQueueParametersInput_shouldEqualItsBuilderCopy() {
        final MergeQueueParametersInput fixture = ModelCatalogFixtures.mergeQueueParametersInput();

        assertThat(MergeQueueParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void milestoneIssuesFilter_shouldEqualItsBuilderCopy() {
        final MilestoneIssuesFilter fixture = ModelCatalogFixtures.milestoneIssuesFilter();

        assertThat(MilestoneIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void milestoneOrder_shouldEqualItsBuilderCopy() {
        final MilestoneOrder fixture = ModelCatalogFixtures.milestoneOrder();

        assertThat(MilestoneOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void milestonePullRequestsFilter_shouldEqualItsBuilderCopy() {
        final MilestonePullRequestsFilter fixture = ModelCatalogFixtures.milestonePullRequestsFilter();

        assertThat(MilestonePullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void minimizeCommentPayload_shouldEqualItsBuilderCopy() {
        final MinimizeCommentPayload fixture = ModelCatalogFixtures.minimizeCommentPayload();

        assertThat(MinimizeCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void moveProjectCardPayload_shouldEqualItsBuilderCopy() {
        final MoveProjectCardPayload fixture = ModelCatalogFixtures.moveProjectCardPayload();

        assertThat(MoveProjectCardPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void moveProjectColumnPayload_shouldEqualItsBuilderCopy() {
        final MoveProjectColumnPayload fixture = ModelCatalogFixtures.moveProjectColumnPayload();

        assertThat(MoveProjectColumnPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void oIDCProviderExternalIdentitiesFilter_shouldEqualItsBuilderCopy() {
        final OIDCProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.oIDCProviderExternalIdentitiesFilter();

        assertThat(OIDCProviderExternalIdentitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgEnterpriseOwnerOrder_shouldEqualItsBuilderCopy() {
        final OrgEnterpriseOwnerOrder fixture = ModelCatalogFixtures.orgEnterpriseOwnerOrder();

        assertThat(OrgEnterpriseOwnerOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationAnyPinnableItemsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationAnyPinnableItemsFilter fixture = ModelCatalogFixtures.organizationAnyPinnableItemsFilter();

        assertThat(OrganizationAnyPinnableItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationAuditLogFilter_shouldEqualItsBuilderCopy() {
        final OrganizationAuditLogFilter fixture = ModelCatalogFixtures.organizationAuditLogFilter();

        assertThat(OrganizationAuditLogFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final OrganizationAvatarUrlFilter fixture = ModelCatalogFixtures.organizationAvatarUrlFilter();

        assertThat(OrganizationAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationDomainsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationDomainsFilter fixture = ModelCatalogFixtures.organizationDomainsFilter();

        assertThat(OrganizationDomainsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationEnterpriseOwnersFilter_shouldEqualItsBuilderCopy() {
        final OrganizationEnterpriseOwnersFilter fixture = ModelCatalogFixtures.organizationEnterpriseOwnersFilter();

        assertThat(OrganizationEnterpriseOwnersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationIdentityProviderExternalIdentitiesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationIdentityProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.organizationIdentityProviderExternalIdentitiesFilter();

        assertThat(OrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationInnersourceVulnerabilitiesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationInnersourceVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.organizationInnersourceVulnerabilitiesFilter();

        assertThat(OrganizationInnersourceVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationIpAllowListEntriesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationIpAllowListEntriesFilter fixture =
                ModelCatalogFixtures.organizationIpAllowListEntriesFilter();

        assertThat(OrganizationIpAllowListEntriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationIssueFieldsFilter fixture = ModelCatalogFixtures.organizationIssueFieldsFilter();

        assertThat(OrganizationIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationIssueTypesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationIssueTypesFilter fixture = ModelCatalogFixtures.organizationIssueTypesFilter();

        assertThat(OrganizationIssueTypesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationLifetimeReceivedSponsorshipValuesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.organizationLifetimeReceivedSponsorshipValuesFilter();

        assertThat(OrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationMannequinsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationMannequinsFilter fixture = ModelCatalogFixtures.organizationMannequinsFilter();

        assertThat(OrganizationMannequinsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationMemberStatusesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationMemberStatusesFilter fixture = ModelCatalogFixtures.organizationMemberStatusesFilter();

        assertThat(OrganizationMemberStatusesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationOrder_shouldEqualItsBuilderCopy() {
        final OrganizationOrder fixture = ModelCatalogFixtures.organizationOrder();

        assertThat(OrganizationOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationPackagesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationPackagesFilter fixture = ModelCatalogFixtures.organizationPackagesFilter();

        assertThat(OrganizationPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationPinnableItemsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationPinnableItemsFilter fixture = ModelCatalogFixtures.organizationPinnableItemsFilter();

        assertThat(OrganizationPinnableItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationPinnedIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationPinnedIssueFieldsFilter fixture = ModelCatalogFixtures.organizationPinnedIssueFieldsFilter();

        assertThat(OrganizationPinnedIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationPinnedItemsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationPinnedItemsFilter fixture = ModelCatalogFixtures.organizationPinnedItemsFilter();

        assertThat(OrganizationPinnedItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationProjectsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationProjectsFilter fixture = ModelCatalogFixtures.organizationProjectsFilter();

        assertThat(OrganizationProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final OrganizationProjectsV2Filter fixture = ModelCatalogFixtures.organizationProjectsV2Filter();

        assertThat(OrganizationProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationPropertyConditionTargetInput_shouldEqualItsBuilderCopy() {
        final OrganizationPropertyConditionTargetInput fixture =
                ModelCatalogFixtures.organizationPropertyConditionTargetInput();

        assertThat(OrganizationPropertyConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationPropertyTargetDefinitionInput_shouldEqualItsBuilderCopy() {
        final OrganizationPropertyTargetDefinitionInput fixture =
                ModelCatalogFixtures.organizationPropertyTargetDefinitionInput();

        assertThat(OrganizationPropertyTargetDefinitionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRepositoriesFilter fixture = ModelCatalogFixtures.organizationRepositoriesFilter();

        assertThat(OrganizationRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRepositoryDiscussionCommentsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRepositoryDiscussionCommentsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryDiscussionCommentsFilter();

        assertThat(OrganizationRepositoryDiscussionCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRepositoryDiscussionsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRepositoryDiscussionsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryDiscussionsFilter();

        assertThat(OrganizationRepositoryDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRepositoryFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRepositoryFilter fixture = ModelCatalogFixtures.organizationRepositoryFilter();

        assertThat(OrganizationRepositoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationRepositoryMigrationsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRepositoryMigrationsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryMigrationsFilter();

        assertThat(OrganizationRepositoryMigrationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRulesetFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRulesetFilter fixture = ModelCatalogFixtures.organizationRulesetFilter();

        assertThat(OrganizationRulesetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationRulesetsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationRulesetsFilter fixture = ModelCatalogFixtures.organizationRulesetsFilter();

        assertThat(OrganizationRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationSponsoringFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsoringFilter fixture = ModelCatalogFixtures.organizationSponsoringFilter();

        assertThat(OrganizationSponsoringFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationSponsorsActivitiesFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorsActivitiesFilter fixture =
                ModelCatalogFixtures.organizationSponsorsActivitiesFilter();

        assertThat(OrganizationSponsorsActivitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSponsorsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorsFilter fixture = ModelCatalogFixtures.organizationSponsorsFilter();

        assertThat(OrganizationSponsorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationSponsorshipForViewerAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipForViewerAsSponsorFilter();

        assertThat(OrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSponsorshipForViewerAsSponsorableFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipForViewerAsSponsorableFilter();

        assertThat(OrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSponsorshipNewslettersFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorshipNewslettersFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipNewslettersFilter();

        assertThat(OrganizationSponsorshipNewslettersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSponsorshipsAsMaintainerFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorshipsAsMaintainerFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipsAsMaintainerFilter();

        assertThat(OrganizationSponsorshipsAsMaintainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSponsorshipsAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final OrganizationSponsorshipsAsSponsorFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipsAsSponsorFilter();

        assertThat(OrganizationSponsorshipsAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationTeamsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationTeamsFilter fixture = ModelCatalogFixtures.organizationTeamsFilter();

        assertThat(OrganizationTeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationTotalSponsorshipAmountAsSponsorInCentsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.organizationTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(OrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsHovercardContextRelevantOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final OrganizationsHovercardContextRelevantOrganizationsFilter fixture =
                ModelCatalogFixtures.organizationsHovercardContextRelevantOrganizationsFilter();

        assertThat(OrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void packageFileOrder_shouldEqualItsBuilderCopy() {
        final PackageFileOrder fixture = ModelCatalogFixtures.packageFileOrder();

        assertThat(PackageFileOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageOrder_shouldEqualItsBuilderCopy() {
        final PackageOrder fixture = ModelCatalogFixtures.packageOrder();

        assertThat(PackageOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageVersionFilesFilter_shouldEqualItsBuilderCopy() {
        final PackageVersionFilesFilter fixture = ModelCatalogFixtures.packageVersionFilesFilter();

        assertThat(PackageVersionFilesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageVersionOrder_shouldEqualItsBuilderCopy() {
        final PackageVersionOrder fixture = ModelCatalogFixtures.packageVersionOrder();

        assertThat(PackageVersionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageVersionsFilter_shouldEqualItsBuilderCopy() {
        final PackageVersionsFilter fixture = ModelCatalogFixtures.packageVersionsFilter();

        assertThat(PackageVersionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pendingIssueSuggestionRef_shouldEqualItsBuilderCopy() {
        final PendingIssueSuggestionRef fixture = ModelCatalogFixtures.pendingIssueSuggestionRef();

        assertThat(PendingIssueSuggestionRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pinEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final PinEnvironmentPayload fixture = ModelCatalogFixtures.pinEnvironmentPayload();

        assertThat(PinEnvironmentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pinIssueCommentPayload_shouldEqualItsBuilderCopy() {
        final PinIssueCommentPayload fixture = ModelCatalogFixtures.pinIssueCommentPayload();

        assertThat(PinIssueCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pinIssuePayload_shouldEqualItsBuilderCopy() {
        final PinIssuePayload fixture = ModelCatalogFixtures.pinIssuePayload();

        assertThat(PinIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pinnedEnvironmentOrder_shouldEqualItsBuilderCopy() {
        final PinnedEnvironmentOrder fixture = ModelCatalogFixtures.pinnedEnvironmentOrder();

        assertThat(PinnedEnvironmentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pinnedIssueFieldOrder_shouldEqualItsBuilderCopy() {
        final PinnedIssueFieldOrder fixture = ModelCatalogFixtures.pinnedIssueFieldOrder();

        assertThat(PinnedIssueFieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectCardImport_shouldEqualItsBuilderCopy() {
        final ProjectCardImport fixture = ModelCatalogFixtures.projectCardImport();

        assertThat(ProjectCardImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectColumnCardsFilter_shouldEqualItsBuilderCopy() {
        final ProjectColumnCardsFilter fixture = ModelCatalogFixtures.projectColumnCardsFilter();

        assertThat(ProjectColumnCardsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectColumnImport_shouldEqualItsBuilderCopy() {
        final ProjectColumnImport fixture = ModelCatalogFixtures.projectColumnImport();

        assertThat(ProjectColumnImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectOrder_shouldEqualItsBuilderCopy() {
        final ProjectOrder fixture = ModelCatalogFixtures.projectOrder();

        assertThat(ProjectOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectOwnerProjectsFilter_shouldEqualItsBuilderCopy() {
        final ProjectOwnerProjectsFilter fixture = ModelCatalogFixtures.projectOwnerProjectsFilter();

        assertThat(ProjectOwnerProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectPendingCardsFilter_shouldEqualItsBuilderCopy() {
        final ProjectPendingCardsFilter fixture = ModelCatalogFixtures.projectPendingCardsFilter();

        assertThat(ProjectPendingCardsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2Collaborator_shouldEqualItsBuilderCopy() {
        final ProjectV2Collaborator fixture = ModelCatalogFixtures.projectV2Collaborator();

        assertThat(ProjectV2CollaboratorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2FieldOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2FieldOrder fixture = ModelCatalogFixtures.projectV2FieldOrder();

        assertThat(ProjectV2FieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2FieldValue_shouldEqualItsBuilderCopy() {
        final ProjectV2FieldValue fixture = ModelCatalogFixtures.projectV2FieldValue();

        assertThat(ProjectV2FieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2FieldsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2FieldsFilter fixture = ModelCatalogFixtures.projectV2FieldsFilter();

        assertThat(ProjectV2FieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2Filters_shouldEqualItsBuilderCopy() {
        final ProjectV2Filters fixture = ModelCatalogFixtures.projectV2Filters();

        assertThat(ProjectV2FiltersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ItemFieldPullRequestValuePullRequestsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ItemFieldPullRequestValuePullRequestsFilter fixture =
                ModelCatalogFixtures.projectV2ItemFieldPullRequestValuePullRequestsFilter();

        assertThat(ProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ItemFieldValueOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2ItemFieldValueOrder fixture = ModelCatalogFixtures.projectV2ItemFieldValueOrder();

        assertThat(ProjectV2ItemFieldValueOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ItemFieldValuesFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ItemFieldValuesFilter fixture = ModelCatalogFixtures.projectV2ItemFieldValuesFilter();

        assertThat(ProjectV2ItemFieldValuesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ItemOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2ItemOrder fixture = ModelCatalogFixtures.projectV2ItemOrder();

        assertThat(ProjectV2ItemOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ItemsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ItemsFilter fixture = ModelCatalogFixtures.projectV2ItemsFilter();

        assertThat(ProjectV2ItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2Iteration_shouldEqualItsBuilderCopy() {
        final ProjectV2Iteration fixture = ModelCatalogFixtures.projectV2Iteration();

        assertThat(ProjectV2IterationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2IterationFieldConfigurationInput_shouldEqualItsBuilderCopy() {
        final ProjectV2IterationFieldConfigurationInput fixture =
                ModelCatalogFixtures.projectV2IterationFieldConfigurationInput();

        assertThat(ProjectV2IterationFieldConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2MultiSelectFieldMultiSelectOptionsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2MultiSelectFieldMultiSelectOptionsFilter fixture =
                ModelCatalogFixtures.projectV2MultiSelectFieldMultiSelectOptionsFilter();

        assertThat(ProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2MultiSelectFieldOptionInput_shouldEqualItsBuilderCopy() {
        final ProjectV2MultiSelectFieldOptionInput fixture =
                ModelCatalogFixtures.projectV2MultiSelectFieldOptionInput();

        assertThat(ProjectV2MultiSelectFieldOptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2Order_shouldEqualItsBuilderCopy() {
        final ProjectV2Order fixture = ModelCatalogFixtures.projectV2Order();

        assertThat(ProjectV2OrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2OwnerProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final ProjectV2OwnerProjectsV2Filter fixture = ModelCatalogFixtures.projectV2OwnerProjectsV2Filter();

        assertThat(ProjectV2OwnerProjectsV2FilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2RepositoriesFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2RepositoriesFilter fixture = ModelCatalogFixtures.projectV2RepositoriesFilter();

        assertThat(ProjectV2RepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2SingleSelectFieldOptionInput_shouldEqualItsBuilderCopy() {
        final ProjectV2SingleSelectFieldOptionInput fixture =
                ModelCatalogFixtures.projectV2SingleSelectFieldOptionInput();

        assertThat(ProjectV2SingleSelectFieldOptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2SingleSelectFieldOptionsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2SingleSelectFieldOptionsFilter fixture =
                ModelCatalogFixtures.projectV2SingleSelectFieldOptionsFilter();

        assertThat(ProjectV2SingleSelectFieldOptionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2StatusOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2StatusOrder fixture = ModelCatalogFixtures.projectV2StatusOrder();

        assertThat(ProjectV2StatusOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2StatusUpdatesFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2StatusUpdatesFilter fixture = ModelCatalogFixtures.projectV2StatusUpdatesFilter();

        assertThat(ProjectV2StatusUpdatesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2TeamsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2TeamsFilter fixture = ModelCatalogFixtures.projectV2TeamsFilter();

        assertThat(ProjectV2TeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ViewConfigurationInput_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewConfigurationInput fixture = ModelCatalogFixtures.projectV2ViewConfigurationInput();

        assertThat(ProjectV2ViewConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ViewFieldsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewFieldsFilter();

        assertThat(ProjectV2ViewFieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ViewGroupByFieldsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewGroupByFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewGroupByFieldsFilter();

        assertThat(ProjectV2ViewGroupByFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ViewGroupByFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewGroupByFilter fixture = ModelCatalogFixtures.projectV2ViewGroupByFilter();

        assertThat(ProjectV2ViewGroupByFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ViewOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewOrder fixture = ModelCatalogFixtures.projectV2ViewOrder();

        assertThat(ProjectV2ViewOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2ViewVerticalGroupByFieldsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewVerticalGroupByFieldsFilter fixture =
                ModelCatalogFixtures.projectV2ViewVerticalGroupByFieldsFilter();

        assertThat(ProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ViewVerticalGroupByFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewVerticalGroupByFilter fixture = ModelCatalogFixtures.projectV2ViewVerticalGroupByFilter();

        assertThat(ProjectV2ViewVerticalGroupByFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ViewVisibleFieldsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewVisibleFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewVisibleFieldsFilter();

        assertThat(ProjectV2ViewVisibleFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectV2ViewsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2ViewsFilter fixture = ModelCatalogFixtures.projectV2ViewsFilter();

        assertThat(ProjectV2ViewsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2WorkflowOrder_shouldEqualItsBuilderCopy() {
        final ProjectV2WorkflowOrder fixture = ModelCatalogFixtures.projectV2WorkflowOrder();

        assertThat(ProjectV2WorkflowOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectV2WorkflowsFilter_shouldEqualItsBuilderCopy() {
        final ProjectV2WorkflowsFilter fixture = ModelCatalogFixtures.projectV2WorkflowsFilter();

        assertThat(ProjectV2WorkflowsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void promoteRepositoryCustomPropertyPayload_shouldEqualItsBuilderCopy() {
        final PromoteRepositoryCustomPropertyPayload fixture =
                ModelCatalogFixtures.promoteRepositoryCustomPropertyPayload();

        assertThat(PromoteRepositoryCustomPropertyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void propertyTargetDefinitionInput_shouldEqualItsBuilderCopy() {
        final PropertyTargetDefinitionInput fixture = ModelCatalogFixtures.propertyTargetDefinitionInput();

        assertThat(PropertyTargetDefinitionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void publishSponsorsTierPayload_shouldEqualItsBuilderCopy() {
        final PublishSponsorsTierPayload fixture = ModelCatalogFixtures.publishSponsorsTierPayload();

        assertThat(PublishSponsorsTierPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestAutoMergeRequestFilter_shouldEqualItsBuilderCopy() {
        final PullRequestAutoMergeRequestFilter fixture = ModelCatalogFixtures.pullRequestAutoMergeRequestFilter();

        assertThat(PullRequestAutoMergeRequestFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestClosingIssuesReferencesFilter_shouldEqualItsBuilderCopy() {
        final PullRequestClosingIssuesReferencesFilter fixture =
                ModelCatalogFixtures.pullRequestClosingIssuesReferencesFilter();

        assertThat(PullRequestClosingIssuesReferencesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestCommentsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestCommentsFilter fixture = ModelCatalogFixtures.pullRequestCommentsFilter();

        assertThat(PullRequestCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestContributionsByRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.pullRequestContributionsByRepositoryContributionsFilter();

        assertThat(PullRequestContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestHovercardFilter_shouldEqualItsBuilderCopy() {
        final PullRequestHovercardFilter fixture = ModelCatalogFixtures.pullRequestHovercardFilter();

        assertThat(PullRequestHovercardFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestLabelsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestLabelsFilter fixture = ModelCatalogFixtures.pullRequestLabelsFilter();

        assertThat(PullRequestLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestLatestOpinionatedReviewsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestLatestOpinionatedReviewsFilter fixture =
                ModelCatalogFixtures.pullRequestLatestOpinionatedReviewsFilter();

        assertThat(PullRequestLatestOpinionatedReviewsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestOrder_shouldEqualItsBuilderCopy() {
        final PullRequestOrder fixture = ModelCatalogFixtures.pullRequestOrder();

        assertThat(PullRequestOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestParametersInput_shouldEqualItsBuilderCopy() {
        final PullRequestParametersInput fixture = ModelCatalogFixtures.pullRequestParametersInput();

        assertThat(PullRequestParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestProjectCardsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestProjectCardsFilter fixture = ModelCatalogFixtures.pullRequestProjectCardsFilter();

        assertThat(PullRequestProjectCardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestProjectItemsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestProjectItemsFilter fixture = ModelCatalogFixtures.pullRequestProjectItemsFilter();

        assertThat(PullRequestProjectItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final PullRequestProjectsV2Filter fixture = ModelCatalogFixtures.pullRequestProjectsV2Filter();

        assertThat(PullRequestProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReactionsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReactionsFilter fixture = ModelCatalogFixtures.pullRequestReactionsFilter();

        assertThat(PullRequestReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentReactionsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReviewCommentReactionsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewCommentReactionsFilter();

        assertThat(PullRequestReviewCommentReactionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewContributionsByRepositoryContributionsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReviewContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewContributionsByRepositoryContributionsFilter();

        assertThat(PullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewReactionsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReviewReactionsFilter fixture = ModelCatalogFixtures.pullRequestReviewReactionsFilter();

        assertThat(PullRequestReviewReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewThreadCommentsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReviewThreadCommentsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewThreadCommentsFilter();

        assertThat(PullRequestReviewThreadCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestReviewsFilter fixture = ModelCatalogFixtures.pullRequestReviewsFilter();

        assertThat(PullRequestReviewsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestSuggestedActorsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestSuggestedActorsFilter fixture = ModelCatalogFixtures.pullRequestSuggestedActorsFilter();

        assertThat(PullRequestSuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestSuggestedReviewerActorsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestSuggestedReviewerActorsFilter fixture =
                ModelCatalogFixtures.pullRequestSuggestedReviewerActorsFilter();

        assertThat(PullRequestSuggestedReviewerActorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestThreadCommentsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestThreadCommentsFilter fixture = ModelCatalogFixtures.pullRequestThreadCommentsFilter();

        assertThat(PullRequestThreadCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestTimelineFilter_shouldEqualItsBuilderCopy() {
        final PullRequestTimelineFilter fixture = ModelCatalogFixtures.pullRequestTimelineFilter();

        assertThat(PullRequestTimelineFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestTimelineItemsFilter_shouldEqualItsBuilderCopy() {
        final PullRequestTimelineItemsFilter fixture = ModelCatalogFixtures.pullRequestTimelineItemsFilter();

        assertThat(PullRequestTimelineItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestViewerCanDisableAutoMergeFilter_shouldEqualItsBuilderCopy() {
        final PullRequestViewerCanDisableAutoMergeFilter fixture =
                ModelCatalogFixtures.pullRequestViewerCanDisableAutoMergeFilter();

        assertThat(PullRequestViewerCanDisableAutoMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestViewerCanEnableAutoMergeFilter_shouldEqualItsBuilderCopy() {
        final PullRequestViewerCanEnableAutoMergeFilter fixture =
                ModelCatalogFixtures.pullRequestViewerCanEnableAutoMergeFilter();

        assertThat(PullRequestViewerCanEnableAutoMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestViewerMergeBodyTextFilter_shouldEqualItsBuilderCopy() {
        final PullRequestViewerMergeBodyTextFilter fixture =
                ModelCatalogFixtures.pullRequestViewerMergeBodyTextFilter();

        assertThat(PullRequestViewerMergeBodyTextFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestViewerMergeHeadlineTextFilter_shouldEqualItsBuilderCopy() {
        final PullRequestViewerMergeHeadlineTextFilter fixture =
                ModelCatalogFixtures.pullRequestViewerMergeHeadlineTextFilter();

        assertThat(PullRequestViewerMergeHeadlineTextFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void queryEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final QueryEnterpriseFilter fixture = ModelCatalogFixtures.queryEnterpriseFilter();

        assertThat(QueryEnterpriseFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void queryMarketplaceCategoriesFilter_shouldEqualItsBuilderCopy() {
        final QueryMarketplaceCategoriesFilter fixture = ModelCatalogFixtures.queryMarketplaceCategoriesFilter();

        assertThat(QueryMarketplaceCategoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void queryMarketplaceCategoryFilter_shouldEqualItsBuilderCopy() {
        final QueryMarketplaceCategoryFilter fixture = ModelCatalogFixtures.queryMarketplaceCategoryFilter();

        assertThat(QueryMarketplaceCategoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void queryMarketplaceListingsFilter_shouldEqualItsBuilderCopy() {
        final QueryMarketplaceListingsFilter fixture = ModelCatalogFixtures.queryMarketplaceListingsFilter();

        assertThat(QueryMarketplaceListingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void queryRateLimitFilter_shouldEqualItsBuilderCopy() {
        final QueryRateLimitFilter fixture = ModelCatalogFixtures.queryRateLimitFilter();

        assertThat(QueryRateLimitFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void queryRepositoryFilter_shouldEqualItsBuilderCopy() {
        final QueryRepositoryFilter fixture = ModelCatalogFixtures.queryRepositoryFilter();

        assertThat(QueryRepositoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void querySecurityAdvisoriesFilter_shouldEqualItsBuilderCopy() {
        final QuerySecurityAdvisoriesFilter fixture = ModelCatalogFixtures.querySecurityAdvisoriesFilter();

        assertThat(QuerySecurityAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void querySecurityVulnerabilitiesFilter_shouldEqualItsBuilderCopy() {
        final QuerySecurityVulnerabilitiesFilter fixture = ModelCatalogFixtures.querySecurityVulnerabilitiesFilter();

        assertThat(QuerySecurityVulnerabilitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void querySponsorablesFilter_shouldEqualItsBuilderCopy() {
        final QuerySponsorablesFilter fixture = ModelCatalogFixtures.querySponsorablesFilter();

        assertThat(QuerySponsorablesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reactableReactionsFilter_shouldEqualItsBuilderCopy() {
        final ReactableReactionsFilter fixture = ModelCatalogFixtures.reactableReactionsFilter();

        assertThat(ReactableReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reactionOrder_shouldEqualItsBuilderCopy() {
        final ReactionOrder fixture = ModelCatalogFixtures.reactionOrder();

        assertThat(ReactionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void refAssociatedPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final RefAssociatedPullRequestsFilter fixture = ModelCatalogFixtures.refAssociatedPullRequestsFilter();

        assertThat(RefAssociatedPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void refNameConditionTargetInput_shouldEqualItsBuilderCopy() {
        final RefNameConditionTargetInput fixture = ModelCatalogFixtures.refNameConditionTargetInput();

        assertThat(RefNameConditionTargetInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void refOrder_shouldEqualItsBuilderCopy() {
        final RefOrder fixture = ModelCatalogFixtures.refOrder();

        assertThat(RefOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void refRulesFilter_shouldEqualItsBuilderCopy() {
        final RefRulesFilter fixture = ModelCatalogFixtures.refRulesFilter();

        assertThat(RefRulesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void refUpdate_shouldEqualItsBuilderCopy() {
        final RefUpdate fixture = ModelCatalogFixtures.refUpdate();

        assertThat(RefUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void regenerateEnterpriseIdentityProviderRecoveryCodesPayload_shouldEqualItsBuilderCopy() {
        final RegenerateEnterpriseIdentityProviderRecoveryCodesPayload fixture =
                ModelCatalogFixtures.regenerateEnterpriseIdentityProviderRecoveryCodesPayload();

        assertThat(RegenerateEnterpriseIdentityProviderRecoveryCodesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void regenerateVerifiableDomainTokenPayload_shouldEqualItsBuilderCopy() {
        final RegenerateVerifiableDomainTokenPayload fixture =
                ModelCatalogFixtures.regenerateVerifiableDomainTokenPayload();

        assertThat(RegenerateVerifiableDomainTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void rejectDeploymentsPayload_shouldEqualItsBuilderCopy() {
        final RejectDeploymentsPayload fixture = ModelCatalogFixtures.rejectDeploymentsPayload();

        assertThat(RejectDeploymentsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rejectPendingIssueSuggestionsPayload_shouldEqualItsBuilderCopy() {
        final RejectPendingIssueSuggestionsPayload fixture =
                ModelCatalogFixtures.rejectPendingIssueSuggestionsPayload();

        assertThat(RejectPendingIssueSuggestionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void releaseOrder_shouldEqualItsBuilderCopy() {
        final ReleaseOrder fixture = ModelCatalogFixtures.releaseOrder();

        assertThat(ReleaseOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseReactionsFilter_shouldEqualItsBuilderCopy() {
        final ReleaseReactionsFilter fixture = ModelCatalogFixtures.releaseReactionsFilter();

        assertThat(ReleaseReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseReleaseAssetsFilter_shouldEqualItsBuilderCopy() {
        final ReleaseReleaseAssetsFilter fixture = ModelCatalogFixtures.releaseReleaseAssetsFilter();

        assertThat(ReleaseReleaseAssetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseShortDescriptionHTMLFilter_shouldEqualItsBuilderCopy() {
        final ReleaseShortDescriptionHTMLFilter fixture = ModelCatalogFixtures.releaseShortDescriptionHTMLFilter();

        assertThat(ReleaseShortDescriptionHTMLFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeAssigneesFromAssignablePayload_shouldEqualItsBuilderCopy() {
        final RemoveAssigneesFromAssignablePayload fixture =
                ModelCatalogFixtures.removeAssigneesFromAssignablePayload();

        assertThat(RemoveAssigneesFromAssignablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeBlockedByPayload_shouldEqualItsBuilderCopy() {
        final RemoveBlockedByPayload fixture = ModelCatalogFixtures.removeBlockedByPayload();

        assertThat(RemoveBlockedByPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeCloseIssueReferencesPayload_shouldEqualItsBuilderCopy() {
        final RemoveCloseIssueReferencesPayload fixture = ModelCatalogFixtures.removeCloseIssueReferencesPayload();

        assertThat(RemoveCloseIssueReferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeEnterpriseAdminPayload_shouldEqualItsBuilderCopy() {
        final RemoveEnterpriseAdminPayload fixture = ModelCatalogFixtures.removeEnterpriseAdminPayload();

        assertThat(RemoveEnterpriseAdminPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeEnterpriseIdentityProviderPayload_shouldEqualItsBuilderCopy() {
        final RemoveEnterpriseIdentityProviderPayload fixture =
                ModelCatalogFixtures.removeEnterpriseIdentityProviderPayload();

        assertThat(RemoveEnterpriseIdentityProviderPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeEnterpriseMemberPayload_shouldEqualItsBuilderCopy() {
        final RemoveEnterpriseMemberPayload fixture = ModelCatalogFixtures.removeEnterpriseMemberPayload();

        assertThat(RemoveEnterpriseMemberPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeEnterpriseOrganizationPayload_shouldEqualItsBuilderCopy() {
        final RemoveEnterpriseOrganizationPayload fixture = ModelCatalogFixtures.removeEnterpriseOrganizationPayload();

        assertThat(RemoveEnterpriseOrganizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeEnterpriseSupportEntitlementPayload_shouldEqualItsBuilderCopy() {
        final RemoveEnterpriseSupportEntitlementPayload fixture =
                ModelCatalogFixtures.removeEnterpriseSupportEntitlementPayload();

        assertThat(RemoveEnterpriseSupportEntitlementPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeLabelsFromLabelablePayload_shouldEqualItsBuilderCopy() {
        final RemoveLabelsFromLabelablePayload fixture = ModelCatalogFixtures.removeLabelsFromLabelablePayload();

        assertThat(RemoveLabelsFromLabelablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removeOutsideCollaboratorPayload_shouldEqualItsBuilderCopy() {
        final RemoveOutsideCollaboratorPayload fixture = ModelCatalogFixtures.removeOutsideCollaboratorPayload();

        assertThat(RemoveOutsideCollaboratorPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void removePullRequestCreationCapBypassUsersPayload_shouldEqualItsBuilderCopy() {
        final RemovePullRequestCreationCapBypassUsersPayload fixture =
                ModelCatalogFixtures.removePullRequestCreationCapBypassUsersPayload();

        assertThat(RemovePullRequestCreationCapBypassUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeReactionPayload_shouldEqualItsBuilderCopy() {
        final RemoveReactionPayload fixture = ModelCatalogFixtures.removeReactionPayload();

        assertThat(RemoveReactionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeRelatesToPayload_shouldEqualItsBuilderCopy() {
        final RemoveRelatesToPayload fixture = ModelCatalogFixtures.removeRelatesToPayload();

        assertThat(RemoveRelatesToPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeStarPayload_shouldEqualItsBuilderCopy() {
        final RemoveStarPayload fixture = ModelCatalogFixtures.removeStarPayload();

        assertThat(RemoveStarPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeSubIssuePayload_shouldEqualItsBuilderCopy() {
        final RemoveSubIssuePayload fixture = ModelCatalogFixtures.removeSubIssuePayload();

        assertThat(RemoveSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeUpvotePayload_shouldEqualItsBuilderCopy() {
        final RemoveUpvotePayload fixture = ModelCatalogFixtures.removeUpvotePayload();

        assertThat(RemoveUpvotePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reopenDiscussionPayload_shouldEqualItsBuilderCopy() {
        final ReopenDiscussionPayload fixture = ModelCatalogFixtures.reopenDiscussionPayload();

        assertThat(ReopenDiscussionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reopenIssuePayload_shouldEqualItsBuilderCopy() {
        final ReopenIssuePayload fixture = ModelCatalogFixtures.reopenIssuePayload();

        assertThat(ReopenIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reopenPullRequestPayload_shouldEqualItsBuilderCopy() {
        final ReopenPullRequestPayload fixture = ModelCatalogFixtures.reopenPullRequestPayload();

        assertThat(ReopenPullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reorderEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final ReorderEnvironmentPayload fixture = ModelCatalogFixtures.reorderEnvironmentPayload();

        assertThat(ReorderEnvironmentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void replaceActorsForAssignablePayload_shouldEqualItsBuilderCopy() {
        final ReplaceActorsForAssignablePayload fixture = ModelCatalogFixtures.replaceActorsForAssignablePayload();

        assertThat(ReplaceActorsForAssignablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryAssignableUsersFilter_shouldEqualItsBuilderCopy() {
        final RepositoryAssignableUsersFilter fixture = ModelCatalogFixtures.repositoryAssignableUsersFilter();

        assertThat(RepositoryAssignableUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryCodeownersFilter_shouldEqualItsBuilderCopy() {
        final RepositoryCodeownersFilter fixture = ModelCatalogFixtures.repositoryCodeownersFilter();

        assertThat(RepositoryCodeownersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryCollaboratorsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryCollaboratorsFilter fixture = ModelCatalogFixtures.repositoryCollaboratorsFilter();

        assertThat(RepositoryCollaboratorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryDependencyGraphManifestsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryDependencyGraphManifestsFilter fixture =
                ModelCatalogFixtures.repositoryDependencyGraphManifestsFilter();

        assertThat(RepositoryDependencyGraphManifestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryDeploymentsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryDeploymentsFilter fixture = ModelCatalogFixtures.repositoryDeploymentsFilter();

        assertThat(RepositoryDeploymentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryDiscussionCategoriesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryDiscussionCategoriesFilter fixture =
                ModelCatalogFixtures.repositoryDiscussionCategoriesFilter();

        assertThat(RepositoryDiscussionCategoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryDiscussionsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryDiscussionsFilter fixture = ModelCatalogFixtures.repositoryDiscussionsFilter();

        assertThat(RepositoryDiscussionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryEnvironmentsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryEnvironmentsFilter fixture = ModelCatalogFixtures.repositoryEnvironmentsFilter();

        assertThat(RepositoryEnvironmentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryForksFilter_shouldEqualItsBuilderCopy() {
        final RepositoryForksFilter fixture = ModelCatalogFixtures.repositoryForksFilter();

        assertThat(RepositoryForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryIdConditionTargetInput_shouldEqualItsBuilderCopy() {
        final RepositoryIdConditionTargetInput fixture = ModelCatalogFixtures.repositoryIdConditionTargetInput();

        assertThat(RepositoryIdConditionTargetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryInfoShortDescriptionHTMLFilter_shouldEqualItsBuilderCopy() {
        final RepositoryInfoShortDescriptionHTMLFilter fixture =
                ModelCatalogFixtures.repositoryInfoShortDescriptionHTMLFilter();

        assertThat(RepositoryInfoShortDescriptionHTMLFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryInvitationOrder_shouldEqualItsBuilderCopy() {
        final RepositoryInvitationOrder fixture = ModelCatalogFixtures.repositoryInvitationOrder();

        assertThat(RepositoryInvitationOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryIssueFieldsFilter fixture = ModelCatalogFixtures.repositoryIssueFieldsFilter();

        assertThat(RepositoryIssueFieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryIssueTypesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryIssueTypesFilter fixture = ModelCatalogFixtures.repositoryIssueTypesFilter();

        assertThat(RepositoryIssueTypesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryIssuesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryIssuesFilter fixture = ModelCatalogFixtures.repositoryIssuesFilter();

        assertThat(RepositoryIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryLabelsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryLabelsFilter fixture = ModelCatalogFixtures.repositoryLabelsFilter();

        assertThat(RepositoryLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryLanguagesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryLanguagesFilter fixture = ModelCatalogFixtures.repositoryLanguagesFilter();

        assertThat(RepositoryLanguagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryMentionableUsersFilter_shouldEqualItsBuilderCopy() {
        final RepositoryMentionableUsersFilter fixture = ModelCatalogFixtures.repositoryMentionableUsersFilter();

        assertThat(RepositoryMentionableUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryMergeQueueFilter_shouldEqualItsBuilderCopy() {
        final RepositoryMergeQueueFilter fixture = ModelCatalogFixtures.repositoryMergeQueueFilter();

        assertThat(RepositoryMergeQueueFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryMigrationOrder_shouldEqualItsBuilderCopy() {
        final RepositoryMigrationOrder fixture = ModelCatalogFixtures.repositoryMigrationOrder();

        assertThat(RepositoryMigrationOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryMilestonesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryMilestonesFilter fixture = ModelCatalogFixtures.repositoryMilestonesFilter();

        assertThat(RepositoryMilestonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryNameConditionTargetInput_shouldEqualItsBuilderCopy() {
        final RepositoryNameConditionTargetInput fixture = ModelCatalogFixtures.repositoryNameConditionTargetInput();

        assertThat(RepositoryNameConditionTargetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryObjectFilter_shouldEqualItsBuilderCopy() {
        final RepositoryObjectFilter fixture = ModelCatalogFixtures.repositoryObjectFilter();

        assertThat(RepositoryObjectFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryOrder_shouldEqualItsBuilderCopy() {
        final RepositoryOrder fixture = ModelCatalogFixtures.repositoryOrder();

        assertThat(RepositoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryOwnerAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final RepositoryOwnerAvatarUrlFilter fixture = ModelCatalogFixtures.repositoryOwnerAvatarUrlFilter();

        assertThat(RepositoryOwnerAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryOwnerRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryOwnerRepositoriesFilter fixture = ModelCatalogFixtures.repositoryOwnerRepositoriesFilter();

        assertThat(RepositoryOwnerRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryOwnerRepositoryFilter_shouldEqualItsBuilderCopy() {
        final RepositoryOwnerRepositoryFilter fixture = ModelCatalogFixtures.repositoryOwnerRepositoryFilter();

        assertThat(RepositoryOwnerRepositoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryPackagesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryPackagesFilter fixture = ModelCatalogFixtures.repositoryPackagesFilter();

        assertThat(RepositoryPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryPinnedEnvironmentsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryPinnedEnvironmentsFilter fixture = ModelCatalogFixtures.repositoryPinnedEnvironmentsFilter();

        assertThat(RepositoryPinnedEnvironmentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryPinnedIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryPinnedIssueFieldsFilter fixture = ModelCatalogFixtures.repositoryPinnedIssueFieldsFilter();

        assertThat(RepositoryPinnedIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryProjectsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryProjectsFilter fixture = ModelCatalogFixtures.repositoryProjectsFilter();

        assertThat(RepositoryProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final RepositoryProjectsV2Filter fixture = ModelCatalogFixtures.repositoryProjectsV2Filter();

        assertThat(RepositoryProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryPropertyConditionTargetInput_shouldEqualItsBuilderCopy() {
        final RepositoryPropertyConditionTargetInput fixture =
                ModelCatalogFixtures.repositoryPropertyConditionTargetInput();

        assertThat(RepositoryPropertyConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryPullRequestsFilter fixture = ModelCatalogFixtures.repositoryPullRequestsFilter();

        assertThat(RepositoryPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRefsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryRefsFilter fixture = ModelCatalogFixtures.repositoryRefsFilter();

        assertThat(RepositoryRefsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryReleasesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryReleasesFilter fixture = ModelCatalogFixtures.repositoryReleasesFilter();

        assertThat(RepositoryReleasesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleConditionsInput_shouldEqualItsBuilderCopy() {
        final RepositoryRuleConditionsInput fixture = ModelCatalogFixtures.repositoryRuleConditionsInput();

        assertThat(RepositoryRuleConditionsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleInput_shouldEqualItsBuilderCopy() {
        final RepositoryRuleInput fixture = ModelCatalogFixtures.repositoryRuleInput();

        assertThat(RepositoryRuleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleOrder_shouldEqualItsBuilderCopy() {
        final RepositoryRuleOrder fixture = ModelCatalogFixtures.repositoryRuleOrder();

        assertThat(RepositoryRuleOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetBypassActorInput_shouldEqualItsBuilderCopy() {
        final RepositoryRulesetBypassActorInput fixture = ModelCatalogFixtures.repositoryRulesetBypassActorInput();

        assertThat(RepositoryRulesetBypassActorInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetFilter_shouldEqualItsBuilderCopy() {
        final RepositoryRulesetFilter fixture = ModelCatalogFixtures.repositoryRulesetFilter();

        assertThat(RepositoryRulesetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetRulesFilter_shouldEqualItsBuilderCopy() {
        final RepositoryRulesetRulesFilter fixture = ModelCatalogFixtures.repositoryRulesetRulesFilter();

        assertThat(RepositoryRulesetRulesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryRulesetsFilter fixture = ModelCatalogFixtures.repositoryRulesetsFilter();

        assertThat(RepositoryRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryShortDescriptionHTMLFilter_shouldEqualItsBuilderCopy() {
        final RepositoryShortDescriptionHTMLFilter fixture =
                ModelCatalogFixtures.repositoryShortDescriptionHTMLFilter();

        assertThat(RepositoryShortDescriptionHTMLFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryStargazersFilter_shouldEqualItsBuilderCopy() {
        final RepositoryStargazersFilter fixture = ModelCatalogFixtures.repositoryStargazersFilter();

        assertThat(RepositoryStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositorySuggestedActorsFilter_shouldEqualItsBuilderCopy() {
        final RepositorySuggestedActorsFilter fixture = ModelCatalogFixtures.repositorySuggestedActorsFilter();

        assertThat(RepositorySuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryVulnerabilityAlertsFilter_shouldEqualItsBuilderCopy() {
        final RepositoryVulnerabilityAlertsFilter fixture = ModelCatalogFixtures.repositoryVulnerabilityAlertsFilter();

        assertThat(RepositoryVulnerabilityAlertsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reprioritizeSubIssuePayload_shouldEqualItsBuilderCopy() {
        final ReprioritizeSubIssuePayload fixture = ModelCatalogFixtures.reprioritizeSubIssuePayload();

        assertThat(ReprioritizeSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void requestCopilotCodeReviewPayload_shouldEqualItsBuilderCopy() {
        final RequestCopilotCodeReviewPayload fixture = ModelCatalogFixtures.requestCopilotCodeReviewPayload();

        assertThat(RequestCopilotCodeReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void requestReviewsByLoginPayload_shouldEqualItsBuilderCopy() {
        final RequestReviewsByLoginPayload fixture = ModelCatalogFixtures.requestReviewsByLoginPayload();

        assertThat(RequestReviewsByLoginPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void requestReviewsPayload_shouldEqualItsBuilderCopy() {
        final RequestReviewsPayload fixture = ModelCatalogFixtures.requestReviewsPayload();

        assertThat(RequestReviewsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void requiredDeploymentsParametersInput_shouldEqualItsBuilderCopy() {
        final RequiredDeploymentsParametersInput fixture = ModelCatalogFixtures.requiredDeploymentsParametersInput();

        assertThat(RequiredDeploymentsParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void requiredReviewerConfigurationInput_shouldEqualItsBuilderCopy() {
        final RequiredReviewerConfigurationInput fixture = ModelCatalogFixtures.requiredReviewerConfigurationInput();

        assertThat(RequiredReviewerConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void requiredStatusCheckInput_shouldEqualItsBuilderCopy() {
        final RequiredStatusCheckInput fixture = ModelCatalogFixtures.requiredStatusCheckInput();

        assertThat(RequiredStatusCheckInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void requiredStatusChecksParametersInput_shouldEqualItsBuilderCopy() {
        final RequiredStatusChecksParametersInput fixture = ModelCatalogFixtures.requiredStatusChecksParametersInput();

        assertThat(RequiredStatusChecksParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void rerequestCheckSuitePayload_shouldEqualItsBuilderCopy() {
        final RerequestCheckSuitePayload fixture = ModelCatalogFixtures.rerequestCheckSuitePayload();

        assertThat(RerequestCheckSuitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rerequestReviewsPayload_shouldEqualItsBuilderCopy() {
        final RerequestReviewsPayload fixture = ModelCatalogFixtures.rerequestReviewsPayload();

        assertThat(RerequestReviewsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void resolveReviewThreadPayload_shouldEqualItsBuilderCopy() {
        final ResolveReviewThreadPayload fixture = ModelCatalogFixtures.resolveReviewThreadPayload();

        assertThat(ResolveReviewThreadPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void retireSponsorsTierPayload_shouldEqualItsBuilderCopy() {
        final RetireSponsorsTierPayload fixture = ModelCatalogFixtures.retireSponsorsTierPayload();

        assertThat(RetireSponsorsTierPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void revertPullRequestPayload_shouldEqualItsBuilderCopy() {
        final RevertPullRequestPayload fixture = ModelCatalogFixtures.revertPullRequestPayload();

        assertThat(RevertPullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void revokeEnterpriseOrganizationsMigratorRolePayload_shouldEqualItsBuilderCopy() {
        final RevokeEnterpriseOrganizationsMigratorRolePayload fixture =
                ModelCatalogFixtures.revokeEnterpriseOrganizationsMigratorRolePayload();

        assertThat(RevokeEnterpriseOrganizationsMigratorRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeMigratorRolePayload_shouldEqualItsBuilderCopy() {
        final RevokeMigratorRolePayload fixture = ModelCatalogFixtures.revokeMigratorRolePayload();

        assertThat(RevokeMigratorRolePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleParametersInput_shouldEqualItsBuilderCopy() {
        final RuleParametersInput fixture = ModelCatalogFixtures.ruleParametersInput();

        assertThat(RuleParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void savedReplyOrder_shouldEqualItsBuilderCopy() {
        final SavedReplyOrder fixture = ModelCatalogFixtures.savedReplyOrder();

        assertThat(SavedReplyOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void securityAdvisoryIdentifierFilter_shouldEqualItsBuilderCopy() {
        final SecurityAdvisoryIdentifierFilter fixture = ModelCatalogFixtures.securityAdvisoryIdentifierFilter();

        assertThat(SecurityAdvisoryIdentifierFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void securityAdvisoryOrder_shouldEqualItsBuilderCopy() {
        final SecurityAdvisoryOrder fixture = ModelCatalogFixtures.securityAdvisoryOrder();

        assertThat(SecurityAdvisoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void securityAdvisoryVulnerabilitiesFilter_shouldEqualItsBuilderCopy() {
        final SecurityAdvisoryVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.securityAdvisoryVulnerabilitiesFilter();

        assertThat(SecurityAdvisoryVulnerabilitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void securityVulnerabilityOrder_shouldEqualItsBuilderCopy() {
        final SecurityVulnerabilityOrder fixture = ModelCatalogFixtures.securityVulnerabilityOrder();

        assertThat(SecurityVulnerabilityOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setEnterpriseIdentityProviderPayload_shouldEqualItsBuilderCopy() {
        final SetEnterpriseIdentityProviderPayload fixture =
                ModelCatalogFixtures.setEnterpriseIdentityProviderPayload();

        assertThat(SetEnterpriseIdentityProviderPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setIssueFieldValuePayload_shouldEqualItsBuilderCopy() {
        final SetIssueFieldValuePayload fixture = ModelCatalogFixtures.setIssueFieldValuePayload();

        assertThat(SetIssueFieldValuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setIssueStatusPayload_shouldEqualItsBuilderCopy() {
        final SetIssueStatusPayload fixture = ModelCatalogFixtures.setIssueStatusPayload();

        assertThat(SetIssueStatusPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setOrganizationInteractionLimitPayload_shouldEqualItsBuilderCopy() {
        final SetOrganizationInteractionLimitPayload fixture =
                ModelCatalogFixtures.setOrganizationInteractionLimitPayload();

        assertThat(SetOrganizationInteractionLimitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepositoryCustomPropertyValuesPayload_shouldEqualItsBuilderCopy() {
        final SetRepositoryCustomPropertyValuesPayload fixture =
                ModelCatalogFixtures.setRepositoryCustomPropertyValuesPayload();

        assertThat(SetRepositoryCustomPropertyValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepositoryInteractionLimitPayload_shouldEqualItsBuilderCopy() {
        final SetRepositoryInteractionLimitPayload fixture =
                ModelCatalogFixtures.setRepositoryInteractionLimitPayload();

        assertThat(SetRepositoryInteractionLimitPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setUserInteractionLimitPayload_shouldEqualItsBuilderCopy() {
        final SetUserInteractionLimitPayload fixture = ModelCatalogFixtures.setUserInteractionLimitPayload();

        assertThat(SetUserInteractionLimitPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorAndLifetimeValueOrder_shouldEqualItsBuilderCopy() {
        final SponsorAndLifetimeValueOrder fixture = ModelCatalogFixtures.sponsorAndLifetimeValueOrder();

        assertThat(SponsorAndLifetimeValueOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorOrder_shouldEqualItsBuilderCopy() {
        final SponsorOrder fixture = ModelCatalogFixtures.sponsorOrder();

        assertThat(SponsorOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorableLifetimeReceivedSponsorshipValuesFilter_shouldEqualItsBuilderCopy() {
        final SponsorableLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.sponsorableLifetimeReceivedSponsorshipValuesFilter();

        assertThat(SponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableOrder_shouldEqualItsBuilderCopy() {
        final SponsorableOrder fixture = ModelCatalogFixtures.sponsorableOrder();

        assertThat(SponsorableOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsoringFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsoringFilter fixture = ModelCatalogFixtures.sponsorableSponsoringFilter();

        assertThat(SponsorableSponsoringFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorsActivitiesFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorsActivitiesFilter fixture = ModelCatalogFixtures.sponsorableSponsorsActivitiesFilter();

        assertThat(SponsorableSponsorsActivitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorsFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorsFilter fixture = ModelCatalogFixtures.sponsorableSponsorsFilter();

        assertThat(SponsorableSponsorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorshipForViewerAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipForViewerAsSponsorFilter();

        assertThat(SponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorshipForViewerAsSponsorableFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipForViewerAsSponsorableFilter();

        assertThat(SponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorshipNewslettersFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorshipNewslettersFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipNewslettersFilter();

        assertThat(SponsorableSponsorshipNewslettersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorshipsAsMaintainerFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorshipsAsMaintainerFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipsAsMaintainerFilter();

        assertThat(SponsorableSponsorshipsAsMaintainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableSponsorshipsAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final SponsorableSponsorshipsAsSponsorFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipsAsSponsorFilter();

        assertThat(SponsorableSponsorshipsAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorableTotalSponsorshipAmountAsSponsorInCentsFilter_shouldEqualItsBuilderCopy() {
        final SponsorableTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.sponsorableTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(SponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorsActivityOrder_shouldEqualItsBuilderCopy() {
        final SponsorsActivityOrder fixture = ModelCatalogFixtures.sponsorsActivityOrder();

        assertThat(SponsorsActivityOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorsListingFeaturedItemsFilter_shouldEqualItsBuilderCopy() {
        final SponsorsListingFeaturedItemsFilter fixture = ModelCatalogFixtures.sponsorsListingFeaturedItemsFilter();

        assertThat(SponsorsListingFeaturedItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorsListingTiersFilter_shouldEqualItsBuilderCopy() {
        final SponsorsListingTiersFilter fixture = ModelCatalogFixtures.sponsorsListingTiersFilter();

        assertThat(SponsorsListingTiersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorsTierAdminInfoSponsorshipsFilter_shouldEqualItsBuilderCopy() {
        final SponsorsTierAdminInfoSponsorshipsFilter fixture =
                ModelCatalogFixtures.sponsorsTierAdminInfoSponsorshipsFilter();

        assertThat(SponsorsTierAdminInfoSponsorshipsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void sponsorsTierOrder_shouldEqualItsBuilderCopy() {
        final SponsorsTierOrder fixture = ModelCatalogFixtures.sponsorsTierOrder();

        assertThat(SponsorsTierOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorshipNewsletterOrder_shouldEqualItsBuilderCopy() {
        final SponsorshipNewsletterOrder fixture = ModelCatalogFixtures.sponsorshipNewsletterOrder();

        assertThat(SponsorshipNewsletterOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void sponsorshipOrder_shouldEqualItsBuilderCopy() {
        final SponsorshipOrder fixture = ModelCatalogFixtures.sponsorshipOrder();

        assertThat(SponsorshipOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void starOrder_shouldEqualItsBuilderCopy() {
        final StarOrder fixture = ModelCatalogFixtures.starOrder();

        assertThat(StarOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void starrableStargazersFilter_shouldEqualItsBuilderCopy() {
        final StarrableStargazersFilter fixture = ModelCatalogFixtures.starrableStargazersFilter();

        assertThat(StarrableStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void startOrganizationMigrationPayload_shouldEqualItsBuilderCopy() {
        final StartOrganizationMigrationPayload fixture = ModelCatalogFixtures.startOrganizationMigrationPayload();

        assertThat(StartOrganizationMigrationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void startRepositoryMigrationPayload_shouldEqualItsBuilderCopy() {
        final StartRepositoryMigrationPayload fixture = ModelCatalogFixtures.startRepositoryMigrationPayload();

        assertThat(StartRepositoryMigrationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void statusCheckConfigurationInput_shouldEqualItsBuilderCopy() {
        final StatusCheckConfigurationInput fixture = ModelCatalogFixtures.statusCheckConfigurationInput();

        assertThat(StatusCheckConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void statusContextAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final StatusContextAvatarUrlFilter fixture = ModelCatalogFixtures.statusContextAvatarUrlFilter();

        assertThat(StatusContextAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void statusContextIsRequiredFilter_shouldEqualItsBuilderCopy() {
        final StatusContextIsRequiredFilter fixture = ModelCatalogFixtures.statusContextIsRequiredFilter();

        assertThat(StatusContextIsRequiredFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void submitPullRequestReviewPayload_shouldEqualItsBuilderCopy() {
        final SubmitPullRequestReviewPayload fixture = ModelCatalogFixtures.submitPullRequestReviewPayload();

        assertThat(SubmitPullRequestReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void tagNamePatternParametersInput_shouldEqualItsBuilderCopy() {
        final TagNamePatternParametersInput fixture = ModelCatalogFixtures.tagNamePatternParametersInput();

        assertThat(TagNamePatternParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void teamAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final TeamAvatarUrlFilter fixture = ModelCatalogFixtures.teamAvatarUrlFilter();

        assertThat(TeamAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamChildTeamsFilter_shouldEqualItsBuilderCopy() {
        final TeamChildTeamsFilter fixture = ModelCatalogFixtures.teamChildTeamsFilter();

        assertThat(TeamChildTeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamMemberOrder_shouldEqualItsBuilderCopy() {
        final TeamMemberOrder fixture = ModelCatalogFixtures.teamMemberOrder();

        assertThat(TeamMemberOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamMemberStatusesFilter_shouldEqualItsBuilderCopy() {
        final TeamMemberStatusesFilter fixture = ModelCatalogFixtures.teamMemberStatusesFilter();

        assertThat(TeamMemberStatusesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamMembersFilter_shouldEqualItsBuilderCopy() {
        final TeamMembersFilter fixture = ModelCatalogFixtures.teamMembersFilter();

        assertThat(TeamMembersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamOrder_shouldEqualItsBuilderCopy() {
        final TeamOrder fixture = ModelCatalogFixtures.teamOrder();

        assertThat(TeamOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final TeamProjectsV2Filter fixture = ModelCatalogFixtures.teamProjectsV2Filter();

        assertThat(TeamProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final TeamRepositoriesFilter fixture = ModelCatalogFixtures.teamRepositoriesFilter();

        assertThat(TeamRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamRepositoryOrder_shouldEqualItsBuilderCopy() {
        final TeamRepositoryOrder fixture = ModelCatalogFixtures.teamRepositoryOrder();

        assertThat(TeamRepositoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicRelatedTopicsFilter_shouldEqualItsBuilderCopy() {
        final TopicRelatedTopicsFilter fixture = ModelCatalogFixtures.topicRelatedTopicsFilter();

        assertThat(TopicRelatedTopicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final TopicRepositoriesFilter fixture = ModelCatalogFixtures.topicRepositoriesFilter();

        assertThat(TopicRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicStargazersFilter_shouldEqualItsBuilderCopy() {
        final TopicStargazersFilter fixture = ModelCatalogFixtures.topicStargazersFilter();

        assertThat(TopicStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void transferEnterpriseOrganizationPayload_shouldEqualItsBuilderCopy() {
        final TransferEnterpriseOrganizationPayload fixture =
                ModelCatalogFixtures.transferEnterpriseOrganizationPayload();

        assertThat(TransferEnterpriseOrganizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void transferIssuePayload_shouldEqualItsBuilderCopy() {
        final TransferIssuePayload fixture = ModelCatalogFixtures.transferIssuePayload();

        assertThat(TransferIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unarchiveProjectV2ItemPayload_shouldEqualItsBuilderCopy() {
        final UnarchiveProjectV2ItemPayload fixture = ModelCatalogFixtures.unarchiveProjectV2ItemPayload();

        assertThat(UnarchiveProjectV2ItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unarchivePullRequestPayload_shouldEqualItsBuilderCopy() {
        final UnarchivePullRequestPayload fixture = ModelCatalogFixtures.unarchivePullRequestPayload();

        assertThat(UnarchivePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unarchiveRepositoryPayload_shouldEqualItsBuilderCopy() {
        final UnarchiveRepositoryPayload fixture = ModelCatalogFixtures.unarchiveRepositoryPayload();

        assertThat(UnarchiveRepositoryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unfollowOrganizationPayload_shouldEqualItsBuilderCopy() {
        final UnfollowOrganizationPayload fixture = ModelCatalogFixtures.unfollowOrganizationPayload();

        assertThat(UnfollowOrganizationPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unfollowUserPayload_shouldEqualItsBuilderCopy() {
        final UnfollowUserPayload fixture = ModelCatalogFixtures.unfollowUserPayload();

        assertThat(UnfollowUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unlinkProjectV2FromRepositoryPayload_shouldEqualItsBuilderCopy() {
        final UnlinkProjectV2FromRepositoryPayload fixture =
                ModelCatalogFixtures.unlinkProjectV2FromRepositoryPayload();

        assertThat(UnlinkProjectV2FromRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unlinkProjectV2FromTeamPayload_shouldEqualItsBuilderCopy() {
        final UnlinkProjectV2FromTeamPayload fixture = ModelCatalogFixtures.unlinkProjectV2FromTeamPayload();

        assertThat(UnlinkProjectV2FromTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unlinkRepositoryFromProjectPayload_shouldEqualItsBuilderCopy() {
        final UnlinkRepositoryFromProjectPayload fixture = ModelCatalogFixtures.unlinkRepositoryFromProjectPayload();

        assertThat(UnlinkRepositoryFromProjectPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unlockLockablePayload_shouldEqualItsBuilderCopy() {
        final UnlockLockablePayload fixture = ModelCatalogFixtures.unlockLockablePayload();

        assertThat(UnlockLockablePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unmarkDiscussionCommentAsAnswerPayload_shouldEqualItsBuilderCopy() {
        final UnmarkDiscussionCommentAsAnswerPayload fixture =
                ModelCatalogFixtures.unmarkDiscussionCommentAsAnswerPayload();

        assertThat(UnmarkDiscussionCommentAsAnswerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void unmarkFileAsViewedPayload_shouldEqualItsBuilderCopy() {
        final UnmarkFileAsViewedPayload fixture = ModelCatalogFixtures.unmarkFileAsViewedPayload();

        assertThat(UnmarkFileAsViewedPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unmarkIssueAsDuplicatePayload_shouldEqualItsBuilderCopy() {
        final UnmarkIssueAsDuplicatePayload fixture = ModelCatalogFixtures.unmarkIssueAsDuplicatePayload();

        assertThat(UnmarkIssueAsDuplicatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unmarkProjectV2AsTemplatePayload_shouldEqualItsBuilderCopy() {
        final UnmarkProjectV2AsTemplatePayload fixture = ModelCatalogFixtures.unmarkProjectV2AsTemplatePayload();

        assertThat(UnmarkProjectV2AsTemplatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void unminimizeCommentPayload_shouldEqualItsBuilderCopy() {
        final UnminimizeCommentPayload fixture = ModelCatalogFixtures.unminimizeCommentPayload();

        assertThat(UnminimizeCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unpinIssueCommentPayload_shouldEqualItsBuilderCopy() {
        final UnpinIssueCommentPayload fixture = ModelCatalogFixtures.unpinIssueCommentPayload();

        assertThat(UnpinIssueCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unpinIssuePayload_shouldEqualItsBuilderCopy() {
        final UnpinIssuePayload fixture = ModelCatalogFixtures.unpinIssuePayload();

        assertThat(UnpinIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unresolveReviewThreadPayload_shouldEqualItsBuilderCopy() {
        final UnresolveReviewThreadPayload fixture = ModelCatalogFixtures.unresolveReviewThreadPayload();

        assertThat(UnresolveReviewThreadPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionRulePayload_shouldEqualItsBuilderCopy() {
        final UpdateBranchProtectionRulePayload fixture = ModelCatalogFixtures.updateBranchProtectionRulePayload();

        assertThat(UpdateBranchProtectionRulePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCheckRunPayload_shouldEqualItsBuilderCopy() {
        final UpdateCheckRunPayload fixture = ModelCatalogFixtures.updateCheckRunPayload();

        assertThat(UpdateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCheckSuitePreferencesPayload_shouldEqualItsBuilderCopy() {
        final UpdateCheckSuitePreferencesPayload fixture = ModelCatalogFixtures.updateCheckSuitePreferencesPayload();

        assertThat(UpdateCheckSuitePreferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateDiscussionCommentPayload_shouldEqualItsBuilderCopy() {
        final UpdateDiscussionCommentPayload fixture = ModelCatalogFixtures.updateDiscussionCommentPayload();

        assertThat(UpdateDiscussionCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateDiscussionPayload_shouldEqualItsBuilderCopy() {
        final UpdateDiscussionPayload fixture = ModelCatalogFixtures.updateDiscussionPayload();

        assertThat(UpdateDiscussionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAdministratorRolePayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseAdministratorRolePayload fixture =
                ModelCatalogFixtures.updateEnterpriseAdministratorRolePayload();

        assertThat(UpdateEnterpriseAdministratorRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAllowPrivateRepositoryForkingSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseAllowPrivateRepositoryForkingSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseAllowPrivateRepositoryForkingSettingPayload();

        assertThat(UpdateEnterpriseAllowPrivateRepositoryForkingSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseCopilotCodeReviewPolicyPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseCopilotCodeReviewPolicyPayload fixture =
                ModelCatalogFixtures.updateEnterpriseCopilotCodeReviewPolicyPayload();

        assertThat(UpdateEnterpriseCopilotCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseDefaultRepositoryPermissionSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseDefaultRepositoryPermissionSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseDefaultRepositoryPermissionSettingPayload();

        assertThat(UpdateEnterpriseDefaultRepositoryPermissionSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseDeployKeySettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseDeployKeySettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseDeployKeySettingPayload();

        assertThat(UpdateEnterpriseDeployKeySettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayload();

        assertThat(UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanCreateRepositoriesSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanCreateRepositoriesSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanCreateRepositoriesSettingPayload();

        assertThat(UpdateEnterpriseMembersCanCreateRepositoriesSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanDeleteIssuesSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanDeleteIssuesSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanDeleteIssuesSettingPayload();

        assertThat(UpdateEnterpriseMembersCanDeleteIssuesSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanDeleteRepositoriesSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanDeleteRepositoriesSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanDeleteRepositoriesSettingPayload();

        assertThat(UpdateEnterpriseMembersCanDeleteRepositoriesSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanInviteCollaboratorsSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanInviteCollaboratorsSettingPayload();

        assertThat(UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanMakePurchasesSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanMakePurchasesSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanMakePurchasesSettingPayload();

        assertThat(UpdateEnterpriseMembersCanMakePurchasesSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload();

        assertThat(UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseMembersCanViewDependencyInsightsSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseMembersCanViewDependencyInsightsSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanViewDependencyInsightsSettingPayload();

        assertThat(UpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseOrganizationProjectsSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseOrganizationProjectsSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseOrganizationProjectsSettingPayload();

        assertThat(UpdateEnterpriseOrganizationProjectsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseOwnerOrganizationRolePayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseOwnerOrganizationRolePayload fixture =
                ModelCatalogFixtures.updateEnterpriseOwnerOrganizationRolePayload();

        assertThat(UpdateEnterpriseOwnerOrganizationRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseProfilePayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseProfilePayload fixture = ModelCatalogFixtures.updateEnterpriseProfilePayload();

        assertThat(UpdateEnterpriseProfilePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseRepositoryProjectsSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseRepositoryProjectsSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseRepositoryProjectsSettingPayload();

        assertThat(UpdateEnterpriseRepositoryProjectsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayload();

        assertThat(UpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTwoFactorAuthenticationRequiredSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnterpriseTwoFactorAuthenticationRequiredSettingPayload fixture =
                ModelCatalogFixtures.updateEnterpriseTwoFactorAuthenticationRequiredSettingPayload();

        assertThat(UpdateEnterpriseTwoFactorAuthenticationRequiredSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final UpdateEnvironmentPayload fixture = ModelCatalogFixtures.updateEnvironmentPayload();

        assertThat(UpdateEnvironmentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIpAllowListEnabledSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateIpAllowListEnabledSettingPayload fixture =
                ModelCatalogFixtures.updateIpAllowListEnabledSettingPayload();

        assertThat(UpdateIpAllowListEnabledSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIpAllowListEntryPayload_shouldEqualItsBuilderCopy() {
        final UpdateIpAllowListEntryPayload fixture = ModelCatalogFixtures.updateIpAllowListEntryPayload();

        assertThat(UpdateIpAllowListEntryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIpAllowListForInstalledAppsEnabledSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateIpAllowListForInstalledAppsEnabledSettingPayload fixture =
                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingPayload();

        assertThat(UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIpAllowListUserLevelEnforcementEnabledSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateIpAllowListUserLevelEnforcementEnabledSettingPayload fixture =
                ModelCatalogFixtures.updateIpAllowListUserLevelEnforcementEnabledSettingPayload();

        assertThat(UpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIssueCommentPayload_shouldEqualItsBuilderCopy() {
        final UpdateIssueCommentPayload fixture = ModelCatalogFixtures.updateIssueCommentPayload();

        assertThat(UpdateIssueCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final UpdateIssueFieldPayload fixture = ModelCatalogFixtures.updateIssueFieldPayload();

        assertThat(UpdateIssueFieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueFieldValuePayload_shouldEqualItsBuilderCopy() {
        final UpdateIssueFieldValuePayload fixture = ModelCatalogFixtures.updateIssueFieldValuePayload();

        assertThat(UpdateIssueFieldValuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueIssueTypePayload_shouldEqualItsBuilderCopy() {
        final UpdateIssueIssueTypePayload fixture = ModelCatalogFixtures.updateIssueIssueTypePayload();

        assertThat(UpdateIssueIssueTypePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssuePayload_shouldEqualItsBuilderCopy() {
        final UpdateIssuePayload fixture = ModelCatalogFixtures.updateIssuePayload();

        assertThat(UpdateIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueTypePayload_shouldEqualItsBuilderCopy() {
        final UpdateIssueTypePayload fixture = ModelCatalogFixtures.updateIssueTypePayload();

        assertThat(UpdateIssueTypePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateLabelPayload_shouldEqualItsBuilderCopy() {
        final UpdateLabelPayload fixture = ModelCatalogFixtures.updateLabelPayload();

        assertThat(UpdateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateNotificationRestrictionSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateNotificationRestrictionSettingPayload fixture =
                ModelCatalogFixtures.updateNotificationRestrictionSettingPayload();

        assertThat(UpdateNotificationRestrictionSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationAllowPrivateRepositoryForkingSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateOrganizationAllowPrivateRepositoryForkingSettingPayload fixture =
                ModelCatalogFixtures.updateOrganizationAllowPrivateRepositoryForkingSettingPayload();

        assertThat(UpdateOrganizationAllowPrivateRepositoryForkingSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationCopilotCodeReviewPolicyPayload_shouldEqualItsBuilderCopy() {
        final UpdateOrganizationCopilotCodeReviewPolicyPayload fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewPolicyPayload();

        assertThat(UpdateOrganizationCopilotCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationCopilotCodeReviewRunnerConfigurationPayload_shouldEqualItsBuilderCopy() {
        final UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayload fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewRunnerConfigurationPayload();

        assertThat(UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationCopilotCodeReviewSettingsPayload_shouldEqualItsBuilderCopy() {
        final UpdateOrganizationCopilotCodeReviewSettingsPayload fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewSettingsPayload();

        assertThat(UpdateOrganizationCopilotCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationWebCommitSignoffSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateOrganizationWebCommitSignoffSettingPayload fixture =
                ModelCatalogFixtures.updateOrganizationWebCommitSignoffSettingPayload();

        assertThat(UpdateOrganizationWebCommitSignoffSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateParametersInput_shouldEqualItsBuilderCopy() {
        final UpdateParametersInput fixture = ModelCatalogFixtures.updateParametersInput();

        assertThat(UpdateParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePatreonSponsorabilityPayload_shouldEqualItsBuilderCopy() {
        final UpdatePatreonSponsorabilityPayload fixture = ModelCatalogFixtures.updatePatreonSponsorabilityPayload();

        assertThat(UpdatePatreonSponsorabilityPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectCardPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectCardPayload fixture = ModelCatalogFixtures.updateProjectCardPayload();

        assertThat(UpdateProjectCardPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectColumnPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectColumnPayload fixture = ModelCatalogFixtures.updateProjectColumnPayload();

        assertThat(UpdateProjectColumnPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectPayload fixture = ModelCatalogFixtures.updateProjectPayload();

        assertThat(UpdateProjectPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectV2CollaboratorsPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2CollaboratorsPayload fixture = ModelCatalogFixtures.updateProjectV2CollaboratorsPayload();

        assertThat(UpdateProjectV2CollaboratorsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectV2DraftIssuePayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2DraftIssuePayload fixture = ModelCatalogFixtures.updateProjectV2DraftIssuePayload();

        assertThat(UpdateProjectV2DraftIssuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectV2FieldPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2FieldPayload fixture = ModelCatalogFixtures.updateProjectV2FieldPayload();

        assertThat(UpdateProjectV2FieldPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectV2ItemFieldValuePayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2ItemFieldValuePayload fixture =
                ModelCatalogFixtures.updateProjectV2ItemFieldValuePayload();

        assertThat(UpdateProjectV2ItemFieldValuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectV2ItemPositionPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2ItemPositionPayload fixture = ModelCatalogFixtures.updateProjectV2ItemPositionPayload();

        assertThat(UpdateProjectV2ItemPositionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectV2Payload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2Payload fixture = ModelCatalogFixtures.updateProjectV2Payload();

        assertThat(UpdateProjectV2PayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectV2StatusUpdatePayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2StatusUpdatePayload fixture = ModelCatalogFixtures.updateProjectV2StatusUpdatePayload();

        assertThat(UpdateProjectV2StatusUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectV2ViewPayload_shouldEqualItsBuilderCopy() {
        final UpdateProjectV2ViewPayload fixture = ModelCatalogFixtures.updateProjectV2ViewPayload();

        assertThat(UpdateProjectV2ViewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePullRequestBranchPayload_shouldEqualItsBuilderCopy() {
        final UpdatePullRequestBranchPayload fixture = ModelCatalogFixtures.updatePullRequestBranchPayload();

        assertThat(UpdatePullRequestBranchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePullRequestPayload_shouldEqualItsBuilderCopy() {
        final UpdatePullRequestPayload fixture = ModelCatalogFixtures.updatePullRequestPayload();

        assertThat(UpdatePullRequestPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePullRequestReviewCommentPayload_shouldEqualItsBuilderCopy() {
        final UpdatePullRequestReviewCommentPayload fixture =
                ModelCatalogFixtures.updatePullRequestReviewCommentPayload();

        assertThat(UpdatePullRequestReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePullRequestReviewPayload_shouldEqualItsBuilderCopy() {
        final UpdatePullRequestReviewPayload fixture = ModelCatalogFixtures.updatePullRequestReviewPayload();

        assertThat(UpdatePullRequestReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRefPayload_shouldEqualItsBuilderCopy() {
        final UpdateRefPayload fixture = ModelCatalogFixtures.updateRefPayload();

        assertThat(UpdateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRefsPayload_shouldEqualItsBuilderCopy() {
        final UpdateRefsPayload fixture = ModelCatalogFixtures.updateRefsPayload();

        assertThat(UpdateRefsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRepositoryCopilotCodeReviewSettingsPayload_shouldEqualItsBuilderCopy() {
        final UpdateRepositoryCopilotCodeReviewSettingsPayload fixture =
                ModelCatalogFixtures.updateRepositoryCopilotCodeReviewSettingsPayload();

        assertThat(UpdateRepositoryCopilotCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryCustomPropertyPayload_shouldEqualItsBuilderCopy() {
        final UpdateRepositoryCustomPropertyPayload fixture =
                ModelCatalogFixtures.updateRepositoryCustomPropertyPayload();

        assertThat(UpdateRepositoryCustomPropertyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryPayload_shouldEqualItsBuilderCopy() {
        final UpdateRepositoryPayload fixture = ModelCatalogFixtures.updateRepositoryPayload();

        assertThat(UpdateRepositoryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRepositoryRulesetPayload_shouldEqualItsBuilderCopy() {
        final UpdateRepositoryRulesetPayload fixture = ModelCatalogFixtures.updateRepositoryRulesetPayload();

        assertThat(UpdateRepositoryRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryWebCommitSignoffSettingPayload_shouldEqualItsBuilderCopy() {
        final UpdateRepositoryWebCommitSignoffSettingPayload fixture =
                ModelCatalogFixtures.updateRepositoryWebCommitSignoffSettingPayload();

        assertThat(UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSponsorshipPreferencesPayload_shouldEqualItsBuilderCopy() {
        final UpdateSponsorshipPreferencesPayload fixture = ModelCatalogFixtures.updateSponsorshipPreferencesPayload();

        assertThat(UpdateSponsorshipPreferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSubscriptionPayload_shouldEqualItsBuilderCopy() {
        final UpdateSubscriptionPayload fixture = ModelCatalogFixtures.updateSubscriptionPayload();

        assertThat(UpdateSubscriptionPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateTeamReviewAssignmentPayload_shouldEqualItsBuilderCopy() {
        final UpdateTeamReviewAssignmentPayload fixture = ModelCatalogFixtures.updateTeamReviewAssignmentPayload();

        assertThat(UpdateTeamReviewAssignmentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateTeamsRepositoryPayload_shouldEqualItsBuilderCopy() {
        final UpdateTeamsRepositoryPayload fixture = ModelCatalogFixtures.updateTeamsRepositoryPayload();

        assertThat(UpdateTeamsRepositoryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateTopicsPayload_shouldEqualItsBuilderCopy() {
        final UpdateTopicsPayload fixture = ModelCatalogFixtures.updateTopicsPayload();

        assertThat(UpdateTopicsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateUserListPayload_shouldEqualItsBuilderCopy() {
        final UpdateUserListPayload fixture = ModelCatalogFixtures.updateUserListPayload();

        assertThat(UpdateUserListPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateUserListsForItemPayload_shouldEqualItsBuilderCopy() {
        final UpdateUserListsForItemPayload fixture = ModelCatalogFixtures.updateUserListsForItemPayload();

        assertThat(UpdateUserListsForItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userAnyPinnableItemsFilter_shouldEqualItsBuilderCopy() {
        final UserAnyPinnableItemsFilter fixture = ModelCatalogFixtures.userAnyPinnableItemsFilter();

        assertThat(UserAnyPinnableItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userAvatarUrlFilter_shouldEqualItsBuilderCopy() {
        final UserAvatarUrlFilter fixture = ModelCatalogFixtures.userAvatarUrlFilter();

        assertThat(UserAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userContributionsCollectionFilter_shouldEqualItsBuilderCopy() {
        final UserContributionsCollectionFilter fixture = ModelCatalogFixtures.userContributionsCollectionFilter();

        assertThat(UserContributionsCollectionFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userEnterprisesFilter_shouldEqualItsBuilderCopy() {
        final UserEnterprisesFilter fixture = ModelCatalogFixtures.userEnterprisesFilter();

        assertThat(UserEnterprisesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userGistsFilter_shouldEqualItsBuilderCopy() {
        final UserGistsFilter fixture = ModelCatalogFixtures.userGistsFilter();

        assertThat(UserGistsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userHovercardFilter_shouldEqualItsBuilderCopy() {
        final UserHovercardFilter fixture = ModelCatalogFixtures.userHovercardFilter();

        assertThat(UserHovercardFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssueCommentsFilter_shouldEqualItsBuilderCopy() {
        final UserIssueCommentsFilter fixture = ModelCatalogFixtures.userIssueCommentsFilter();

        assertThat(UserIssueCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final UserIssueFieldsFilter fixture = ModelCatalogFixtures.userIssueFieldsFilter();

        assertThat(UserIssueFieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssueTypesFilter_shouldEqualItsBuilderCopy() {
        final UserIssueTypesFilter fixture = ModelCatalogFixtures.userIssueTypesFilter();

        assertThat(UserIssueTypesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userIssuesFilter_shouldEqualItsBuilderCopy() {
        final UserIssuesFilter fixture = ModelCatalogFixtures.userIssuesFilter();

        assertThat(UserIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userLifetimeReceivedSponsorshipValuesFilter_shouldEqualItsBuilderCopy() {
        final UserLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.userLifetimeReceivedSponsorshipValuesFilter();

        assertThat(UserLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userOrganizationsFilter_shouldEqualItsBuilderCopy() {
        final UserOrganizationsFilter fixture = ModelCatalogFixtures.userOrganizationsFilter();

        assertThat(UserOrganizationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userPackagesFilter_shouldEqualItsBuilderCopy() {
        final UserPackagesFilter fixture = ModelCatalogFixtures.userPackagesFilter();

        assertThat(UserPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userPinnableItemsFilter_shouldEqualItsBuilderCopy() {
        final UserPinnableItemsFilter fixture = ModelCatalogFixtures.userPinnableItemsFilter();

        assertThat(UserPinnableItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userPinnedIssueFieldsFilter_shouldEqualItsBuilderCopy() {
        final UserPinnedIssueFieldsFilter fixture = ModelCatalogFixtures.userPinnedIssueFieldsFilter();

        assertThat(UserPinnedIssueFieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userPinnedItemsFilter_shouldEqualItsBuilderCopy() {
        final UserPinnedItemsFilter fixture = ModelCatalogFixtures.userPinnedItemsFilter();

        assertThat(UserPinnedItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userProjectsFilter_shouldEqualItsBuilderCopy() {
        final UserProjectsFilter fixture = ModelCatalogFixtures.userProjectsFilter();

        assertThat(UserProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userProjectsV2Filter_shouldEqualItsBuilderCopy() {
        final UserProjectsV2Filter fixture = ModelCatalogFixtures.userProjectsV2Filter();

        assertThat(UserProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final UserPullRequestsFilter fixture = ModelCatalogFixtures.userPullRequestsFilter();

        assertThat(UserPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userRepositoriesContributedToFilter_shouldEqualItsBuilderCopy() {
        final UserRepositoriesContributedToFilter fixture = ModelCatalogFixtures.userRepositoriesContributedToFilter();

        assertThat(UserRepositoriesContributedToFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final UserRepositoriesFilter fixture = ModelCatalogFixtures.userRepositoriesFilter();

        assertThat(UserRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userRepositoryDiscussionCommentsFilter_shouldEqualItsBuilderCopy() {
        final UserRepositoryDiscussionCommentsFilter fixture =
                ModelCatalogFixtures.userRepositoryDiscussionCommentsFilter();

        assertThat(UserRepositoryDiscussionCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userRepositoryDiscussionsFilter_shouldEqualItsBuilderCopy() {
        final UserRepositoryDiscussionsFilter fixture = ModelCatalogFixtures.userRepositoryDiscussionsFilter();

        assertThat(UserRepositoryDiscussionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userRepositoryFilter_shouldEqualItsBuilderCopy() {
        final UserRepositoryFilter fixture = ModelCatalogFixtures.userRepositoryFilter();

        assertThat(UserRepositoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSavedRepliesFilter_shouldEqualItsBuilderCopy() {
        final UserSavedRepliesFilter fixture = ModelCatalogFixtures.userSavedRepliesFilter();

        assertThat(UserSavedRepliesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSponsoringFilter_shouldEqualItsBuilderCopy() {
        final UserSponsoringFilter fixture = ModelCatalogFixtures.userSponsoringFilter();

        assertThat(UserSponsoringFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSponsorsActivitiesFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorsActivitiesFilter fixture = ModelCatalogFixtures.userSponsorsActivitiesFilter();

        assertThat(UserSponsorsActivitiesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSponsorsFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorsFilter fixture = ModelCatalogFixtures.userSponsorsFilter();

        assertThat(UserSponsorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSponsorshipForViewerAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.userSponsorshipForViewerAsSponsorFilter();

        assertThat(UserSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userSponsorshipForViewerAsSponsorableFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.userSponsorshipForViewerAsSponsorableFilter();

        assertThat(UserSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userSponsorshipNewslettersFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorshipNewslettersFilter fixture = ModelCatalogFixtures.userSponsorshipNewslettersFilter();

        assertThat(UserSponsorshipNewslettersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userSponsorshipsAsMaintainerFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorshipsAsMaintainerFilter fixture = ModelCatalogFixtures.userSponsorshipsAsMaintainerFilter();

        assertThat(UserSponsorshipsAsMaintainerFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userSponsorshipsAsSponsorFilter_shouldEqualItsBuilderCopy() {
        final UserSponsorshipsAsSponsorFilter fixture = ModelCatalogFixtures.userSponsorshipsAsSponsorFilter();

        assertThat(UserSponsorshipsAsSponsorFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userStarredRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final UserStarredRepositoriesFilter fixture = ModelCatalogFixtures.userStarredRepositoriesFilter();

        assertThat(UserStarredRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userStatusOrder_shouldEqualItsBuilderCopy() {
        final UserStatusOrder fixture = ModelCatalogFixtures.userStatusOrder();

        assertThat(UserStatusOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userTopRepositoriesFilter_shouldEqualItsBuilderCopy() {
        final UserTopRepositoriesFilter fixture = ModelCatalogFixtures.userTopRepositoriesFilter();

        assertThat(UserTopRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userTotalSponsorshipAmountAsSponsorInCentsFilter_shouldEqualItsBuilderCopy() {
        final UserTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.userTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(UserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userWatchingFilter_shouldEqualItsBuilderCopy() {
        final UserWatchingFilter fixture = ModelCatalogFixtures.userWatchingFilter();

        assertThat(UserWatchingFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void verifiableDomainOrder_shouldEqualItsBuilderCopy() {
        final VerifiableDomainOrder fixture = ModelCatalogFixtures.verifiableDomainOrder();

        assertThat(VerifiableDomainOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void verifyVerifiableDomainPayload_shouldEqualItsBuilderCopy() {
        final VerifyVerifiableDomainPayload fixture = ModelCatalogFixtures.verifyVerifiableDomainPayload();

        assertThat(VerifyVerifiableDomainPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void workflowFileReferenceInput_shouldEqualItsBuilderCopy() {
        final WorkflowFileReferenceInput fixture = ModelCatalogFixtures.workflowFileReferenceInput();

        assertThat(WorkflowFileReferenceInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowRunOrder_shouldEqualItsBuilderCopy() {
        final WorkflowRunOrder fixture = ModelCatalogFixtures.workflowRunOrder();

        assertThat(WorkflowRunOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowRunsFilter_shouldEqualItsBuilderCopy() {
        final WorkflowRunsFilter fixture = ModelCatalogFixtures.workflowRunsFilter();

        assertThat(WorkflowRunsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowsParametersInput_shouldEqualItsBuilderCopy() {
        final WorkflowsParametersInput fixture = ModelCatalogFixtures.workflowsParametersInput();

        assertThat(WorkflowsParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
