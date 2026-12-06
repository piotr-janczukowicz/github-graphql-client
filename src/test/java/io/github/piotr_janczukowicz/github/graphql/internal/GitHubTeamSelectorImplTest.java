package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamChildTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberStatusesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamReviewAssignmentAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubTeamSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"ancestors\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"childTeams\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"combinedSlug\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1"
            + "," + "\"description\":\"x\"" + "," + "\"editTeamResourcePath\":\"x\"" + "," + "\"editTeamUrl\":\"x\""
            + "," + "\"id\":\"x\"" + ","
            + "\"invitations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"memberStatuses\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"members\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersResourcePath\":\"x\"" + "," + "\"membersUrl\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"newTeamResourcePath\":\"x\"" + "," + "\"newTeamUrl\":\"x\"" + ","
            + "\"notificationSetting\":\"NOTIFICATIONS_DISABLED\"" + ","
            + "\"organization\":{\"anyPinnableItems\": true}" + "," + "\"parentTeam\":{\"avatarUrl\": \"x\"}" + ","
            + "\"privacy\":\"SECRET\"" + "," + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoriesResourcePath\":\"x\"" + "," + "\"repositoriesUrl\":\"x\"" + ","
            + "\"resourcePath\":\"x\"" + "," + "\"reviewRequestDelegationAlgorithm\":\"LOAD_BALANCE\"" + ","
            + "\"reviewRequestDelegationEnabled\":true" + "," + "\"reviewRequestDelegationMemberCount\":1" + ","
            + "\"reviewRequestDelegationNotifyTeam\":true" + "," + "\"slug\":\"x\"" + ","
            + "\"teamsResourcePath\":\"x\"" + "," + "\"teamsUrl\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"viewerCanAdminister\":true"
            + "," + "\"viewerCanSubscribe\":true" + "," + "\"viewerSubscription\":\"IGNORED\"" + "}";

    private static List<Object> readWithArguments(final GitHubTeamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ancestors(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.avatarUrl(
                GitHubTeamAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.childTeams(
                Paging.first(1),
                GitHubTeamChildTeamsFilterBuilder.builder()
                        .immediateOnly(true)
                        .orderBy(GitHubTeamOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubTeamOrderField.NAME)
                                .build())
                        .userLogins(List.of("x"))
                        .build(),
                GitHubTeamSelector::avatarUrl));
        values.add(selector.combinedSlug());
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.editTeamResourcePath());
        values.add(selector.editTeamUrl());
        values.add(selector.id());
        values.add(selector.invitations(Paging.first(1), GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.memberStatuses(
                Paging.first(1),
                GitHubTeamMemberStatusesFilterBuilder.builder()
                        .orderBy(GitHubUserStatusOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubUserStatusOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubUserStatusSelector::createdAt));
        values.add(selector.members(
                Paging.first(1),
                GitHubTeamMembersFilterBuilder.builder()
                        .membership(GitHubTeamMembershipType.ALL)
                        .orderBy(GitHubTeamMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubTeamMemberOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .role(GitHubTeamMemberRole.MAINTAINER)
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.membersResourcePath());
        values.add(selector.membersUrl());
        values.add(selector.name());
        values.add(selector.newTeamResourcePath());
        values.add(selector.newTeamUrl());
        values.add(selector.notificationSetting());
        values.add(selector.organization(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.parentTeam(GitHubTeamSelector::avatarUrl));
        values.add(selector.privacy());
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projectsV2(
                Paging.first(1),
                GitHubTeamProjectsV2FilterBuilder.builder()
                        .filterBy(GitHubProjectV2FiltersBuilder.builder().build())
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.repositories(
                Paging.first(1),
                GitHubTeamRepositoriesFilterBuilder.builder()
                        .orderBy(GitHubTeamRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubTeamRepositoryOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoriesResourcePath());
        values.add(selector.repositoriesUrl());
        values.add(selector.resourcePath());
        values.add(selector.reviewRequestDelegationAlgorithm());
        values.add(selector.reviewRequestDelegationEnabled());
        values.add(selector.reviewRequestDelegationMemberCount());
        values.add(selector.reviewRequestDelegationNotifyTeam());
        values.add(selector.slug());
        values.add(selector.teamsResourcePath());
        values.add(selector.teamsUrl());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerCanAdminister());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerSubscription());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubTeamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.childTeams(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.memberStatuses(Paging.first(1), GitHubUserStatusSelector::createdAt));
        values.add(selector.members(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubTeamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubTeamSelectorImpl::new, GitHubTeamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitHubTeamNotificationSetting.NOTIFICATIONS_DISABLED,
                        true,
                        "x",
                        GitHubTeamPrivacy.SECRET,
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        GitHubTeamReviewAssignmentAlgorithm.LOAD_BALANCE,
                        true,
                        1,
                        true,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        GitHubSubscriptionState.IGNORED);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubTeamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubTeamSelectorImpl::new, GitHubTeamSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
