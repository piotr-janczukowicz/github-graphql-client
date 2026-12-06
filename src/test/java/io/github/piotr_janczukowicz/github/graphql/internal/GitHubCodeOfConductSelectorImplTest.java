package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeOfConductSelectorImplTest {

    private static final String RESPONSE = "{" + "\"body\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"key\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"resourcePath\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCodeOfConductSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.body());
        values.add(selector.id());
        values.add(selector.key());
        values.add(selector.name());
        values.add(selector.resourcePath());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCodeOfConductSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCodeOfConductSelectorImpl::new, GitHubCodeOfConductSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }
}
