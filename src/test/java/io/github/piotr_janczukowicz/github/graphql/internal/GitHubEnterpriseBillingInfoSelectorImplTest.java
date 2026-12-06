package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubEnterpriseBillingInfoSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allLicensableUsersCount\":1" + "," + "\"assetPacks\":1" + ","
            + "\"bandwidthQuota\":1.5" + "," + "\"bandwidthUsage\":1.5" + "," + "\"bandwidthUsagePercentage\":1" + ","
            + "\"storageQuota\":1.5" + "," + "\"storageUsage\":1.5" + "," + "\"storageUsagePercentage\":1" + ","
            + "\"totalAvailableLicenses\":1" + "," + "\"totalLicenses\":1" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseBillingInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allLicensableUsersCount());
        values.add(selector.assetPacks());
        values.add(selector.bandwidthQuota());
        values.add(selector.bandwidthUsage());
        values.add(selector.bandwidthUsagePercentage());
        values.add(selector.storageQuota());
        values.add(selector.storageUsage());
        values.add(selector.storageUsagePercentage());
        values.add(selector.totalAvailableLicenses());
        values.add(selector.totalLicenses());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseBillingInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseBillingInfoSelectorImpl::new,
                GitHubEnterpriseBillingInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1.5, 1.5, 1, 1.5, 1.5, 1, 1, 1);
    }
}
