package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseBillingInfoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubEnterpriseBillingInfoSelectorImpl implements GitHubEnterpriseBillingInfoSelector {

    private final Cursor cursor;

    GitHubEnterpriseBillingInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int allLicensableUsersCount() {
        return cursor.requiredScalar("allLicensableUsersCount", LeafType.INT);
    }

    @Deprecated
    @Override
    public int assetPacks() {
        return cursor.requiredScalar("assetPacks", LeafType.INT);
    }

    @Deprecated
    @Override
    public double bandwidthQuota() {
        return cursor.requiredScalar("bandwidthQuota", LeafType.FLOAT);
    }

    @Deprecated
    @Override
    public double bandwidthUsage() {
        return cursor.requiredScalar("bandwidthUsage", LeafType.FLOAT);
    }

    @Deprecated
    @Override
    public int bandwidthUsagePercentage() {
        return cursor.requiredScalar("bandwidthUsagePercentage", LeafType.INT);
    }

    @Override
    public double storageQuota() {
        return cursor.requiredScalar("storageQuota", LeafType.FLOAT);
    }

    @Override
    public double storageUsage() {
        return cursor.requiredScalar("storageUsage", LeafType.FLOAT);
    }

    @Override
    public int storageUsagePercentage() {
        return cursor.requiredScalar("storageUsagePercentage", LeafType.INT);
    }

    @Override
    public int totalAvailableLicenses() {
        return cursor.requiredScalar("totalAvailableLicenses", LeafType.INT);
    }

    @Override
    public int totalLicenses() {
        return cursor.requiredScalar("totalLicenses", LeafType.INT);
    }
}
