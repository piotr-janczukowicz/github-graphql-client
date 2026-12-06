package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUnlinkProjectV2FromTeamInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUnlinkProjectV2FromTeamInputBuilder builder = GitHubUnlinkProjectV2FromTeamInputBuilder.builder(
                        ModelCatalogFixtures.unlinkProjectV2FromTeamInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTeamIdIsNull() {
        final GitHubUnlinkProjectV2FromTeamInputBuilder builder = GitHubUnlinkProjectV2FromTeamInputBuilder.builder(
                        ModelCatalogFixtures.unlinkProjectV2FromTeamInput())
                .teamId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("teamId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUnlinkProjectV2FromTeamInput input = GitHubUnlinkProjectV2FromTeamInputBuilder.builder()
                .projectId("x")
                .teamId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"), entry("teamId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUnlinkProjectV2FromTeamInput input = GitHubUnlinkProjectV2FromTeamInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .teamId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectId", "x"), entry("teamId", "x"));
    }
}
