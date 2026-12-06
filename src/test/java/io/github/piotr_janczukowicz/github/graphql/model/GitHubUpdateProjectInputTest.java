package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUpdateProjectInputBuilder builder = GitHubUpdateProjectInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectInput input =
                GitHubUpdateProjectInputBuilder.builder().projectId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectInput input = GitHubUpdateProjectInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .name("x")
                .projectId("x")
                .isPublic(true)
                .state(GitHubProjectState.CLOSED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("projectId", "x"),
                        entry("public", true),
                        entry("state", "CLOSED"));
    }
}
