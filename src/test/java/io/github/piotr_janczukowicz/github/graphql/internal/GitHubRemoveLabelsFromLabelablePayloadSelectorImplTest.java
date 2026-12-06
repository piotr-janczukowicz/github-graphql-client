package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveLabelsFromLabelablePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"labelable\":{\"viewerCanLabel\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubRemoveLabelsFromLabelablePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.labelable(GitHubLabelableSelector::viewerCanLabel));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveLabelsFromLabelablePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveLabelsFromLabelablePayloadSelectorImpl::new,
                GitHubRemoveLabelsFromLabelablePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
