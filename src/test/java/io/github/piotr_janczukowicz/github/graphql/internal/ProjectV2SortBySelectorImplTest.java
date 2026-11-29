package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.OrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2FieldSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectV2SortBySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"direction\":\"ASC\"" + "," + "\"field\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final ProjectV2SortBySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.direction());
        values.add(selector.field(ProjectV2FieldSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final ProjectV2SortBySelectorImpl selector = SelectorReads.mapped(
                RESPONSE, ProjectV2SortBySelectorImpl::new, ProjectV2SortBySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(OrderDirection.ASC, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
