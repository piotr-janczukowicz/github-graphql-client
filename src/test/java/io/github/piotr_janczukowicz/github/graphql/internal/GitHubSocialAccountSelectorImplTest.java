package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountProvider;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSocialAccountSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"displayName\":\"x\"" + "," + "\"provider\":\"BLUESKY\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubSocialAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.displayName());
        values.add(selector.provider());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSocialAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubSocialAccountSelectorImpl::new, GitHubSocialAccountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubSocialAccountProvider.BLUESKY, "x");
    }
}
