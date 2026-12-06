package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubTeamChangeParentTeamAuditEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"x\"" + ","
            + "\"actor\":{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}" + "," + "\"actorIp\":\"x\"" + ","
            + "\"actorLocation\":{\"city\": \"x\"}" + "," + "\"actorLogin\":\"x\"" + "," + "\"actorResourcePath\":\"x\""
            + "," + "\"actorUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"isLdapMapped\":true" + "," + "\"operationType\":\"ACCESS\"" + ","
            + "\"organization\":{\"anyPinnableItems\": true}" + "," + "\"organizationName\":\"x\"" + ","
            + "\"organizationResourcePath\":\"x\"" + "," + "\"organizationUrl\":\"x\"" + ","
            + "\"parentTeam\":{\"avatarUrl\": \"x\"}" + "," + "\"parentTeamName\":\"x\"" + ","
            + "\"parentTeamNameWas\":\"x\"" + "," + "\"parentTeamResourcePath\":\"x\"" + "," + "\"parentTeamUrl\":\"x\""
            + "," + "\"parentTeamWas\":{\"avatarUrl\": \"x\"}" + "," + "\"parentTeamWasResourcePath\":\"x\"" + ","
            + "\"parentTeamWasUrl\":\"x\"" + "," + "\"team\":{\"avatarUrl\": \"x\"}" + "," + "\"teamName\":\"x\"" + ","
            + "\"teamResourcePath\":\"x\"" + "," + "\"teamUrl\":\"x\"" + "," + "\"user\":{\"anyPinnableItems\": true}"
            + "," + "\"userLogin\":\"x\"" + "," + "\"userResourcePath\":\"x\"" + "," + "\"userUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubTeamChangeParentTeamAuditEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.actor(child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.actorIp());
        values.add(selector.actorLocation(GitHubActorLocationSelector::city));
        values.add(selector.actorLogin());
        values.add(selector.actorResourcePath());
        values.add(selector.actorUrl());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.isLdapMapped());
        values.add(selector.operationType());
        values.add(selector.organization(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.organizationName());
        values.add(selector.organizationResourcePath());
        values.add(selector.organizationUrl());
        values.add(selector.parentTeam(GitHubTeamSelector::avatarUrl));
        values.add(selector.parentTeamName());
        values.add(selector.parentTeamNameWas());
        values.add(selector.parentTeamResourcePath());
        values.add(selector.parentTeamUrl());
        values.add(selector.parentTeamWas(GitHubTeamSelector::avatarUrl));
        values.add(selector.parentTeamWasResourcePath());
        values.add(selector.parentTeamWasUrl());
        values.add(selector.team(GitHubTeamSelector::avatarUrl));
        values.add(selector.teamName());
        values.add(selector.teamResourcePath());
        values.add(selector.teamUrl());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        values.add(selector.userLogin());
        values.add(selector.userResourcePath());
        values.add(selector.userUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubTeamChangeParentTeamAuditEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubTeamChangeParentTeamAuditEntrySelectorImpl::new,
                GitHubTeamChangeParentTeamAuditEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        true,
                        GitHubOperationType.ACCESS,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x");
    }
}
