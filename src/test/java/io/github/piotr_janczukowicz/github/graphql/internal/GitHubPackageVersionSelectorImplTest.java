package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionFilesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionStatisticsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPackageVersionSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"files\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"package\":{\"id\": \"x\"}" + "," + "\"platform\":\"x\"" + ","
            + "\"preRelease\":true" + "," + "\"readme\":\"x\"" + ","
            + "\"release\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"statistics\":{\"downloadsTotalCount\": 1}" + "," + "\"summary\":\"x\"" + "," + "\"version\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitHubPackageVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.files(
                Paging.first(1),
                GitHubPackageVersionFilesFilterBuilder.builder()
                        .orderBy(GitHubPackageFileOrderBuilder.builder().build())
                        .build(),
                GitHubPackageFileSelector::id));
        values.add(selector.id());
        values.add(selector.packageValue(GitHubPackageSelector::id));
        values.add(selector.platform());
        values.add(selector.preRelease());
        values.add(selector.readme());
        values.add(selector.release(GitHubReleaseSelector::createdAt));
        values.add(selector.statistics(GitHubPackageVersionStatisticsSelector::downloadsTotalCount));
        values.add(selector.summary());
        values.add(selector.version());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPackageVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.files(Paging.first(1), GitHubPackageFileSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPackageVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPackageVersionSelectorImpl::new,
                GitHubPackageVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPackageVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPackageVersionSelectorImpl::new,
                GitHubPackageVersionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
