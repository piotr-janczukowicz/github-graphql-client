package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecurityAdvisoryPackageVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"identifier\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubSecurityAdvisoryPackageVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.identifier());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSecurityAdvisoryPackageVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSecurityAdvisoryPackageVersionSelectorImpl::new,
                GitHubSecurityAdvisoryPackageVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
