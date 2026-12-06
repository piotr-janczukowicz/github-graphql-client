package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteProjectV2StatusUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"deletedStatusUpdateId\":\"x\""
            + "," + "\"projectV2\":{\"closed\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubDeleteProjectV2StatusUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.deletedStatusUpdateId());
        values.add(selector.projectV2(GitHubProjectV2Selector::closed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeleteProjectV2StatusUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDeleteProjectV2StatusUpdatePayloadSelectorImpl::new,
                GitHubDeleteProjectV2StatusUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
