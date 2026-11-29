package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CheckRunSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class StatusCheckRollupContextSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"completedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"__typename\":\"CheckRun\"" + "}";

    private static List<Object> readWithArguments(final StatusCheckRollupContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(CheckRunSelector.class, CheckRunSelector::completedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final StatusCheckRollupContextSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                StatusCheckRollupContextSelectorImpl::new,
                StatusCheckRollupContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"));
    }
}
