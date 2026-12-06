package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPlanningStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"category\":{\"key\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubPlanningStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.category(GitHubPlanningStatusCategorySelector::key));
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPlanningStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPlanningStatusSelectorImpl::new,
                GitHubPlanningStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
