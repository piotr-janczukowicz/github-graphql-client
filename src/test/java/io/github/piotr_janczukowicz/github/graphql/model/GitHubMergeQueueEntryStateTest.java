package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeQueueEntryStateTest extends AbstractOpenStringEnumTest<GitHubMergeQueueEntryState> {

    GitHubMergeQueueEntryStateTest() {
        super(
                GitHubMergeQueueEntryState.class,
                GitHubMergeQueueEntryState::of,
                GitHubMergeQueueEntryState::value,
                "unknown-value",
                GitHubMergeQueueEntryState.UNRECOGNIZED);
    }
}
