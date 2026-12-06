package io.github.piotr_janczukowicz.github.graphql;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.GitHubHeaders;
import io.github.piotr_janczukowicz.github.client.exception.GitHubRateLimitException;
import io.github.piotr_janczukowicz.graphql.GraphQLError;
import io.github.piotr_janczukowicz.http.HttpHeaderNames;
import io.github.piotr_janczukowicz.http.HttpResponse;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.DateTimeUtils;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGraphQLExceptionTest {

    private static final GraphQLError RATE_LIMITED =
            new GraphQLError("API rate limit exceeded", List.of(), "RATE_LIMITED", Map.of());
    private static final GraphQLError SECONDARY =
            new GraphQLError("You have exceeded a secondary rate limit.", List.of(), null, Map.of());
    private static final GraphQLError NOT_FOUND = new GraphQLError("not found", List.of(), "NOT_FOUND", Map.of());

    private static final String RATE_LIMITED_BODY =
            "{\"data\":null,\"errors\":[{\"type\":\"RATE_LIMITED\",\"message\":\"API rate limit exceeded\"}]}";
    private static final String SECONDARY_BODY =
            "{\"data\":null,\"errors\":[{\"message\":\"You have exceeded a secondary rate limit.\"}]}";
    private static final String NOT_FOUND_BODY =
            "{\"data\":null,\"errors\":[{\"type\":\"NOT_FOUND\",\"message\":\"not found\"}]}";

    private static HttpResponse answer(
            final Instant now, final String body, final String remaining, final String... more) {
        final String[] headers = new String[more.length + 12];
        final String[] base = {
            HttpHeaderNames.DATE,
            DateTimeUtils.toRfc1123(now),
            GitHubHeaders.RATE_LIMIT_LIMIT,
            "5000",
            GitHubHeaders.RATE_LIMIT_REMAINING,
            remaining,
            GitHubHeaders.RATE_LIMIT_USED,
            "5000",
            GitHubHeaders.RATE_LIMIT_RESET,
            String.valueOf(now.plus(Duration.ofHours(1)).getEpochSecond()),
            GitHubHeaders.RATE_LIMIT_RESOURCE,
            "graphql"
        };
        System.arraycopy(base, 0, headers, 0, base.length);
        System.arraycopy(more, 0, headers, base.length, more.length);
        return response(200, body, headers);
    }

    @Test
    void of_shouldCarryThePrimaryLimit_whenTheErrorIsRateLimitedAndTheQuotaIsSpent() {
        final Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);

        final GitHubGraphQLException thrown =
                GitHubGraphQLException.of(List.of(RATE_LIMITED), answer(now, RATE_LIMITED_BODY, "0"));

        assertThat(thrown)
                .isInstanceOfSatisfying(
                        GitHubGraphQLRateLimitException.class,
                        limit -> assertSoftly(softly -> {
                            softly.assertThat(limit.kind()).isEqualTo(GitHubRateLimitException.Kind.PRIMARY);
                            softly.assertThat(limit.limitName()).contains("graphql");
                            softly.assertThat(limit.rateLimit()).hasValueSatisfying(snapshot -> {
                                softly.assertThat(snapshot.limit()).isEqualTo(5000);
                                softly.assertThat(snapshot.remaining()).isZero();
                            });
                            softly.assertThat(limit.retryAt())
                                    .hasValueSatisfying(at -> softly.assertThat(at)
                                            .isBetween(
                                                    now.plus(Duration.ofMinutes(59)),
                                                    now.plus(Duration.ofMinutes(61))));
                            softly.assertThat(limit.errors()).containsExactly(RATE_LIMITED);
                        }));
    }

    @Test
    void of_shouldCarryTheSecondaryLimit_whenAnErrorNamesIt() {
        final Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);

        final GitHubGraphQLException thrown = GitHubGraphQLException.of(
                List.of(SECONDARY), answer(now, SECONDARY_BODY, "4000", HttpHeaderNames.RETRY_AFTER, "30"));

        assertThat(thrown)
                .isInstanceOfSatisfying(
                        GitHubGraphQLRateLimitException.class,
                        limit -> assertSoftly(softly -> {
                            softly.assertThat(limit.kind()).isEqualTo(GitHubRateLimitException.Kind.SECONDARY);
                            softly.assertThat(limit.limitName()).contains("graphql");
                            softly.assertThat(limit.retryAt())
                                    .hasValueSatisfying(at -> softly.assertThat(at)
                                            .isBetween(
                                                    now.plus(Duration.ofSeconds(25)),
                                                    now.plus(Duration.ofSeconds(40))));
                            softly.assertThat(limit.errors()).containsExactly(SECONDARY);
                        }));
    }

    @Test
    void of_shouldBeAPlainException_whenTheErrorIsRateLimitedButQuotaIsLeft() {
        final GitHubGraphQLException thrown =
                GitHubGraphQLException.of(List.of(RATE_LIMITED), answer(Instant.now(), RATE_LIMITED_BODY, "12"));

        assertThat(thrown).isExactlyInstanceOf(GitHubGraphQLException.class);
    }

    @Test
    void of_shouldBeAPlainException_whenTheErrorIsNotARateLimit() {
        final GitHubGraphQLException thrown =
                GitHubGraphQLException.of(List.of(NOT_FOUND), answer(Instant.now(), NOT_FOUND_BODY, "0"));

        assertSoftly(softly -> {
            softly.assertThat(thrown).isExactlyInstanceOf(GitHubGraphQLException.class);
            softly.assertThat(thrown.errors()).containsExactly(NOT_FOUND);
        });
    }

    @Test
    void of_shouldHaveNoQuota_whenTheLimitedResponseLacksTheQuotaHeaders() {
        final HttpResponse bare = response(200, SECONDARY_BODY, HttpHeaderNames.RETRY_AFTER, "30");

        final GitHubGraphQLException thrown = GitHubGraphQLException.of(List.of(SECONDARY), bare);

        assertThat(thrown)
                .isInstanceOfSatisfying(
                        GitHubGraphQLRateLimitException.class,
                        limit -> assertSoftly(softly -> {
                            softly.assertThat(limit.rateLimit()).isEmpty();
                            softly.assertThat(limit.limitName()).isEmpty();
                            softly.assertThat(limit.retryAt()).isPresent();
                        }));
    }

    @Test
    void of_shouldDescribeTheKindTheResourceAndTheRetryTime_whenTheLimitIsPrimary() {
        final Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);

        final GitHubGraphQLException thrown =
                GitHubGraphQLException.of(List.of(RATE_LIMITED), answer(now, RATE_LIMITED_BODY, "0"));

        assertThat(thrown.getMessage())
                .startsWith("API rate limit exceeded [primary rate limit; resource graphql; retry at ")
                .endsWith(" s]");
    }

    @Test
    void of_shouldNameTheOtherErrorsAndTheSecondaryKind_whenSeveralErrorsComeWithASecondaryLimit() {
        final Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);

        final GitHubGraphQLException thrown = GitHubGraphQLException.of(
                List.of(SECONDARY, NOT_FOUND), answer(now, SECONDARY_BODY, "4000", HttpHeaderNames.RETRY_AFTER, "30"));

        assertThat(thrown.getMessage())
                .startsWith(
                        "You have exceeded a secondary rate limit. (and 1 more) [secondary rate limit; resource graphql;");
    }
}
