package io.github.piotr_janczukowicz.github.graphql;

import io.github.piotr_janczukowicz.github.client.exception.GitHubRateLimitException;
import io.github.piotr_janczukowicz.github.client.ratelimit.GitHubRateLimitSnapshot;
import io.github.piotr_janczukowicz.graphql.GraphQLError;
import java.io.Serial;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

/**
 * GitHub answered a GraphQL request with a rate limit and the client did not wait it out. GitHub reports a GraphQL rate
 * limit as a 200 response: a primary limit as an error of the type {@code RATE_LIMITED} together with
 * {@code X-RateLimit-Remaining: 0}, a secondary limit as an error whose message names it. The {@link #errors() errors}
 * are those of the response. The message is the message of the first error, followed by the number of the others, and
 * then the kind of the limit, the resource and the retry time in brackets, like the message of
 * {@link GitHubRateLimitException}.
 *
 * <p>A request that the client held back because an earlier response set a limit that is still in force is not sent and
 * fails with {@link GitHubRateLimitException} instead, which gives {@code retryAt()}, {@code kind()},
 * {@code limitName()} and {@code rateLimit()} like this class does. A caller that catches both types handles every
 * GraphQL rate limit.
 */
public final class GitHubGraphQLRateLimitException extends GitHubGraphQLException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final @Nullable GitHubRateLimitSnapshot rateLimit;

    private final @Nullable Instant retryAt;

    private final @Nullable String limitName;

    private final GitHubRateLimitException.Kind kind;

    GitHubGraphQLRateLimitException(
            final List<GraphQLError> errors,
            final String description,
            final @Nullable GitHubRateLimitSnapshot rateLimit,
            final @Nullable Instant retryAt,
            final @Nullable String limitName,
            final GitHubRateLimitException.Kind kind) {
        super(message(errors, description), errors);
        this.rateLimit = rateLimit;
        this.retryAt = retryAt;
        this.limitName = limitName;
        this.kind = kind;
    }

    /**
     * The quota that the {@code X-RateLimit-*} headers of the response describe.
     *
     * @return the quota, or empty if the response lacks a usable {@code X-RateLimit-Limit},
     *     {@code X-RateLimit-Remaining} or {@code X-RateLimit-Reset}
     */
    public Optional<GitHubRateLimitSnapshot> rateLimit() {
        return Optional.ofNullable(rateLimit);
    }

    /**
     * Earliest instant, on the local clock, at which GitHub's documentation allows the next request: the later of the
     * reset and {@code Retry-After} for a primary limit, and {@code Retry-After}, else the reset when
     * {@code X-RateLimit-Remaining} is {@code 0}, else a minute for a secondary one.
     *
     * @return the instant; always present for this type (an {@code Optional} to match {@link GitHubRateLimitException})
     */
    public Optional<Instant> retryAt() {
        return Optional.ofNullable(retryAt);
    }

    /**
     * Whether the limit is a primary (quota exhausted) or a secondary one.
     *
     * @return the kind
     */
    public GitHubRateLimitException.Kind kind() {
        return kind;
    }

    /**
     * The rate-limit resource ({@code X-RateLimit-Resource}) that was exhausted, which is {@code graphql} for a limit
     * of the GraphQL quota.
     *
     * @return the resource, or empty when the response does not name it
     */
    public Optional<String> limitName() {
        return Optional.ofNullable(limitName);
    }

    private static String message(final List<GraphQLError> errors, final String description) {
        final String first = errors.getFirst().message();
        final String summary = errors.size() == 1 ? first : first + " (and " + (errors.size() - 1) + " more)";
        return summary + " [" + description + "]";
    }
}
