package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationIdentityProviderSelectorImplTest {

    private static final String RESPONSE = "{" + "\"digestMethod\":\"x\"" + ","
            + "\"externalIdentities\":{\"nodes\": [{\"guid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"idpCertificate\":\"x\"" + "," + "\"issuer\":\"x\"" + ","
            + "\"organization\":{\"anyPinnableItems\": true}" + "," + "\"signatureMethod\":\"x\"" + ","
            + "\"ssoUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubOrganizationIdentityProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.digestMethod());
        values.add(selector.externalIdentities(
                Paging.first(1),
                GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder()
                        .login("x")
                        .membersOnly(true)
                        .userName("x")
                        .build(),
                GitHubExternalIdentitySelector::guid));
        values.add(selector.id());
        values.add(selector.idpCertificate());
        values.add(selector.issuer());
        values.add(selector.organization(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.signatureMethod());
        values.add(selector.ssoUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubOrganizationIdentityProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalIdentities(Paging.first(1), GitHubExternalIdentitySelector::guid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationIdentityProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationIdentityProviderSelectorImpl::new,
                GitHubOrganizationIdentityProviderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", new Connection<>(List.of("x"), false, null), "x", "x", "x", true, "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubOrganizationIdentityProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationIdentityProviderSelectorImpl::new,
                GitHubOrganizationIdentityProviderSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
