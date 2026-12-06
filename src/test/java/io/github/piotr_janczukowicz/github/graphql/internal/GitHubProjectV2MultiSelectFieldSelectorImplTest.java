package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionColor;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2MultiSelectFieldSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"dataType\":\"ASSIGNEES\"" + ","
                    + "\"databaseId\":1" + "," + "\"id\":\"x\"" + "," + "\"isIssueField\":true" + ","
                    + "\"issueField\":{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}"
                    + "," + "\"multiSelectOptions\":[{\"color\": \"BLUE\"}]" + "," + "\"name\":\"x\"" + ","
                    + "\"project\":{\"closed\": true}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2MultiSelectFieldSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.dataType());
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.isIssueField());
        values.add(selector.issueField(
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.multiSelectOptions(
                GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder.builder()
                        .names(List.of("x"))
                        .build(),
                GitHubProjectV2MultiSelectFieldOptionSelector::color));
        values.add(selector.name());
        values.add(selector.project(GitHubProjectV2Selector::closed));
        values.add(selector.updatedAt());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubProjectV2MultiSelectFieldSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.multiSelectOptions(GitHubProjectV2MultiSelectFieldOptionSelector::color));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2MultiSelectFieldSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2MultiSelectFieldSelectorImpl::new,
                GitHubProjectV2MultiSelectFieldSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubProjectV2FieldType.ASSIGNEES,
                        1,
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubProjectV2SingleSelectFieldOptionColor.BLUE),
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubProjectV2MultiSelectFieldSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2MultiSelectFieldSelectorImpl::new,
                GitHubProjectV2MultiSelectFieldSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(GitHubProjectV2SingleSelectFieldOptionColor.BLUE));
    }
}
