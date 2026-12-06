package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestReviewThreadPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"thread\":{\"diffSide\": \"LEFT\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAddPullRequestReviewThreadPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.thread(GitHubPullRequestReviewThreadSelector::diffSide));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAddPullRequestReviewThreadPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAddPullRequestReviewThreadPayloadSelectorImpl::new,
                GitHubAddPullRequestReviewThreadPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubDiffSide.LEFT);
    }
}
