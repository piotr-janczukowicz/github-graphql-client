package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2CollaboratorTest {

    @Test
    void constructor_shouldRefuseNull_whenRoleIsNull() {
        final GitHubProjectV2CollaboratorBuilder builder = GitHubProjectV2CollaboratorBuilder.builder(
                        ModelCatalogFixtures.projectV2Collaborator())
                .role(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("role");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubProjectV2Collaborator input = GitHubProjectV2CollaboratorBuilder.builder()
                .role(GitHubProjectV2Roles.ADMIN)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("role", "ADMIN"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectV2Collaborator input = GitHubProjectV2CollaboratorBuilder.builder()
                .role(GitHubProjectV2Roles.ADMIN)
                .teamId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("role", "ADMIN"), entry("teamId", "x"), entry("userId", "x"));
    }
}
