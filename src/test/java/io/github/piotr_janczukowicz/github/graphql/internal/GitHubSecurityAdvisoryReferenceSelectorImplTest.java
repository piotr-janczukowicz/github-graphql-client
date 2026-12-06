package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecurityAdvisoryReferenceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubSecurityAdvisoryReferenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSecurityAdvisoryReferenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSecurityAdvisoryReferenceSelectorImpl::new,
                GitHubSecurityAdvisoryReferenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
