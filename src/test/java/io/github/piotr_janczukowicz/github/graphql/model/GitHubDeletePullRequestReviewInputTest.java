package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeletePullRequestReviewInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewIdIsNull() {
        final GitHubDeletePullRequestReviewInputBuilder builder = GitHubDeletePullRequestReviewInputBuilder.builder(
                        ModelCatalogFixtures.deletePullRequestReviewInput())
                .pullRequestReviewId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeletePullRequestReviewInput input = GitHubDeletePullRequestReviewInputBuilder.builder()
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestReviewId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeletePullRequestReviewInput input = GitHubDeletePullRequestReviewInputBuilder.builder()
                .clientMutationId("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("pullRequestReviewId", "x"));
    }
}
