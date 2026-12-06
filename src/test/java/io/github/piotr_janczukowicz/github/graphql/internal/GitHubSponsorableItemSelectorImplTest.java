package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorableItemSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"anyPinnableItems\":true" + "," + "\"__typename\":\"Organization\"" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorableItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorableItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorableItemSelectorImpl::new,
                GitHubSponsorableItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
