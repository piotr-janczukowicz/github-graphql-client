package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2InputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUpdateProjectV2InputBuilder builder = GitHubUpdateProjectV2InputBuilder.builder(
                        ModelCatalogFixtures.updateProjectV2Input())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2Input input =
                GitHubUpdateProjectV2InputBuilder.builder().projectId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2Input input = GitHubUpdateProjectV2InputBuilder.builder()
                .clientMutationId("x")
                .closed(true)
                .projectId("x")
                .isPublic(true)
                .readme("x")
                .shortDescription("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("closed", true),
                        entry("projectId", "x"),
                        entry("public", true),
                        entry("readme", "x"),
                        entry("shortDescription", "x"),
                        entry("title", "x"));
    }
}
