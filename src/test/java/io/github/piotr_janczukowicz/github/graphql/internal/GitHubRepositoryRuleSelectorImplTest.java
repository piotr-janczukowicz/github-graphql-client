package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchNamePatternParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + ","
            + "\"parameters\":{\"__typename\": \"BranchNamePatternParameters\", \"name\": \"x\"}" + ","
            + "\"repositoryRuleset\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"type\":\"AUTHORIZATION\""
            + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.parameters(child -> child.on(
                GitHubBranchNamePatternParametersSelector.class, GitHubBranchNamePatternParametersSelector::name)));
        values.add(selector.repositoryRuleset(GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryRuleSelectorImpl::new,
                GitHubRepositoryRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", Instant.parse("2024-05-01T10:15:30Z"), GitHubRepositoryRuleType.AUTHORIZATION);
    }
}
