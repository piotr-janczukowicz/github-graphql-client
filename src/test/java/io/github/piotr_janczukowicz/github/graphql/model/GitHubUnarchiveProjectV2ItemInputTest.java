package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUnarchiveProjectV2ItemInputTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final GitHubUnarchiveProjectV2ItemInputBuilder builder = GitHubUnarchiveProjectV2ItemInputBuilder.builder(
                        ModelCatalogFixtures.unarchiveProjectV2ItemInput())
                .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUnarchiveProjectV2ItemInputBuilder builder = GitHubUnarchiveProjectV2ItemInputBuilder.builder(
                        ModelCatalogFixtures.unarchiveProjectV2ItemInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUnarchiveProjectV2ItemInput input = GitHubUnarchiveProjectV2ItemInputBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUnarchiveProjectV2ItemInput input = GitHubUnarchiveProjectV2ItemInputBuilder.builder()
                .clientMutationId("x")
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("itemId", "x"), entry("projectId", "x"));
    }
}
