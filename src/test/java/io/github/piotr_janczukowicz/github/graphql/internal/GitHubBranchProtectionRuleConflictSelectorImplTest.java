package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchProtectionRuleConflictSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branchProtectionRule\":{\"allowsDeletions\": true}" + ","
            + "\"conflictingBranchProtectionRule\":{\"allowsDeletions\": true}" + "," + "\"ref\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubBranchProtectionRuleConflictSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.conflictingBranchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.ref(GitHubRefSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBranchProtectionRuleConflictSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubBranchProtectionRuleConflictSelectorImpl::new,
                GitHubBranchProtectionRuleConflictSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, "x");
    }
}
