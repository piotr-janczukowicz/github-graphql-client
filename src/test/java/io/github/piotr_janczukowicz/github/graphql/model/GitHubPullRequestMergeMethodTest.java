package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestMergeMethodTest extends AbstractOpenStringEnumTest<GitHubPullRequestMergeMethod> {

    GitHubPullRequestMergeMethodTest() {
        super(
                GitHubPullRequestMergeMethod.class,
                GitHubPullRequestMergeMethod::of,
                GitHubPullRequestMergeMethod::value,
                "unknown-value",
                GitHubPullRequestMergeMethod.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubPullRequestMergeMethod.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
