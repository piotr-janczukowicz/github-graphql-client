package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateEnterpriseMembersCanCreateRepositoriesSettingPayload(
        @Nullable String clientMutationId,
        String enterpriseId,
        @Nullable Boolean membersCanCreateInternalRepositories,
        @Nullable Boolean membersCanCreatePrivateRepositories,
        @Nullable Boolean membersCanCreatePublicRepositories,
        @Nullable Boolean membersCanCreateRepositoriesPolicyEnabled,
        @Nullable EnterpriseMembersCanCreateRepositoriesSettingValue settingValue) {
    public UpdateEnterpriseMembersCanCreateRepositoriesSettingPayload {
        requireNonNull(enterpriseId, "enterpriseId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("membersCanCreateInternalRepositories", membersCanCreateInternalRepositories)
                .value("membersCanCreatePrivateRepositories", membersCanCreatePrivateRepositories)
                .value("membersCanCreatePublicRepositories", membersCanCreatePublicRepositories)
                .value("membersCanCreateRepositoriesPolicyEnabled", membersCanCreateRepositoriesPolicyEnabled)
                .value("settingValue", settingValue, EnterpriseMembersCanCreateRepositoriesSettingValue::value)
                .build();
    }
}
