package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailsFilterBuilder;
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
class GitHubEnterpriseServerUserAccountSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"emails\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"enterpriseServerInstallation\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"id\":\"x\""
            + "," + "\"isSiteAdmin\":true" + "," + "\"login\":\"x\"" + "," + "\"profileName\":\"x\"" + ","
            + "\"remoteCreatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"remoteUserId\":1" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseServerUserAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.emails(
                Paging.first(1),
                GitHubEnterpriseServerUserAccountEmailsFilterBuilder.builder()
                        .orderBy(GitHubEnterpriseServerUserAccountEmailOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseServerUserAccountEmailOrderField.EMAIL)
                                .build())
                        .build(),
                GitHubEnterpriseServerUserAccountEmailSelector::createdAt));
        values.add(selector.enterpriseServerInstallation(GitHubEnterpriseServerInstallationSelector::createdAt));
        values.add(selector.id());
        values.add(selector.isSiteAdmin());
        values.add(selector.login());
        values.add(selector.profileName());
        values.add(selector.remoteCreatedAt());
        values.add(selector.remoteUserId());
        values.add(selector.updatedAt());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubEnterpriseServerUserAccountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.emails(Paging.first(1), GitHubEnterpriseServerUserAccountEmailSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseServerUserAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseServerUserAccountSelectorImpl::new,
                GitHubEnterpriseServerUserAccountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubEnterpriseServerUserAccountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseServerUserAccountSelectorImpl::new,
                GitHubEnterpriseServerUserAccountSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
