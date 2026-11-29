package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.UserSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestCreationCapConfigSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"bypassedUsers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final PullRequestCreationCapConfigSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.bypassedUsers(Paging.first(1), UserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final PullRequestCreationCapConfigSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                PullRequestCreationCapConfigSelectorImpl::new,
                PullRequestCreationCapConfigSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Page<>(List.of(true), false, null));
    }
}
