package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateProjectV2InputTest {

    @Test
    void constructor_shouldRefuseNull_whenOwnerIdIsNull() {
        final GitHubCreateProjectV2InputBuilder builder = GitHubCreateProjectV2InputBuilder.builder(
                        ModelCatalogFixtures.createProjectV2Input())
                .ownerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ownerId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubCreateProjectV2InputBuilder builder = GitHubCreateProjectV2InputBuilder.builder(
                        ModelCatalogFixtures.createProjectV2Input())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateProjectV2Input input = GitHubCreateProjectV2InputBuilder.builder()
                .ownerId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateProjectV2Input input = GitHubCreateProjectV2InputBuilder.builder()
                .clientMutationId("x")
                .ownerId("x")
                .repositoryId("x")
                .teamId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("ownerId", "x"),
                        entry("repositoryId", "x"),
                        entry("teamId", "x"),
                        entry("title", "x"));
    }
}
