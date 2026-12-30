package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@SuppressWarnings("PMD.NcssCount")
@UnitTest
class ModelCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAbortQueuedMigrationsInputIsCopied() {
        final GitHubAbortQueuedMigrationsInput fixture = ModelCatalogFixtures.abortQueuedMigrationsInput();

        assertThat(GitHubAbortQueuedMigrationsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAbortRepositoryMigrationInputIsCopied() {
        final GitHubAbortRepositoryMigrationInput fixture = ModelCatalogFixtures.abortRepositoryMigrationInput();

        assertThat(GitHubAbortRepositoryMigrationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAcceptEnterpriseAdministratorInvitationInputIsCopied() {
        final GitHubAcceptEnterpriseAdministratorInvitationInput fixture =
                ModelCatalogFixtures.acceptEnterpriseAdministratorInvitationInput();

        assertThat(GitHubAcceptEnterpriseAdministratorInvitationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAcceptEnterpriseMemberInvitationInputIsCopied() {
        final GitHubAcceptEnterpriseMemberInvitationInput fixture =
                ModelCatalogFixtures.acceptEnterpriseMemberInvitationInput();

        assertThat(GitHubAcceptEnterpriseMemberInvitationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAcceptTopicSuggestionInputIsCopied() {
        final GitHubAcceptTopicSuggestionInput fixture = ModelCatalogFixtures.acceptTopicSuggestionInput();

        assertThat(GitHubAcceptTopicSuggestionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAccessUserNamespaceRepositoryInputIsCopied() {
        final GitHubAccessUserNamespaceRepositoryInput fixture =
                ModelCatalogFixtures.accessUserNamespaceRepositoryInput();

        assertThat(GitHubAccessUserNamespaceRepositoryInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActorAvatarUrlFilterIsCopied() {
        final GitHubActorAvatarUrlFilter fixture = ModelCatalogFixtures.actorAvatarUrlFilter();

        assertThat(GitHubActorAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddAssigneesToAssignableInputIsCopied() {
        final GitHubAddAssigneesToAssignableInput fixture = ModelCatalogFixtures.addAssigneesToAssignableInput();

        assertThat(GitHubAddAssigneesToAssignableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddBlockedByInputIsCopied() {
        final GitHubAddBlockedByInput fixture = ModelCatalogFixtures.addBlockedByInput();

        assertThat(GitHubAddBlockedByInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCloseIssueReferencesInputIsCopied() {
        final GitHubAddCloseIssueReferencesInput fixture = ModelCatalogFixtures.addCloseIssueReferencesInput();

        assertThat(GitHubAddCloseIssueReferencesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCommentInputIsCopied() {
        final GitHubAddCommentInput fixture = ModelCatalogFixtures.addCommentInput();

        assertThat(GitHubAddCommentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddDiscussionCommentInputIsCopied() {
        final GitHubAddDiscussionCommentInput fixture = ModelCatalogFixtures.addDiscussionCommentInput();

        assertThat(GitHubAddDiscussionCommentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddDiscussionPollVoteInputIsCopied() {
        final GitHubAddDiscussionPollVoteInput fixture = ModelCatalogFixtures.addDiscussionPollVoteInput();

        assertThat(GitHubAddDiscussionPollVoteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddEnterpriseOrganizationMemberInputIsCopied() {
        final GitHubAddEnterpriseOrganizationMemberInput fixture =
                ModelCatalogFixtures.addEnterpriseOrganizationMemberInput();

        assertThat(GitHubAddEnterpriseOrganizationMemberInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddEnterpriseSupportEntitlementInputIsCopied() {
        final GitHubAddEnterpriseSupportEntitlementInput fixture =
                ModelCatalogFixtures.addEnterpriseSupportEntitlementInput();

        assertThat(GitHubAddEnterpriseSupportEntitlementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddLabelsToLabelableInputIsCopied() {
        final GitHubAddLabelsToLabelableInput fixture = ModelCatalogFixtures.addLabelsToLabelableInput();

        assertThat(GitHubAddLabelsToLabelableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectCardInputIsCopied() {
        final GitHubAddProjectCardInput fixture = ModelCatalogFixtures.addProjectCardInput();

        assertThat(GitHubAddProjectCardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectColumnInputIsCopied() {
        final GitHubAddProjectColumnInput fixture = ModelCatalogFixtures.addProjectColumnInput();

        assertThat(GitHubAddProjectColumnInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectV2DraftIssueInputIsCopied() {
        final GitHubAddProjectV2DraftIssueInput fixture = ModelCatalogFixtures.addProjectV2DraftIssueInput();

        assertThat(GitHubAddProjectV2DraftIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectV2ItemByIdInputIsCopied() {
        final GitHubAddProjectV2ItemByIdInput fixture = ModelCatalogFixtures.addProjectV2ItemByIdInput();

        assertThat(GitHubAddProjectV2ItemByIdInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestCreationCapBypassUsersInputIsCopied() {
        final GitHubAddPullRequestCreationCapBypassUsersInput fixture =
                ModelCatalogFixtures.addPullRequestCreationCapBypassUsersInput();

        assertThat(GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestReviewCommentInputIsCopied() {
        final GitHubAddPullRequestReviewCommentInput fixture = ModelCatalogFixtures.addPullRequestReviewCommentInput();

        assertThat(GitHubAddPullRequestReviewCommentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestReviewInputIsCopied() {
        final GitHubAddPullRequestReviewInput fixture = ModelCatalogFixtures.addPullRequestReviewInput();

        assertThat(GitHubAddPullRequestReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestReviewThreadInputIsCopied() {
        final GitHubAddPullRequestReviewThreadInput fixture = ModelCatalogFixtures.addPullRequestReviewThreadInput();

        assertThat(GitHubAddPullRequestReviewThreadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestReviewThreadReplyInputIsCopied() {
        final GitHubAddPullRequestReviewThreadReplyInput fixture =
                ModelCatalogFixtures.addPullRequestReviewThreadReplyInput();

        assertThat(GitHubAddPullRequestReviewThreadReplyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddReactionInputIsCopied() {
        final GitHubAddReactionInput fixture = ModelCatalogFixtures.addReactionInput();

        assertThat(GitHubAddReactionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddRelatesToInputIsCopied() {
        final GitHubAddRelatesToInput fixture = ModelCatalogFixtures.addRelatesToInput();

        assertThat(GitHubAddRelatesToInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddStarInputIsCopied() {
        final GitHubAddStarInput fixture = ModelCatalogFixtures.addStarInput();

        assertThat(GitHubAddStarInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddSubIssueInputIsCopied() {
        final GitHubAddSubIssueInput fixture = ModelCatalogFixtures.addSubIssueInput();

        assertThat(GitHubAddSubIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddUpvoteInputIsCopied() {
        final GitHubAddUpvoteInput fixture = ModelCatalogFixtures.addUpvoteInput();

        assertThat(GitHubAddUpvoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddVerifiableDomainInputIsCopied() {
        final GitHubAddVerifiableDomainInput fixture = ModelCatalogFixtures.addVerifiableDomainInput();

        assertThat(GitHubAddVerifiableDomainInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAgentAssignmentInputIsCopied() {
        final GitHubAgentAssignmentInput fixture = ModelCatalogFixtures.agentAssignmentInput();

        assertThat(GitHubAgentAssignmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAppIpAllowListEntriesFilterIsCopied() {
        final GitHubAppIpAllowListEntriesFilter fixture = ModelCatalogFixtures.appIpAllowListEntriesFilter();

        assertThat(GitHubAppIpAllowListEntriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAppLogoUrlFilterIsCopied() {
        final GitHubAppLogoUrlFilter fixture = ModelCatalogFixtures.appLogoUrlFilter();

        assertThat(GitHubAppLogoUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplyPendingIssueSuggestionsInputIsCopied() {
        final GitHubApplyPendingIssueSuggestionsInput fixture =
                ModelCatalogFixtures.applyPendingIssueSuggestionsInput();

        assertThat(GitHubApplyPendingIssueSuggestionsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApproveDeploymentsInputIsCopied() {
        final GitHubApproveDeploymentsInput fixture = ModelCatalogFixtures.approveDeploymentsInput();

        assertThat(GitHubApproveDeploymentsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApproveVerifiableDomainInputIsCopied() {
        final GitHubApproveVerifiableDomainInput fixture = ModelCatalogFixtures.approveVerifiableDomainInput();

        assertThat(GitHubApproveVerifiableDomainInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArchiveProjectV2ItemInputIsCopied() {
        final GitHubArchiveProjectV2ItemInput fixture = ModelCatalogFixtures.archiveProjectV2ItemInput();

        assertThat(GitHubArchiveProjectV2ItemInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArchivePullRequestInputIsCopied() {
        final GitHubArchivePullRequestInput fixture = ModelCatalogFixtures.archivePullRequestInput();

        assertThat(GitHubArchivePullRequestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArchiveRepositoryInputIsCopied() {
        final GitHubArchiveRepositoryInput fixture = ModelCatalogFixtures.archiveRepositoryInput();

        assertThat(GitHubArchiveRepositoryInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAssignableSuggestedActorsFilterIsCopied() {
        final GitHubAssignableSuggestedActorsFilter fixture = ModelCatalogFixtures.assignableSuggestedActorsFilter();

        assertThat(GitHubAssignableSuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAssigneeUpdateInputIsCopied() {
        final GitHubAssigneeUpdateInput fixture = ModelCatalogFixtures.assigneeUpdateInput();

        assertThat(GitHubAssigneeUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditLogOrderIsCopied() {
        final GitHubAuditLogOrder fixture = ModelCatalogFixtures.auditLogOrder();

        assertThat(GitHubAuditLogOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBotAvatarUrlFilterIsCopied() {
        final GitHubBotAvatarUrlFilter fixture = ModelCatalogFixtures.botAvatarUrlFilter();

        assertThat(GitHubBotAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchNamePatternParametersInputIsCopied() {
        final GitHubBranchNamePatternParametersInput fixture = ModelCatalogFixtures.branchNamePatternParametersInput();

        assertThat(GitHubBranchNamePatternParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchProtectionRuleMatchingRefsFilterIsCopied() {
        final GitHubBranchProtectionRuleMatchingRefsFilter fixture =
                ModelCatalogFixtures.branchProtectionRuleMatchingRefsFilter();

        assertThat(GitHubBranchProtectionRuleMatchingRefsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkSponsorshipIsCopied() {
        final GitHubBulkSponsorship fixture = ModelCatalogFixtures.bulkSponsorship();

        assertThat(GitHubBulkSponsorshipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelEnterpriseAdminInvitationInputIsCopied() {
        final GitHubCancelEnterpriseAdminInvitationInput fixture =
                ModelCatalogFixtures.cancelEnterpriseAdminInvitationInput();

        assertThat(GitHubCancelEnterpriseAdminInvitationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelEnterpriseMemberInvitationInputIsCopied() {
        final GitHubCancelEnterpriseMemberInvitationInput fixture =
                ModelCatalogFixtures.cancelEnterpriseMemberInvitationInput();

        assertThat(GitHubCancelEnterpriseMemberInvitationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelSponsorshipInputIsCopied() {
        final GitHubCancelSponsorshipInput fixture = ModelCatalogFixtures.cancelSponsorshipInput();

        assertThat(GitHubCancelSponsorshipInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenChangeUserStatusInputIsCopied() {
        final GitHubChangeUserStatusInput fixture = ModelCatalogFixtures.changeUserStatusInput();

        assertThat(GitHubChangeUserStatusInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckAnnotationDataIsCopied() {
        final GitHubCheckAnnotationData fixture = ModelCatalogFixtures.checkAnnotationData();

        assertThat(GitHubCheckAnnotationDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckAnnotationRangeIsCopied() {
        final GitHubCheckAnnotationRange fixture = ModelCatalogFixtures.checkAnnotationRange();

        assertThat(GitHubCheckAnnotationRangeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunActionIsCopied() {
        final GitHubCheckRunAction fixture = ModelCatalogFixtures.checkRunAction();

        assertThat(GitHubCheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunFilterIsCopied() {
        final GitHubCheckRunFilter fixture = ModelCatalogFixtures.checkRunFilter();

        assertThat(GitHubCheckRunFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunIsRequiredFilterIsCopied() {
        final GitHubCheckRunIsRequiredFilter fixture = ModelCatalogFixtures.checkRunIsRequiredFilter();

        assertThat(GitHubCheckRunIsRequiredFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunOutputIsCopied() {
        final GitHubCheckRunOutput fixture = ModelCatalogFixtures.checkRunOutput();

        assertThat(GitHubCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunOutputImageIsCopied() {
        final GitHubCheckRunOutputImage fixture = ModelCatalogFixtures.checkRunOutputImage();

        assertThat(GitHubCheckRunOutputImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunStepsFilterIsCopied() {
        final GitHubCheckRunStepsFilter fixture = ModelCatalogFixtures.checkRunStepsFilter();

        assertThat(GitHubCheckRunStepsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteAutoTriggerPreferenceIsCopied() {
        final GitHubCheckSuiteAutoTriggerPreference fixture = ModelCatalogFixtures.checkSuiteAutoTriggerPreference();

        assertThat(GitHubCheckSuiteAutoTriggerPreferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteCheckRunsFilterIsCopied() {
        final GitHubCheckSuiteCheckRunsFilter fixture = ModelCatalogFixtures.checkSuiteCheckRunsFilter();

        assertThat(GitHubCheckSuiteCheckRunsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteFilterIsCopied() {
        final GitHubCheckSuiteFilter fixture = ModelCatalogFixtures.checkSuiteFilter();

        assertThat(GitHubCheckSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteMatchingPullRequestsFilterIsCopied() {
        final GitHubCheckSuiteMatchingPullRequestsFilter fixture =
                ModelCatalogFixtures.checkSuiteMatchingPullRequestsFilter();

        assertThat(GitHubCheckSuiteMatchingPullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClearLabelsFromLabelableInputIsCopied() {
        final GitHubClearLabelsFromLabelableInput fixture = ModelCatalogFixtures.clearLabelsFromLabelableInput();

        assertThat(GitHubClearLabelsFromLabelableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClearProjectV2ItemFieldValueInputIsCopied() {
        final GitHubClearProjectV2ItemFieldValueInput fixture =
                ModelCatalogFixtures.clearProjectV2ItemFieldValueInput();

        assertThat(GitHubClearProjectV2ItemFieldValueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCloneProjectInputIsCopied() {
        final GitHubCloneProjectInput fixture = ModelCatalogFixtures.cloneProjectInput();

        assertThat(GitHubCloneProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCloneTemplateRepositoryInputIsCopied() {
        final GitHubCloneTemplateRepositoryInput fixture = ModelCatalogFixtures.cloneTemplateRepositoryInput();

        assertThat(GitHubCloneTemplateRepositoryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCloseDiscussionInputIsCopied() {
        final GitHubCloseDiscussionInput fixture = ModelCatalogFixtures.closeDiscussionInput();

        assertThat(GitHubCloseDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCloseIssueInputIsCopied() {
        final GitHubCloseIssueInput fixture = ModelCatalogFixtures.closeIssueInput();

        assertThat(GitHubCloseIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClosePullRequestInputIsCopied() {
        final GitHubClosePullRequestInput fixture = ModelCatalogFixtures.closePullRequestInput();

        assertThat(GitHubClosePullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeCoverageParametersInputIsCopied() {
        final GitHubCodeCoverageParametersInput fixture = ModelCatalogFixtures.codeCoverageParametersInput();

        assertThat(GitHubCodeCoverageParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeQualityParametersInputIsCopied() {
        final GitHubCodeQualityParametersInput fixture = ModelCatalogFixtures.codeQualityParametersInput();

        assertThat(GitHubCodeQualityParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningParametersInputIsCopied() {
        final GitHubCodeScanningParametersInput fixture = ModelCatalogFixtures.codeScanningParametersInput();

        assertThat(GitHubCodeScanningParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningToolInputIsCopied() {
        final GitHubCodeScanningToolInput fixture = ModelCatalogFixtures.codeScanningToolInput();

        assertThat(GitHubCodeScanningToolInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitAssociatedPullRequestsFilterIsCopied() {
        final GitHubCommitAssociatedPullRequestsFilter fixture =
                ModelCatalogFixtures.commitAssociatedPullRequestsFilter();

        assertThat(GitHubCommitAssociatedPullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitAuthorIsCopied() {
        final GitHubCommitAuthor fixture = ModelCatalogFixtures.commitAuthor();

        assertThat(GitHubCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitAuthorEmailPatternParametersInputIsCopied() {
        final GitHubCommitAuthorEmailPatternParametersInput fixture =
                ModelCatalogFixtures.commitAuthorEmailPatternParametersInput();

        assertThat(GitHubCommitAuthorEmailPatternParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCheckSuitesFilterIsCopied() {
        final GitHubCommitCheckSuitesFilter fixture = ModelCatalogFixtures.commitCheckSuitesFilter();

        assertThat(GitHubCommitCheckSuitesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentReactionsFilterIsCopied() {
        final GitHubCommitCommentReactionsFilter fixture = ModelCatalogFixtures.commitCommentReactionsFilter();

        assertThat(GitHubCommitCommentReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitContributionOrderIsCopied() {
        final GitHubCommitContributionOrder fixture = ModelCatalogFixtures.commitContributionOrder();

        assertThat(GitHubCommitContributionOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitContributionsByRepositoryContributionsFilterIsCopied() {
        final GitHubCommitContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.commitContributionsByRepositoryContributionsFilter();

        assertThat(GitHubCommitContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitDeploymentsFilterIsCopied() {
        final GitHubCommitDeploymentsFilter fixture = ModelCatalogFixtures.commitDeploymentsFilter();

        assertThat(GitHubCommitDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitHistoryFilterIsCopied() {
        final GitHubCommitHistoryFilter fixture = ModelCatalogFixtures.commitHistoryFilter();

        assertThat(GitHubCommitHistoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitMessageIsCopied() {
        final GitHubCommitMessage fixture = ModelCatalogFixtures.commitMessage();

        assertThat(GitHubCommitMessageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitMessagePatternParametersInputIsCopied() {
        final GitHubCommitMessagePatternParametersInput fixture =
                ModelCatalogFixtures.commitMessagePatternParametersInput();

        assertThat(GitHubCommitMessagePatternParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommittableBranchIsCopied() {
        final GitHubCommittableBranch fixture = ModelCatalogFixtures.committableBranch();

        assertThat(GitHubCommittableBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitterEmailPatternParametersInputIsCopied() {
        final GitHubCommitterEmailPatternParametersInput fixture =
                ModelCatalogFixtures.committerEmailPatternParametersInput();

        assertThat(GitHubCommitterEmailPatternParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionOrderIsCopied() {
        final GitHubContributionOrder fixture = ModelCatalogFixtures.contributionOrder();

        assertThat(GitHubContributionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionCommitContributionsByRepositoryFilterIsCopied() {
        final GitHubContributionsCollectionCommitContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionCommitContributionsByRepositoryFilter();

        assertThat(GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionIssueContributionsByRepositoryFilterIsCopied() {
        final GitHubContributionsCollectionIssueContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionIssueContributionsByRepositoryFilter();

        assertThat(GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionIssueContributionsFilterIsCopied() {
        final GitHubContributionsCollectionIssueContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionIssueContributionsFilter();

        assertThat(GitHubContributionsCollectionIssueContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionPullRequestContributionsByRepositoryFilterIsCopied() {
        final GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestContributionsByRepositoryFilter();

        assertThat(GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionPullRequestContributionsFilterIsCopied() {
        final GitHubContributionsCollectionPullRequestContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestContributionsFilter();

        assertThat(GitHubContributionsCollectionPullRequestContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenContributionsCollectionPullRequestReviewContributionsByRepositoryFilterIsCopied() {
        final GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestReviewContributionsByRepositoryFilter();

        assertThat(GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionPullRequestReviewContributionsFilterIsCopied() {
        final GitHubContributionsCollectionPullRequestReviewContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionPullRequestReviewContributionsFilter();

        assertThat(GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionRepositoryContributionsFilterIsCopied() {
        final GitHubContributionsCollectionRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionRepositoryContributionsFilter();

        assertThat(GitHubContributionsCollectionRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionTotalIssueContributionsFilterIsCopied() {
        final GitHubContributionsCollectionTotalIssueContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalIssueContributionsFilter();

        assertThat(GitHubContributionsCollectionTotalIssueContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionTotalPullRequestContributionsFilterIsCopied() {
        final GitHubContributionsCollectionTotalPullRequestContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalPullRequestContributionsFilter();

        assertThat(GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenContributionsCollectionTotalRepositoriesWithContributedIssuesFilterIsCopied() {
        final GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoriesWithContributedIssuesFilter();

        assertThat(GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterIsCopied() {
        final GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter();

        assertThat(GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsCollectionTotalRepositoryContributionsFilterIsCopied() {
        final GitHubContributionsCollectionTotalRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.contributionsCollectionTotalRepositoryContributionsFilter();

        assertThat(GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConvertProjectCardNoteToIssueInputIsCopied() {
        final GitHubConvertProjectCardNoteToIssueInput fixture =
                ModelCatalogFixtures.convertProjectCardNoteToIssueInput();

        assertThat(GitHubConvertProjectCardNoteToIssueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConvertProjectV2DraftIssueItemToIssueInputIsCopied() {
        final GitHubConvertProjectV2DraftIssueItemToIssueInput fixture =
                ModelCatalogFixtures.convertProjectV2DraftIssueItemToIssueInput();

        assertThat(GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConvertPullRequestToDraftInputIsCopied() {
        final GitHubConvertPullRequestToDraftInput fixture = ModelCatalogFixtures.convertPullRequestToDraftInput();

        assertThat(GitHubConvertPullRequestToDraftInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotCodeReviewParametersInputIsCopied() {
        final GitHubCopilotCodeReviewParametersInput fixture = ModelCatalogFixtures.copilotCodeReviewParametersInput();

        assertThat(GitHubCopilotCodeReviewParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopyProjectV2InputIsCopied() {
        final GitHubCopyProjectV2Input fixture = ModelCatalogFixtures.copyProjectV2Input();

        assertThat(GitHubCopyProjectV2InputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAttributionInvitationInputIsCopied() {
        final GitHubCreateAttributionInvitationInput fixture = ModelCatalogFixtures.createAttributionInvitationInput();

        assertThat(GitHubCreateAttributionInvitationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBranchProtectionRuleInputIsCopied() {
        final GitHubCreateBranchProtectionRuleInput fixture = ModelCatalogFixtures.createBranchProtectionRuleInput();

        assertThat(GitHubCreateBranchProtectionRuleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunInputIsCopied() {
        final GitHubCreateCheckRunInput fixture = ModelCatalogFixtures.createCheckRunInput();

        assertThat(GitHubCreateCheckRunInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckSuiteInputIsCopied() {
        final GitHubCreateCheckSuiteInput fixture = ModelCatalogFixtures.createCheckSuiteInput();

        assertThat(GitHubCreateCheckSuiteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitOnBranchInputIsCopied() {
        final GitHubCreateCommitOnBranchInput fixture = ModelCatalogFixtures.createCommitOnBranchInput();

        assertThat(GitHubCreateCommitOnBranchInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentInputIsCopied() {
        final GitHubCreateDeploymentInput fixture = ModelCatalogFixtures.createDeploymentInput();

        assertThat(GitHubCreateDeploymentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentStatusInputIsCopied() {
        final GitHubCreateDeploymentStatusInput fixture = ModelCatalogFixtures.createDeploymentStatusInput();

        assertThat(GitHubCreateDeploymentStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDiscussionInputIsCopied() {
        final GitHubCreateDiscussionInput fixture = ModelCatalogFixtures.createDiscussionInput();

        assertThat(GitHubCreateDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnterpriseOrganizationInputIsCopied() {
        final GitHubCreateEnterpriseOrganizationInput fixture =
                ModelCatalogFixtures.createEnterpriseOrganizationInput();

        assertThat(GitHubCreateEnterpriseOrganizationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnvironmentInputIsCopied() {
        final GitHubCreateEnvironmentInput fixture = ModelCatalogFixtures.createEnvironmentInput();

        assertThat(GitHubCreateEnvironmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIpAllowListEntryInputIsCopied() {
        final GitHubCreateIpAllowListEntryInput fixture = ModelCatalogFixtures.createIpAllowListEntryInput();

        assertThat(GitHubCreateIpAllowListEntryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueFieldInputIsCopied() {
        final GitHubCreateIssueFieldInput fixture = ModelCatalogFixtures.createIssueFieldInput();

        assertThat(GitHubCreateIssueFieldInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueFieldValueInputIsCopied() {
        final GitHubCreateIssueFieldValueInput fixture = ModelCatalogFixtures.createIssueFieldValueInput();

        assertThat(GitHubCreateIssueFieldValueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueInputIsCopied() {
        final GitHubCreateIssueInput fixture = ModelCatalogFixtures.createIssueInput();

        assertThat(GitHubCreateIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueTypeInputIsCopied() {
        final GitHubCreateIssueTypeInput fixture = ModelCatalogFixtures.createIssueTypeInput();

        assertThat(GitHubCreateIssueTypeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateLabelInputIsCopied() {
        final GitHubCreateLabelInput fixture = ModelCatalogFixtures.createLabelInput();

        assertThat(GitHubCreateLabelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateLinkedBranchInputIsCopied() {
        final GitHubCreateLinkedBranchInput fixture = ModelCatalogFixtures.createLinkedBranchInput();

        assertThat(GitHubCreateLinkedBranchInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateMigrationSourceInputIsCopied() {
        final GitHubCreateMigrationSourceInput fixture = ModelCatalogFixtures.createMigrationSourceInput();

        assertThat(GitHubCreateMigrationSourceInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectInputIsCopied() {
        final GitHubCreateProjectInput fixture = ModelCatalogFixtures.createProjectInput();

        assertThat(GitHubCreateProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectV2FieldInputIsCopied() {
        final GitHubCreateProjectV2FieldInput fixture = ModelCatalogFixtures.createProjectV2FieldInput();

        assertThat(GitHubCreateProjectV2FieldInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectV2InputIsCopied() {
        final GitHubCreateProjectV2Input fixture = ModelCatalogFixtures.createProjectV2Input();

        assertThat(GitHubCreateProjectV2InputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectV2IssueFieldInputIsCopied() {
        final GitHubCreateProjectV2IssueFieldInput fixture = ModelCatalogFixtures.createProjectV2IssueFieldInput();

        assertThat(GitHubCreateProjectV2IssueFieldInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectV2StatusUpdateInputIsCopied() {
        final GitHubCreateProjectV2StatusUpdateInput fixture = ModelCatalogFixtures.createProjectV2StatusUpdateInput();

        assertThat(GitHubCreateProjectV2StatusUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectV2ViewInputIsCopied() {
        final GitHubCreateProjectV2ViewInput fixture = ModelCatalogFixtures.createProjectV2ViewInput();

        assertThat(GitHubCreateProjectV2ViewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestInputIsCopied() {
        final GitHubCreatePullRequestInput fixture = ModelCatalogFixtures.createPullRequestInput();

        assertThat(GitHubCreatePullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRefInputIsCopied() {
        final GitHubCreateRefInput fixture = ModelCatalogFixtures.createRefInput();

        assertThat(GitHubCreateRefInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryCustomPropertyInputIsCopied() {
        final GitHubCreateRepositoryCustomPropertyInput fixture =
                ModelCatalogFixtures.createRepositoryCustomPropertyInput();

        assertThat(GitHubCreateRepositoryCustomPropertyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryInputIsCopied() {
        final GitHubCreateRepositoryInput fixture = ModelCatalogFixtures.createRepositoryInput();

        assertThat(GitHubCreateRepositoryInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryRulesetInputIsCopied() {
        final GitHubCreateRepositoryRulesetInput fixture = ModelCatalogFixtures.createRepositoryRulesetInput();

        assertThat(GitHubCreateRepositoryRulesetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSponsorsListingInputIsCopied() {
        final GitHubCreateSponsorsListingInput fixture = ModelCatalogFixtures.createSponsorsListingInput();

        assertThat(GitHubCreateSponsorsListingInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSponsorsTierInputIsCopied() {
        final GitHubCreateSponsorsTierInput fixture = ModelCatalogFixtures.createSponsorsTierInput();

        assertThat(GitHubCreateSponsorsTierInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSponsorshipInputIsCopied() {
        final GitHubCreateSponsorshipInput fixture = ModelCatalogFixtures.createSponsorshipInput();

        assertThat(GitHubCreateSponsorshipInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSponsorshipsInputIsCopied() {
        final GitHubCreateSponsorshipsInput fixture = ModelCatalogFixtures.createSponsorshipsInput();

        assertThat(GitHubCreateSponsorshipsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateUserListInputIsCopied() {
        final GitHubCreateUserListInput fixture = ModelCatalogFixtures.createUserListInput();

        assertThat(GitHubCreateUserListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertyValueInputIsCopied() {
        final GitHubCustomPropertyValueInput fixture = ModelCatalogFixtures.customPropertyValueInput();

        assertThat(GitHubCustomPropertyValueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeclineTopicSuggestionInputIsCopied() {
        final GitHubDeclineTopicSuggestionInput fixture = ModelCatalogFixtures.declineTopicSuggestionInput();

        assertThat(GitHubDeclineTopicSuggestionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteBranchProtectionRuleInputIsCopied() {
        final GitHubDeleteBranchProtectionRuleInput fixture = ModelCatalogFixtures.deleteBranchProtectionRuleInput();

        assertThat(GitHubDeleteBranchProtectionRuleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteDeploymentInputIsCopied() {
        final GitHubDeleteDeploymentInput fixture = ModelCatalogFixtures.deleteDeploymentInput();

        assertThat(GitHubDeleteDeploymentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteDiscussionCommentInputIsCopied() {
        final GitHubDeleteDiscussionCommentInput fixture = ModelCatalogFixtures.deleteDiscussionCommentInput();

        assertThat(GitHubDeleteDiscussionCommentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteDiscussionInputIsCopied() {
        final GitHubDeleteDiscussionInput fixture = ModelCatalogFixtures.deleteDiscussionInput();

        assertThat(GitHubDeleteDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteEnvironmentInputIsCopied() {
        final GitHubDeleteEnvironmentInput fixture = ModelCatalogFixtures.deleteEnvironmentInput();

        assertThat(GitHubDeleteEnvironmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIpAllowListEntryInputIsCopied() {
        final GitHubDeleteIpAllowListEntryInput fixture = ModelCatalogFixtures.deleteIpAllowListEntryInput();

        assertThat(GitHubDeleteIpAllowListEntryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIssueCommentInputIsCopied() {
        final GitHubDeleteIssueCommentInput fixture = ModelCatalogFixtures.deleteIssueCommentInput();

        assertThat(GitHubDeleteIssueCommentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIssueFieldInputIsCopied() {
        final GitHubDeleteIssueFieldInput fixture = ModelCatalogFixtures.deleteIssueFieldInput();

        assertThat(GitHubDeleteIssueFieldInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIssueFieldValueInputIsCopied() {
        final GitHubDeleteIssueFieldValueInput fixture = ModelCatalogFixtures.deleteIssueFieldValueInput();

        assertThat(GitHubDeleteIssueFieldValueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIssueInputIsCopied() {
        final GitHubDeleteIssueInput fixture = ModelCatalogFixtures.deleteIssueInput();

        assertThat(GitHubDeleteIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteIssueTypeInputIsCopied() {
        final GitHubDeleteIssueTypeInput fixture = ModelCatalogFixtures.deleteIssueTypeInput();

        assertThat(GitHubDeleteIssueTypeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteLabelInputIsCopied() {
        final GitHubDeleteLabelInput fixture = ModelCatalogFixtures.deleteLabelInput();

        assertThat(GitHubDeleteLabelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteLinkedBranchInputIsCopied() {
        final GitHubDeleteLinkedBranchInput fixture = ModelCatalogFixtures.deleteLinkedBranchInput();

        assertThat(GitHubDeleteLinkedBranchInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeletePackageVersionInputIsCopied() {
        final GitHubDeletePackageVersionInput fixture = ModelCatalogFixtures.deletePackageVersionInput();

        assertThat(GitHubDeletePackageVersionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectCardInputIsCopied() {
        final GitHubDeleteProjectCardInput fixture = ModelCatalogFixtures.deleteProjectCardInput();

        assertThat(GitHubDeleteProjectCardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectColumnInputIsCopied() {
        final GitHubDeleteProjectColumnInput fixture = ModelCatalogFixtures.deleteProjectColumnInput();

        assertThat(GitHubDeleteProjectColumnInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectInputIsCopied() {
        final GitHubDeleteProjectInput fixture = ModelCatalogFixtures.deleteProjectInput();

        assertThat(GitHubDeleteProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2FieldInputIsCopied() {
        final GitHubDeleteProjectV2FieldInput fixture = ModelCatalogFixtures.deleteProjectV2FieldInput();

        assertThat(GitHubDeleteProjectV2FieldInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2InputIsCopied() {
        final GitHubDeleteProjectV2Input fixture = ModelCatalogFixtures.deleteProjectV2Input();

        assertThat(GitHubDeleteProjectV2InputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2ItemInputIsCopied() {
        final GitHubDeleteProjectV2ItemInput fixture = ModelCatalogFixtures.deleteProjectV2ItemInput();

        assertThat(GitHubDeleteProjectV2ItemInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2StatusUpdateInputIsCopied() {
        final GitHubDeleteProjectV2StatusUpdateInput fixture = ModelCatalogFixtures.deleteProjectV2StatusUpdateInput();

        assertThat(GitHubDeleteProjectV2StatusUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2ViewInputIsCopied() {
        final GitHubDeleteProjectV2ViewInput fixture = ModelCatalogFixtures.deleteProjectV2ViewInput();

        assertThat(GitHubDeleteProjectV2ViewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectV2WorkflowInputIsCopied() {
        final GitHubDeleteProjectV2WorkflowInput fixture = ModelCatalogFixtures.deleteProjectV2WorkflowInput();

        assertThat(GitHubDeleteProjectV2WorkflowInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeletePullRequestReviewCommentInputIsCopied() {
        final GitHubDeletePullRequestReviewCommentInput fixture =
                ModelCatalogFixtures.deletePullRequestReviewCommentInput();

        assertThat(GitHubDeletePullRequestReviewCommentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeletePullRequestReviewInputIsCopied() {
        final GitHubDeletePullRequestReviewInput fixture = ModelCatalogFixtures.deletePullRequestReviewInput();

        assertThat(GitHubDeletePullRequestReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRefInputIsCopied() {
        final GitHubDeleteRefInput fixture = ModelCatalogFixtures.deleteRefInput();

        assertThat(GitHubDeleteRefInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRepositoryCustomPropertyInputIsCopied() {
        final GitHubDeleteRepositoryCustomPropertyInput fixture =
                ModelCatalogFixtures.deleteRepositoryCustomPropertyInput();

        assertThat(GitHubDeleteRepositoryCustomPropertyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRepositoryRulesetInputIsCopied() {
        final GitHubDeleteRepositoryRulesetInput fixture = ModelCatalogFixtures.deleteRepositoryRulesetInput();

        assertThat(GitHubDeleteRepositoryRulesetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteUserListInputIsCopied() {
        final GitHubDeleteUserListInput fixture = ModelCatalogFixtures.deleteUserListInput();

        assertThat(GitHubDeleteUserListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteVerifiableDomainInputIsCopied() {
        final GitHubDeleteVerifiableDomainInput fixture = ModelCatalogFixtures.deleteVerifiableDomainInput();

        assertThat(GitHubDeleteVerifiableDomainInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentOrderIsCopied() {
        final GitHubDeploymentOrder fixture = ModelCatalogFixtures.deploymentOrder();

        assertThat(GitHubDeploymentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDequeuePullRequestInputIsCopied() {
        final GitHubDequeuePullRequestInput fixture = ModelCatalogFixtures.dequeuePullRequestInput();

        assertThat(GitHubDequeuePullRequestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDisablePullRequestAutoMergeInputIsCopied() {
        final GitHubDisablePullRequestAutoMergeInput fixture = ModelCatalogFixtures.disablePullRequestAutoMergeInput();

        assertThat(GitHubDisablePullRequestAutoMergeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionCommentReactionsFilterIsCopied() {
        final GitHubDiscussionCommentReactionsFilter fixture = ModelCatalogFixtures.discussionCommentReactionsFilter();

        assertThat(GitHubDiscussionCommentReactionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionLabelsFilterIsCopied() {
        final GitHubDiscussionLabelsFilter fixture = ModelCatalogFixtures.discussionLabelsFilter();

        assertThat(GitHubDiscussionLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionOrderIsCopied() {
        final GitHubDiscussionOrder fixture = ModelCatalogFixtures.discussionOrder();

        assertThat(GitHubDiscussionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionPollOptionOrderIsCopied() {
        final GitHubDiscussionPollOptionOrder fixture = ModelCatalogFixtures.discussionPollOptionOrder();

        assertThat(GitHubDiscussionPollOptionOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionPollOptionsFilterIsCopied() {
        final GitHubDiscussionPollOptionsFilter fixture = ModelCatalogFixtures.discussionPollOptionsFilter();

        assertThat(GitHubDiscussionPollOptionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionReactionsFilterIsCopied() {
        final GitHubDiscussionReactionsFilter fixture = ModelCatalogFixtures.discussionReactionsFilter();

        assertThat(GitHubDiscussionReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissPullRequestReviewInputIsCopied() {
        final GitHubDismissPullRequestReviewInput fixture = ModelCatalogFixtures.dismissPullRequestReviewInput();

        assertThat(GitHubDismissPullRequestReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissRepositoryVulnerabilityAlertInputIsCopied() {
        final GitHubDismissRepositoryVulnerabilityAlertInput fixture =
                ModelCatalogFixtures.dismissRepositoryVulnerabilityAlertInput();

        assertThat(GitHubDismissRepositoryVulnerabilityAlertInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissalRestrictionInputIsCopied() {
        final GitHubDismissalRestrictionInput fixture = ModelCatalogFixtures.dismissalRestrictionInput();

        assertThat(GitHubDismissalRestrictionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDraftPullRequestReviewCommentIsCopied() {
        final GitHubDraftPullRequestReviewComment fixture = ModelCatalogFixtures.draftPullRequestReviewComment();

        assertThat(GitHubDraftPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDraftPullRequestReviewThreadIsCopied() {
        final GitHubDraftPullRequestReviewThread fixture = ModelCatalogFixtures.draftPullRequestReviewThread();

        assertThat(GitHubDraftPullRequestReviewThreadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnablePullRequestAutoMergeInputIsCopied() {
        final GitHubEnablePullRequestAutoMergeInput fixture = ModelCatalogFixtures.enablePullRequestAutoMergeInput();

        assertThat(GitHubEnablePullRequestAutoMergeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnqueuePullRequestInputIsCopied() {
        final GitHubEnqueuePullRequestInput fixture = ModelCatalogFixtures.enqueuePullRequestInput();

        assertThat(GitHubEnqueuePullRequestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseAdministratorInvitationOrderIsCopied() {
        final GitHubEnterpriseAdministratorInvitationOrder fixture =
                ModelCatalogFixtures.enterpriseAdministratorInvitationOrder();

        assertThat(GitHubEnterpriseAdministratorInvitationOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseAvatarUrlFilterIsCopied() {
        final GitHubEnterpriseAvatarUrlFilter fixture = ModelCatalogFixtures.enterpriseAvatarUrlFilter();

        assertThat(GitHubEnterpriseAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseEnterpriseTeamsFilterIsCopied() {
        final GitHubEnterpriseEnterpriseTeamsFilter fixture = ModelCatalogFixtures.enterpriseEnterpriseTeamsFilter();

        assertThat(GitHubEnterpriseEnterpriseTeamsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseIdentityProviderExternalIdentitiesFilterIsCopied() {
        final GitHubEnterpriseIdentityProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.enterpriseIdentityProviderExternalIdentitiesFilter();

        assertThat(GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseInnersourceVulnerabilitiesFilterIsCopied() {
        final GitHubEnterpriseInnersourceVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.enterpriseInnersourceVulnerabilitiesFilter();

        assertThat(GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseMemberInvitationOrderIsCopied() {
        final GitHubEnterpriseMemberInvitationOrder fixture = ModelCatalogFixtures.enterpriseMemberInvitationOrder();

        assertThat(GitHubEnterpriseMemberInvitationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseMemberOrderIsCopied() {
        final GitHubEnterpriseMemberOrder fixture = ModelCatalogFixtures.enterpriseMemberOrder();

        assertThat(GitHubEnterpriseMemberOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseMembersFilterIsCopied() {
        final GitHubEnterpriseMembersFilter fixture = ModelCatalogFixtures.enterpriseMembersFilter();

        assertThat(GitHubEnterpriseMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOrderIsCopied() {
        final GitHubEnterpriseOrder fixture = ModelCatalogFixtures.enterpriseOrder();

        assertThat(GitHubEnterpriseOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOrganizationsFilter fixture = ModelCatalogFixtures.enterpriseOrganizationsFilter();

        assertThat(GitHubEnterpriseOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoAdminsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoAdminsFilter fixture = ModelCatalogFixtures.enterpriseOwnerInfoAdminsFilter();

        assertThat(GitHubEnterpriseOwnerInfoAdminsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoDomainsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoDomainsFilter fixture = ModelCatalogFixtures.enterpriseOwnerInfoDomainsFilter();

        assertThat(GitHubEnterpriseOwnerInfoDomainsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoEnterpriseServerInstallationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoEnterpriseServerInstallationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoFailedInvitationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoFailedInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoFailedInvitationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoIpAllowListEntriesFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoIpAllowListEntriesFilter();

        assertThat(GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter fixture =
                ModelCatalogFixtures
                        .enterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilter();

        assertThat(
                        GitHubEnterpriseOwnerInfoMembersCanChangeRepositoryVisibilitySettingOrganizationsFilterBuilder
                                .builder(fixture)
                                .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanUpdateProtectedBranchesSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoOutsideCollaboratorsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoOutsideCollaboratorsFilter();

        assertThat(GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoPendingAdminInvitationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingAdminInvitationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingCollaboratorInvitationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoPendingMemberInvitationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingMemberInvitationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoSupportEntitlementsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoSupportEntitlementsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoSupportEntitlementsFilter();

        assertThat(GitHubEnterpriseOwnerInfoSupportEntitlementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterIsCopied() {
        final GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter();

        assertThat(GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerInstallationOrderIsCopied() {
        final GitHubEnterpriseServerInstallationOrder fixture =
                ModelCatalogFixtures.enterpriseServerInstallationOrder();

        assertThat(GitHubEnterpriseServerInstallationOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerInstallationUserAccountsFilterIsCopied() {
        final GitHubEnterpriseServerInstallationUserAccountsFilter fixture =
                ModelCatalogFixtures.enterpriseServerInstallationUserAccountsFilter();

        assertThat(GitHubEnterpriseServerInstallationUserAccountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerInstallationUserAccountsUploadsFilterIsCopied() {
        final GitHubEnterpriseServerInstallationUserAccountsUploadsFilter fixture =
                ModelCatalogFixtures.enterpriseServerInstallationUserAccountsUploadsFilter();

        assertThat(GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerUserAccountEmailOrderIsCopied() {
        final GitHubEnterpriseServerUserAccountEmailOrder fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountEmailOrder();

        assertThat(GitHubEnterpriseServerUserAccountEmailOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerUserAccountEmailsFilterIsCopied() {
        final GitHubEnterpriseServerUserAccountEmailsFilter fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountEmailsFilter();

        assertThat(GitHubEnterpriseServerUserAccountEmailsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerUserAccountOrderIsCopied() {
        final GitHubEnterpriseServerUserAccountOrder fixture = ModelCatalogFixtures.enterpriseServerUserAccountOrder();

        assertThat(GitHubEnterpriseServerUserAccountOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseServerUserAccountsUploadOrderIsCopied() {
        final GitHubEnterpriseServerUserAccountsUploadOrder fixture =
                ModelCatalogFixtures.enterpriseServerUserAccountsUploadOrder();

        assertThat(GitHubEnterpriseServerUserAccountsUploadOrderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamAssignedOrganizationsFilterIsCopied() {
        final GitHubEnterpriseTeamAssignedOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseTeamAssignedOrganizationsFilter();

        assertThat(GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamEnterpriseTeamMembersFilterIsCopied() {
        final GitHubEnterpriseTeamEnterpriseTeamMembersFilter fixture =
                ModelCatalogFixtures.enterpriseTeamEnterpriseTeamMembersFilter();

        assertThat(GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamMemberOrderIsCopied() {
        final GitHubEnterpriseTeamMemberOrder fixture = ModelCatalogFixtures.enterpriseTeamMemberOrder();

        assertThat(GitHubEnterpriseTeamMemberOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamOrderIsCopied() {
        final GitHubEnterpriseTeamOrder fixture = ModelCatalogFixtures.enterpriseTeamOrder();

        assertThat(GitHubEnterpriseTeamOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamOrganizationOrderIsCopied() {
        final GitHubEnterpriseTeamOrganizationOrder fixture = ModelCatalogFixtures.enterpriseTeamOrganizationOrder();

        assertThat(GitHubEnterpriseTeamOrganizationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserAccountAvatarUrlFilterIsCopied() {
        final GitHubEnterpriseUserAccountAvatarUrlFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountAvatarUrlFilter();

        assertThat(GitHubEnterpriseUserAccountAvatarUrlFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserAccountEnterpriseInstallationsFilterIsCopied() {
        final GitHubEnterpriseUserAccountEnterpriseInstallationsFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountEnterpriseInstallationsFilter();

        assertThat(GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserAccountOrganizationsFilterIsCopied() {
        final GitHubEnterpriseUserAccountOrganizationsFilter fixture =
                ModelCatalogFixtures.enterpriseUserAccountOrganizationsFilter();

        assertThat(GitHubEnterpriseUserAccountOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserNamespaceRepositoriesFilterIsCopied() {
        final GitHubEnterpriseUserNamespaceRepositoriesFilter fixture =
                ModelCatalogFixtures.enterpriseUserNamespaceRepositoriesFilter();

        assertThat(GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentsIsCopied() {
        final GitHubEnvironments fixture = ModelCatalogFixtures.environments();

        assertThat(GitHubEnvironmentsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileAdditionIsCopied() {
        final GitHubFileAddition fixture = ModelCatalogFixtures.fileAddition();

        assertThat(GitHubFileAdditionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileChangesIsCopied() {
        final GitHubFileChanges fixture = ModelCatalogFixtures.fileChanges();

        assertThat(GitHubFileChangesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileDeletionIsCopied() {
        final GitHubFileDeletion fixture = ModelCatalogFixtures.fileDeletion();

        assertThat(GitHubFileDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileExtensionRestrictionParametersInputIsCopied() {
        final GitHubFileExtensionRestrictionParametersInput fixture =
                ModelCatalogFixtures.fileExtensionRestrictionParametersInput();

        assertThat(GitHubFileExtensionRestrictionParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFilePathRestrictionParametersInputIsCopied() {
        final GitHubFilePathRestrictionParametersInput fixture =
                ModelCatalogFixtures.filePathRestrictionParametersInput();

        assertThat(GitHubFilePathRestrictionParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFollowOrganizationInputIsCopied() {
        final GitHubFollowOrganizationInput fixture = ModelCatalogFixtures.followOrganizationInput();

        assertThat(GitHubFollowOrganizationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFollowUserInputIsCopied() {
        final GitHubFollowUserInput fixture = ModelCatalogFixtures.followUserInput();

        assertThat(GitHubFollowUserInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistFileTextFilterIsCopied() {
        final GitHubGistFileTextFilter fixture = ModelCatalogFixtures.gistFileTextFilter();

        assertThat(GitHubGistFileTextFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistFilesFilterIsCopied() {
        final GitHubGistFilesFilter fixture = ModelCatalogFixtures.gistFilesFilter();

        assertThat(GitHubGistFilesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistForksFilterIsCopied() {
        final GitHubGistForksFilter fixture = ModelCatalogFixtures.gistForksFilter();

        assertThat(GitHubGistForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistOrderIsCopied() {
        final GitHubGistOrder fixture = ModelCatalogFixtures.gistOrder();

        assertThat(GitHubGistOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistStargazersFilterIsCopied() {
        final GitHubGistStargazersFilter fixture = ModelCatalogFixtures.gistStargazersFilter();

        assertThat(GitHubGistStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitActorAvatarUrlFilterIsCopied() {
        final GitHubGitActorAvatarUrlFilter fixture = ModelCatalogFixtures.gitActorAvatarUrlFilter();

        assertThat(GitHubGitActorAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantEnterpriseOrganizationsMigratorRoleInputIsCopied() {
        final GitHubGrantEnterpriseOrganizationsMigratorRoleInput fixture =
                ModelCatalogFixtures.grantEnterpriseOrganizationsMigratorRoleInput();

        assertThat(GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantMigratorRoleInputIsCopied() {
        final GitHubGrantMigratorRoleInput fixture = ModelCatalogFixtures.grantMigratorRoleInput();

        assertThat(GitHubGrantMigratorRoleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportProjectInputIsCopied() {
        final GitHubImportProjectInput fixture = ModelCatalogFixtures.importProjectInput();

        assertThat(GitHubImportProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInviteEnterpriseAdminInputIsCopied() {
        final GitHubInviteEnterpriseAdminInput fixture = ModelCatalogFixtures.inviteEnterpriseAdminInput();

        assertThat(GitHubInviteEnterpriseAdminInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInviteEnterpriseMemberInputIsCopied() {
        final GitHubInviteEnterpriseMemberInput fixture = ModelCatalogFixtures.inviteEnterpriseMemberInput();

        assertThat(GitHubInviteEnterpriseMemberInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIpAllowListEntryOrderIsCopied() {
        final GitHubIpAllowListEntryOrder fixture = ModelCatalogFixtures.ipAllowListEntryOrder();

        assertThat(GitHubIpAllowListEntryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueBlockedByFilterIsCopied() {
        final GitHubIssueBlockedByFilter fixture = ModelCatalogFixtures.issueBlockedByFilter();

        assertThat(GitHubIssueBlockedByFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueBlockingFilterIsCopied() {
        final GitHubIssueBlockingFilter fixture = ModelCatalogFixtures.issueBlockingFilter();

        assertThat(GitHubIssueBlockingFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueClosedByPullRequestsReferencesFilterIsCopied() {
        final GitHubIssueClosedByPullRequestsReferencesFilter fixture =
                ModelCatalogFixtures.issueClosedByPullRequestsReferencesFilter();

        assertThat(GitHubIssueClosedByPullRequestsReferencesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentOrderIsCopied() {
        final GitHubIssueCommentOrder fixture = ModelCatalogFixtures.issueCommentOrder();

        assertThat(GitHubIssueCommentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentReactionsFilterIsCopied() {
        final GitHubIssueCommentReactionsFilter fixture = ModelCatalogFixtures.issueCommentReactionsFilter();

        assertThat(GitHubIssueCommentReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentsFilterIsCopied() {
        final GitHubIssueCommentsFilter fixture = ModelCatalogFixtures.issueCommentsFilter();

        assertThat(GitHubIssueCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueContributionsByRepositoryContributionsFilterIsCopied() {
        final GitHubIssueContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.issueContributionsByRepositoryContributionsFilter();

        assertThat(GitHubIssueContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueDependencyOrderIsCopied() {
        final GitHubIssueDependencyOrder fixture = ModelCatalogFixtures.issueDependencyOrder();

        assertThat(GitHubIssueDependencyOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldCreateOrUpdateInputIsCopied() {
        final GitHubIssueFieldCreateOrUpdateInput fixture = ModelCatalogFixtures.issueFieldCreateOrUpdateInput();

        assertThat(GitHubIssueFieldCreateOrUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldOrderIsCopied() {
        final GitHubIssueFieldOrder fixture = ModelCatalogFixtures.issueFieldOrder();

        assertThat(GitHubIssueFieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldSingleSelectOptionInputIsCopied() {
        final GitHubIssueFieldSingleSelectOptionInput fixture =
                ModelCatalogFixtures.issueFieldSingleSelectOptionInput();

        assertThat(GitHubIssueFieldSingleSelectOptionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldUpdateInputIsCopied() {
        final GitHubIssueFieldUpdateInput fixture = ModelCatalogFixtures.issueFieldUpdateInput();

        assertThat(GitHubIssueFieldUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldValueFilterIsCopied() {
        final GitHubIssueFieldValueFilter fixture = ModelCatalogFixtures.issueFieldValueFilter();

        assertThat(GitHubIssueFieldValueFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFiltersIsCopied() {
        final GitHubIssueFilters fixture = ModelCatalogFixtures.issueFilters();

        assertThat(GitHubIssueFiltersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueHovercardFilterIsCopied() {
        final GitHubIssueHovercardFilter fixture = ModelCatalogFixtures.issueHovercardFilter();

        assertThat(GitHubIssueHovercardFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueLabelsFilterIsCopied() {
        final GitHubIssueLabelsFilter fixture = ModelCatalogFixtures.issueLabelsFilter();

        assertThat(GitHubIssueLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueOrderIsCopied() {
        final GitHubIssueOrder fixture = ModelCatalogFixtures.issueOrder();

        assertThat(GitHubIssueOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueProjectCardsFilterIsCopied() {
        final GitHubIssueProjectCardsFilter fixture = ModelCatalogFixtures.issueProjectCardsFilter();

        assertThat(GitHubIssueProjectCardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueProjectItemsFilterIsCopied() {
        final GitHubIssueProjectItemsFilter fixture = ModelCatalogFixtures.issueProjectItemsFilter();

        assertThat(GitHubIssueProjectItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueProjectsV2FilterIsCopied() {
        final GitHubIssueProjectsV2Filter fixture = ModelCatalogFixtures.issueProjectsV2Filter();

        assertThat(GitHubIssueProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueReactionsFilterIsCopied() {
        final GitHubIssueReactionsFilter fixture = ModelCatalogFixtures.issueReactionsFilter();

        assertThat(GitHubIssueReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueRelatesToFilterIsCopied() {
        final GitHubIssueRelatesToFilter fixture = ModelCatalogFixtures.issueRelatesToFilter();

        assertThat(GitHubIssueRelatesToFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueRelatesToOrderIsCopied() {
        final GitHubIssueRelatesToOrder fixture = ModelCatalogFixtures.issueRelatesToOrder();

        assertThat(GitHubIssueRelatesToOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueStateReasonFilterIsCopied() {
        final GitHubIssueStateReasonFilter fixture = ModelCatalogFixtures.issueStateReasonFilter();

        assertThat(GitHubIssueStateReasonFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueStateUpdateInputIsCopied() {
        final GitHubIssueStateUpdateInput fixture = ModelCatalogFixtures.issueStateUpdateInput();

        assertThat(GitHubIssueStateUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSuggestedActorsFilterIsCopied() {
        final GitHubIssueSuggestedActorsFilter fixture = ModelCatalogFixtures.issueSuggestedActorsFilter();

        assertThat(GitHubIssueSuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTemplateLabelsFilterIsCopied() {
        final GitHubIssueTemplateLabelsFilter fixture = ModelCatalogFixtures.issueTemplateLabelsFilter();

        assertThat(GitHubIssueTemplateLabelsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTimelineFilterIsCopied() {
        final GitHubIssueTimelineFilter fixture = ModelCatalogFixtures.issueTimelineFilter();

        assertThat(GitHubIssueTimelineFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTimelineItemsFilterIsCopied() {
        final GitHubIssueTimelineItemsFilter fixture = ModelCatalogFixtures.issueTimelineItemsFilter();

        assertThat(GitHubIssueTimelineItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTrackedIssuesCountFilterIsCopied() {
        final GitHubIssueTrackedIssuesCountFilter fixture = ModelCatalogFixtures.issueTrackedIssuesCountFilter();

        assertThat(GitHubIssueTrackedIssuesCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeIssuesFilterIsCopied() {
        final GitHubIssueTypeIssuesFilter fixture = ModelCatalogFixtures.issueTypeIssuesFilter();

        assertThat(GitHubIssueTypeIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeOrderIsCopied() {
        final GitHubIssueTypeOrder fixture = ModelCatalogFixtures.issueTypeOrder();

        assertThat(GitHubIssueTypeOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeUpdateInputIsCopied() {
        final GitHubIssueTypeUpdateInput fixture = ModelCatalogFixtures.issueTypeUpdateInput();

        assertThat(GitHubIssueTypeUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelIssuesFilterIsCopied() {
        final GitHubLabelIssuesFilter fixture = ModelCatalogFixtures.labelIssuesFilter();

        assertThat(GitHubLabelIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelOrderIsCopied() {
        final GitHubLabelOrder fixture = ModelCatalogFixtures.labelOrder();

        assertThat(GitHubLabelOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelPullRequestsFilterIsCopied() {
        final GitHubLabelPullRequestsFilter fixture = ModelCatalogFixtures.labelPullRequestsFilter();

        assertThat(GitHubLabelPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelUpdateInputIsCopied() {
        final GitHubLabelUpdateInput fixture = ModelCatalogFixtures.labelUpdateInput();

        assertThat(GitHubLabelUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelableLabelsFilterIsCopied() {
        final GitHubLabelableLabelsFilter fixture = ModelCatalogFixtures.labelableLabelsFilter();

        assertThat(GitHubLabelableLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLanguageOrderIsCopied() {
        final GitHubLanguageOrder fixture = ModelCatalogFixtures.languageOrder();

        assertThat(GitHubLanguageOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkProjectV2ToRepositoryInputIsCopied() {
        final GitHubLinkProjectV2ToRepositoryInput fixture = ModelCatalogFixtures.linkProjectV2ToRepositoryInput();

        assertThat(GitHubLinkProjectV2ToRepositoryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkProjectV2ToTeamInputIsCopied() {
        final GitHubLinkProjectV2ToTeamInput fixture = ModelCatalogFixtures.linkProjectV2ToTeamInput();

        assertThat(GitHubLinkProjectV2ToTeamInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkRepositoryToProjectInputIsCopied() {
        final GitHubLinkRepositoryToProjectInput fixture = ModelCatalogFixtures.linkRepositoryToProjectInput();

        assertThat(GitHubLinkRepositoryToProjectInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLockLockableInputIsCopied() {
        final GitHubLockLockableInput fixture = ModelCatalogFixtures.lockLockableInput();

        assertThat(GitHubLockLockableInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMannequinAvatarUrlFilterIsCopied() {
        final GitHubMannequinAvatarUrlFilter fixture = ModelCatalogFixtures.mannequinAvatarUrlFilter();

        assertThat(GitHubMannequinAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMannequinOrderIsCopied() {
        final GitHubMannequinOrder fixture = ModelCatalogFixtures.mannequinOrder();

        assertThat(GitHubMannequinOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkDiscussionCommentAsAnswerInputIsCopied() {
        final GitHubMarkDiscussionCommentAsAnswerInput fixture =
                ModelCatalogFixtures.markDiscussionCommentAsAnswerInput();

        assertThat(GitHubMarkDiscussionCommentAsAnswerInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkFileAsViewedInputIsCopied() {
        final GitHubMarkFileAsViewedInput fixture = ModelCatalogFixtures.markFileAsViewedInput();

        assertThat(GitHubMarkFileAsViewedInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkProjectV2AsTemplateInputIsCopied() {
        final GitHubMarkProjectV2AsTemplateInput fixture = ModelCatalogFixtures.markProjectV2AsTemplateInput();

        assertThat(GitHubMarkProjectV2AsTemplateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkPullRequestReadyForReviewInputIsCopied() {
        final GitHubMarkPullRequestReadyForReviewInput fixture =
                ModelCatalogFixtures.markPullRequestReadyForReviewInput();

        assertThat(GitHubMarkPullRequestReadyForReviewInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplaceListingLogoUrlFilterIsCopied() {
        final GitHubMarketplaceListingLogoUrlFilter fixture = ModelCatalogFixtures.marketplaceListingLogoUrlFilter();

        assertThat(GitHubMarketplaceListingLogoUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMaxFilePathLengthParametersInputIsCopied() {
        final GitHubMaxFilePathLengthParametersInput fixture = ModelCatalogFixtures.maxFilePathLengthParametersInput();

        assertThat(GitHubMaxFilePathLengthParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMaxFileSizeParametersInputIsCopied() {
        final GitHubMaxFileSizeParametersInput fixture = ModelCatalogFixtures.maxFileSizeParametersInput();

        assertThat(GitHubMaxFileSizeParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeBranchInputIsCopied() {
        final GitHubMergeBranchInput fixture = ModelCatalogFixtures.mergeBranchInput();

        assertThat(GitHubMergeBranchInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergePullRequestInputIsCopied() {
        final GitHubMergePullRequestInput fixture = ModelCatalogFixtures.mergePullRequestInput();

        assertThat(GitHubMergePullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeQueueParametersInputIsCopied() {
        final GitHubMergeQueueParametersInput fixture = ModelCatalogFixtures.mergeQueueParametersInput();

        assertThat(GitHubMergeQueueParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneIssuesFilterIsCopied() {
        final GitHubMilestoneIssuesFilter fixture = ModelCatalogFixtures.milestoneIssuesFilter();

        assertThat(GitHubMilestoneIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneOrderIsCopied() {
        final GitHubMilestoneOrder fixture = ModelCatalogFixtures.milestoneOrder();

        assertThat(GitHubMilestoneOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestonePullRequestsFilterIsCopied() {
        final GitHubMilestonePullRequestsFilter fixture = ModelCatalogFixtures.milestonePullRequestsFilter();

        assertThat(GitHubMilestonePullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMinimizeCommentInputIsCopied() {
        final GitHubMinimizeCommentInput fixture = ModelCatalogFixtures.minimizeCommentInput();

        assertThat(GitHubMinimizeCommentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMoveProjectCardInputIsCopied() {
        final GitHubMoveProjectCardInput fixture = ModelCatalogFixtures.moveProjectCardInput();

        assertThat(GitHubMoveProjectCardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMoveProjectColumnInputIsCopied() {
        final GitHubMoveProjectColumnInput fixture = ModelCatalogFixtures.moveProjectColumnInput();

        assertThat(GitHubMoveProjectColumnInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOidcProviderExternalIdentitiesFilterIsCopied() {
        final GitHubOidcProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.oidcProviderExternalIdentitiesFilter();

        assertThat(GitHubOidcProviderExternalIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgEnterpriseOwnerOrderIsCopied() {
        final GitHubOrgEnterpriseOwnerOrder fixture = ModelCatalogFixtures.orgEnterpriseOwnerOrder();

        assertThat(GitHubOrgEnterpriseOwnerOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationAnyPinnableItemsFilterIsCopied() {
        final GitHubOrganizationAnyPinnableItemsFilter fixture =
                ModelCatalogFixtures.organizationAnyPinnableItemsFilter();

        assertThat(GitHubOrganizationAnyPinnableItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationAuditLogFilterIsCopied() {
        final GitHubOrganizationAuditLogFilter fixture = ModelCatalogFixtures.organizationAuditLogFilter();

        assertThat(GitHubOrganizationAuditLogFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationAvatarUrlFilterIsCopied() {
        final GitHubOrganizationAvatarUrlFilter fixture = ModelCatalogFixtures.organizationAvatarUrlFilter();

        assertThat(GitHubOrganizationAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationDomainsFilterIsCopied() {
        final GitHubOrganizationDomainsFilter fixture = ModelCatalogFixtures.organizationDomainsFilter();

        assertThat(GitHubOrganizationDomainsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationEnterpriseOwnersFilterIsCopied() {
        final GitHubOrganizationEnterpriseOwnersFilter fixture =
                ModelCatalogFixtures.organizationEnterpriseOwnersFilter();

        assertThat(GitHubOrganizationEnterpriseOwnersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationIdentityProviderExternalIdentitiesFilterIsCopied() {
        final GitHubOrganizationIdentityProviderExternalIdentitiesFilter fixture =
                ModelCatalogFixtures.organizationIdentityProviderExternalIdentitiesFilter();

        assertThat(GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationInnersourceVulnerabilitiesFilterIsCopied() {
        final GitHubOrganizationInnersourceVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.organizationInnersourceVulnerabilitiesFilter();

        assertThat(GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationIpAllowListEntriesFilterIsCopied() {
        final GitHubOrganizationIpAllowListEntriesFilter fixture =
                ModelCatalogFixtures.organizationIpAllowListEntriesFilter();

        assertThat(GitHubOrganizationIpAllowListEntriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationIssueFieldsFilterIsCopied() {
        final GitHubOrganizationIssueFieldsFilter fixture = ModelCatalogFixtures.organizationIssueFieldsFilter();

        assertThat(GitHubOrganizationIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationIssueTypesFilterIsCopied() {
        final GitHubOrganizationIssueTypesFilter fixture = ModelCatalogFixtures.organizationIssueTypesFilter();

        assertThat(GitHubOrganizationIssueTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationLifetimeReceivedSponsorshipValuesFilterIsCopied() {
        final GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.organizationLifetimeReceivedSponsorshipValuesFilter();

        assertThat(GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationMannequinsFilterIsCopied() {
        final GitHubOrganizationMannequinsFilter fixture = ModelCatalogFixtures.organizationMannequinsFilter();

        assertThat(GitHubOrganizationMannequinsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationMemberStatusesFilterIsCopied() {
        final GitHubOrganizationMemberStatusesFilter fixture = ModelCatalogFixtures.organizationMemberStatusesFilter();

        assertThat(GitHubOrganizationMemberStatusesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationOrderIsCopied() {
        final GitHubOrganizationOrder fixture = ModelCatalogFixtures.organizationOrder();

        assertThat(GitHubOrganizationOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPackagesFilterIsCopied() {
        final GitHubOrganizationPackagesFilter fixture = ModelCatalogFixtures.organizationPackagesFilter();

        assertThat(GitHubOrganizationPackagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPinnableItemsFilterIsCopied() {
        final GitHubOrganizationPinnableItemsFilter fixture = ModelCatalogFixtures.organizationPinnableItemsFilter();

        assertThat(GitHubOrganizationPinnableItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPinnedIssueFieldsFilterIsCopied() {
        final GitHubOrganizationPinnedIssueFieldsFilter fixture =
                ModelCatalogFixtures.organizationPinnedIssueFieldsFilter();

        assertThat(GitHubOrganizationPinnedIssueFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPinnedItemsFilterIsCopied() {
        final GitHubOrganizationPinnedItemsFilter fixture = ModelCatalogFixtures.organizationPinnedItemsFilter();

        assertThat(GitHubOrganizationPinnedItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationProjectsFilterIsCopied() {
        final GitHubOrganizationProjectsFilter fixture = ModelCatalogFixtures.organizationProjectsFilter();

        assertThat(GitHubOrganizationProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationProjectsV2FilterIsCopied() {
        final GitHubOrganizationProjectsV2Filter fixture = ModelCatalogFixtures.organizationProjectsV2Filter();

        assertThat(GitHubOrganizationProjectsV2FilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPropertyConditionTargetInputIsCopied() {
        final GitHubOrganizationPropertyConditionTargetInput fixture =
                ModelCatalogFixtures.organizationPropertyConditionTargetInput();

        assertThat(GitHubOrganizationPropertyConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPropertyTargetDefinitionInputIsCopied() {
        final GitHubOrganizationPropertyTargetDefinitionInput fixture =
                ModelCatalogFixtures.organizationPropertyTargetDefinitionInput();

        assertThat(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRepositoriesFilterIsCopied() {
        final GitHubOrganizationRepositoriesFilter fixture = ModelCatalogFixtures.organizationRepositoriesFilter();

        assertThat(GitHubOrganizationRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRepositoryDiscussionCommentsFilterIsCopied() {
        final GitHubOrganizationRepositoryDiscussionCommentsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryDiscussionCommentsFilter();

        assertThat(GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRepositoryDiscussionsFilterIsCopied() {
        final GitHubOrganizationRepositoryDiscussionsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryDiscussionsFilter();

        assertThat(GitHubOrganizationRepositoryDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRepositoryFilterIsCopied() {
        final GitHubOrganizationRepositoryFilter fixture = ModelCatalogFixtures.organizationRepositoryFilter();

        assertThat(GitHubOrganizationRepositoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRepositoryMigrationsFilterIsCopied() {
        final GitHubOrganizationRepositoryMigrationsFilter fixture =
                ModelCatalogFixtures.organizationRepositoryMigrationsFilter();

        assertThat(GitHubOrganizationRepositoryMigrationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRulesetFilterIsCopied() {
        final GitHubOrganizationRulesetFilter fixture = ModelCatalogFixtures.organizationRulesetFilter();

        assertThat(GitHubOrganizationRulesetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRulesetsFilterIsCopied() {
        final GitHubOrganizationRulesetsFilter fixture = ModelCatalogFixtures.organizationRulesetsFilter();

        assertThat(GitHubOrganizationRulesetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsoringFilterIsCopied() {
        final GitHubOrganizationSponsoringFilter fixture = ModelCatalogFixtures.organizationSponsoringFilter();

        assertThat(GitHubOrganizationSponsoringFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorsActivitiesFilterIsCopied() {
        final GitHubOrganizationSponsorsActivitiesFilter fixture =
                ModelCatalogFixtures.organizationSponsorsActivitiesFilter();

        assertThat(GitHubOrganizationSponsorsActivitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorsFilterIsCopied() {
        final GitHubOrganizationSponsorsFilter fixture = ModelCatalogFixtures.organizationSponsorsFilter();

        assertThat(GitHubOrganizationSponsorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorshipForViewerAsSponsorFilterIsCopied() {
        final GitHubOrganizationSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipForViewerAsSponsorFilter();

        assertThat(GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorshipForViewerAsSponsorableFilterIsCopied() {
        final GitHubOrganizationSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipForViewerAsSponsorableFilter();

        assertThat(GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorshipNewslettersFilterIsCopied() {
        final GitHubOrganizationSponsorshipNewslettersFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipNewslettersFilter();

        assertThat(GitHubOrganizationSponsorshipNewslettersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorshipsAsMaintainerFilterIsCopied() {
        final GitHubOrganizationSponsorshipsAsMaintainerFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipsAsMaintainerFilter();

        assertThat(GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSponsorshipsAsSponsorFilterIsCopied() {
        final GitHubOrganizationSponsorshipsAsSponsorFilter fixture =
                ModelCatalogFixtures.organizationSponsorshipsAsSponsorFilter();

        assertThat(GitHubOrganizationSponsorshipsAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationTeamsFilterIsCopied() {
        final GitHubOrganizationTeamsFilter fixture = ModelCatalogFixtures.organizationTeamsFilter();

        assertThat(GitHubOrganizationTeamsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterIsCopied() {
        final GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.organizationTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsHovercardContextRelevantOrganizationsFilterIsCopied() {
        final GitHubOrganizationsHovercardContextRelevantOrganizationsFilter fixture =
                ModelCatalogFixtures.organizationsHovercardContextRelevantOrganizationsFilter();

        assertThat(GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageFileOrderIsCopied() {
        final GitHubPackageFileOrder fixture = ModelCatalogFixtures.packageFileOrder();

        assertThat(GitHubPackageFileOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageOrderIsCopied() {
        final GitHubPackageOrder fixture = ModelCatalogFixtures.packageOrder();

        assertThat(GitHubPackageOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionFilesFilterIsCopied() {
        final GitHubPackageVersionFilesFilter fixture = ModelCatalogFixtures.packageVersionFilesFilter();

        assertThat(GitHubPackageVersionFilesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionOrderIsCopied() {
        final GitHubPackageVersionOrder fixture = ModelCatalogFixtures.packageVersionOrder();

        assertThat(GitHubPackageVersionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionsFilterIsCopied() {
        final GitHubPackageVersionsFilter fixture = ModelCatalogFixtures.packageVersionsFilter();

        assertThat(GitHubPackageVersionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPendingIssueSuggestionRefIsCopied() {
        final GitHubPendingIssueSuggestionRef fixture = ModelCatalogFixtures.pendingIssueSuggestionRef();

        assertThat(GitHubPendingIssueSuggestionRefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPinEnvironmentInputIsCopied() {
        final GitHubPinEnvironmentInput fixture = ModelCatalogFixtures.pinEnvironmentInput();

        assertThat(GitHubPinEnvironmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPinIssueCommentInputIsCopied() {
        final GitHubPinIssueCommentInput fixture = ModelCatalogFixtures.pinIssueCommentInput();

        assertThat(GitHubPinIssueCommentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPinIssueInputIsCopied() {
        final GitHubPinIssueInput fixture = ModelCatalogFixtures.pinIssueInput();

        assertThat(GitHubPinIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPinnedEnvironmentOrderIsCopied() {
        final GitHubPinnedEnvironmentOrder fixture = ModelCatalogFixtures.pinnedEnvironmentOrder();

        assertThat(GitHubPinnedEnvironmentOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPinnedIssueFieldOrderIsCopied() {
        final GitHubPinnedIssueFieldOrder fixture = ModelCatalogFixtures.pinnedIssueFieldOrder();

        assertThat(GitHubPinnedIssueFieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCardImportIsCopied() {
        final GitHubProjectCardImport fixture = ModelCatalogFixtures.projectCardImport();

        assertThat(GitHubProjectCardImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectColumnCardsFilterIsCopied() {
        final GitHubProjectColumnCardsFilter fixture = ModelCatalogFixtures.projectColumnCardsFilter();

        assertThat(GitHubProjectColumnCardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectColumnImportIsCopied() {
        final GitHubProjectColumnImport fixture = ModelCatalogFixtures.projectColumnImport();

        assertThat(GitHubProjectColumnImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectOrderIsCopied() {
        final GitHubProjectOrder fixture = ModelCatalogFixtures.projectOrder();

        assertThat(GitHubProjectOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectOwnerProjectsFilterIsCopied() {
        final GitHubProjectOwnerProjectsFilter fixture = ModelCatalogFixtures.projectOwnerProjectsFilter();

        assertThat(GitHubProjectOwnerProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPendingCardsFilterIsCopied() {
        final GitHubProjectPendingCardsFilter fixture = ModelCatalogFixtures.projectPendingCardsFilter();

        assertThat(GitHubProjectPendingCardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2CollaboratorIsCopied() {
        final GitHubProjectV2Collaborator fixture = ModelCatalogFixtures.projectV2Collaborator();

        assertThat(GitHubProjectV2CollaboratorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2FieldOrderIsCopied() {
        final GitHubProjectV2FieldOrder fixture = ModelCatalogFixtures.projectV2FieldOrder();

        assertThat(GitHubProjectV2FieldOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2FieldValueIsCopied() {
        final GitHubProjectV2FieldValue fixture = ModelCatalogFixtures.projectV2FieldValue();

        assertThat(GitHubProjectV2FieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2FieldsFilterIsCopied() {
        final GitHubProjectV2FieldsFilter fixture = ModelCatalogFixtures.projectV2FieldsFilter();

        assertThat(GitHubProjectV2FieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2FiltersIsCopied() {
        final GitHubProjectV2Filters fixture = ModelCatalogFixtures.projectV2Filters();

        assertThat(GitHubProjectV2FiltersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ItemFieldPullRequestValuePullRequestsFilterIsCopied() {
        final GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter fixture =
                ModelCatalogFixtures.projectV2ItemFieldPullRequestValuePullRequestsFilter();

        assertThat(GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ItemFieldValueOrderIsCopied() {
        final GitHubProjectV2ItemFieldValueOrder fixture = ModelCatalogFixtures.projectV2ItemFieldValueOrder();

        assertThat(GitHubProjectV2ItemFieldValueOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ItemFieldValuesFilterIsCopied() {
        final GitHubProjectV2ItemFieldValuesFilter fixture = ModelCatalogFixtures.projectV2ItemFieldValuesFilter();

        assertThat(GitHubProjectV2ItemFieldValuesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ItemOrderIsCopied() {
        final GitHubProjectV2ItemOrder fixture = ModelCatalogFixtures.projectV2ItemOrder();

        assertThat(GitHubProjectV2ItemOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ItemsFilterIsCopied() {
        final GitHubProjectV2ItemsFilter fixture = ModelCatalogFixtures.projectV2ItemsFilter();

        assertThat(GitHubProjectV2ItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2IterationIsCopied() {
        final GitHubProjectV2Iteration fixture = ModelCatalogFixtures.projectV2Iteration();

        assertThat(GitHubProjectV2IterationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2IterationFieldConfigurationInputIsCopied() {
        final GitHubProjectV2IterationFieldConfigurationInput fixture =
                ModelCatalogFixtures.projectV2IterationFieldConfigurationInput();

        assertThat(GitHubProjectV2IterationFieldConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2MultiSelectFieldMultiSelectOptionsFilterIsCopied() {
        final GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter fixture =
                ModelCatalogFixtures.projectV2MultiSelectFieldMultiSelectOptionsFilter();

        assertThat(GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2MultiSelectFieldOptionInputIsCopied() {
        final GitHubProjectV2MultiSelectFieldOptionInput fixture =
                ModelCatalogFixtures.projectV2MultiSelectFieldOptionInput();

        assertThat(GitHubProjectV2MultiSelectFieldOptionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2OrderIsCopied() {
        final GitHubProjectV2Order fixture = ModelCatalogFixtures.projectV2Order();

        assertThat(GitHubProjectV2OrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2OwnerProjectsV2FilterIsCopied() {
        final GitHubProjectV2OwnerProjectsV2Filter fixture = ModelCatalogFixtures.projectV2OwnerProjectsV2Filter();

        assertThat(GitHubProjectV2OwnerProjectsV2FilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2RepositoriesFilterIsCopied() {
        final GitHubProjectV2RepositoriesFilter fixture = ModelCatalogFixtures.projectV2RepositoriesFilter();

        assertThat(GitHubProjectV2RepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2SingleSelectFieldOptionInputIsCopied() {
        final GitHubProjectV2SingleSelectFieldOptionInput fixture =
                ModelCatalogFixtures.projectV2SingleSelectFieldOptionInput();

        assertThat(GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2SingleSelectFieldOptionsFilterIsCopied() {
        final GitHubProjectV2SingleSelectFieldOptionsFilter fixture =
                ModelCatalogFixtures.projectV2SingleSelectFieldOptionsFilter();

        assertThat(GitHubProjectV2SingleSelectFieldOptionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2StatusOrderIsCopied() {
        final GitHubProjectV2StatusOrder fixture = ModelCatalogFixtures.projectV2StatusOrder();

        assertThat(GitHubProjectV2StatusOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2StatusUpdatesFilterIsCopied() {
        final GitHubProjectV2StatusUpdatesFilter fixture = ModelCatalogFixtures.projectV2StatusUpdatesFilter();

        assertThat(GitHubProjectV2StatusUpdatesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2TeamsFilterIsCopied() {
        final GitHubProjectV2TeamsFilter fixture = ModelCatalogFixtures.projectV2TeamsFilter();

        assertThat(GitHubProjectV2TeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewConfigurationInputIsCopied() {
        final GitHubProjectV2ViewConfigurationInput fixture = ModelCatalogFixtures.projectV2ViewConfigurationInput();

        assertThat(GitHubProjectV2ViewConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewFieldsFilterIsCopied() {
        final GitHubProjectV2ViewFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewFieldsFilter();

        assertThat(GitHubProjectV2ViewFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewGroupByFieldsFilterIsCopied() {
        final GitHubProjectV2ViewGroupByFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewGroupByFieldsFilter();

        assertThat(GitHubProjectV2ViewGroupByFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewGroupByFilterIsCopied() {
        final GitHubProjectV2ViewGroupByFilter fixture = ModelCatalogFixtures.projectV2ViewGroupByFilter();

        assertThat(GitHubProjectV2ViewGroupByFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewOrderIsCopied() {
        final GitHubProjectV2ViewOrder fixture = ModelCatalogFixtures.projectV2ViewOrder();

        assertThat(GitHubProjectV2ViewOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewVerticalGroupByFieldsFilterIsCopied() {
        final GitHubProjectV2ViewVerticalGroupByFieldsFilter fixture =
                ModelCatalogFixtures.projectV2ViewVerticalGroupByFieldsFilter();

        assertThat(GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewVerticalGroupByFilterIsCopied() {
        final GitHubProjectV2ViewVerticalGroupByFilter fixture =
                ModelCatalogFixtures.projectV2ViewVerticalGroupByFilter();

        assertThat(GitHubProjectV2ViewVerticalGroupByFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewVisibleFieldsFilterIsCopied() {
        final GitHubProjectV2ViewVisibleFieldsFilter fixture = ModelCatalogFixtures.projectV2ViewVisibleFieldsFilter();

        assertThat(GitHubProjectV2ViewVisibleFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2ViewsFilterIsCopied() {
        final GitHubProjectV2ViewsFilter fixture = ModelCatalogFixtures.projectV2ViewsFilter();

        assertThat(GitHubProjectV2ViewsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2WorkflowOrderIsCopied() {
        final GitHubProjectV2WorkflowOrder fixture = ModelCatalogFixtures.projectV2WorkflowOrder();

        assertThat(GitHubProjectV2WorkflowOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectV2WorkflowsFilterIsCopied() {
        final GitHubProjectV2WorkflowsFilter fixture = ModelCatalogFixtures.projectV2WorkflowsFilter();

        assertThat(GitHubProjectV2WorkflowsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPromoteRepositoryCustomPropertyInputIsCopied() {
        final GitHubPromoteRepositoryCustomPropertyInput fixture =
                ModelCatalogFixtures.promoteRepositoryCustomPropertyInput();

        assertThat(GitHubPromoteRepositoryCustomPropertyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPropertyTargetDefinitionInputIsCopied() {
        final GitHubPropertyTargetDefinitionInput fixture = ModelCatalogFixtures.propertyTargetDefinitionInput();

        assertThat(GitHubPropertyTargetDefinitionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublishSponsorsTierInputIsCopied() {
        final GitHubPublishSponsorsTierInput fixture = ModelCatalogFixtures.publishSponsorsTierInput();

        assertThat(GitHubPublishSponsorsTierInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestAutoMergeRequestFilterIsCopied() {
        final GitHubPullRequestAutoMergeRequestFilter fixture =
                ModelCatalogFixtures.pullRequestAutoMergeRequestFilter();

        assertThat(GitHubPullRequestAutoMergeRequestFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestClosingIssuesReferencesFilterIsCopied() {
        final GitHubPullRequestClosingIssuesReferencesFilter fixture =
                ModelCatalogFixtures.pullRequestClosingIssuesReferencesFilter();

        assertThat(GitHubPullRequestClosingIssuesReferencesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentsFilterIsCopied() {
        final GitHubPullRequestCommentsFilter fixture = ModelCatalogFixtures.pullRequestCommentsFilter();

        assertThat(GitHubPullRequestCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestContributionsByRepositoryContributionsFilterIsCopied() {
        final GitHubPullRequestContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.pullRequestContributionsByRepositoryContributionsFilter();

        assertThat(GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestHovercardFilterIsCopied() {
        final GitHubPullRequestHovercardFilter fixture = ModelCatalogFixtures.pullRequestHovercardFilter();

        assertThat(GitHubPullRequestHovercardFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLabelsFilterIsCopied() {
        final GitHubPullRequestLabelsFilter fixture = ModelCatalogFixtures.pullRequestLabelsFilter();

        assertThat(GitHubPullRequestLabelsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLatestOpinionatedReviewsFilterIsCopied() {
        final GitHubPullRequestLatestOpinionatedReviewsFilter fixture =
                ModelCatalogFixtures.pullRequestLatestOpinionatedReviewsFilter();

        assertThat(GitHubPullRequestLatestOpinionatedReviewsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestOrderIsCopied() {
        final GitHubPullRequestOrder fixture = ModelCatalogFixtures.pullRequestOrder();

        assertThat(GitHubPullRequestOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestParametersInputIsCopied() {
        final GitHubPullRequestParametersInput fixture = ModelCatalogFixtures.pullRequestParametersInput();

        assertThat(GitHubPullRequestParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestProjectCardsFilterIsCopied() {
        final GitHubPullRequestProjectCardsFilter fixture = ModelCatalogFixtures.pullRequestProjectCardsFilter();

        assertThat(GitHubPullRequestProjectCardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestProjectItemsFilterIsCopied() {
        final GitHubPullRequestProjectItemsFilter fixture = ModelCatalogFixtures.pullRequestProjectItemsFilter();

        assertThat(GitHubPullRequestProjectItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestProjectsV2FilterIsCopied() {
        final GitHubPullRequestProjectsV2Filter fixture = ModelCatalogFixtures.pullRequestProjectsV2Filter();

        assertThat(GitHubPullRequestProjectsV2FilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReactionsFilterIsCopied() {
        final GitHubPullRequestReactionsFilter fixture = ModelCatalogFixtures.pullRequestReactionsFilter();

        assertThat(GitHubPullRequestReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentReactionsFilterIsCopied() {
        final GitHubPullRequestReviewCommentReactionsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewCommentReactionsFilter();

        assertThat(GitHubPullRequestReviewCommentReactionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewContributionsByRepositoryContributionsFilterIsCopied() {
        final GitHubPullRequestReviewContributionsByRepositoryContributionsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewContributionsByRepositoryContributionsFilter();

        assertThat(GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewReactionsFilterIsCopied() {
        final GitHubPullRequestReviewReactionsFilter fixture = ModelCatalogFixtures.pullRequestReviewReactionsFilter();

        assertThat(GitHubPullRequestReviewReactionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewThreadCommentsFilterIsCopied() {
        final GitHubPullRequestReviewThreadCommentsFilter fixture =
                ModelCatalogFixtures.pullRequestReviewThreadCommentsFilter();

        assertThat(GitHubPullRequestReviewThreadCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewsFilterIsCopied() {
        final GitHubPullRequestReviewsFilter fixture = ModelCatalogFixtures.pullRequestReviewsFilter();

        assertThat(GitHubPullRequestReviewsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestSuggestedActorsFilterIsCopied() {
        final GitHubPullRequestSuggestedActorsFilter fixture = ModelCatalogFixtures.pullRequestSuggestedActorsFilter();

        assertThat(GitHubPullRequestSuggestedActorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestSuggestedReviewerActorsFilterIsCopied() {
        final GitHubPullRequestSuggestedReviewerActorsFilter fixture =
                ModelCatalogFixtures.pullRequestSuggestedReviewerActorsFilter();

        assertThat(GitHubPullRequestSuggestedReviewerActorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestThreadCommentsFilterIsCopied() {
        final GitHubPullRequestThreadCommentsFilter fixture = ModelCatalogFixtures.pullRequestThreadCommentsFilter();

        assertThat(GitHubPullRequestThreadCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestTimelineFilterIsCopied() {
        final GitHubPullRequestTimelineFilter fixture = ModelCatalogFixtures.pullRequestTimelineFilter();

        assertThat(GitHubPullRequestTimelineFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestTimelineItemsFilterIsCopied() {
        final GitHubPullRequestTimelineItemsFilter fixture = ModelCatalogFixtures.pullRequestTimelineItemsFilter();

        assertThat(GitHubPullRequestTimelineItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestViewerCanDisableAutoMergeFilterIsCopied() {
        final GitHubPullRequestViewerCanDisableAutoMergeFilter fixture =
                ModelCatalogFixtures.pullRequestViewerCanDisableAutoMergeFilter();

        assertThat(GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestViewerCanEnableAutoMergeFilterIsCopied() {
        final GitHubPullRequestViewerCanEnableAutoMergeFilter fixture =
                ModelCatalogFixtures.pullRequestViewerCanEnableAutoMergeFilter();

        assertThat(GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestViewerMergeBodyTextFilterIsCopied() {
        final GitHubPullRequestViewerMergeBodyTextFilter fixture =
                ModelCatalogFixtures.pullRequestViewerMergeBodyTextFilter();

        assertThat(GitHubPullRequestViewerMergeBodyTextFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestViewerMergeHeadlineTextFilterIsCopied() {
        final GitHubPullRequestViewerMergeHeadlineTextFilter fixture =
                ModelCatalogFixtures.pullRequestViewerMergeHeadlineTextFilter();

        assertThat(GitHubPullRequestViewerMergeHeadlineTextFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryEnterpriseFilterIsCopied() {
        final GitHubQueryEnterpriseFilter fixture = ModelCatalogFixtures.queryEnterpriseFilter();

        assertThat(GitHubQueryEnterpriseFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMarketplaceCategoriesFilterIsCopied() {
        final GitHubQueryMarketplaceCategoriesFilter fixture = ModelCatalogFixtures.queryMarketplaceCategoriesFilter();

        assertThat(GitHubQueryMarketplaceCategoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMarketplaceCategoryFilterIsCopied() {
        final GitHubQueryMarketplaceCategoryFilter fixture = ModelCatalogFixtures.queryMarketplaceCategoryFilter();

        assertThat(GitHubQueryMarketplaceCategoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMarketplaceListingsFilterIsCopied() {
        final GitHubQueryMarketplaceListingsFilter fixture = ModelCatalogFixtures.queryMarketplaceListingsFilter();

        assertThat(GitHubQueryMarketplaceListingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRateLimitFilterIsCopied() {
        final GitHubQueryRateLimitFilter fixture = ModelCatalogFixtures.queryRateLimitFilter();

        assertThat(GitHubQueryRateLimitFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRepositoryFilterIsCopied() {
        final GitHubQueryRepositoryFilter fixture = ModelCatalogFixtures.queryRepositoryFilter();

        assertThat(GitHubQueryRepositoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySecurityAdvisoriesFilterIsCopied() {
        final GitHubQuerySecurityAdvisoriesFilter fixture = ModelCatalogFixtures.querySecurityAdvisoriesFilter();

        assertThat(GitHubQuerySecurityAdvisoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySecurityVulnerabilitiesFilterIsCopied() {
        final GitHubQuerySecurityVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.querySecurityVulnerabilitiesFilter();

        assertThat(GitHubQuerySecurityVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySponsorablesFilterIsCopied() {
        final GitHubQuerySponsorablesFilter fixture = ModelCatalogFixtures.querySponsorablesFilter();

        assertThat(GitHubQuerySponsorablesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReactableReactionsFilterIsCopied() {
        final GitHubReactableReactionsFilter fixture = ModelCatalogFixtures.reactableReactionsFilter();

        assertThat(GitHubReactableReactionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReactionOrderIsCopied() {
        final GitHubReactionOrder fixture = ModelCatalogFixtures.reactionOrder();

        assertThat(GitHubReactionOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefAssociatedPullRequestsFilterIsCopied() {
        final GitHubRefAssociatedPullRequestsFilter fixture = ModelCatalogFixtures.refAssociatedPullRequestsFilter();

        assertThat(GitHubRefAssociatedPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefNameConditionTargetInputIsCopied() {
        final GitHubRefNameConditionTargetInput fixture = ModelCatalogFixtures.refNameConditionTargetInput();

        assertThat(GitHubRefNameConditionTargetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefOrderIsCopied() {
        final GitHubRefOrder fixture = ModelCatalogFixtures.refOrder();

        assertThat(GitHubRefOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefRulesFilterIsCopied() {
        final GitHubRefRulesFilter fixture = ModelCatalogFixtures.refRulesFilter();

        assertThat(GitHubRefRulesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefUpdateIsCopied() {
        final GitHubRefUpdate fixture = ModelCatalogFixtures.refUpdate();

        assertThat(GitHubRefUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRegenerateEnterpriseIdentityProviderRecoveryCodesInputIsCopied() {
        final GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInput fixture =
                ModelCatalogFixtures.regenerateEnterpriseIdentityProviderRecoveryCodesInput();

        assertThat(GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRegenerateVerifiableDomainTokenInputIsCopied() {
        final GitHubRegenerateVerifiableDomainTokenInput fixture =
                ModelCatalogFixtures.regenerateVerifiableDomainTokenInput();

        assertThat(GitHubRegenerateVerifiableDomainTokenInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRejectDeploymentsInputIsCopied() {
        final GitHubRejectDeploymentsInput fixture = ModelCatalogFixtures.rejectDeploymentsInput();

        assertThat(GitHubRejectDeploymentsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRejectPendingIssueSuggestionsInputIsCopied() {
        final GitHubRejectPendingIssueSuggestionsInput fixture =
                ModelCatalogFixtures.rejectPendingIssueSuggestionsInput();

        assertThat(GitHubRejectPendingIssueSuggestionsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseOrderIsCopied() {
        final GitHubReleaseOrder fixture = ModelCatalogFixtures.releaseOrder();

        assertThat(GitHubReleaseOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseReactionsFilterIsCopied() {
        final GitHubReleaseReactionsFilter fixture = ModelCatalogFixtures.releaseReactionsFilter();

        assertThat(GitHubReleaseReactionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseReleaseAssetsFilterIsCopied() {
        final GitHubReleaseReleaseAssetsFilter fixture = ModelCatalogFixtures.releaseReleaseAssetsFilter();

        assertThat(GitHubReleaseReleaseAssetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseShortDescriptionHTMLFilterIsCopied() {
        final GitHubReleaseShortDescriptionHTMLFilter fixture =
                ModelCatalogFixtures.releaseShortDescriptionHTMLFilter();

        assertThat(GitHubReleaseShortDescriptionHTMLFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveAssigneesFromAssignableInputIsCopied() {
        final GitHubRemoveAssigneesFromAssignableInput fixture =
                ModelCatalogFixtures.removeAssigneesFromAssignableInput();

        assertThat(GitHubRemoveAssigneesFromAssignableInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveBlockedByInputIsCopied() {
        final GitHubRemoveBlockedByInput fixture = ModelCatalogFixtures.removeBlockedByInput();

        assertThat(GitHubRemoveBlockedByInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveCloseIssueReferencesInputIsCopied() {
        final GitHubRemoveCloseIssueReferencesInput fixture = ModelCatalogFixtures.removeCloseIssueReferencesInput();

        assertThat(GitHubRemoveCloseIssueReferencesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveEnterpriseAdminInputIsCopied() {
        final GitHubRemoveEnterpriseAdminInput fixture = ModelCatalogFixtures.removeEnterpriseAdminInput();

        assertThat(GitHubRemoveEnterpriseAdminInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveEnterpriseIdentityProviderInputIsCopied() {
        final GitHubRemoveEnterpriseIdentityProviderInput fixture =
                ModelCatalogFixtures.removeEnterpriseIdentityProviderInput();

        assertThat(GitHubRemoveEnterpriseIdentityProviderInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveEnterpriseMemberInputIsCopied() {
        final GitHubRemoveEnterpriseMemberInput fixture = ModelCatalogFixtures.removeEnterpriseMemberInput();

        assertThat(GitHubRemoveEnterpriseMemberInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveEnterpriseOrganizationInputIsCopied() {
        final GitHubRemoveEnterpriseOrganizationInput fixture =
                ModelCatalogFixtures.removeEnterpriseOrganizationInput();

        assertThat(GitHubRemoveEnterpriseOrganizationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveEnterpriseSupportEntitlementInputIsCopied() {
        final GitHubRemoveEnterpriseSupportEntitlementInput fixture =
                ModelCatalogFixtures.removeEnterpriseSupportEntitlementInput();

        assertThat(GitHubRemoveEnterpriseSupportEntitlementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveLabelsFromLabelableInputIsCopied() {
        final GitHubRemoveLabelsFromLabelableInput fixture = ModelCatalogFixtures.removeLabelsFromLabelableInput();

        assertThat(GitHubRemoveLabelsFromLabelableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveOutsideCollaboratorInputIsCopied() {
        final GitHubRemoveOutsideCollaboratorInput fixture = ModelCatalogFixtures.removeOutsideCollaboratorInput();

        assertThat(GitHubRemoveOutsideCollaboratorInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemovePullRequestCreationCapBypassUsersInputIsCopied() {
        final GitHubRemovePullRequestCreationCapBypassUsersInput fixture =
                ModelCatalogFixtures.removePullRequestCreationCapBypassUsersInput();

        assertThat(GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveReactionInputIsCopied() {
        final GitHubRemoveReactionInput fixture = ModelCatalogFixtures.removeReactionInput();

        assertThat(GitHubRemoveReactionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveRelatesToInputIsCopied() {
        final GitHubRemoveRelatesToInput fixture = ModelCatalogFixtures.removeRelatesToInput();

        assertThat(GitHubRemoveRelatesToInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveStarInputIsCopied() {
        final GitHubRemoveStarInput fixture = ModelCatalogFixtures.removeStarInput();

        assertThat(GitHubRemoveStarInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveSubIssueInputIsCopied() {
        final GitHubRemoveSubIssueInput fixture = ModelCatalogFixtures.removeSubIssueInput();

        assertThat(GitHubRemoveSubIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveUpvoteInputIsCopied() {
        final GitHubRemoveUpvoteInput fixture = ModelCatalogFixtures.removeUpvoteInput();

        assertThat(GitHubRemoveUpvoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReopenDiscussionInputIsCopied() {
        final GitHubReopenDiscussionInput fixture = ModelCatalogFixtures.reopenDiscussionInput();

        assertThat(GitHubReopenDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReopenIssueInputIsCopied() {
        final GitHubReopenIssueInput fixture = ModelCatalogFixtures.reopenIssueInput();

        assertThat(GitHubReopenIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReopenPullRequestInputIsCopied() {
        final GitHubReopenPullRequestInput fixture = ModelCatalogFixtures.reopenPullRequestInput();

        assertThat(GitHubReopenPullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReorderEnvironmentInputIsCopied() {
        final GitHubReorderEnvironmentInput fixture = ModelCatalogFixtures.reorderEnvironmentInput();

        assertThat(GitHubReorderEnvironmentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReplaceActorsForAssignableInputIsCopied() {
        final GitHubReplaceActorsForAssignableInput fixture = ModelCatalogFixtures.replaceActorsForAssignableInput();

        assertThat(GitHubReplaceActorsForAssignableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryAssignableUsersFilterIsCopied() {
        final GitHubRepositoryAssignableUsersFilter fixture = ModelCatalogFixtures.repositoryAssignableUsersFilter();

        assertThat(GitHubRepositoryAssignableUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCodeownersFilterIsCopied() {
        final GitHubRepositoryCodeownersFilter fixture = ModelCatalogFixtures.repositoryCodeownersFilter();

        assertThat(GitHubRepositoryCodeownersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCollaboratorsFilterIsCopied() {
        final GitHubRepositoryCollaboratorsFilter fixture = ModelCatalogFixtures.repositoryCollaboratorsFilter();

        assertThat(GitHubRepositoryCollaboratorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryDependencyGraphManifestsFilterIsCopied() {
        final GitHubRepositoryDependencyGraphManifestsFilter fixture =
                ModelCatalogFixtures.repositoryDependencyGraphManifestsFilter();

        assertThat(GitHubRepositoryDependencyGraphManifestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryDeploymentsFilterIsCopied() {
        final GitHubRepositoryDeploymentsFilter fixture = ModelCatalogFixtures.repositoryDeploymentsFilter();

        assertThat(GitHubRepositoryDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryDiscussionCategoriesFilterIsCopied() {
        final GitHubRepositoryDiscussionCategoriesFilter fixture =
                ModelCatalogFixtures.repositoryDiscussionCategoriesFilter();

        assertThat(GitHubRepositoryDiscussionCategoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryDiscussionsFilterIsCopied() {
        final GitHubRepositoryDiscussionsFilter fixture = ModelCatalogFixtures.repositoryDiscussionsFilter();

        assertThat(GitHubRepositoryDiscussionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryEnvironmentsFilterIsCopied() {
        final GitHubRepositoryEnvironmentsFilter fixture = ModelCatalogFixtures.repositoryEnvironmentsFilter();

        assertThat(GitHubRepositoryEnvironmentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryForksFilterIsCopied() {
        final GitHubRepositoryForksFilter fixture = ModelCatalogFixtures.repositoryForksFilter();

        assertThat(GitHubRepositoryForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIdConditionTargetInputIsCopied() {
        final GitHubRepositoryIdConditionTargetInput fixture = ModelCatalogFixtures.repositoryIdConditionTargetInput();

        assertThat(GitHubRepositoryIdConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryInfoShortDescriptionHTMLFilterIsCopied() {
        final GitHubRepositoryInfoShortDescriptionHTMLFilter fixture =
                ModelCatalogFixtures.repositoryInfoShortDescriptionHTMLFilter();

        assertThat(GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryInvitationOrderIsCopied() {
        final GitHubRepositoryInvitationOrder fixture = ModelCatalogFixtures.repositoryInvitationOrder();

        assertThat(GitHubRepositoryInvitationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIssueFieldsFilterIsCopied() {
        final GitHubRepositoryIssueFieldsFilter fixture = ModelCatalogFixtures.repositoryIssueFieldsFilter();

        assertThat(GitHubRepositoryIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIssueTypesFilterIsCopied() {
        final GitHubRepositoryIssueTypesFilter fixture = ModelCatalogFixtures.repositoryIssueTypesFilter();

        assertThat(GitHubRepositoryIssueTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIssuesFilterIsCopied() {
        final GitHubRepositoryIssuesFilter fixture = ModelCatalogFixtures.repositoryIssuesFilter();

        assertThat(GitHubRepositoryIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLabelsFilterIsCopied() {
        final GitHubRepositoryLabelsFilter fixture = ModelCatalogFixtures.repositoryLabelsFilter();

        assertThat(GitHubRepositoryLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLanguagesFilterIsCopied() {
        final GitHubRepositoryLanguagesFilter fixture = ModelCatalogFixtures.repositoryLanguagesFilter();

        assertThat(GitHubRepositoryLanguagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryMentionableUsersFilterIsCopied() {
        final GitHubRepositoryMentionableUsersFilter fixture = ModelCatalogFixtures.repositoryMentionableUsersFilter();

        assertThat(GitHubRepositoryMentionableUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryMergeQueueFilterIsCopied() {
        final GitHubRepositoryMergeQueueFilter fixture = ModelCatalogFixtures.repositoryMergeQueueFilter();

        assertThat(GitHubRepositoryMergeQueueFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryMigrationOrderIsCopied() {
        final GitHubRepositoryMigrationOrder fixture = ModelCatalogFixtures.repositoryMigrationOrder();

        assertThat(GitHubRepositoryMigrationOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryMilestonesFilterIsCopied() {
        final GitHubRepositoryMilestonesFilter fixture = ModelCatalogFixtures.repositoryMilestonesFilter();

        assertThat(GitHubRepositoryMilestonesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryNameConditionTargetInputIsCopied() {
        final GitHubRepositoryNameConditionTargetInput fixture =
                ModelCatalogFixtures.repositoryNameConditionTargetInput();

        assertThat(GitHubRepositoryNameConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryObjectFilterIsCopied() {
        final GitHubRepositoryObjectFilter fixture = ModelCatalogFixtures.repositoryObjectFilter();

        assertThat(GitHubRepositoryObjectFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryOrderIsCopied() {
        final GitHubRepositoryOrder fixture = ModelCatalogFixtures.repositoryOrder();

        assertThat(GitHubRepositoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryOwnerAvatarUrlFilterIsCopied() {
        final GitHubRepositoryOwnerAvatarUrlFilter fixture = ModelCatalogFixtures.repositoryOwnerAvatarUrlFilter();

        assertThat(GitHubRepositoryOwnerAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryOwnerRepositoriesFilterIsCopied() {
        final GitHubRepositoryOwnerRepositoriesFilter fixture =
                ModelCatalogFixtures.repositoryOwnerRepositoriesFilter();

        assertThat(GitHubRepositoryOwnerRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryOwnerRepositoryFilterIsCopied() {
        final GitHubRepositoryOwnerRepositoryFilter fixture = ModelCatalogFixtures.repositoryOwnerRepositoryFilter();

        assertThat(GitHubRepositoryOwnerRepositoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPackagesFilterIsCopied() {
        final GitHubRepositoryPackagesFilter fixture = ModelCatalogFixtures.repositoryPackagesFilter();

        assertThat(GitHubRepositoryPackagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPinnedEnvironmentsFilterIsCopied() {
        final GitHubRepositoryPinnedEnvironmentsFilter fixture =
                ModelCatalogFixtures.repositoryPinnedEnvironmentsFilter();

        assertThat(GitHubRepositoryPinnedEnvironmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPinnedIssueFieldsFilterIsCopied() {
        final GitHubRepositoryPinnedIssueFieldsFilter fixture =
                ModelCatalogFixtures.repositoryPinnedIssueFieldsFilter();

        assertThat(GitHubRepositoryPinnedIssueFieldsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryProjectsFilterIsCopied() {
        final GitHubRepositoryProjectsFilter fixture = ModelCatalogFixtures.repositoryProjectsFilter();

        assertThat(GitHubRepositoryProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryProjectsV2FilterIsCopied() {
        final GitHubRepositoryProjectsV2Filter fixture = ModelCatalogFixtures.repositoryProjectsV2Filter();

        assertThat(GitHubRepositoryProjectsV2FilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPropertyConditionTargetInputIsCopied() {
        final GitHubRepositoryPropertyConditionTargetInput fixture =
                ModelCatalogFixtures.repositoryPropertyConditionTargetInput();

        assertThat(GitHubRepositoryPropertyConditionTargetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPullRequestsFilterIsCopied() {
        final GitHubRepositoryPullRequestsFilter fixture = ModelCatalogFixtures.repositoryPullRequestsFilter();

        assertThat(GitHubRepositoryPullRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRefsFilterIsCopied() {
        final GitHubRepositoryRefsFilter fixture = ModelCatalogFixtures.repositoryRefsFilter();

        assertThat(GitHubRepositoryRefsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryReleasesFilterIsCopied() {
        final GitHubRepositoryReleasesFilter fixture = ModelCatalogFixtures.repositoryReleasesFilter();

        assertThat(GitHubRepositoryReleasesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleConditionsInputIsCopied() {
        final GitHubRepositoryRuleConditionsInput fixture = ModelCatalogFixtures.repositoryRuleConditionsInput();

        assertThat(GitHubRepositoryRuleConditionsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleInputIsCopied() {
        final GitHubRepositoryRuleInput fixture = ModelCatalogFixtures.repositoryRuleInput();

        assertThat(GitHubRepositoryRuleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleOrderIsCopied() {
        final GitHubRepositoryRuleOrder fixture = ModelCatalogFixtures.repositoryRuleOrder();

        assertThat(GitHubRepositoryRuleOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetBypassActorInputIsCopied() {
        final GitHubRepositoryRulesetBypassActorInput fixture =
                ModelCatalogFixtures.repositoryRulesetBypassActorInput();

        assertThat(GitHubRepositoryRulesetBypassActorInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetFilterIsCopied() {
        final GitHubRepositoryRulesetFilter fixture = ModelCatalogFixtures.repositoryRulesetFilter();

        assertThat(GitHubRepositoryRulesetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetRulesFilterIsCopied() {
        final GitHubRepositoryRulesetRulesFilter fixture = ModelCatalogFixtures.repositoryRulesetRulesFilter();

        assertThat(GitHubRepositoryRulesetRulesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetsFilterIsCopied() {
        final GitHubRepositoryRulesetsFilter fixture = ModelCatalogFixtures.repositoryRulesetsFilter();

        assertThat(GitHubRepositoryRulesetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryShortDescriptionHTMLFilterIsCopied() {
        final GitHubRepositoryShortDescriptionHTMLFilter fixture =
                ModelCatalogFixtures.repositoryShortDescriptionHTMLFilter();

        assertThat(GitHubRepositoryShortDescriptionHTMLFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryStargazersFilterIsCopied() {
        final GitHubRepositoryStargazersFilter fixture = ModelCatalogFixtures.repositoryStargazersFilter();

        assertThat(GitHubRepositoryStargazersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositorySuggestedActorsFilterIsCopied() {
        final GitHubRepositorySuggestedActorsFilter fixture = ModelCatalogFixtures.repositorySuggestedActorsFilter();

        assertThat(GitHubRepositorySuggestedActorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryVulnerabilityAlertsFilterIsCopied() {
        final GitHubRepositoryVulnerabilityAlertsFilter fixture =
                ModelCatalogFixtures.repositoryVulnerabilityAlertsFilter();

        assertThat(GitHubRepositoryVulnerabilityAlertsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReprioritizeSubIssueInputIsCopied() {
        final GitHubReprioritizeSubIssueInput fixture = ModelCatalogFixtures.reprioritizeSubIssueInput();

        assertThat(GitHubReprioritizeSubIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequestCopilotCodeReviewInputIsCopied() {
        final GitHubRequestCopilotCodeReviewInput fixture = ModelCatalogFixtures.requestCopilotCodeReviewInput();

        assertThat(GitHubRequestCopilotCodeReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequestReviewsByLoginInputIsCopied() {
        final GitHubRequestReviewsByLoginInput fixture = ModelCatalogFixtures.requestReviewsByLoginInput();

        assertThat(GitHubRequestReviewsByLoginInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequestReviewsInputIsCopied() {
        final GitHubRequestReviewsInput fixture = ModelCatalogFixtures.requestReviewsInput();

        assertThat(GitHubRequestReviewsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequiredDeploymentsParametersInputIsCopied() {
        final GitHubRequiredDeploymentsParametersInput fixture =
                ModelCatalogFixtures.requiredDeploymentsParametersInput();

        assertThat(GitHubRequiredDeploymentsParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequiredReviewerConfigurationInputIsCopied() {
        final GitHubRequiredReviewerConfigurationInput fixture =
                ModelCatalogFixtures.requiredReviewerConfigurationInput();

        assertThat(GitHubRequiredReviewerConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequiredStatusCheckInputIsCopied() {
        final GitHubRequiredStatusCheckInput fixture = ModelCatalogFixtures.requiredStatusCheckInput();

        assertThat(GitHubRequiredStatusCheckInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequiredStatusChecksParametersInputIsCopied() {
        final GitHubRequiredStatusChecksParametersInput fixture =
                ModelCatalogFixtures.requiredStatusChecksParametersInput();

        assertThat(GitHubRequiredStatusChecksParametersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRerequestCheckSuiteInputIsCopied() {
        final GitHubRerequestCheckSuiteInput fixture = ModelCatalogFixtures.rerequestCheckSuiteInput();

        assertThat(GitHubRerequestCheckSuiteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRerequestReviewsInputIsCopied() {
        final GitHubRerequestReviewsInput fixture = ModelCatalogFixtures.rerequestReviewsInput();

        assertThat(GitHubRerequestReviewsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResolveReviewThreadInputIsCopied() {
        final GitHubResolveReviewThreadInput fixture = ModelCatalogFixtures.resolveReviewThreadInput();

        assertThat(GitHubResolveReviewThreadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRetireSponsorsTierInputIsCopied() {
        final GitHubRetireSponsorsTierInput fixture = ModelCatalogFixtures.retireSponsorsTierInput();

        assertThat(GitHubRetireSponsorsTierInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevertPullRequestInputIsCopied() {
        final GitHubRevertPullRequestInput fixture = ModelCatalogFixtures.revertPullRequestInput();

        assertThat(GitHubRevertPullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeEnterpriseOrganizationsMigratorRoleInputIsCopied() {
        final GitHubRevokeEnterpriseOrganizationsMigratorRoleInput fixture =
                ModelCatalogFixtures.revokeEnterpriseOrganizationsMigratorRoleInput();

        assertThat(GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeMigratorRoleInputIsCopied() {
        final GitHubRevokeMigratorRoleInput fixture = ModelCatalogFixtures.revokeMigratorRoleInput();

        assertThat(GitHubRevokeMigratorRoleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleParametersInputIsCopied() {
        final GitHubRuleParametersInput fixture = ModelCatalogFixtures.ruleParametersInput();

        assertThat(GitHubRuleParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSavedReplyOrderIsCopied() {
        final GitHubSavedReplyOrder fixture = ModelCatalogFixtures.savedReplyOrder();

        assertThat(GitHubSavedReplyOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAdvisoryIdentifierFilterIsCopied() {
        final GitHubSecurityAdvisoryIdentifierFilter fixture = ModelCatalogFixtures.securityAdvisoryIdentifierFilter();

        assertThat(GitHubSecurityAdvisoryIdentifierFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAdvisoryOrderIsCopied() {
        final GitHubSecurityAdvisoryOrder fixture = ModelCatalogFixtures.securityAdvisoryOrder();

        assertThat(GitHubSecurityAdvisoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAdvisoryVulnerabilitiesFilterIsCopied() {
        final GitHubSecurityAdvisoryVulnerabilitiesFilter fixture =
                ModelCatalogFixtures.securityAdvisoryVulnerabilitiesFilter();

        assertThat(GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityVulnerabilityOrderIsCopied() {
        final GitHubSecurityVulnerabilityOrder fixture = ModelCatalogFixtures.securityVulnerabilityOrder();

        assertThat(GitHubSecurityVulnerabilityOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetEnterpriseIdentityProviderInputIsCopied() {
        final GitHubSetEnterpriseIdentityProviderInput fixture =
                ModelCatalogFixtures.setEnterpriseIdentityProviderInput();

        assertThat(GitHubSetEnterpriseIdentityProviderInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetIssueFieldValueInputIsCopied() {
        final GitHubSetIssueFieldValueInput fixture = ModelCatalogFixtures.setIssueFieldValueInput();

        assertThat(GitHubSetIssueFieldValueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetIssueStatusInputIsCopied() {
        final GitHubSetIssueStatusInput fixture = ModelCatalogFixtures.setIssueStatusInput();

        assertThat(GitHubSetIssueStatusInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetOrganizationInteractionLimitInputIsCopied() {
        final GitHubSetOrganizationInteractionLimitInput fixture =
                ModelCatalogFixtures.setOrganizationInteractionLimitInput();

        assertThat(GitHubSetOrganizationInteractionLimitInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetPullRequestStatusInputIsCopied() {
        final GitHubSetPullRequestStatusInput fixture = ModelCatalogFixtures.setPullRequestStatusInput();

        assertThat(GitHubSetPullRequestStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepositoryCustomPropertyValuesInputIsCopied() {
        final GitHubSetRepositoryCustomPropertyValuesInput fixture =
                ModelCatalogFixtures.setRepositoryCustomPropertyValuesInput();

        assertThat(GitHubSetRepositoryCustomPropertyValuesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepositoryInteractionLimitInputIsCopied() {
        final GitHubSetRepositoryInteractionLimitInput fixture =
                ModelCatalogFixtures.setRepositoryInteractionLimitInput();

        assertThat(GitHubSetRepositoryInteractionLimitInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetUserInteractionLimitInputIsCopied() {
        final GitHubSetUserInteractionLimitInput fixture = ModelCatalogFixtures.setUserInteractionLimitInput();

        assertThat(GitHubSetUserInteractionLimitInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorAndLifetimeValueOrderIsCopied() {
        final GitHubSponsorAndLifetimeValueOrder fixture = ModelCatalogFixtures.sponsorAndLifetimeValueOrder();

        assertThat(GitHubSponsorAndLifetimeValueOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorOrderIsCopied() {
        final GitHubSponsorOrder fixture = ModelCatalogFixtures.sponsorOrder();

        assertThat(GitHubSponsorOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableLifetimeReceivedSponsorshipValuesFilterIsCopied() {
        final GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.sponsorableLifetimeReceivedSponsorshipValuesFilter();

        assertThat(GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableOrderIsCopied() {
        final GitHubSponsorableOrder fixture = ModelCatalogFixtures.sponsorableOrder();

        assertThat(GitHubSponsorableOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsoringFilterIsCopied() {
        final GitHubSponsorableSponsoringFilter fixture = ModelCatalogFixtures.sponsorableSponsoringFilter();

        assertThat(GitHubSponsorableSponsoringFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorsActivitiesFilterIsCopied() {
        final GitHubSponsorableSponsorsActivitiesFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorsActivitiesFilter();

        assertThat(GitHubSponsorableSponsorsActivitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorsFilterIsCopied() {
        final GitHubSponsorableSponsorsFilter fixture = ModelCatalogFixtures.sponsorableSponsorsFilter();

        assertThat(GitHubSponsorableSponsorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorshipForViewerAsSponsorFilterIsCopied() {
        final GitHubSponsorableSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipForViewerAsSponsorFilter();

        assertThat(GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorshipForViewerAsSponsorableFilterIsCopied() {
        final GitHubSponsorableSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipForViewerAsSponsorableFilter();

        assertThat(GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorshipNewslettersFilterIsCopied() {
        final GitHubSponsorableSponsorshipNewslettersFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipNewslettersFilter();

        assertThat(GitHubSponsorableSponsorshipNewslettersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorshipsAsMaintainerFilterIsCopied() {
        final GitHubSponsorableSponsorshipsAsMaintainerFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipsAsMaintainerFilter();

        assertThat(GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableSponsorshipsAsSponsorFilterIsCopied() {
        final GitHubSponsorableSponsorshipsAsSponsorFilter fixture =
                ModelCatalogFixtures.sponsorableSponsorshipsAsSponsorFilter();

        assertThat(GitHubSponsorableSponsorshipsAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterIsCopied() {
        final GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.sponsorableTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorsActivityOrderIsCopied() {
        final GitHubSponsorsActivityOrder fixture = ModelCatalogFixtures.sponsorsActivityOrder();

        assertThat(GitHubSponsorsActivityOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorsListingFeaturedItemsFilterIsCopied() {
        final GitHubSponsorsListingFeaturedItemsFilter fixture =
                ModelCatalogFixtures.sponsorsListingFeaturedItemsFilter();

        assertThat(GitHubSponsorsListingFeaturedItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorsListingTiersFilterIsCopied() {
        final GitHubSponsorsListingTiersFilter fixture = ModelCatalogFixtures.sponsorsListingTiersFilter();

        assertThat(GitHubSponsorsListingTiersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorsTierAdminInfoSponsorshipsFilterIsCopied() {
        final GitHubSponsorsTierAdminInfoSponsorshipsFilter fixture =
                ModelCatalogFixtures.sponsorsTierAdminInfoSponsorshipsFilter();

        assertThat(GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorsTierOrderIsCopied() {
        final GitHubSponsorsTierOrder fixture = ModelCatalogFixtures.sponsorsTierOrder();

        assertThat(GitHubSponsorsTierOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorshipNewsletterOrderIsCopied() {
        final GitHubSponsorshipNewsletterOrder fixture = ModelCatalogFixtures.sponsorshipNewsletterOrder();

        assertThat(GitHubSponsorshipNewsletterOrderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSponsorshipOrderIsCopied() {
        final GitHubSponsorshipOrder fixture = ModelCatalogFixtures.sponsorshipOrder();

        assertThat(GitHubSponsorshipOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStarOrderIsCopied() {
        final GitHubStarOrder fixture = ModelCatalogFixtures.starOrder();

        assertThat(GitHubStarOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStarrableStargazersFilterIsCopied() {
        final GitHubStarrableStargazersFilter fixture = ModelCatalogFixtures.starrableStargazersFilter();

        assertThat(GitHubStarrableStargazersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartOrganizationMigrationInputIsCopied() {
        final GitHubStartOrganizationMigrationInput fixture = ModelCatalogFixtures.startOrganizationMigrationInput();

        assertThat(GitHubStartOrganizationMigrationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartRepositoryMigrationInputIsCopied() {
        final GitHubStartRepositoryMigrationInput fixture = ModelCatalogFixtures.startRepositoryMigrationInput();

        assertThat(GitHubStartRepositoryMigrationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusCheckConfigurationInputIsCopied() {
        final GitHubStatusCheckConfigurationInput fixture = ModelCatalogFixtures.statusCheckConfigurationInput();

        assertThat(GitHubStatusCheckConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusContextAvatarUrlFilterIsCopied() {
        final GitHubStatusContextAvatarUrlFilter fixture = ModelCatalogFixtures.statusContextAvatarUrlFilter();

        assertThat(GitHubStatusContextAvatarUrlFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusContextIsRequiredFilterIsCopied() {
        final GitHubStatusContextIsRequiredFilter fixture = ModelCatalogFixtures.statusContextIsRequiredFilter();

        assertThat(GitHubStatusContextIsRequiredFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubmitPullRequestReviewInputIsCopied() {
        final GitHubSubmitPullRequestReviewInput fixture = ModelCatalogFixtures.submitPullRequestReviewInput();

        assertThat(GitHubSubmitPullRequestReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagNamePatternParametersInputIsCopied() {
        final GitHubTagNamePatternParametersInput fixture = ModelCatalogFixtures.tagNamePatternParametersInput();

        assertThat(GitHubTagNamePatternParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamAvatarUrlFilterIsCopied() {
        final GitHubTeamAvatarUrlFilter fixture = ModelCatalogFixtures.teamAvatarUrlFilter();

        assertThat(GitHubTeamAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamChildTeamsFilterIsCopied() {
        final GitHubTeamChildTeamsFilter fixture = ModelCatalogFixtures.teamChildTeamsFilter();

        assertThat(GitHubTeamChildTeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamMemberOrderIsCopied() {
        final GitHubTeamMemberOrder fixture = ModelCatalogFixtures.teamMemberOrder();

        assertThat(GitHubTeamMemberOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamMemberStatusesFilterIsCopied() {
        final GitHubTeamMemberStatusesFilter fixture = ModelCatalogFixtures.teamMemberStatusesFilter();

        assertThat(GitHubTeamMemberStatusesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamMembersFilterIsCopied() {
        final GitHubTeamMembersFilter fixture = ModelCatalogFixtures.teamMembersFilter();

        assertThat(GitHubTeamMembersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamOrderIsCopied() {
        final GitHubTeamOrder fixture = ModelCatalogFixtures.teamOrder();

        assertThat(GitHubTeamOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamProjectsV2FilterIsCopied() {
        final GitHubTeamProjectsV2Filter fixture = ModelCatalogFixtures.teamProjectsV2Filter();

        assertThat(GitHubTeamProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamRepositoriesFilterIsCopied() {
        final GitHubTeamRepositoriesFilter fixture = ModelCatalogFixtures.teamRepositoriesFilter();

        assertThat(GitHubTeamRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamRepositoryOrderIsCopied() {
        final GitHubTeamRepositoryOrder fixture = ModelCatalogFixtures.teamRepositoryOrder();

        assertThat(GitHubTeamRepositoryOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicRelatedTopicsFilterIsCopied() {
        final GitHubTopicRelatedTopicsFilter fixture = ModelCatalogFixtures.topicRelatedTopicsFilter();

        assertThat(GitHubTopicRelatedTopicsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicRepositoriesFilterIsCopied() {
        final GitHubTopicRepositoriesFilter fixture = ModelCatalogFixtures.topicRepositoriesFilter();

        assertThat(GitHubTopicRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicStargazersFilterIsCopied() {
        final GitHubTopicStargazersFilter fixture = ModelCatalogFixtures.topicStargazersFilter();

        assertThat(GitHubTopicStargazersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTransferEnterpriseOrganizationInputIsCopied() {
        final GitHubTransferEnterpriseOrganizationInput fixture =
                ModelCatalogFixtures.transferEnterpriseOrganizationInput();

        assertThat(GitHubTransferEnterpriseOrganizationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTransferIssueInputIsCopied() {
        final GitHubTransferIssueInput fixture = ModelCatalogFixtures.transferIssueInput();

        assertThat(GitHubTransferIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnarchiveProjectV2ItemInputIsCopied() {
        final GitHubUnarchiveProjectV2ItemInput fixture = ModelCatalogFixtures.unarchiveProjectV2ItemInput();

        assertThat(GitHubUnarchiveProjectV2ItemInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnarchivePullRequestInputIsCopied() {
        final GitHubUnarchivePullRequestInput fixture = ModelCatalogFixtures.unarchivePullRequestInput();

        assertThat(GitHubUnarchivePullRequestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnarchiveRepositoryInputIsCopied() {
        final GitHubUnarchiveRepositoryInput fixture = ModelCatalogFixtures.unarchiveRepositoryInput();

        assertThat(GitHubUnarchiveRepositoryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnfollowOrganizationInputIsCopied() {
        final GitHubUnfollowOrganizationInput fixture = ModelCatalogFixtures.unfollowOrganizationInput();

        assertThat(GitHubUnfollowOrganizationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnfollowUserInputIsCopied() {
        final GitHubUnfollowUserInput fixture = ModelCatalogFixtures.unfollowUserInput();

        assertThat(GitHubUnfollowUserInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnlinkProjectV2FromRepositoryInputIsCopied() {
        final GitHubUnlinkProjectV2FromRepositoryInput fixture =
                ModelCatalogFixtures.unlinkProjectV2FromRepositoryInput();

        assertThat(GitHubUnlinkProjectV2FromRepositoryInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnlinkProjectV2FromTeamInputIsCopied() {
        final GitHubUnlinkProjectV2FromTeamInput fixture = ModelCatalogFixtures.unlinkProjectV2FromTeamInput();

        assertThat(GitHubUnlinkProjectV2FromTeamInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnlinkRepositoryFromProjectInputIsCopied() {
        final GitHubUnlinkRepositoryFromProjectInput fixture = ModelCatalogFixtures.unlinkRepositoryFromProjectInput();

        assertThat(GitHubUnlinkRepositoryFromProjectInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnlockLockableInputIsCopied() {
        final GitHubUnlockLockableInput fixture = ModelCatalogFixtures.unlockLockableInput();

        assertThat(GitHubUnlockLockableInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnmarkDiscussionCommentAsAnswerInputIsCopied() {
        final GitHubUnmarkDiscussionCommentAsAnswerInput fixture =
                ModelCatalogFixtures.unmarkDiscussionCommentAsAnswerInput();

        assertThat(GitHubUnmarkDiscussionCommentAsAnswerInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnmarkFileAsViewedInputIsCopied() {
        final GitHubUnmarkFileAsViewedInput fixture = ModelCatalogFixtures.unmarkFileAsViewedInput();

        assertThat(GitHubUnmarkFileAsViewedInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnmarkIssueAsDuplicateInputIsCopied() {
        final GitHubUnmarkIssueAsDuplicateInput fixture = ModelCatalogFixtures.unmarkIssueAsDuplicateInput();

        assertThat(GitHubUnmarkIssueAsDuplicateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnmarkProjectV2AsTemplateInputIsCopied() {
        final GitHubUnmarkProjectV2AsTemplateInput fixture = ModelCatalogFixtures.unmarkProjectV2AsTemplateInput();

        assertThat(GitHubUnmarkProjectV2AsTemplateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnminimizeCommentInputIsCopied() {
        final GitHubUnminimizeCommentInput fixture = ModelCatalogFixtures.unminimizeCommentInput();

        assertThat(GitHubUnminimizeCommentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnpinIssueCommentInputIsCopied() {
        final GitHubUnpinIssueCommentInput fixture = ModelCatalogFixtures.unpinIssueCommentInput();

        assertThat(GitHubUnpinIssueCommentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnpinIssueInputIsCopied() {
        final GitHubUnpinIssueInput fixture = ModelCatalogFixtures.unpinIssueInput();

        assertThat(GitHubUnpinIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnresolveReviewThreadInputIsCopied() {
        final GitHubUnresolveReviewThreadInput fixture = ModelCatalogFixtures.unresolveReviewThreadInput();

        assertThat(GitHubUnresolveReviewThreadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionRuleInputIsCopied() {
        final GitHubUpdateBranchProtectionRuleInput fixture = ModelCatalogFixtures.updateBranchProtectionRuleInput();

        assertThat(GitHubUpdateBranchProtectionRuleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunInputIsCopied() {
        final GitHubUpdateCheckRunInput fixture = ModelCatalogFixtures.updateCheckRunInput();

        assertThat(GitHubUpdateCheckRunInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckSuitePreferencesInputIsCopied() {
        final GitHubUpdateCheckSuitePreferencesInput fixture = ModelCatalogFixtures.updateCheckSuitePreferencesInput();

        assertThat(GitHubUpdateCheckSuitePreferencesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDiscussionCommentInputIsCopied() {
        final GitHubUpdateDiscussionCommentInput fixture = ModelCatalogFixtures.updateDiscussionCommentInput();

        assertThat(GitHubUpdateDiscussionCommentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDiscussionInputIsCopied() {
        final GitHubUpdateDiscussionInput fixture = ModelCatalogFixtures.updateDiscussionInput();

        assertThat(GitHubUpdateDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAdministratorRoleInputIsCopied() {
        final GitHubUpdateEnterpriseAdministratorRoleInput fixture =
                ModelCatalogFixtures.updateEnterpriseAdministratorRoleInput();

        assertThat(GitHubUpdateEnterpriseAdministratorRoleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputIsCopied() {
        final GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseAllowPrivateRepositoryForkingSettingInput();

        assertThat(GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseCopilotCodeReviewPolicyInputIsCopied() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput fixture =
                ModelCatalogFixtures.updateEnterpriseCopilotCodeReviewPolicyInput();

        assertThat(GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseDefaultRepositoryPermissionSettingInputIsCopied() {
        final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseDefaultRepositoryPermissionSettingInput();

        assertThat(GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseDeployKeySettingInputIsCopied() {
        final GitHubUpdateEnterpriseDeployKeySettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseDeployKeySettingInput();

        assertThat(GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanCreateRepositoriesSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanCreateRepositoriesSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanDeleteIssuesSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanDeleteIssuesSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanDeleteRepositoriesSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanInviteCollaboratorsSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanMakePurchasesSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanMakePurchasesSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanUpdateProtectedBranchesSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputIsCopied() {
        final GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseMembersCanViewDependencyInsightsSettingInput();

        assertThat(GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseOrganizationProjectsSettingInputIsCopied() {
        final GitHubUpdateEnterpriseOrganizationProjectsSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseOrganizationProjectsSettingInput();

        assertThat(GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseOwnerOrganizationRoleInputIsCopied() {
        final GitHubUpdateEnterpriseOwnerOrganizationRoleInput fixture =
                ModelCatalogFixtures.updateEnterpriseOwnerOrganizationRoleInput();

        assertThat(GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseProfileInputIsCopied() {
        final GitHubUpdateEnterpriseProfileInput fixture = ModelCatalogFixtures.updateEnterpriseProfileInput();

        assertThat(GitHubUpdateEnterpriseProfileInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseRepositoryProjectsSettingInputIsCopied() {
        final GitHubUpdateEnterpriseRepositoryProjectsSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseRepositoryProjectsSettingInput();

        assertThat(GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputIsCopied() {
        final GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput();

        assertThat(GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputIsCopied() {
        final GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput fixture =
                ModelCatalogFixtures.updateEnterpriseTwoFactorAuthenticationRequiredSettingInput();

        assertThat(GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnvironmentInputIsCopied() {
        final GitHubUpdateEnvironmentInput fixture = ModelCatalogFixtures.updateEnvironmentInput();

        assertThat(GitHubUpdateEnvironmentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIpAllowListEnabledSettingInputIsCopied() {
        final GitHubUpdateIpAllowListEnabledSettingInput fixture =
                ModelCatalogFixtures.updateIpAllowListEnabledSettingInput();

        assertThat(GitHubUpdateIpAllowListEnabledSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIpAllowListEntryInputIsCopied() {
        final GitHubUpdateIpAllowListEntryInput fixture = ModelCatalogFixtures.updateIpAllowListEntryInput();

        assertThat(GitHubUpdateIpAllowListEntryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIpAllowListForInstalledAppsEnabledSettingInputIsCopied() {
        final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput fixture =
                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingInput();

        assertThat(GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIpAllowListUserLevelEnforcementEnabledSettingInputIsCopied() {
        final GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput fixture =
                ModelCatalogFixtures.updateIpAllowListUserLevelEnforcementEnabledSettingInput();

        assertThat(GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueCommentInputIsCopied() {
        final GitHubUpdateIssueCommentInput fixture = ModelCatalogFixtures.updateIssueCommentInput();

        assertThat(GitHubUpdateIssueCommentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueFieldInputIsCopied() {
        final GitHubUpdateIssueFieldInput fixture = ModelCatalogFixtures.updateIssueFieldInput();

        assertThat(GitHubUpdateIssueFieldInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueFieldValueInputIsCopied() {
        final GitHubUpdateIssueFieldValueInput fixture = ModelCatalogFixtures.updateIssueFieldValueInput();

        assertThat(GitHubUpdateIssueFieldValueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueInputIsCopied() {
        final GitHubUpdateIssueInput fixture = ModelCatalogFixtures.updateIssueInput();

        assertThat(GitHubUpdateIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueIssueTypeInputIsCopied() {
        final GitHubUpdateIssueIssueTypeInput fixture = ModelCatalogFixtures.updateIssueIssueTypeInput();

        assertThat(GitHubUpdateIssueIssueTypeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueTypeInputIsCopied() {
        final GitHubUpdateIssueTypeInput fixture = ModelCatalogFixtures.updateIssueTypeInput();

        assertThat(GitHubUpdateIssueTypeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateLabelInputIsCopied() {
        final GitHubUpdateLabelInput fixture = ModelCatalogFixtures.updateLabelInput();

        assertThat(GitHubUpdateLabelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateNotificationRestrictionSettingInputIsCopied() {
        final GitHubUpdateNotificationRestrictionSettingInput fixture =
                ModelCatalogFixtures.updateNotificationRestrictionSettingInput();

        assertThat(GitHubUpdateNotificationRestrictionSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationAllowPrivateRepositoryForkingSettingInputIsCopied() {
        final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput fixture =
                ModelCatalogFixtures.updateOrganizationAllowPrivateRepositoryForkingSettingInput();

        assertThat(GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationCopilotCodeReviewPolicyInputIsCopied() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyInput fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewPolicyInput();

        assertThat(GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputIsCopied() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewRunnerConfigurationInput();

        assertThat(GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationCopilotCodeReviewSettingsInputIsCopied() {
        final GitHubUpdateOrganizationCopilotCodeReviewSettingsInput fixture =
                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewSettingsInput();

        assertThat(GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationWebCommitSignoffSettingInputIsCopied() {
        final GitHubUpdateOrganizationWebCommitSignoffSettingInput fixture =
                ModelCatalogFixtures.updateOrganizationWebCommitSignoffSettingInput();

        assertThat(GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateParametersInputIsCopied() {
        final GitHubUpdateParametersInput fixture = ModelCatalogFixtures.updateParametersInput();

        assertThat(GitHubUpdateParametersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePatreonSponsorabilityInputIsCopied() {
        final GitHubUpdatePatreonSponsorabilityInput fixture = ModelCatalogFixtures.updatePatreonSponsorabilityInput();

        assertThat(GitHubUpdatePatreonSponsorabilityInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectCardInputIsCopied() {
        final GitHubUpdateProjectCardInput fixture = ModelCatalogFixtures.updateProjectCardInput();

        assertThat(GitHubUpdateProjectCardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectColumnInputIsCopied() {
        final GitHubUpdateProjectColumnInput fixture = ModelCatalogFixtures.updateProjectColumnInput();

        assertThat(GitHubUpdateProjectColumnInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectInputIsCopied() {
        final GitHubUpdateProjectInput fixture = ModelCatalogFixtures.updateProjectInput();

        assertThat(GitHubUpdateProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2CollaboratorsInputIsCopied() {
        final GitHubUpdateProjectV2CollaboratorsInput fixture =
                ModelCatalogFixtures.updateProjectV2CollaboratorsInput();

        assertThat(GitHubUpdateProjectV2CollaboratorsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2DraftIssueInputIsCopied() {
        final GitHubUpdateProjectV2DraftIssueInput fixture = ModelCatalogFixtures.updateProjectV2DraftIssueInput();

        assertThat(GitHubUpdateProjectV2DraftIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2FieldInputIsCopied() {
        final GitHubUpdateProjectV2FieldInput fixture = ModelCatalogFixtures.updateProjectV2FieldInput();

        assertThat(GitHubUpdateProjectV2FieldInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2InputIsCopied() {
        final GitHubUpdateProjectV2Input fixture = ModelCatalogFixtures.updateProjectV2Input();

        assertThat(GitHubUpdateProjectV2InputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2ItemFieldValueInputIsCopied() {
        final GitHubUpdateProjectV2ItemFieldValueInput fixture =
                ModelCatalogFixtures.updateProjectV2ItemFieldValueInput();

        assertThat(GitHubUpdateProjectV2ItemFieldValueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2ItemPositionInputIsCopied() {
        final GitHubUpdateProjectV2ItemPositionInput fixture = ModelCatalogFixtures.updateProjectV2ItemPositionInput();

        assertThat(GitHubUpdateProjectV2ItemPositionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2StatusUpdateInputIsCopied() {
        final GitHubUpdateProjectV2StatusUpdateInput fixture = ModelCatalogFixtures.updateProjectV2StatusUpdateInput();

        assertThat(GitHubUpdateProjectV2StatusUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectV2ViewInputIsCopied() {
        final GitHubUpdateProjectV2ViewInput fixture = ModelCatalogFixtures.updateProjectV2ViewInput();

        assertThat(GitHubUpdateProjectV2ViewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestBranchInputIsCopied() {
        final GitHubUpdatePullRequestBranchInput fixture = ModelCatalogFixtures.updatePullRequestBranchInput();

        assertThat(GitHubUpdatePullRequestBranchInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestInputIsCopied() {
        final GitHubUpdatePullRequestInput fixture = ModelCatalogFixtures.updatePullRequestInput();

        assertThat(GitHubUpdatePullRequestInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestReviewCommentInputIsCopied() {
        final GitHubUpdatePullRequestReviewCommentInput fixture =
                ModelCatalogFixtures.updatePullRequestReviewCommentInput();

        assertThat(GitHubUpdatePullRequestReviewCommentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestReviewInputIsCopied() {
        final GitHubUpdatePullRequestReviewInput fixture = ModelCatalogFixtures.updatePullRequestReviewInput();

        assertThat(GitHubUpdatePullRequestReviewInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRefInputIsCopied() {
        final GitHubUpdateRefInput fixture = ModelCatalogFixtures.updateRefInput();

        assertThat(GitHubUpdateRefInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRefsInputIsCopied() {
        final GitHubUpdateRefsInput fixture = ModelCatalogFixtures.updateRefsInput();

        assertThat(GitHubUpdateRefsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryCopilotCodeReviewSettingsInputIsCopied() {
        final GitHubUpdateRepositoryCopilotCodeReviewSettingsInput fixture =
                ModelCatalogFixtures.updateRepositoryCopilotCodeReviewSettingsInput();

        assertThat(GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryCustomPropertyInputIsCopied() {
        final GitHubUpdateRepositoryCustomPropertyInput fixture =
                ModelCatalogFixtures.updateRepositoryCustomPropertyInput();

        assertThat(GitHubUpdateRepositoryCustomPropertyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryInputIsCopied() {
        final GitHubUpdateRepositoryInput fixture = ModelCatalogFixtures.updateRepositoryInput();

        assertThat(GitHubUpdateRepositoryInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryRulesetInputIsCopied() {
        final GitHubUpdateRepositoryRulesetInput fixture = ModelCatalogFixtures.updateRepositoryRulesetInput();

        assertThat(GitHubUpdateRepositoryRulesetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryWebCommitSignoffSettingInputIsCopied() {
        final GitHubUpdateRepositoryWebCommitSignoffSettingInput fixture =
                ModelCatalogFixtures.updateRepositoryWebCommitSignoffSettingInput();

        assertThat(GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSponsorshipPreferencesInputIsCopied() {
        final GitHubUpdateSponsorshipPreferencesInput fixture =
                ModelCatalogFixtures.updateSponsorshipPreferencesInput();

        assertThat(GitHubUpdateSponsorshipPreferencesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSubscriptionInputIsCopied() {
        final GitHubUpdateSubscriptionInput fixture = ModelCatalogFixtures.updateSubscriptionInput();

        assertThat(GitHubUpdateSubscriptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTeamReviewAssignmentInputIsCopied() {
        final GitHubUpdateTeamReviewAssignmentInput fixture = ModelCatalogFixtures.updateTeamReviewAssignmentInput();

        assertThat(GitHubUpdateTeamReviewAssignmentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTeamsRepositoryInputIsCopied() {
        final GitHubUpdateTeamsRepositoryInput fixture = ModelCatalogFixtures.updateTeamsRepositoryInput();

        assertThat(GitHubUpdateTeamsRepositoryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTopicsInputIsCopied() {
        final GitHubUpdateTopicsInput fixture = ModelCatalogFixtures.updateTopicsInput();

        assertThat(GitHubUpdateTopicsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUserListInputIsCopied() {
        final GitHubUpdateUserListInput fixture = ModelCatalogFixtures.updateUserListInput();

        assertThat(GitHubUpdateUserListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUserListsForItemInputIsCopied() {
        final GitHubUpdateUserListsForItemInput fixture = ModelCatalogFixtures.updateUserListsForItemInput();

        assertThat(GitHubUpdateUserListsForItemInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAnyPinnableItemsFilterIsCopied() {
        final GitHubUserAnyPinnableItemsFilter fixture = ModelCatalogFixtures.userAnyPinnableItemsFilter();

        assertThat(GitHubUserAnyPinnableItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAvatarUrlFilterIsCopied() {
        final GitHubUserAvatarUrlFilter fixture = ModelCatalogFixtures.userAvatarUrlFilter();

        assertThat(GitHubUserAvatarUrlFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserContributionsCollectionFilterIsCopied() {
        final GitHubUserContributionsCollectionFilter fixture =
                ModelCatalogFixtures.userContributionsCollectionFilter();

        assertThat(GitHubUserContributionsCollectionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserEnterprisesFilterIsCopied() {
        final GitHubUserEnterprisesFilter fixture = ModelCatalogFixtures.userEnterprisesFilter();

        assertThat(GitHubUserEnterprisesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserGistsFilterIsCopied() {
        final GitHubUserGistsFilter fixture = ModelCatalogFixtures.userGistsFilter();

        assertThat(GitHubUserGistsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserHovercardFilterIsCopied() {
        final GitHubUserHovercardFilter fixture = ModelCatalogFixtures.userHovercardFilter();

        assertThat(GitHubUserHovercardFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssueCommentsFilterIsCopied() {
        final GitHubUserIssueCommentsFilter fixture = ModelCatalogFixtures.userIssueCommentsFilter();

        assertThat(GitHubUserIssueCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssueFieldsFilterIsCopied() {
        final GitHubUserIssueFieldsFilter fixture = ModelCatalogFixtures.userIssueFieldsFilter();

        assertThat(GitHubUserIssueFieldsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssueTypesFilterIsCopied() {
        final GitHubUserIssueTypesFilter fixture = ModelCatalogFixtures.userIssueTypesFilter();

        assertThat(GitHubUserIssueTypesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIssuesFilterIsCopied() {
        final GitHubUserIssuesFilter fixture = ModelCatalogFixtures.userIssuesFilter();

        assertThat(GitHubUserIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserLifetimeReceivedSponsorshipValuesFilterIsCopied() {
        final GitHubUserLifetimeReceivedSponsorshipValuesFilter fixture =
                ModelCatalogFixtures.userLifetimeReceivedSponsorshipValuesFilter();

        assertThat(GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserOrganizationsFilterIsCopied() {
        final GitHubUserOrganizationsFilter fixture = ModelCatalogFixtures.userOrganizationsFilter();

        assertThat(GitHubUserOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPackagesFilterIsCopied() {
        final GitHubUserPackagesFilter fixture = ModelCatalogFixtures.userPackagesFilter();

        assertThat(GitHubUserPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPinnableItemsFilterIsCopied() {
        final GitHubUserPinnableItemsFilter fixture = ModelCatalogFixtures.userPinnableItemsFilter();

        assertThat(GitHubUserPinnableItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPinnedIssueFieldsFilterIsCopied() {
        final GitHubUserPinnedIssueFieldsFilter fixture = ModelCatalogFixtures.userPinnedIssueFieldsFilter();

        assertThat(GitHubUserPinnedIssueFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPinnedItemsFilterIsCopied() {
        final GitHubUserPinnedItemsFilter fixture = ModelCatalogFixtures.userPinnedItemsFilter();

        assertThat(GitHubUserPinnedItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserProjectsFilterIsCopied() {
        final GitHubUserProjectsFilter fixture = ModelCatalogFixtures.userProjectsFilter();

        assertThat(GitHubUserProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserProjectsV2FilterIsCopied() {
        final GitHubUserProjectsV2Filter fixture = ModelCatalogFixtures.userProjectsV2Filter();

        assertThat(GitHubUserProjectsV2FilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPullRequestsFilterIsCopied() {
        final GitHubUserPullRequestsFilter fixture = ModelCatalogFixtures.userPullRequestsFilter();

        assertThat(GitHubUserPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRepositoriesContributedToFilterIsCopied() {
        final GitHubUserRepositoriesContributedToFilter fixture =
                ModelCatalogFixtures.userRepositoriesContributedToFilter();

        assertThat(GitHubUserRepositoriesContributedToFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRepositoriesFilterIsCopied() {
        final GitHubUserRepositoriesFilter fixture = ModelCatalogFixtures.userRepositoriesFilter();

        assertThat(GitHubUserRepositoriesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRepositoryDiscussionCommentsFilterIsCopied() {
        final GitHubUserRepositoryDiscussionCommentsFilter fixture =
                ModelCatalogFixtures.userRepositoryDiscussionCommentsFilter();

        assertThat(GitHubUserRepositoryDiscussionCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRepositoryDiscussionsFilterIsCopied() {
        final GitHubUserRepositoryDiscussionsFilter fixture = ModelCatalogFixtures.userRepositoryDiscussionsFilter();

        assertThat(GitHubUserRepositoryDiscussionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRepositoryFilterIsCopied() {
        final GitHubUserRepositoryFilter fixture = ModelCatalogFixtures.userRepositoryFilter();

        assertThat(GitHubUserRepositoryFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSavedRepliesFilterIsCopied() {
        final GitHubUserSavedRepliesFilter fixture = ModelCatalogFixtures.userSavedRepliesFilter();

        assertThat(GitHubUserSavedRepliesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsoringFilterIsCopied() {
        final GitHubUserSponsoringFilter fixture = ModelCatalogFixtures.userSponsoringFilter();

        assertThat(GitHubUserSponsoringFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorsActivitiesFilterIsCopied() {
        final GitHubUserSponsorsActivitiesFilter fixture = ModelCatalogFixtures.userSponsorsActivitiesFilter();

        assertThat(GitHubUserSponsorsActivitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorsFilterIsCopied() {
        final GitHubUserSponsorsFilter fixture = ModelCatalogFixtures.userSponsorsFilter();

        assertThat(GitHubUserSponsorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorshipForViewerAsSponsorFilterIsCopied() {
        final GitHubUserSponsorshipForViewerAsSponsorFilter fixture =
                ModelCatalogFixtures.userSponsorshipForViewerAsSponsorFilter();

        assertThat(GitHubUserSponsorshipForViewerAsSponsorFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorshipForViewerAsSponsorableFilterIsCopied() {
        final GitHubUserSponsorshipForViewerAsSponsorableFilter fixture =
                ModelCatalogFixtures.userSponsorshipForViewerAsSponsorableFilter();

        assertThat(GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorshipNewslettersFilterIsCopied() {
        final GitHubUserSponsorshipNewslettersFilter fixture = ModelCatalogFixtures.userSponsorshipNewslettersFilter();

        assertThat(GitHubUserSponsorshipNewslettersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorshipsAsMaintainerFilterIsCopied() {
        final GitHubUserSponsorshipsAsMaintainerFilter fixture =
                ModelCatalogFixtures.userSponsorshipsAsMaintainerFilter();

        assertThat(GitHubUserSponsorshipsAsMaintainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSponsorshipsAsSponsorFilterIsCopied() {
        final GitHubUserSponsorshipsAsSponsorFilter fixture = ModelCatalogFixtures.userSponsorshipsAsSponsorFilter();

        assertThat(GitHubUserSponsorshipsAsSponsorFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserStarredRepositoriesFilterIsCopied() {
        final GitHubUserStarredRepositoriesFilter fixture = ModelCatalogFixtures.userStarredRepositoriesFilter();

        assertThat(GitHubUserStarredRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserStatusOrderIsCopied() {
        final GitHubUserStatusOrder fixture = ModelCatalogFixtures.userStatusOrder();

        assertThat(GitHubUserStatusOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserTopRepositoriesFilterIsCopied() {
        final GitHubUserTopRepositoriesFilter fixture = ModelCatalogFixtures.userTopRepositoriesFilter();

        assertThat(GitHubUserTopRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserTotalSponsorshipAmountAsSponsorInCentsFilterIsCopied() {
        final GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter fixture =
                ModelCatalogFixtures.userTotalSponsorshipAmountAsSponsorInCentsFilter();

        assertThat(GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserWatchingFilterIsCopied() {
        final GitHubUserWatchingFilter fixture = ModelCatalogFixtures.userWatchingFilter();

        assertThat(GitHubUserWatchingFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerifiableDomainOrderIsCopied() {
        final GitHubVerifiableDomainOrder fixture = ModelCatalogFixtures.verifiableDomainOrder();

        assertThat(GitHubVerifiableDomainOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerifyVerifiableDomainInputIsCopied() {
        final GitHubVerifyVerifiableDomainInput fixture = ModelCatalogFixtures.verifyVerifiableDomainInput();

        assertThat(GitHubVerifyVerifiableDomainInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowFileReferenceInputIsCopied() {
        final GitHubWorkflowFileReferenceInput fixture = ModelCatalogFixtures.workflowFileReferenceInput();

        assertThat(GitHubWorkflowFileReferenceInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunOrderIsCopied() {
        final GitHubWorkflowRunOrder fixture = ModelCatalogFixtures.workflowRunOrder();

        assertThat(GitHubWorkflowRunOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunsFilterIsCopied() {
        final GitHubWorkflowRunsFilter fixture = ModelCatalogFixtures.workflowRunsFilter();

        assertThat(GitHubWorkflowRunsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowsParametersInputIsCopied() {
        final GitHubWorkflowsParametersInput fixture = ModelCatalogFixtures.workflowsParametersInput();

        assertThat(GitHubWorkflowsParametersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
