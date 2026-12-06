package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2ItemPositionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final GitHubUpdateProjectV2ItemPositionInputBuilder builder =
                GitHubUpdateProjectV2ItemPositionInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectV2ItemPositionInput())
                        .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUpdateProjectV2ItemPositionInputBuilder builder =
                GitHubUpdateProjectV2ItemPositionInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectV2ItemPositionInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2ItemPositionInput input = GitHubUpdateProjectV2ItemPositionInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2ItemPositionInput input = GitHubUpdateProjectV2ItemPositionInputBuilder.builder()
                .afterId(OptionalNull.of("x"))
                .clientMutationId("x")
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("afterId", "x"),
                        entry("clientMutationId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenAfterIdIsExplicitlyNull() {
        final GitHubUpdateProjectV2ItemPositionInput input = GitHubUpdateProjectV2ItemPositionInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .afterId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("afterId", null);
    }
}
