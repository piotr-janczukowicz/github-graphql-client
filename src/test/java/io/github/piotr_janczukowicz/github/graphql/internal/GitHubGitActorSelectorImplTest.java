package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGitActorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"date\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"email\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubGitActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl(
                GitHubGitActorAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.date());
        values.add(selector.email());
        values.add(selector.name());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubGitActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubGitActorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGitActorSelectorImpl::new, GitHubGitActorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", OffsetDateTime.parse("2024-05-01T10:15:30Z"), "x", "x", true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubGitActorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGitActorSelectorImpl::new, GitHubGitActorSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
