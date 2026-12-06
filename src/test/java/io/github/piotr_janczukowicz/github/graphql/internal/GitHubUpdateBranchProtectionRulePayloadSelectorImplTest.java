package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionRulePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"branchProtectionRule\":{\"allowsDeletions\": true}" + "," + "\"clientMutationId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubUpdateBranchProtectionRulePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.clientMutationId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateBranchProtectionRulePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateBranchProtectionRulePayloadSelectorImpl::new,
                GitHubUpdateBranchProtectionRulePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
