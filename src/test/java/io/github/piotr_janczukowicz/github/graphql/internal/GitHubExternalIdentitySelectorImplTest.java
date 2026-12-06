package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySamlAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentityScimAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalIdentitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"guid\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"organizationInvitation\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"samlIdentity\":{\"familyName\": \"x\"}" + "," + "\"scimIdentity\":{\"familyName\": \"x\"}" + ","
            + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubExternalIdentitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.guid());
        values.add(selector.id());
        values.add(selector.organizationInvitation(GitHubOrganizationInvitationSelector::createdAt));
        values.add(selector.samlIdentity(GitHubExternalIdentitySamlAttributesSelector::familyName));
        values.add(selector.scimIdentity(GitHubExternalIdentityScimAttributesSelector::familyName));
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubExternalIdentitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubExternalIdentitySelectorImpl::new,
                GitHubExternalIdentitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", Instant.parse("2024-05-01T10:15:30Z"), "x", "x", true);
    }
}
