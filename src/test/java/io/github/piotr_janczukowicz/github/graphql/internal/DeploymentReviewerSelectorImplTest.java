package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.TeamSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentReviewerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"Team\"" + "}";

    private static List<Object> readWithArguments(final DeploymentReviewerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(TeamSelector.class, TeamSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final DeploymentReviewerSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, DeploymentReviewerSelectorImpl::new, DeploymentReviewerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
