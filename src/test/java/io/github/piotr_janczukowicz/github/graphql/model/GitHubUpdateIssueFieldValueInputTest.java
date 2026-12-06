package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssueFieldValueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueFieldIsNull() {
        final GitHubUpdateIssueFieldValueInputBuilder builder = GitHubUpdateIssueFieldValueInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueFieldValueInput())
                .issueField(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueField");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubUpdateIssueFieldValueInputBuilder builder = GitHubUpdateIssueFieldValueInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueFieldValueInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIssueFieldValueInput input = GitHubUpdateIssueFieldValueInputBuilder.builder()
                .issueField(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("issueField", Map.ofEntries(entry("fieldId", "x"))), entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIssueFieldValueInput input = GitHubUpdateIssueFieldValueInputBuilder.builder()
                .clientMutationId("x")
                .issueField(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build())
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("issueField", Map.ofEntries(entry("fieldId", "x"))),
                        entry("issueId", "x"));
    }
}
