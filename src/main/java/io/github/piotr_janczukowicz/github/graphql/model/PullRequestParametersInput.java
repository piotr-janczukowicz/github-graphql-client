package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record PullRequestParametersInput(
        @Nullable List<PullRequestAllowedMergeMethods> allowedMergeMethods,
        Boolean dismissStaleReviewsOnPush,
        @Nullable DismissalRestrictionInput dismissalRestriction,
        Boolean requireCodeOwnerReview,
        @Nullable Boolean requireExtraApprovalForUnattributedChanges,
        Boolean requireLastPushApproval,
        Integer requiredApprovingReviewCount,
        Boolean requiredReviewThreadResolution,
        @Nullable List<RequiredReviewerConfigurationInput> requiredReviewers) {
    public PullRequestParametersInput {
        allowedMergeMethods = ListUtils.copy(allowedMergeMethods);
        requireNonNull(dismissStaleReviewsOnPush, "dismissStaleReviewsOnPush");
        requireNonNull(requireCodeOwnerReview, "requireCodeOwnerReview");
        requireNonNull(requireLastPushApproval, "requireLastPushApproval");
        requireNonNull(requiredApprovingReviewCount, "requiredApprovingReviewCount");
        requireNonNull(requiredReviewThreadResolution, "requiredReviewThreadResolution");
        requiredReviewers = ListUtils.copy(requiredReviewers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("allowedMergeMethods", allowedMergeMethods, PullRequestAllowedMergeMethods::value)
                .value("dismissStaleReviewsOnPush", dismissStaleReviewsOnPush)
                .value("dismissalRestriction", dismissalRestriction, DismissalRestrictionInput::toVariable)
                .value("requireCodeOwnerReview", requireCodeOwnerReview)
                .value("requireExtraApprovalForUnattributedChanges", requireExtraApprovalForUnattributedChanges)
                .value("requireLastPushApproval", requireLastPushApproval)
                .value("requiredApprovingReviewCount", requiredApprovingReviewCount)
                .value("requiredReviewThreadResolution", requiredReviewThreadResolution)
                .values("requiredReviewers", requiredReviewers, RequiredReviewerConfigurationInput::toVariable)
                .build();
    }
}
