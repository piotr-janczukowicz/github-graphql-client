package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPinnedDiscussionGradientTest extends AbstractOpenStringEnumTest<GitHubPinnedDiscussionGradient> {

    GitHubPinnedDiscussionGradientTest() {
        super(
                GitHubPinnedDiscussionGradient.class,
                GitHubPinnedDiscussionGradient::of,
                GitHubPinnedDiscussionGradient::value,
                "unknown-value",
                GitHubPinnedDiscussionGradient.UNRECOGNIZED);
    }
}
