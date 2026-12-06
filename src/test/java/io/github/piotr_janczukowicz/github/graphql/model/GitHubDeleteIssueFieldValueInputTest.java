package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteIssueFieldValueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFieldIdIsNull() {
        final GitHubDeleteIssueFieldValueInputBuilder builder = GitHubDeleteIssueFieldValueInputBuilder.builder(
                        ModelCatalogFixtures.deleteIssueFieldValueInput())
                .fieldId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fieldId");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubDeleteIssueFieldValueInputBuilder builder = GitHubDeleteIssueFieldValueInputBuilder.builder(
                        ModelCatalogFixtures.deleteIssueFieldValueInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteIssueFieldValueInput input = GitHubDeleteIssueFieldValueInputBuilder.builder()
                .fieldId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldId", "x"), entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteIssueFieldValueInput input = GitHubDeleteIssueFieldValueInputBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("fieldId", "x"), entry("issueId", "x"));
    }
}
