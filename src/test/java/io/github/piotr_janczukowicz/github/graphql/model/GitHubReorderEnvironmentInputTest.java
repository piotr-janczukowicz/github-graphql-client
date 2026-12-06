package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReorderEnvironmentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIdIsNull() {
        final GitHubReorderEnvironmentInputBuilder builder = GitHubReorderEnvironmentInputBuilder.builder(
                        ModelCatalogFixtures.reorderEnvironmentInput())
                .environmentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenPositionIsNull() {
        final GitHubReorderEnvironmentInputBuilder builder = GitHubReorderEnvironmentInputBuilder.builder(
                        ModelCatalogFixtures.reorderEnvironmentInput())
                .position(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("position");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubReorderEnvironmentInput input = GitHubReorderEnvironmentInputBuilder.builder()
                .environmentId("x")
                .position(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("environmentId", "x"), entry("position", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubReorderEnvironmentInput input = GitHubReorderEnvironmentInputBuilder.builder()
                .clientMutationId("x")
                .environmentId("x")
                .position(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("environmentId", "x"), entry("position", 1));
    }
}
