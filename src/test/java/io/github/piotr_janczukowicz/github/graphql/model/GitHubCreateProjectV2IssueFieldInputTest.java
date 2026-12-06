package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateProjectV2IssueFieldInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueFieldIdIsNull() {
        final GitHubCreateProjectV2IssueFieldInputBuilder builder = GitHubCreateProjectV2IssueFieldInputBuilder.builder(
                        ModelCatalogFixtures.createProjectV2IssueFieldInput())
                .issueFieldId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueFieldId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubCreateProjectV2IssueFieldInputBuilder builder = GitHubCreateProjectV2IssueFieldInputBuilder.builder(
                        ModelCatalogFixtures.createProjectV2IssueFieldInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateProjectV2IssueFieldInput input = GitHubCreateProjectV2IssueFieldInputBuilder.builder()
                .issueFieldId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueFieldId", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateProjectV2IssueFieldInput input = GitHubCreateProjectV2IssueFieldInputBuilder.builder()
                .clientMutationId("x")
                .issueFieldId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("issueFieldId", "x"), entry("projectId", "x"));
    }
}
