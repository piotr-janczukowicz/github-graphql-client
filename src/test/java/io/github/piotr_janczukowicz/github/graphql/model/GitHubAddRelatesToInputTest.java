package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddRelatesToInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubAddRelatesToInputBuilder builder = GitHubAddRelatesToInputBuilder.builder(
                        ModelCatalogFixtures.addRelatesToInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRelatedIssueIdIsNull() {
        final GitHubAddRelatesToInputBuilder builder = GitHubAddRelatesToInputBuilder.builder(
                        ModelCatalogFixtures.addRelatesToInput())
                .relatedIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("relatedIssueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddRelatesToInput input = GitHubAddRelatesToInputBuilder.builder()
                .issueId("x")
                .relatedIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("relatedIssueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddRelatesToInput input = GitHubAddRelatesToInputBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .relatedIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("issueId", "x"), entry("relatedIssueId", "x"));
    }
}
