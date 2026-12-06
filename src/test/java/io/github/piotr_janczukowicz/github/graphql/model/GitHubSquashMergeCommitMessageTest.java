package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSquashMergeCommitMessageTest extends AbstractOpenStringEnumTest<GitHubSquashMergeCommitMessage> {

    GitHubSquashMergeCommitMessageTest() {
        super(
                GitHubSquashMergeCommitMessage.class,
                GitHubSquashMergeCommitMessage::of,
                GitHubSquashMergeCommitMessage::value,
                "unknown-value",
                GitHubSquashMergeCommitMessage.UNRECOGNIZED);
    }
}
