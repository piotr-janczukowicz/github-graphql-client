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
class GitHubAddPullRequestCreationCapBypassUsersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubAddPullRequestCreationCapBypassUsersInputBuilder builder =
                GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder(
                                ModelCatalogFixtures.addPullRequestCreationCapBypassUsersInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdsIsNull() {
        final GitHubAddPullRequestCreationCapBypassUsersInputBuilder builder =
                GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder(
                                ModelCatalogFixtures.addPullRequestCreationCapBypassUsersInput())
                        .userIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddPullRequestCreationCapBypassUsersInput input =
                GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder()
                        .repositoryId("x")
                        .userIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("userIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddPullRequestCreationCapBypassUsersInput input =
                GitHubAddPullRequestCreationCapBypassUsersInputBuilder.builder()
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
