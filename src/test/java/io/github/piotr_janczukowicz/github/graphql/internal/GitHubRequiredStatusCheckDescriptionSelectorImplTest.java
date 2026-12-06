package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequiredStatusCheckDescriptionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"app\":{\"clientId\": \"x\"}" + "," + "\"context\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubRequiredStatusCheckDescriptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.app(GitHubAppSelector::clientId));
        values.add(selector.context());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRequiredStatusCheckDescriptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRequiredStatusCheckDescriptionSelectorImpl::new,
                GitHubRequiredStatusCheckDescriptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
