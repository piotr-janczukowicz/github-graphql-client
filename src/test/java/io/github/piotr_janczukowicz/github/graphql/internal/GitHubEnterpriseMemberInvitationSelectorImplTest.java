package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseMemberInvitationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"email\":\"x\""
            + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"invitee\":{\"anyPinnableItems\": true}" + "," + "\"inviter\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseMemberInvitationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.email());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.id());
        values.add(selector.invitee(GitHubUserSelector::anyPinnableItems));
        values.add(selector.inviter(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseMemberInvitationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseMemberInvitationSelectorImpl::new,
                GitHubEnterpriseMemberInvitationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x", true, true);
    }
}
