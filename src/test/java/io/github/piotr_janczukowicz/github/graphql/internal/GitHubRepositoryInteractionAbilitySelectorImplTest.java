package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimit;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionLimitOrigin;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryInteractionAbilitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"limit\":\"COLLABORATORS_ONLY\"" + "," + "\"origin\":\"ORGANIZATION\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryInteractionAbilitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.expiresAt());
        values.add(selector.limit());
        values.add(selector.origin());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryInteractionAbilitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryInteractionAbilitySelectorImpl::new,
                GitHubRepositoryInteractionAbilitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubRepositoryInteractionLimit.COLLABORATORS_ONLY,
                        GitHubRepositoryInteractionLimitOrigin.ORGANIZATION);
    }
}
