package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemovePullRequestCreationCapBypassUsersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubRemovePullRequestCreationCapBypassUsersInputBuilder builder =
                GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder(
                                ModelCatalogFixtures.removePullRequestCreationCapBypassUsersInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdsIsNull() {
        final GitHubRemovePullRequestCreationCapBypassUsersInputBuilder builder =
                GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder(
                                ModelCatalogFixtures.removePullRequestCreationCapBypassUsersInput())
                        .userIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemovePullRequestCreationCapBypassUsersInput input =
                GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder()
                        .repositoryId("x")
                        .userIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("userIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemovePullRequestCreationCapBypassUsersInput input =
                GitHubRemovePullRequestCreationCapBypassUsersInputBuilder.builder()
                        .clientMutationId("x")
                        .repositoryId("x")
                        .userIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("repositoryId", "x"), entry("userIds", List.of("x")));
    }
}
