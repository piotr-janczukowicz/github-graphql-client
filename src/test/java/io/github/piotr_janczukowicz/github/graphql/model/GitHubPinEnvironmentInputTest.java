package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPinEnvironmentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIdIsNull() {
        final GitHubPinEnvironmentInputBuilder builder = GitHubPinEnvironmentInputBuilder.builder(
                        ModelCatalogFixtures.pinEnvironmentInput())
                .environmentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenPinnedIsNull() {
        final GitHubPinEnvironmentInputBuilder builder = GitHubPinEnvironmentInputBuilder.builder(
                        ModelCatalogFixtures.pinEnvironmentInput())
                .pinned(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pinned");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubPinEnvironmentInput input = GitHubPinEnvironmentInputBuilder.builder()
                .environmentId("x")
                .pinned(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("environmentId", "x"), entry("pinned", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubPinEnvironmentInput input = GitHubPinEnvironmentInputBuilder.builder()
                .clientMutationId("x")
                .environmentId("x")
                .pinned(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("environmentId", "x"), entry("pinned", true));
    }
}
