package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateCommitOnBranchPayload(
        CommittableBranch branch,
        @Nullable String clientMutationId,
        String expectedHeadOid,
        @Nullable FileChanges fileChanges,
        CommitMessage message) {
    public CreateCommitOnBranchPayload {
        requireNonNull(branch, "branch");
        requireNonNull(expectedHeadOid, "expectedHeadOid");
        requireNonNull(message, "message");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branch", branch, CommittableBranch::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("expectedHeadOid", expectedHeadOid)
                .value("fileChanges", fileChanges, FileChanges::toVariable)
                .value("message", message, CommitMessage::toVariable)
                .build();
    }
}
