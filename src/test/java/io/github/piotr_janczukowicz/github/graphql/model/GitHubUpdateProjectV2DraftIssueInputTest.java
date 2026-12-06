package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2DraftIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDraftIssueIdIsNull() {
        final GitHubUpdateProjectV2DraftIssueInputBuilder builder = GitHubUpdateProjectV2DraftIssueInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectV2DraftIssueInput())
                .draftIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("draftIssueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2DraftIssueInput input = GitHubUpdateProjectV2DraftIssueInputBuilder.builder()
                .draftIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("draftIssueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2DraftIssueInput input = GitHubUpdateProjectV2DraftIssueInputBuilder.builder()
                .assigneeIds(List.of("x"))
                .body("x")
                .clientMutationId("x")
                .draftIssueId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeIds", List.of("x")),
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("draftIssueId", "x"),
                        entry("title", "x"));
    }
}
