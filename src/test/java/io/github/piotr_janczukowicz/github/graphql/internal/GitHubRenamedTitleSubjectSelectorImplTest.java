package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRenamedTitleSubjectSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"activeLockReason\":\"OFF_TOPIC\"" + "," + "\"__typename\":\"Issue\"" + "}";

    private static List<Object> readWithArguments(final GitHubRenamedTitleSubjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRenamedTitleSubjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRenamedTitleSubjectSelectorImpl::new,
                GitHubRenamedTitleSubjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubLockReason.OFF_TOPIC);
    }
}
