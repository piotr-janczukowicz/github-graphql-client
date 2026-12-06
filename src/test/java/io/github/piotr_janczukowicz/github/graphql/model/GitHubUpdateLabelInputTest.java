package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateLabelInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubUpdateLabelInputBuilder builder = GitHubUpdateLabelInputBuilder.builder(
                        ModelCatalogFixtures.updateLabelInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateLabelInput input =
                GitHubUpdateLabelInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateLabelInput input = GitHubUpdateLabelInputBuilder.builder()
                .clientMutationId("x")
                .color("x")
                .description("x")
                .id("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("color", "x"),
                        entry("description", "x"),
                        entry("id", "x"),
                        entry("name", "x"));
    }
}
