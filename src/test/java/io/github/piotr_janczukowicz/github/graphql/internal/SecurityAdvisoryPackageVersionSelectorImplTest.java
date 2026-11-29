package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoryPackageVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"identifier\":\"x\"" + "}";

    private static List<Object> readWithArguments(final SecurityAdvisoryPackageVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.identifier());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final SecurityAdvisoryPackageVersionSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                SecurityAdvisoryPackageVersionSelectorImpl::new,
                SecurityAdvisoryPackageVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
