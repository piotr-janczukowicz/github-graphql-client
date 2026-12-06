package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckRunFilterBuilder {

    private Integer appId;
    private String checkName;
    private GitHubCheckRunType checkType;
    private List<GitHubCheckConclusionState> conclusions;
    private GitHubCheckStatusState status;
    private List<GitHubCheckStatusState> statuses;

    private GitHubCheckRunFilterBuilder() {}

    public static GitHubCheckRunFilterBuilder builder() {
        return new GitHubCheckRunFilterBuilder();
    }

    public static GitHubCheckRunFilterBuilder builder(final GitHubCheckRunFilter from) {
        return new GitHubCheckRunFilterBuilder()
                .appId(from.appId())
                .checkName(from.checkName())
                .checkType(from.checkType())
                .conclusions(from.conclusions())
                .status(from.status())
                .statuses(from.statuses());
    }

    public GitHubCheckRunFilterBuilder appId(final Integer appId) {
        this.appId = appId;
        return this;
    }

    public GitHubCheckRunFilterBuilder checkName(final String checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitHubCheckRunFilterBuilder checkType(final GitHubCheckRunType checkType) {
        this.checkType = checkType;
        return this;
    }

    public GitHubCheckRunFilterBuilder conclusions(final List<GitHubCheckConclusionState> conclusions) {
        this.conclusions = conclusions;
        return this;
    }

    public GitHubCheckRunFilterBuilder status(final GitHubCheckStatusState status) {
        this.status = status;
        return this;
    }

    public GitHubCheckRunFilterBuilder statuses(final List<GitHubCheckStatusState> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubCheckRunFilter build() {
        return new GitHubCheckRunFilter(appId, checkName, checkType, conclusions, status, statuses);
    }
}
