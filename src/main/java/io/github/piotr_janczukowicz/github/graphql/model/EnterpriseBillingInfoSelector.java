package io.github.piotr_janczukowicz.github.graphql.model;

public interface EnterpriseBillingInfoSelector {

    int allLicensableUsersCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int assetPacks();

    double bandwidthQuota();

    double bandwidthUsage();

    int bandwidthUsagePercentage();

    double storageQuota();

    double storageUsage();

    int storageUsagePercentage();

    int totalAvailableLicenses();

    int totalLicenses();
}
