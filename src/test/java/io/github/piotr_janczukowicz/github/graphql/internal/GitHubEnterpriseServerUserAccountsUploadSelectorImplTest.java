package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSyncState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseServerUserAccountsUploadSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + ","
                    + "\"enterpriseServerInstallation\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"syncState\":\"FAILURE\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseServerUserAccountsUploadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.enterpriseServerInstallation(GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.syncState());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseServerUserAccountsUploadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseServerUserAccountsUploadSelectorImpl::new,
                GitHubEnterpriseServerUserAccountsUploadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        GitHubEnterpriseServerUserAccountsUploadSyncState.FAILURE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
