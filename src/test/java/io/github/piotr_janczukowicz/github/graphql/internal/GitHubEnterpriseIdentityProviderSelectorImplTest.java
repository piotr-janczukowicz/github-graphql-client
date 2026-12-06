package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlSignatureAlgorithm;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseIdentityProviderSelectorImplTest {

    private static final String RESPONSE = "{" + "\"digestMethod\":\"SHA1\"" + ","
            + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
            + "\"externalIdentities\":{\"nodes\": [{\"guid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"idpCertificate\":\"x\"" + "," + "\"issuer\":\"x\"" + ","
            + "\"recoveryCodes\":[\"x\"]" + "," + "\"signatureMethod\":\"RSA_SHA1\"" + "," + "\"ssoUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseIdentityProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.digestMethod());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.externalIdentities(
                Paging.first(1),
                GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder()
                        .login("x")
                        .membersOnly(true)
                        .userName("x")
                        .build(),
                GitHubExternalIdentitySelector::guid));
        values.add(selector.id());
        values.add(selector.idpCertificate());
        values.add(selector.issuer());
        values.add(selector.recoveryCodes());
        values.add(selector.signatureMethod());
        values.add(selector.ssoUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseIdentityProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalIdentities(Paging.first(1), GitHubExternalIdentitySelector::guid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseIdentityProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseIdentityProviderSelectorImpl::new,
                GitHubEnterpriseIdentityProviderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubSamlDigestAlgorithm.SHA1,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        GitHubSamlSignatureAlgorithm.RSA_SHA1,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseIdentityProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseIdentityProviderSelectorImpl::new,
                GitHubEnterpriseIdentityProviderSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
