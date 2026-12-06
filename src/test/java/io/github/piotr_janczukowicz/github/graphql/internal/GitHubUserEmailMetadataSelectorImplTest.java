package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserEmailMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"primary\":true" + "," + "\"type\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubUserEmailMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.primary());
        values.add(selector.type());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUserEmailMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUserEmailMetadataSelectorImpl::new,
                GitHubUserEmailMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x");
    }
}
