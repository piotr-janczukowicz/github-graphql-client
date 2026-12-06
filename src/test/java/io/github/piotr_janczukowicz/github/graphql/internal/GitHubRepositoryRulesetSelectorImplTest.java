package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetRulesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleEnforcement;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"bypassActors\":{\"nodes\": [{\"bypassMode\": \"ALWAYS\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"conditions\":{\"organizationProperty\": {\"exclude\": [{\"name\": \"x\"}]}}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"enforcement\":\"ACTIVE\""
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"rules\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"source\":{\"__typename\": \"Enterprise\", \"avatarUrl\": \"x\"}" + "," + "\"target\":\"BRANCH\""
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryRulesetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.bypassActors(Paging.first(1), GitHubRepositoryRulesetBypassActorSelector::bypassMode));
        values.add(selector.conditions(child -> child.organizationProperty(
                child1 -> child1.exclude(GitHubOrganizationPropertyTargetDefinitionSelector::name))));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.enforcement());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.rules(
                Paging.first(1),
                GitHubRepositoryRulesetRulesFilterBuilder.builder()
                        .type(GitHubRepositoryRuleType.AUTHORIZATION)
                        .build(),
                GitHubRepositoryRuleSelector::id));
        values.add(selector.source(
                child -> child.on(GitHubEnterpriseSelector.class, GitHubEnterpriseSelector::avatarUrl)));
        values.add(selector.target());
        values.add(selector.updatedAt());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubRepositoryRulesetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.rules(Paging.first(1), GitHubRepositoryRuleSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryRulesetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryRulesetSelectorImpl::new,
                GitHubRepositoryRulesetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS), false, null),
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        GitHubRuleEnforcement.ACTIVE,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        GitHubRepositoryRulesetTarget.BRANCH,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubRepositoryRulesetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryRulesetSelectorImpl::new,
                GitHubRepositoryRulesetSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
