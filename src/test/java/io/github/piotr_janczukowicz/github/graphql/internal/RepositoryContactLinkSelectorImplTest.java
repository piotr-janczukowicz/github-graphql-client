package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryContactLinkSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"about\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final RepositoryContactLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.about());
        values.add(selector.name());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RepositoryContactLinkSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RepositoryContactLinkSelectorImpl::new,
                RepositoryContactLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
