package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubFilePathRestrictionParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"ignoredFilePaths\":[\"x\"]" + "," + "\"restrictedFilePaths\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitHubFilePathRestrictionParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ignoredFilePaths());
        values.add(selector.restrictedFilePaths());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubFilePathRestrictionParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubFilePathRestrictionParametersSelectorImpl::new,
                GitHubFilePathRestrictionParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
