package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryInvitationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"email\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"invitee\":{\"anyPinnableItems\": true}" + "," + "\"inviter\":{\"anyPinnableItems\": true}" + ","
            + "\"permalink\":\"x\"" + "," + "\"permission\":\"ADMIN\"" + ","
            + "\"repository\":{\"archivedAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryInvitationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.email());
        values.add(selector.id());
        values.add(selector.invitee(GitHubUserSelector::anyPinnableItems));
        values.add(selector.inviter(GitHubUserSelector::anyPinnableItems));
        values.add(selector.permalink());
        values.add(selector.permission());
        values.add(selector.repository(GitHubRepositoryInfoSelector::archivedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryInvitationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryInvitationSelectorImpl::new,
                GitHubRepositoryInvitationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        GitHubRepositoryPermission.ADMIN,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
