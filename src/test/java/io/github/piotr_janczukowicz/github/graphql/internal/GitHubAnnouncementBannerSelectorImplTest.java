package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAnnouncementBannerSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"isUserDismissible\":true" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubAnnouncementBannerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.expiresAt());
        values.add(selector.isUserDismissible());
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAnnouncementBannerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAnnouncementBannerSelectorImpl::new,
                GitHubAnnouncementBannerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), Instant.parse("2024-05-01T10:15:30Z"), true, "x");
    }
}
