package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRevertPullRequestInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubRevertPullRequestInputBuilder builder = GitHubRevertPullRequestInputBuilder.builder(
                        ModelCatalogFixtures.revertPullRequestInput())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRevertPullRequestInput input =
                GitHubRevertPullRequestInputBuilder.builder().pullRequestId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRevertPullRequestInput input = GitHubRevertPullRequestInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .draft(true)
                .pullRequestId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("draft", true),
                        entry("pullRequestId", "x"),
                        entry("title", "x"));
    }
}
