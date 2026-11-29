package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateRepositoryWebCommitSignoffSettingPayload(
        @Nullable String clientMutationId, String repositoryId, Boolean webCommitSignoffRequired) {
    public UpdateRepositoryWebCommitSignoffSettingPayload {
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(webCommitSignoffRequired, "webCommitSignoffRequired");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("repositoryId", repositoryId)
                .value("webCommitSignoffRequired", webCommitSignoffRequired)
                .build();
    }
}
