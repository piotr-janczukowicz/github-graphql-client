package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePullRequestBranchInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubUpdatePullRequestBranchInputBuilder builder = GitHubUpdatePullRequestBranchInputBuilder.builder(
                        ModelCatalogFixtures.updatePullRequestBranchInput())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdatePullRequestBranchInput input = GitHubUpdatePullRequestBranchInputBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdatePullRequestBranchInput input = GitHubUpdatePullRequestBranchInputBuilder.builder()
                .clientMutationId("x")
                .expectedHeadOid("x")
                .pullRequestId("x")
                .updateMethod(GitHubPullRequestBranchUpdateMethod.MERGE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("expectedHeadOid", "x"),
                        entry("pullRequestId", "x"),
                        entry("updateMethod", "MERGE"));
    }
}
