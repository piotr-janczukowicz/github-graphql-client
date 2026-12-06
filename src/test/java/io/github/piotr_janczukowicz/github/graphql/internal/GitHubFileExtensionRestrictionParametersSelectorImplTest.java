package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubFileExtensionRestrictionParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"restrictedFileExtensions\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitHubFileExtensionRestrictionParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.restrictedFileExtensions());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubFileExtensionRestrictionParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubFileExtensionRestrictionParametersSelectorImpl::new,
                GitHubFileExtensionRestrictionParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
