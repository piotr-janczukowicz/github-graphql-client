package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefNameConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIdConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryNameConditionTargetSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleConditionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"organizationProperty\":{\"exclude\": [{\"name\": \"x\"}]}" + ","
            + "\"refName\":{\"exclude\": [\"x\"]}" + "," + "\"repositoryId\":{\"repositoryIds\": [\"x\"]}" + ","
            + "\"repositoryName\":{\"exclude\": [\"x\"]}" + ","
            + "\"repositoryProperty\":{\"exclude\": [{\"name\": \"x\"}]}" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryRuleConditionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.organizationProperty(
                child -> child.exclude(GitHubOrganizationPropertyTargetDefinitionSelector::name)));
        values.add(selector.refName(GitHubRefNameConditionTargetSelector::exclude));
        values.add(selector.repositoryId(GitHubRepositoryIdConditionTargetSelector::repositoryIds));
        values.add(selector.repositoryName(GitHubRepositoryNameConditionTargetSelector::exclude));
        values.add(selector.repositoryProperty(child -> child.exclude(GitHubPropertyTargetDefinitionSelector::name)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryRuleConditionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryRuleConditionsSelectorImpl::new,
                GitHubRepositoryRuleConditionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), List.of("x"), List.of("x"), List.of("x"));
    }
}
