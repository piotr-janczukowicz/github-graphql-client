package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IterationFieldIterationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2IterationFieldConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"completedIterations\":[{\"duration\": 1}]" + "," + "\"duration\":1"
            + "," + "\"iterations\":[{\"duration\": 1}]" + "," + "\"startDay\":1" + "}";

    private static List<Object> readWithArguments(
            final GitHubProjectV2IterationFieldConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completedIterations(GitHubProjectV2IterationFieldIterationSelector::duration));
        values.add(selector.duration());
        values.add(selector.iterations(GitHubProjectV2IterationFieldIterationSelector::duration));
        values.add(selector.startDay());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2IterationFieldConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2IterationFieldConfigurationSelectorImpl::new,
                GitHubProjectV2IterationFieldConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), 1, List.of(1), 1);
    }
}
