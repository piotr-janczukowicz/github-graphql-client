package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubOrganizationInvitationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"email\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"invitationSource\":\"ENTERPRISE_ORGANIZATION_CREATION\"" + ","
            + "\"invitationType\":\"EMAIL\"" + "," + "\"invitee\":{\"anyPinnableItems\": true}" + ","
            + "\"inviter\":{\"anyPinnableItems\": true}" + "," + "\"inviterActor\":{\"anyPinnableItems\": true}" + ","
            + "\"organization\":{\"anyPinnableItems\": true}" + "," + "\"role\":\"ADMIN\"" + "}";

    private static List<Object> readWithArguments(final GitHubOrganizationInvitationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.email());
        values.add(selector.id());
        values.add(selector.invitationSource());
        values.add(selector.invitationType());
        values.add(selector.invitee(GitHubUserSelector::anyPinnableItems));
        values.add(selector.inviter(GitHubUserSelector::anyPinnableItems));
        values.add(selector.inviterActor(GitHubUserSelector::anyPinnableItems));
        values.add(selector.organization(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.role());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationInvitationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationInvitationSelectorImpl::new,
                GitHubOrganizationInvitationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        GitHubOrganizationInvitationSource.ENTERPRISE_ORGANIZATION_CREATION,
                        GitHubOrganizationInvitationType.EMAIL,
                        true,
                        true,
                        true,
                        true,
                        GitHubOrganizationInvitationRole.ADMIN);
    }
}
