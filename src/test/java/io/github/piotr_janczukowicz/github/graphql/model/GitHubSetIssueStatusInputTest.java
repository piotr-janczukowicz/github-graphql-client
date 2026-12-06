package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetIssueStatusInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubSetIssueStatusInputBuilder builder = GitHubSetIssueStatusInputBuilder.builder(
                        ModelCatalogFixtures.setIssueStatusInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIdIsNull() {
        final GitHubSetIssueStatusInputBuilder builder = GitHubSetIssueStatusInputBuilder.builder(
                        ModelCatalogFixtures.setIssueStatusInput())
                .statusId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("statusId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubSetIssueStatusInput input = GitHubSetIssueStatusInputBuilder.builder()
                .issueId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("statusId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubSetIssueStatusInput input = GitHubSetIssueStatusInputBuilder.builder()
                .clientMutationId("x")
                .duplicateIssueId("x")
                .issueId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("duplicateIssueId", "x"),
                        entry("issueId", "x"),
                        entry("statusId", "x"));
    }
}
