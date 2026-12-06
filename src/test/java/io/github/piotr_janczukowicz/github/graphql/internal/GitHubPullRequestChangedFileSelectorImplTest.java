package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubFileViewedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPatchStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestChangedFileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"additions\":1" + "," + "\"changeType\":\"ADDED\"" + ","
            + "\"deletions\":1" + "," + "\"path\":\"x\"" + "," + "\"viewerViewedState\":\"DISMISSED\"" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestChangedFileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.additions());
        values.add(selector.changeType());
        values.add(selector.deletions());
        values.add(selector.path());
        values.add(selector.viewerViewedState());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestChangedFileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestChangedFileSelectorImpl::new,
                GitHubPullRequestChangedFileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitHubPatchStatus.ADDED, 1, "x", GitHubFileViewedState.DISMISSED);
    }
}
