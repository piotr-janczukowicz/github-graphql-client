package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphDependencySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependencyGraphManifestSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blobPath\":\"x\"" + ","
            + "\"dependencies\":{\"nodes\": [{\"hasDependencies\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"dependenciesCount\":1" + "," + "\"exceedsMaxSize\":true" + "," + "\"filename\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"parseable\":true" + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubDependencyGraphManifestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blobPath());
        values.add(selector.dependencies(Paging.first(1), GitHubDependencyGraphDependencySelector::hasDependencies));
        values.add(selector.dependenciesCount());
        values.add(selector.exceedsMaxSize());
        values.add(selector.filename());
        values.add(selector.id());
        values.add(selector.parseable());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDependencyGraphManifestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDependencyGraphManifestSelectorImpl::new,
                GitHubDependencyGraphManifestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", new Connection<>(List.of(true), false, null), 1, true, "x", "x", true, true);
    }
}
