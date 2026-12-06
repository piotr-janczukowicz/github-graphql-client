package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateTeamReviewAssignmentInputBuilder {

    private GitHubTeamReviewAssignmentAlgorithm algorithm;
    private String clientMutationId;
    private Boolean countMembersAlreadyRequested;
    private Boolean enabled;
    private List<String> excludedTeamMemberIds;
    private String id;
    private Boolean includeChildTeamMembers;
    private Boolean notifyTeam;
    private Boolean removeTeamRequest;
    private Integer teamMemberCount;

    private GitHubUpdateTeamReviewAssignmentInputBuilder() {}

    public static GitHubUpdateTeamReviewAssignmentInputBuilder builder() {
        return new GitHubUpdateTeamReviewAssignmentInputBuilder();
    }

    public static GitHubUpdateTeamReviewAssignmentInputBuilder builder(final GitHubUpdateTeamReviewAssignmentInput from) {
        return new GitHubUpdateTeamReviewAssignmentInputBuilder()
                .algorithm(from.algorithm())
                .clientMutationId(from.clientMutationId())
                .countMembersAlreadyRequested(from.countMembersAlreadyRequested())
                .enabled(from.enabled())
                .excludedTeamMemberIds(from.excludedTeamMemberIds())
                .id(from.id())
                .includeChildTeamMembers(from.includeChildTeamMembers())
                .notifyTeam(from.notifyTeam())
                .removeTeamRequest(from.removeTeamRequest())
                .teamMemberCount(from.teamMemberCount());
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder algorithm(final GitHubTeamReviewAssignmentAlgorithm algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder countMembersAlreadyRequested(final Boolean countMembersAlreadyRequested) {
        this.countMembersAlreadyRequested = countMembersAlreadyRequested;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder excludedTeamMemberIds(final List<String> excludedTeamMemberIds) {
        this.excludedTeamMemberIds = excludedTeamMemberIds;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder includeChildTeamMembers(final Boolean includeChildTeamMembers) {
        this.includeChildTeamMembers = includeChildTeamMembers;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder notifyTeam(final Boolean notifyTeam) {
        this.notifyTeam = notifyTeam;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder removeTeamRequest(final Boolean removeTeamRequest) {
        this.removeTeamRequest = removeTeamRequest;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInputBuilder teamMemberCount(final Integer teamMemberCount) {
        this.teamMemberCount = teamMemberCount;
        return this;
    }

    public GitHubUpdateTeamReviewAssignmentInput build() {
        return new GitHubUpdateTeamReviewAssignmentInput(algorithm, clientMutationId, countMembersAlreadyRequested, enabled, excludedTeamMemberIds, id, includeChildTeamMembers, notifyTeam, removeTeamRequest, teamMemberCount);
    }
}
