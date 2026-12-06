package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubOrgRestoreMemberAuditEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"x\"" + ","
            + "\"actor\":{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}" + "," + "\"actorIp\":\"x\"" + ","
            + "\"actorLocation\":{\"city\": \"x\"}" + "," + "\"actorLogin\":\"x\"" + "," + "\"actorResourcePath\":\"x\""
            + "," + "\"actorUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"operationType\":\"ACCESS\"" + "," + "\"organization\":{\"anyPinnableItems\": true}" + ","
            + "\"organizationName\":\"x\"" + "," + "\"organizationResourcePath\":\"x\"" + ","
            + "\"organizationUrl\":\"x\"" + "," + "\"restoredCustomEmailRoutingsCount\":1" + ","
            + "\"restoredIssueAssignmentsCount\":1" + ","
            + "\"restoredMemberships\":[{\"__typename\": \"OrgRestoreMemberMembershipOrganizationAuditEntryData\", \"organizationName\": \"x\"}]"
            + "," + "\"restoredMembershipsCount\":1" + "," + "\"restoredRepositoriesCount\":1" + ","
            + "\"restoredRepositoryStarsCount\":1" + "," + "\"restoredRepositoryWatchesCount\":1" + ","
            + "\"user\":{\"anyPinnableItems\": true}" + "," + "\"userLogin\":\"x\"" + "," + "\"userResourcePath\":\"x\""
            + "," + "\"userUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubOrgRestoreMemberAuditEntrySelectorImpl selector) {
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
        values.add(selector.operationType());
        values.add(selector.organization(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.organizationName());
        values.add(selector.organizationResourcePath());
        values.add(selector.organizationUrl());
        values.add(selector.restoredCustomEmailRoutingsCount());
        values.add(selector.restoredIssueAssignmentsCount());
        values.add(selector.restoredMemberships(child -> child.on(
                GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector.class,
                GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector::organizationName)));
        values.add(selector.restoredMembershipsCount());
        values.add(selector.restoredRepositoriesCount());
        values.add(selector.restoredRepositoryStarsCount());
        values.add(selector.restoredRepositoryWatchesCount());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        values.add(selector.userLogin());
        values.add(selector.userResourcePath());
        values.add(selector.userUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrgRestoreMemberAuditEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrgRestoreMemberAuditEntrySelectorImpl::new,
                GitHubOrgRestoreMemberAuditEntrySelectorImplTest::readWithArguments);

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
                        GitHubOperationType.ACCESS,
                        true,
                        "x",
                        "x",
                        "x",
                        1,
                        1,
                        List.of("x"),
                        1,
                        1,
                        1,
                        1,
                        true,
                        "x",
                        "x",
                        "x");
    }
}
