package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveOutsideCollaboratorInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubRemoveOutsideCollaboratorInputBuilder builder = GitHubRemoveOutsideCollaboratorInputBuilder.builder(
                        ModelCatalogFixtures.removeOutsideCollaboratorInput())
                .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitHubRemoveOutsideCollaboratorInputBuilder builder = GitHubRemoveOutsideCollaboratorInputBuilder.builder(
                        ModelCatalogFixtures.removeOutsideCollaboratorInput())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemoveOutsideCollaboratorInput input = GitHubRemoveOutsideCollaboratorInputBuilder.builder()
                .organizationId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemoveOutsideCollaboratorInput input = GitHubRemoveOutsideCollaboratorInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("organizationId", "x"), entry("userId", "x"));
    }
}
