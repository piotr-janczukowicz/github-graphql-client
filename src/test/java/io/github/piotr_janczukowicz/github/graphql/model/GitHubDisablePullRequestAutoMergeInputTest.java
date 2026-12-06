package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDisablePullRequestAutoMergeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubDisablePullRequestAutoMergeInputBuilder builder =
                GitHubDisablePullRequestAutoMergeInputBuilder.builder(
                                ModelCatalogFixtures.disablePullRequestAutoMergeInput())
                        .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDisablePullRequestAutoMergeInput input = GitHubDisablePullRequestAutoMergeInputBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDisablePullRequestAutoMergeInput input = GitHubDisablePullRequestAutoMergeInputBuilder.builder()
                .clientMutationId("x")
                .includeStack(true)
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("includeStack", true), entry("pullRequestId", "x"));
    }
}
