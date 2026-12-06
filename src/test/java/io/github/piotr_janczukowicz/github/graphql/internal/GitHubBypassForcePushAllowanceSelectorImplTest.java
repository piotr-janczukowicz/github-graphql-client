package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBypassForcePushAllowanceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"__typename\": \"App\", \"clientId\": \"x\"}" + ","
            + "\"branchProtectionRule\":{\"allowsDeletions\": true}" + "," + "\"id\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubBypassForcePushAllowanceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(child -> child.on(GitHubAppSelector.class, GitHubAppSelector::clientId)));
        values.add(selector.branchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.id());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBypassForcePushAllowanceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubBypassForcePushAllowanceSelectorImpl::new,
                GitHubBypassForcePushAllowanceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x");
    }
}
