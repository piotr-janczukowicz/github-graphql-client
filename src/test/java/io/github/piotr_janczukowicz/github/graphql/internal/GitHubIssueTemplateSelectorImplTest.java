package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueTemplateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"about\":\"x\"" + ","
            + "\"assignees\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"body\":\"x\"" + "," + "\"filename\":\"x\"" + ","
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"type\":{\"color\": \"BLUE\"}" + "}";

    private static List<Object> readWithArguments(final GitHubIssueTemplateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.about());
        values.add(selector.assignees(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.body());
        values.add(selector.filename());
        values.add(selector.labels(
                Paging.first(1),
                GitHubIssueTemplateLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.name());
        values.add(selector.title());
        values.add(selector.type(GitHubIssueTypeSelector::color));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubIssueTemplateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueTemplateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubIssueTemplateSelectorImpl::new, GitHubIssueTemplateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        GitHubIssueTypeColor.BLUE);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubIssueTemplateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueTemplateSelectorImpl::new,
                GitHubIssueTemplateSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
