package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUnlinkRepositoryFromProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubUnlinkRepositoryFromProjectInputBuilder builder =
                GitHubUnlinkRepositoryFromProjectInputBuilder.builder(
                                ModelCatalogFixtures.unlinkRepositoryFromProjectInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubUnlinkRepositoryFromProjectInputBuilder builder =
                GitHubUnlinkRepositoryFromProjectInputBuilder.builder(
                                ModelCatalogFixtures.unlinkRepositoryFromProjectInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUnlinkRepositoryFromProjectInput input = GitHubUnlinkRepositoryFromProjectInputBuilder.builder()
                .projectId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUnlinkRepositoryFromProjectInput input = GitHubUnlinkRepositoryFromProjectInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectId", "x"), entry("repositoryId", "x"));
    }
}
