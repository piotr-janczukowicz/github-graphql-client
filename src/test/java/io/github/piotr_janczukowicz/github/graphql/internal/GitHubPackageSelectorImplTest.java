package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageStatisticsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPackageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"latestVersion\":{\"id\": \"x\"}" + "," + "\"name\":\"x\"" + ","
                    + "\"packageType\":\"DEBIAN\"" + "," + "\"repository\":{\"allowUpdateBranch\": true}" + ","
                    + "\"statistics\":{\"downloadsTotalCount\": 1}" + "," + "\"version\":{\"id\": \"x\"}" + ","
                    + "\"versions\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitHubPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.latestVersion(GitHubPackageVersionSelector::id));
        values.add(selector.name());
        values.add(selector.packageType());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.statistics(GitHubPackageStatisticsSelector::downloadsTotalCount));
        values.add(selector.version("x", GitHubPackageVersionSelector::id));
        values.add(selector.versions(
                Paging.first(1),
                GitHubPackageVersionsFilterBuilder.builder()
                        .orderBy(GitHubPackageVersionOrderBuilder.builder().build())
                        .build(),
                GitHubPackageVersionSelector::id));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitHubPackageVersionSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubPackageSelectorImpl::new, GitHubPackageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        GitHubPackageType.DEBIAN,
                        true,
                        1,
                        "x",
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubPackageSelectorImpl::new, GitHubPackageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
