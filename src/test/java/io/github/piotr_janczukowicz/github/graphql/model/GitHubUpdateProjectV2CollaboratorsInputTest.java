package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2CollaboratorsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCollaboratorsIsNull() {
        final GitHubUpdateProjectV2CollaboratorsInputBuilder builder =
                GitHubUpdateProjectV2CollaboratorsInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectV2CollaboratorsInput())
                        .collaborators(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("collaborators");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUpdateProjectV2CollaboratorsInputBuilder builder =
                GitHubUpdateProjectV2CollaboratorsInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectV2CollaboratorsInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2CollaboratorsInput input = GitHubUpdateProjectV2CollaboratorsInputBuilder.builder()
                .collaborators(List.of(GitHubProjectV2CollaboratorBuilder.builder()
                        .role(GitHubProjectV2Roles.ADMIN)
                        .build()))
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("collaborators", List.of(Map.ofEntries(entry("role", "ADMIN")))),
                        entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2CollaboratorsInput input = GitHubUpdateProjectV2CollaboratorsInputBuilder.builder()
                .clientMutationId("x")
                .collaborators(List.of(GitHubProjectV2CollaboratorBuilder.builder()
                        .role(GitHubProjectV2Roles.ADMIN)
                        .build()))
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("collaborators", List.of(Map.ofEntries(entry("role", "ADMIN")))),
                        entry("projectId", "x"));
    }
}
