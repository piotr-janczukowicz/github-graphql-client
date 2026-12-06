package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDismissalRestrictionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowedActors\":[\"x\"]" + "," + "\"enabled\":true" + "}";

    private static List<Object> readWithArguments(final GitHubDismissalRestrictionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedActors());
        values.add(selector.enabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDismissalRestrictionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDismissalRestrictionSelectorImpl::new,
                GitHubDismissalRestrictionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true);
    }
}
