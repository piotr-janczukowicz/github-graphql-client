package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnablePullRequestAutoMergeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubEnablePullRequestAutoMergeInputBuilder builder =
                GitHubEnablePullRequestAutoMergeInputBuilder.builder(
                                ModelCatalogFixtures.enablePullRequestAutoMergeInput())
                        .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubEnablePullRequestAutoMergeInput input = GitHubEnablePullRequestAutoMergeInputBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubEnablePullRequestAutoMergeInput input = GitHubEnablePullRequestAutoMergeInputBuilder.builder()
                .authorEmail("x")
                .clientMutationId("x")
                .commitBody("x")
                .commitHeadline("x")
                .expectedHeadOid("x")
                .includeStack(true)
                .mergeMethod(GitHubPullRequestMergeMethod.MERGE)
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("authorEmail", "x"),
                        entry("clientMutationId", "x"),
                        entry("commitBody", "x"),
                        entry("commitHeadline", "x"),
                        entry("expectedHeadOid", "x"),
                        entry("includeStack", true),
                        entry("mergeMethod", "MERGE"),
                        entry("pullRequestId", "x"));
    }
}
