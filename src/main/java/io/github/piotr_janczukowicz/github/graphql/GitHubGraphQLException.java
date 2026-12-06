package io.github.piotr_janczukowicz.github.graphql;

import io.github.piotr_janczukowicz.github.client.internal.GitHubRateLimitInfo;
import io.github.piotr_janczukowicz.github.client.internal.GitHubRateLimitReading;
import io.github.piotr_janczukowicz.github.client.ratelimit.GitHubRateLimitSnapshot;
import io.github.piotr_janczukowicz.graphql.GraphQLError;
import io.github.piotr_janczukowicz.graphql.GraphQLException;
import io.github.piotr_janczukowicz.http.HttpResponse;
import java.io.Serial;
import java.time.Clock;
import java.util.List;
import java.util.Optional;

/**
 * GitHub answered a GraphQL request with a non-empty {@code errors} list. The request fails as a whole, even when
 * GitHub also returned partial data.
 *
 * <p>An answer that reports a rate limit that the client did not wait out fails with the subtype
 * {@link GitHubGraphQLRateLimitException}.
 */
public sealed class GitHubGraphQLException extends GraphQLException permits GitHubGraphQLRateLimitException {

    @Serial
    private static final long serialVersionUID = 1L;

    GitHubGraphQLException(final List<GraphQLError> errors) {
        super(errors);
    }

    GitHubGraphQLException(final String message, final List<GraphQLError> errors) {
        super(message, errors);
    }

    static GitHubGraphQLException of(final List<GraphQLError> errors, final HttpResponse response) {
        final Optional<GitHubRateLimitInfo> limit = GitHubRateLimitInfo.fromGraphQl(response, Clock.systemUTC());
        if (limit.isEmpty()) {
            return new GitHubGraphQLException(errors);
        }
        final GitHubRateLimitInfo info = limit.orElseThrow();
        final GitHubRateLimitSnapshot rateLimit = GitHubRateLimitReading.read(response.headers(), info.observedAt())
                .orElse(null);
        return new GitHubGraphQLRateLimitException(
                errors, info.describe(), rateLimit, info.retryAt(), info.resource(), info.kind());
    }
}
