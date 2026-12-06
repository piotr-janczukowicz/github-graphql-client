package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsHovercardContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"message\":\"x\"" + "," + "\"octicon\":\"x\"" + ","
            + "\"relevantOrganizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"totalOrganizationCount\":1" + "}";

    private static List<Object> readWithArguments(final GitHubOrganizationsHovercardContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.message());
        values.add(selector.octicon());
        values.add(selector.relevantOrganizations(
                Paging.first(1),
                GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.totalOrganizationCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubOrganizationsHovercardContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.relevantOrganizations(Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationsHovercardContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationsHovercardContextSelectorImpl::new,
                GitHubOrganizationsHovercardContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", new Connection<>(List.of(true), false, null), 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubOrganizationsHovercardContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationsHovercardContextSelectorImpl::new,
                GitHubOrganizationsHovercardContextSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
