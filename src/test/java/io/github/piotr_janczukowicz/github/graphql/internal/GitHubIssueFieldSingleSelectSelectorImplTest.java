package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDataType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldVisibility;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldSingleSelectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dataType\":\"DATE\"" + "," + "\"description\":\"x\"" + "," + "\"fullDatabaseId\":\"1\"" + ","
            + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"options\":[{\"color\": \"BLUE\"}]" + ","
            + "\"visibility\":\"ALL\"" + "}";

    private static List<Object> readWithArguments(final GitHubIssueFieldSingleSelectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.dataType());
        values.add(selector.description());
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.options(GitHubIssueFieldSingleSelectOptionSelector::color));
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueFieldSingleSelectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueFieldSingleSelectSelectorImpl::new,
                GitHubIssueFieldSingleSelectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubIssueFieldDataType.DATE,
                        "x",
                        BigInteger.ONE,
                        "x",
                        "x",
                        List.of(GitHubIssueFieldSingleSelectOptionColor.BLUE),
                        GitHubIssueFieldVisibility.ALL);
    }
}
