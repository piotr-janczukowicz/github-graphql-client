package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorsTierAdminInfoSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"isDraft\":true" + "," + "\"isPublished\":true" + "," + "\"isRetired\":true" + ","
                    + "\"sponsorships\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitHubSponsorsTierAdminInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isDraft());
        values.add(selector.isPublished());
        values.add(selector.isRetired());
        values.add(selector.sponsorships(
                Paging.first(1),
                GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder.builder()
                        .includePrivate(true)
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubSponsorsTierAdminInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.sponsorships(Paging.first(1), GitHubSponsorshipSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorsTierAdminInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorsTierAdminInfoSelectorImpl::new,
                GitHubSponsorsTierAdminInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubSponsorsTierAdminInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorsTierAdminInfoSelectorImpl::new,
                GitHubSponsorsTierAdminInfoSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
