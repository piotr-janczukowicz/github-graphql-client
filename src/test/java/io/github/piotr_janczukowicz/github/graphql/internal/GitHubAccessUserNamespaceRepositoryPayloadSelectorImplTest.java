package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAccessUserNamespaceRepositoryPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitHubAccessUserNamespaceRepositoryPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.expiresAt());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAccessUserNamespaceRepositoryPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAccessUserNamespaceRepositoryPayloadSelectorImpl::new,
                GitHubAccessUserNamespaceRepositoryPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), true);
    }
}
