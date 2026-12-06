package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCvssSeveritiesSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cvssV3\":{\"score\": 1.5}" + "," + "\"cvssV4\":{\"score\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitHubCvssSeveritiesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cvssV3(GitHubCvssSelector::score));
        values.add(selector.cvssV4(GitHubCvssSelector::score));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCvssSeveritiesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCvssSeveritiesSelectorImpl::new,
                GitHubCvssSeveritiesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}
