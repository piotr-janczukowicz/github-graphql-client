package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetRepositoryInteractionLimitInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLimitIsNull() {
        final GitHubSetRepositoryInteractionLimitInputBuilder builder =
                GitHubSetRepositoryInteractionLimitInputBuilder.builder(
                                ModelCatalogFixtures.setRepositoryInteractionLimitInput())
                        .limit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("limit");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubSetRepositoryInteractionLimitInputBuilder builder =
                GitHubSetRepositoryInteractionLimitInputBuilder.builder(
                                ModelCatalogFixtures.setRepositoryInteractionLimitInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubSetRepositoryInteractionLimitInput input = GitHubSetRepositoryInteractionLimitInputBuilder.builder()
                .limit(GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY)
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("limit", "COLLABORATORS_ONLY"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubSetRepositoryInteractionLimitInput input = GitHubSetRepositoryInteractionLimitInputBuilder.builder()
                .clientMutationId("x")
                .expiry(GitHubRepositoryInteractionLimitExpiry.ONE_DAY)
                .limit(GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY)
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("expiry", "ONE_DAY"),
                        entry("limit", "COLLABORATORS_ONLY"),
                        entry("repositoryId", "x"));
    }
}
