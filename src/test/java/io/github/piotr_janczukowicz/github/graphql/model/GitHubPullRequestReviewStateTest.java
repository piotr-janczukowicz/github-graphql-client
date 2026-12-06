package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestReviewStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestReviewState> {

    GitHubPullRequestReviewStateTest() {
        super(
                GitHubPullRequestReviewState.class,
                GitHubPullRequestReviewState::of,
                GitHubPullRequestReviewState::value,
                "unknown-value",
                GitHubPullRequestReviewState.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubPullRequestReviewState.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
