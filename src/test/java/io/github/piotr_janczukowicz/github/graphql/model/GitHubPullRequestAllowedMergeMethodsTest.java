package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestAllowedMergeMethodsTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestAllowedMergeMethods> {

    GitHubPullRequestAllowedMergeMethodsTest() {
        super(
                GitHubPullRequestAllowedMergeMethods.class,
                GitHubPullRequestAllowedMergeMethods::of,
                GitHubPullRequestAllowedMergeMethods::value,
                "unknown-value",
                GitHubPullRequestAllowedMergeMethods.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubPullRequestAllowedMergeMethods.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
