package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCvssSelectorImplTest {

    private static final String RESPONSE = "{" + "\"score\":1.5" + "," + "\"vectorString\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCvssSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.score());
        values.add(selector.vectorString());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCvssSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCvssSelectorImpl::new, GitHubCvssSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, "x");
    }
}
