package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseServerInstallationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"customerName\":\"x\"" + "," + "\"hostName\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"isConnected\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userAccounts\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"userAccountsUploads\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseServerInstallationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.customerName());
        values.add(selector.hostName());
        values.add(selector.id());
        values.add(selector.isConnected());
        values.add(selector.updatedAt());
        values.add(selector.userAccounts(
                Paging.first(1),
                GitHubEnterpriseServerInstallationUserAccountsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseServerUserAccountOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseServerUserAccountOrderField.LOGIN)
                                .build())
                        .build(),
                GitHubEnterpriseServerUserAccountSelector::createdAt));
        values.add(selector.userAccountsUploads(
                Paging.first(1),
                GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseServerUserAccountsUploadOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseServerUserAccountsUploadOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubEnterpriseServerUserAccountsUploadSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseServerInstallationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.userAccounts(Paging.first(1), GitHubEnterpriseServerUserAccountSelector::createdAt));
        values.add(selector.userAccountsUploads(
                Paging.first(1), GitHubEnterpriseServerUserAccountsUploadSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseServerInstallationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseServerInstallationSelectorImpl::new,
                GitHubEnterpriseServerInstallationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseServerInstallationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseServerInstallationSelectorImpl::new,
                GitHubEnterpriseServerInstallationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
