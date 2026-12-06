package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubEnterpriseBillingInfoSelector {

    int allLicensableUsersCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int assetPacks();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    double bandwidthQuota();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    double bandwidthUsage();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int bandwidthUsagePercentage();

    double storageQuota();

    double storageUsage();

    int storageUsagePercentage();

    int totalAvailableLicenses();

    int totalLicenses();
}
