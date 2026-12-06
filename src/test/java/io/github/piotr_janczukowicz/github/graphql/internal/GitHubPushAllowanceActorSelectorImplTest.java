package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPushAllowanceActorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientId\":\"x\"" + "," + "\"__typename\":\"App\"" + "}";

    private static List<Object> readWithArguments(final GitHubPushAllowanceActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubAppSelector.class, GitHubAppSelector::clientId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPushAllowanceActorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPushAllowanceActorSelectorImpl::new,
                GitHubPushAllowanceActorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
