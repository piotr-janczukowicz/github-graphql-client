package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserListItemsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allowUpdateBranch\":true" + "," + "\"__typename\":\"Repository\"" + "}";

    private static List<Object> readWithArguments(final GitHubUserListItemsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubRepositorySelector.class, GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUserListItemsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubUserListItemsSelectorImpl::new, GitHubUserListItemsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
