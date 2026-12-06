package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamMemberOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamMemberOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationSelectionType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseTeamSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"assignedOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"combinedSlug\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
            + "\"enterpriseTeamMembers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"id\":\"x\"" + "," + "\"isViewerMember\":true" + ","
            + "\"name\":\"x\"" + "," + "\"notificationSetting\":\"NOTIFICATIONS_DISABLED\"" + ","
            + "\"organizationSelectionType\":\"ALL\"" + "," + "\"privacy\":\"SECRET\"" + "," + "\"slug\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"viewerCanAdminister\":true" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseTeamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignedOrganizations(
                Paging.first(1),
                GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseTeamOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseTeamOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.combinedSlug());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.enterpriseTeamMembers(
                Paging.first(1),
                GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseTeamMemberOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseTeamMemberOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.isViewerMember());
        values.add(selector.name());
        values.add(selector.notificationSetting());
        values.add(selector.organizationSelectionType());
        values.add(selector.privacy());
        values.add(selector.slug());
        values.add(selector.updatedAt());
        values.add(selector.viewerCanAdminister());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseTeamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignedOrganizations(Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.enterpriseTeamMembers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseTeamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseTeamSelectorImpl::new,
                GitHubEnterpriseTeamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        BigInteger.ONE,
                        "x",
                        true,
                        "x",
                        GitHubTeamNotificationSetting.NOTIFICATIONS_DISABLED,
                        GitHubEnterpriseTeamOrganizationSelectionType.ALL,
                        GitHubTeamPrivacy.SECRET,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseTeamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseTeamSelectorImpl::new,
                GitHubEnterpriseTeamSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null), new Connection<>(List.of(true), false, null));
    }
}
