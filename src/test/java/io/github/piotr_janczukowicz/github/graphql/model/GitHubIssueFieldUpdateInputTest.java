package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFieldNameIsNull() {
        final GitHubIssueFieldUpdateInputBuilder builder = GitHubIssueFieldUpdateInputBuilder.builder(
                        ModelCatalogFixtures.issueFieldUpdateInput())
                .fieldName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fieldName");
    }

    @Test
    void constructor_shouldRefuseNull_whenOperationIsNull() {
        final GitHubIssueFieldUpdateInputBuilder builder = GitHubIssueFieldUpdateInputBuilder.builder(
                        ModelCatalogFixtures.issueFieldUpdateInput())
                .operation(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operation");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubIssueFieldUpdateInput input = GitHubIssueFieldUpdateInputBuilder.builder()
                .fieldName("x")
                .operation(GitHubIssueFieldUpdateOperation.ADD)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldName", "x"), entry("operation", "ADD"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubIssueFieldUpdateInput input = GitHubIssueFieldUpdateInputBuilder.builder()
                .fieldName("x")
                .operation(GitHubIssueFieldUpdateOperation.ADD)
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldName", "x"), entry("operation", "ADD"), entry("value", "x"));
    }
}
