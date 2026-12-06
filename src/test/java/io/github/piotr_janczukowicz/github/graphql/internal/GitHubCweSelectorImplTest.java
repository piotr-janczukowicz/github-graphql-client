package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCweSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cweId\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCweSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cweId());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCweSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCweSelectorImpl::new, GitHubCweSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
