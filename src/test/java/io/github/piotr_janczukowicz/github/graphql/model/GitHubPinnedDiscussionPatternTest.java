package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPinnedDiscussionPatternTest extends AbstractOpenStringEnumTest<GitHubPinnedDiscussionPattern> {

    GitHubPinnedDiscussionPatternTest() {
        super(
                GitHubPinnedDiscussionPattern.class,
                GitHubPinnedDiscussionPattern::of,
                GitHubPinnedDiscussionPattern::value,
                "unknown-value",
                GitHubPinnedDiscussionPattern.UNRECOGNIZED);
    }
}
