package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateLinkedBranchInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubCreateLinkedBranchInputBuilder builder = GitHubCreateLinkedBranchInputBuilder.builder(
                        ModelCatalogFixtures.createLinkedBranchInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenOidIsNull() {
        final GitHubCreateLinkedBranchInputBuilder builder = GitHubCreateLinkedBranchInputBuilder.builder(
                        ModelCatalogFixtures.createLinkedBranchInput())
                .oid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("oid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateLinkedBranchInput input = GitHubCreateLinkedBranchInputBuilder.builder()
                .issueId("x")
                .oid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("oid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateLinkedBranchInput input = GitHubCreateLinkedBranchInputBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .name("x")
                .oid("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("issueId", "x"),
                        entry("name", "x"),
                        entry("oid", "x"),
                        entry("repositoryId", "x"));
    }
}
