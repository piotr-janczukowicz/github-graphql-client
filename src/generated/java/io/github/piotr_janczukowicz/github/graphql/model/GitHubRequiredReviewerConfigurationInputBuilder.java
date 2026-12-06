package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequiredReviewerConfigurationInputBuilder {

    private List<String> filePatterns;
    private Integer minimumApprovals;
    private String reviewerId;

    private GitHubRequiredReviewerConfigurationInputBuilder() {}

    public static GitHubRequiredReviewerConfigurationInputBuilder builder() {
        return new GitHubRequiredReviewerConfigurationInputBuilder();
    }

    public static GitHubRequiredReviewerConfigurationInputBuilder builder(final GitHubRequiredReviewerConfigurationInput from) {
        return new GitHubRequiredReviewerConfigurationInputBuilder()
                .filePatterns(from.filePatterns())
                .minimumApprovals(from.minimumApprovals())
                .reviewerId(from.reviewerId());
    }

    public GitHubRequiredReviewerConfigurationInputBuilder filePatterns(final List<String> filePatterns) {
        this.filePatterns = filePatterns;
        return this;
    }

    public GitHubRequiredReviewerConfigurationInputBuilder minimumApprovals(final Integer minimumApprovals) {
        this.minimumApprovals = minimumApprovals;
        return this;
    }

    public GitHubRequiredReviewerConfigurationInputBuilder reviewerId(final String reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubRequiredReviewerConfigurationInput build() {
        return new GitHubRequiredReviewerConfigurationInput(filePatterns, minimumApprovals, reviewerId);
    }
}
