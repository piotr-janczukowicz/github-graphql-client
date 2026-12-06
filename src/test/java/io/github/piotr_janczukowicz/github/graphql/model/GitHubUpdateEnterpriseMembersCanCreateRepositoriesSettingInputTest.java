package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder builder =
                GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseMembersCanCreateRepositoriesSettingInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput input =
                GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder.builder()
                        .enterpriseId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput input =
                GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .membersCanCreateInternalRepositories(true)
                        .membersCanCreatePrivateRepositories(true)
                        .membersCanCreatePublicRepositories(true)
                        .membersCanCreateRepositoriesPolicyEnabled(true)
                        .settingValue(GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.ALL)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("enterpriseId", "x"),
                        entry("membersCanCreateInternalRepositories", true),
                        entry("membersCanCreatePrivateRepositories", true),
                        entry("membersCanCreatePublicRepositories", true),
                        entry("membersCanCreateRepositoriesPolicyEnabled", true),
                        entry("settingValue", "ALL"));
    }
}
