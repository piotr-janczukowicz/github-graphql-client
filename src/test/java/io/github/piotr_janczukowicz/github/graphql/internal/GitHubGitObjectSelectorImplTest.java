package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlobSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGitObjectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"abbreviatedOid\":\"x\"" + "," + "\"commitResourcePath\":\"x\"" + ","
            + "\"commitUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"oid\":\"x\"" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"__typename\":\"Blob\"" + "}";

    private static List<Object> readWithArguments(final GitHubGitObjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abbreviatedOid());
        values.add(selector.commitResourcePath());
        values.add(selector.commitUrl());
        values.add(selector.id());
        values.add(selector.oid());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.on(GitHubBlobSelector.class, GitHubBlobSelector::abbreviatedOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubGitObjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGitObjectSelectorImpl::new, GitHubGitObjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", true, "x");
    }
}
