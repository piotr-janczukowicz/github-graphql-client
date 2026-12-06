package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignableSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveAssigneesFromAssignablePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"assignable\":{\"viewerCanAssign\": true}" + "," + "\"clientMutationId\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubRemoveAssigneesFromAssignablePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignable(GitHubAssignableSelector::viewerCanAssign));
        values.add(selector.clientMutationId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveAssigneesFromAssignablePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveAssigneesFromAssignablePayloadSelectorImpl::new,
                GitHubRemoveAssigneesFromAssignablePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
