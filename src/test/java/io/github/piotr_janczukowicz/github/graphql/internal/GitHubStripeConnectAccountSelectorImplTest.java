package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStripeConnectAccountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accountId\":\"x\"" + "," + "\"billingCountryOrRegion\":\"x\"" + ","
            + "\"countryOrRegion\":\"x\"" + "," + "\"isActive\":true" + ","
            + "\"sponsorsListing\":{\"billingCountryOrRegion\": \"x\"}" + "," + "\"stripeDashboardUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubStripeConnectAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accountId());
        values.add(selector.billingCountryOrRegion());
        values.add(selector.countryOrRegion());
        values.add(selector.isActive());
        values.add(selector.sponsorsListing(GitHubSponsorsListingSelector::billingCountryOrRegion));
        values.add(selector.stripeDashboardUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStripeConnectAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubStripeConnectAccountSelectorImpl::new,
                GitHubStripeConnectAccountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", true, "x", "x");
    }
}
