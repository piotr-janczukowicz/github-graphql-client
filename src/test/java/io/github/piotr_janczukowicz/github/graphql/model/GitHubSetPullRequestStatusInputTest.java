package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetPullRequestStatusInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubSetPullRequestStatusInputBuilder builder = GitHubSetPullRequestStatusInputBuilder.builder(
                        ModelCatalogFixtures.setPullRequestStatusInput())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIdIsNull() {
        final GitHubSetPullRequestStatusInputBuilder builder = GitHubSetPullRequestStatusInputBuilder.builder(
                        ModelCatalogFixtures.setPullRequestStatusInput())
                .statusId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("statusId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubSetPullRequestStatusInput input = GitHubSetPullRequestStatusInputBuilder.builder()
                .pullRequestId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"), entry("statusId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubSetPullRequestStatusInput input = GitHubSetPullRequestStatusInputBuilder.builder()
                .clientMutationId("x")
                .pullRequestId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("pullRequestId", "x"), entry("statusId", "x"));
    }
}
