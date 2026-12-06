package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetBypassActorBypassMode;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetBypassActorSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"__typename\": \"App\", \"clientId\": \"x\"}" + "," + "\"bypassMode\":\"ALWAYS\"" + ","
                    + "\"deployKey\":true" + "," + "\"enterpriseOwner\":true" + "," + "\"enterpriseRole\":true" + ","
                    + "\"enterpriseRoleDatabaseId\":\"1\"" + "," + "\"id\":\"x\"" + "," + "\"organizationAdmin\":true"
                    + "," + "\"repositoryRoleDatabaseId\":1" + "," + "\"repositoryRoleName\":\"x\"" + ","
                    + "\"repositoryRuleset\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryRulesetBypassActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(child -> child.on(GitHubAppSelector.class, GitHubAppSelector::clientId)));
        values.add(selector.bypassMode());
        values.add(selector.deployKey());
        values.add(selector.enterpriseOwner());
        values.add(selector.enterpriseRole());
        values.add(selector.enterpriseRoleDatabaseId());
        values.add(selector.id());
        values.add(selector.organizationAdmin());
        values.add(selector.repositoryRoleDatabaseId());
        values.add(selector.repositoryRoleName());
        values.add(selector.repositoryRuleset(GitHubRepositoryRulesetSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryRulesetBypassActorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryRulesetBypassActorSelectorImpl::new,
                GitHubRepositoryRulesetBypassActorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS,
                        true,
                        true,
                        true,
                        BigInteger.ONE,
                        "x",
                        true,
                        1,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
