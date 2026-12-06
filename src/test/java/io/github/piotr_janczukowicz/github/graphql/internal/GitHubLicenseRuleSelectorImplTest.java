package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLicenseRuleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"label\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubLicenseRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.key());
        values.add(selector.label());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubLicenseRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubLicenseRuleSelectorImpl::new, GitHubLicenseRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
