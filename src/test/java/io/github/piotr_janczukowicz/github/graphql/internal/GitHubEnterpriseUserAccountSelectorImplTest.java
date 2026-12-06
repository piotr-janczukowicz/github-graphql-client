package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountMembershipRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseUserAccountSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
            + "\"enterpriseInstallations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"login\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"organizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"resourcePath\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\""
            + "," + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseUserAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl(GitHubEnterpriseUserAccountAvatarUrlFilterBuilder.builder()
                .size(1)
                .build()));
        values.add(selector.createdAt());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.enterpriseInstallations(
                Paging.first(1),
                GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseServerInstallationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseServerInstallationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .role(GitHubEnterpriseUserAccountMembershipRole.MEMBER)
                        .build(),
                GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.id());
        values.add(selector.login());
        values.add(selector.name());
        values.add(selector.organizations(
                Paging.first(1),
                GitHubEnterpriseUserAccountOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .role(GitHubEnterpriseUserAccountMembershipRole.MEMBER)
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.resourcePath());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseUserAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.enterpriseInstallations(
                Paging.first(1), GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.organizations(Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseUserAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseUserAccountSelectorImpl::new,
                GitHubEnterpriseUserAccountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseUserAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseUserAccountSelectorImpl::new,
                GitHubEnterpriseUserAccountSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
