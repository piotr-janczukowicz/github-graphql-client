package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2ViewInputTest {

    @Test
    void constructor_shouldRefuseNull_whenViewIdIsNull() {
        final GitHubUpdateProjectV2ViewInputBuilder builder = GitHubUpdateProjectV2ViewInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectV2ViewInput())
                .viewId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("viewId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2ViewInput input =
                GitHubUpdateProjectV2ViewInputBuilder.builder().viewId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("viewId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2ViewInput input = GitHubUpdateProjectV2ViewInputBuilder.builder()
                .clientMutationId("x")
                .configuration(
                        GitHubProjectV2ViewConfigurationInputBuilder.builder().build())
                .filter("x")
                .layout(GitHubProjectV2ViewLayout.BOARD_LAYOUT)
                .name("x")
                .viewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("configuration", Map.ofEntries()),
                        entry("filter", "x"),
                        entry("layout", "BOARD_LAYOUT"),
                        entry("name", "x"),
                        entry("viewId", "x"));
    }
}
