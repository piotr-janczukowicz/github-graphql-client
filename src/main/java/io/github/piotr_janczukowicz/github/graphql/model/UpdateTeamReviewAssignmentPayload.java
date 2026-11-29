package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateTeamReviewAssignmentPayload(
        @Nullable TeamReviewAssignmentAlgorithm algorithm,
        @Nullable String clientMutationId,
        @Nullable Boolean countMembersAlreadyRequested,
        Boolean enabled,
        @Nullable List<String> excludedTeamMemberIds,
        String id,
        @Nullable Boolean includeChildTeamMembers,
        @Nullable Boolean notifyTeam,
        @Nullable Boolean removeTeamRequest,
        @Nullable Integer teamMemberCount) {
    public UpdateTeamReviewAssignmentPayload {
        requireNonNull(enabled, "enabled");
        excludedTeamMemberIds = ListUtils.copy(excludedTeamMemberIds);
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("algorithm", algorithm, TeamReviewAssignmentAlgorithm::value)
                .value("clientMutationId", clientMutationId)
                .value("countMembersAlreadyRequested", countMembersAlreadyRequested)
                .value("enabled", enabled)
                .value("excludedTeamMemberIds", excludedTeamMemberIds)
                .value("id", id)
                .value("includeChildTeamMembers", includeChildTeamMembers)
                .value("notifyTeam", notifyTeam)
                .value("removeTeamRequest", removeTeamRequest)
                .value("teamMemberCount", teamMemberCount)
                .build();
    }
}
