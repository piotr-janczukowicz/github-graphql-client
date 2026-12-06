package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBypassActorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientId\":\"x\"" + "," + "\"__typename\":\"App\"" + "}";

    private static List<Object> readWithArguments(final GitHubBypassActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubAppSelector.class, GitHubAppSelector::clientId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBypassActorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubBypassActorSelectorImpl::new, GitHubBypassActorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
