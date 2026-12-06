package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateAttributionInvitationPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"owner\":{\"anyPinnableItems\": true}" + ","
                    + "\"source\":{\"__typename\": \"Mannequin\", \"avatarUrl\": \"x\"}" + ","
                    + "\"target\":{\"__typename\": \"Mannequin\", \"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubCreateAttributionInvitationPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.owner(GitHubOrganizationSelector::anyPinnableItems));
        values.add(
                selector.source(child -> child.on(GitHubMannequinSelector.class, GitHubMannequinSelector::avatarUrl)));
        values.add(
                selector.target(child -> child.on(GitHubMannequinSelector.class, GitHubMannequinSelector::avatarUrl)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreateAttributionInvitationPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreateAttributionInvitationPayloadSelectorImpl::new,
                GitHubCreateAttributionInvitationPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x");
    }
}
