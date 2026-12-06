package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUnmarkIssueAsDuplicateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCanonicalIdIsNull() {
        final GitHubUnmarkIssueAsDuplicateInputBuilder builder = GitHubUnmarkIssueAsDuplicateInputBuilder.builder(
                        ModelCatalogFixtures.unmarkIssueAsDuplicateInput())
                .canonicalId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("canonicalId");
    }

    @Test
    void constructor_shouldRefuseNull_whenDuplicateIdIsNull() {
        final GitHubUnmarkIssueAsDuplicateInputBuilder builder = GitHubUnmarkIssueAsDuplicateInputBuilder.builder(
                        ModelCatalogFixtures.unmarkIssueAsDuplicateInput())
                .duplicateId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("duplicateId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUnmarkIssueAsDuplicateInput input = GitHubUnmarkIssueAsDuplicateInputBuilder.builder()
                .canonicalId("x")
                .duplicateId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("canonicalId", "x"), entry("duplicateId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUnmarkIssueAsDuplicateInput input = GitHubUnmarkIssueAsDuplicateInputBuilder.builder()
                .canonicalId("x")
                .clientMutationId("x")
                .duplicateId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("canonicalId", "x"), entry("clientMutationId", "x"), entry("duplicateId", "x"));
    }
}
