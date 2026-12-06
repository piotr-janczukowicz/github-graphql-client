package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateCommitOnBranchInput(
        GitHubCommittableBranch branch,
        @Nullable String clientMutationId,
        String expectedHeadOid,
        @Nullable GitHubFileChanges fileChanges,
        GitHubCommitMessage message) {
    public GitHubCreateCommitOnBranchInput {
        requireNonNull(branch, "branch");
        requireNonNull(expectedHeadOid, "expectedHeadOid");
        requireNonNull(message, "message");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branch", branch, GitHubCommittableBranch::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("expectedHeadOid", expectedHeadOid)
                .value("fileChanges", fileChanges, GitHubFileChanges::toVariable)
                .value("message", message, GitHubCommitMessage::toVariable)
                .build();
    }
}
