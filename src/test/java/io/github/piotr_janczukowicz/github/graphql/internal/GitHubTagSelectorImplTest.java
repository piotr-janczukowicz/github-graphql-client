package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTagSelectorImplTest {

    private static final String RESPONSE = "{" + "\"abbreviatedOid\":\"x\"" + "," + "\"commitResourcePath\":\"x\"" + ","
            + "\"commitUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"oid\":\"x\"" + "," + "\"repository\":{\"allowUpdateBranch\": true}" + ","
            + "\"tagger\":{\"avatarUrl\": \"x\"}" + "," + "\"target\":{\"abbreviatedOid\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubTagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abbreviatedOid());
        values.add(selector.commitResourcePath());
        values.add(selector.commitUrl());
        values.add(selector.id());
        values.add(selector.message());
        values.add(selector.name());
        values.add(selector.oid());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.tagger(GitHubGitActorSelector::avatarUrl));
        values.add(selector.target(GitHubGitObjectSelector::abbreviatedOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubTagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubTagSelectorImpl::new, GitHubTagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", true, "x", "x");
    }
}
