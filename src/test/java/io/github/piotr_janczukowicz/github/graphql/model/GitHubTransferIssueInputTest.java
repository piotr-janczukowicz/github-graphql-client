package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTransferIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubTransferIssueInputBuilder builder = GitHubTransferIssueInputBuilder.builder(
                        ModelCatalogFixtures.transferIssueInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubTransferIssueInputBuilder builder = GitHubTransferIssueInputBuilder.builder(
                        ModelCatalogFixtures.transferIssueInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubTransferIssueInput input = GitHubTransferIssueInputBuilder.builder()
                .issueId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubTransferIssueInput input = GitHubTransferIssueInputBuilder.builder()
                .clientMutationId("x")
                .createLabelsIfMissing(true)
                .issueId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("createLabelsIfMissing", true),
                        entry("issueId", "x"),
                        entry("repositoryId", "x"));
    }
}
