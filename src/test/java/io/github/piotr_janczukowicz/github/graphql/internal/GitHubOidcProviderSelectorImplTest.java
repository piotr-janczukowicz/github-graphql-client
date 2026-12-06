package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOidcProviderSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
            + "\"externalIdentities\":{\"nodes\": [{\"guid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"providerType\":\"AAD\"" + "," + "\"tenantId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubOidcProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.externalIdentities(
                Paging.first(1),
                GitHubOidcProviderExternalIdentitiesFilterBuilder.builder()
                        .login("x")
                        .membersOnly(true)
                        .userName("x")
                        .build(),
                GitHubExternalIdentitySelector::guid));
        values.add(selector.id());
        values.add(selector.providerType());
        values.add(selector.tenantId());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubOidcProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalIdentities(Paging.first(1), GitHubExternalIdentitySelector::guid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOidcProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubOidcProviderSelectorImpl::new, GitHubOidcProviderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", new Connection<>(List.of("x"), false, null), "x", GitHubOidcProviderType.AAD, "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubOidcProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOidcProviderSelectorImpl::new,
                GitHubOidcProviderSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
