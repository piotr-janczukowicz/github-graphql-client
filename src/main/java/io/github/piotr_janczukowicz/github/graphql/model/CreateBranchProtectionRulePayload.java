package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateBranchProtectionRulePayload(
        @Nullable Boolean allowsDeletions,
        @Nullable Boolean allowsForcePushes,
        @Nullable Boolean blocksCreations,
        @Nullable List<String> bypassForcePushActorIds,
        @Nullable List<String> bypassPullRequestActorIds,
        @Nullable String clientMutationId,
        @Nullable Boolean dismissesStaleReviews,
        @Nullable Boolean isAdminEnforced,
        @Nullable Boolean lockAllowsFetchAndMerge,
        @Nullable Boolean lockBranch,
        String pattern,
        @Nullable List<String> pushActorIds,
        String repositoryId,
        @Nullable Boolean requireLastPushApproval,
        @Nullable Integer requiredApprovingReviewCount,
        @Nullable List<String> requiredDeploymentEnvironments,
        @Nullable List<String> requiredStatusCheckContexts,
        @Nullable List<RequiredStatusCheckInput> requiredStatusChecks,
        @Nullable Boolean requiresApprovingReviews,
        @Nullable Boolean requiresCodeOwnerReviews,
        @Nullable Boolean requiresCommitSignatures,
        @Nullable Boolean requiresConversationResolution,
        @Nullable Boolean requiresDeployments,
        @Nullable Boolean requiresLinearHistory,
        @Nullable Boolean requiresStatusChecks,
        @Nullable Boolean requiresStrictStatusChecks,
        @Nullable Boolean restrictsPushes,
        @Nullable Boolean restrictsReviewDismissals,
        @Nullable List<String> reviewDismissalActorIds) {
    public CreateBranchProtectionRulePayload {
        bypassForcePushActorIds = ListUtils.copy(bypassForcePushActorIds);
        bypassPullRequestActorIds = ListUtils.copy(bypassPullRequestActorIds);
        requireNonNull(pattern, "pattern");
        pushActorIds = ListUtils.copy(pushActorIds);
        requireNonNull(repositoryId, "repositoryId");
        requiredDeploymentEnvironments = ListUtils.copy(requiredDeploymentEnvironments);
        requiredStatusCheckContexts = ListUtils.copy(requiredStatusCheckContexts);
        requiredStatusChecks = ListUtils.copy(requiredStatusChecks);
        reviewDismissalActorIds = ListUtils.copy(reviewDismissalActorIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowsDeletions", allowsDeletions)
                .value("allowsForcePushes", allowsForcePushes)
                .value("blocksCreations", blocksCreations)
                .value("bypassForcePushActorIds", bypassForcePushActorIds)
                .value("bypassPullRequestActorIds", bypassPullRequestActorIds)
                .value("clientMutationId", clientMutationId)
                .value("dismissesStaleReviews", dismissesStaleReviews)
                .value("isAdminEnforced", isAdminEnforced)
                .value("lockAllowsFetchAndMerge", lockAllowsFetchAndMerge)
                .value("lockBranch", lockBranch)
                .value("pattern", pattern)
                .value("pushActorIds", pushActorIds)
                .value("repositoryId", repositoryId)
                .value("requireLastPushApproval", requireLastPushApproval)
                .value("requiredApprovingReviewCount", requiredApprovingReviewCount)
                .value("requiredDeploymentEnvironments", requiredDeploymentEnvironments)
                .value("requiredStatusCheckContexts", requiredStatusCheckContexts)
                .values("requiredStatusChecks", requiredStatusChecks, RequiredStatusCheckInput::toVariable)
                .value("requiresApprovingReviews", requiresApprovingReviews)
                .value("requiresCodeOwnerReviews", requiresCodeOwnerReviews)
                .value("requiresCommitSignatures", requiresCommitSignatures)
                .value("requiresConversationResolution", requiresConversationResolution)
                .value("requiresDeployments", requiresDeployments)
                .value("requiresLinearHistory", requiresLinearHistory)
                .value("requiresStatusChecks", requiresStatusChecks)
                .value("requiresStrictStatusChecks", requiresStrictStatusChecks)
                .value("restrictsPushes", restrictsPushes)
                .value("restrictsReviewDismissals", restrictsReviewDismissals)
                .value("reviewDismissalActorIds", reviewDismissalActorIds)
                .build();
    }
}
