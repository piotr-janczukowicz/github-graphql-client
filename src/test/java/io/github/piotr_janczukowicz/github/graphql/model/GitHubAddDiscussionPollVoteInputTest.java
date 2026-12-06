package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddDiscussionPollVoteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPollOptionIdIsNull() {
        final GitHubAddDiscussionPollVoteInputBuilder builder = GitHubAddDiscussionPollVoteInputBuilder.builder(
                        ModelCatalogFixtures.addDiscussionPollVoteInput())
                .pollOptionId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pollOptionId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddDiscussionPollVoteInput input = GitHubAddDiscussionPollVoteInputBuilder.builder()
                .pollOptionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pollOptionId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddDiscussionPollVoteInput input = GitHubAddDiscussionPollVoteInputBuilder.builder()
                .clientMutationId("x")
                .pollOptionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("pollOptionId", "x"));
    }
}
