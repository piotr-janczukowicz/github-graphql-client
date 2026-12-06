package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUnpinIssueCommentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueCommentIdIsNull() {
        final GitHubUnpinIssueCommentInputBuilder builder = GitHubUnpinIssueCommentInputBuilder.builder(
                        ModelCatalogFixtures.unpinIssueCommentInput())
                .issueCommentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueCommentId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUnpinIssueCommentInput input = GitHubUnpinIssueCommentInputBuilder.builder()
                .issueCommentId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueCommentId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUnpinIssueCommentInput input = GitHubUnpinIssueCommentInputBuilder.builder()
                .clientMutationId("x")
                .issueCommentId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("issueCommentId", "x"));
    }
}
