package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppLogoUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAppSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientId\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"databaseId\":1" + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"ipAllowListEntries\":{\"nodes\": [{\"allowListValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"logoBackgroundColor\":\"x\"" + "," + "\"logoUrl\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"slug\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubAppSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientId());
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.ipAllowListEntries(
                Paging.first(1),
                GitHubAppIpAllowListEntriesFilterBuilder.builder()
                        .orderBy(GitHubIpAllowListEntryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                                .build())
                        .build(),
                GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.logoBackgroundColor());
        values.add(
                selector.logoUrl(GitHubAppLogoUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.name());
        values.add(selector.slug());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubAppSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ipAllowListEntries(Paging.first(1), GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.logoUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAppSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubAppSelectorImpl::new, GitHubAppSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubAppSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubAppSelectorImpl::new, GitHubAppSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null), "x");
    }
}
