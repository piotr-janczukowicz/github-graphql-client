package io.github.piotr_janczukowicz.github.graphql;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.graphql.internal.Selectors;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMutationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.graphql.AbstractGraphQLClient;
import io.github.piotr_janczukowicz.pagination.PaginationConfiguration;
import java.util.function.BiFunction;

/**
 * Sends typed GraphQL queries and mutations to GitHub. {@link #query}, {@link #mutate} and
 * {@link #paginate(BiFunction)} are those of {@link AbstractGraphQLClient}, which describes how a selection runs, pages
 * and fails; this class creates the client and states what is GitHub's own. A response with errors fails with a
 * {@link GitHubGraphQLException}.
 *
 * <h2>Endpoint</h2>
 *
 * A {@code POST} to {@code graphql} below the client's base URI ({@code https://api.github.com/graphql}, or
 * {@code https://api.SUBDOMAIN.ghe.com/graphql}), or to {@code /api/graphql} of a GitHub Enterprise Server host,
 * through the {@link GitHubClient} the client was created from, so transport, authentication, retry, rate-limit
 * handling and the pacing of mutations are the client's own.
 *
 * <h2>Schema</h2>
 *
 * The generated selectors follow github.com's schema. A field that an instance lacks (a newer field on an older GitHub
 * Enterprise Server release) fails with a {@link GitHubGraphQLException} naming the field.
 *
 * <h2>Limits</h2>
 *
 * GitHub refuses a query that asks for more than 500,000 nodes, and returns at most 100 items per page; the refusal
 * surfaces as {@link GitHubGraphQLException}.
 *
 * <p>Mutations are paced by the client's mutation interval: one second by default, the minimum on github.com and
 * GHE.com; a GitHub Enterprise Server client may set it to zero. A query is not paced, so every page of
 * {@link #paginate(BiFunction)} follows the previous one at once.
 *
 * <p>A query, and so every page, is sent again after a read failure or a retried server status (502, 503 and 504 by
 * default), under the client's retry settings for {@code GET} requests. GitHub ends a query that runs longer than ten
 * seconds with a 502 or 504 and counts it against the quota, so a query that is too expensive fails after the same
 * attempts as a slow {@code GET}. A mutation is sent once, apart from a failure to open the connection and a rate-limit
 * answer.
 *
 * <p>GitHub answers a request that exceeds its primary rate limit with a 200 response whose error has the type
 * {@code RATE_LIMITED} and whose {@code X-RateLimit-Remaining} is 0; a secondary limit can come the same way, with a
 * message that names it. The client waits until the reset, or for the {@code Retry-After} of a secondary limit, within
 * its rate-limit waiting limits, and sends the request again, a mutation too. When the wait is longer than those limits
 * allow, the answer surfaces as {@link GitHubGraphQLRateLimitException}, also while a stream from
 * {@link #paginate(BiFunction)} is consumed. It carries the errors of the answer, the quota snapshot, the instant to
 * retry at, the kind of limit and the limit name. Only an answer that the client classified as a rate limit fails this
 * way: a primary limit with {@code X-RateLimit-Remaining} of 0, or a secondary limit, including one that only the error
 * message names. A {@code RATE_LIMITED} error that arrives while quota is left stays a plain
 * {@link GitHubGraphQLException} with that error type. The client then holds back the GraphQL quota until the reset
 * after a primary limit, and every request of the credential after a secondary one. A request that finds the quota held
 * back is not sent: it fails with
 * {@link io.github.piotr_janczukowicz.github.client.exception.GitHubRateLimitException}, which also has
 * {@code retryAt()}. A query that succeeds but spends the last point of the quota is returned, and the next request
 * fails the same way without being sent. So a spent quota surfaces as either of two exceptions, and a caller that
 * catches {@code GitHubGraphQLRateLimitException | GitHubRateLimitException} handles every rate limit;
 * {@code GitHubClient.lastRateLimit("graphql")} gives the reset to wait for. A stream that failed this way goes on with
 * the page it failed on when {@code hasNext()} is called again after the reset.
 *
 * <p>The cost of a query is not read. A caller that wants it selects {@code rateLimit} in the query, and the remaining
 * quota is in {@code GitHubClient.lastRateLimit("graphql")}.
 *
 * <h2>Refused mutations</h2>
 *
 * GitHub reports a mutation that it refused as a GraphQL error, so it fails with a {@link GitHubGraphQLException}.
 *
 * <h2>Paged selection</h2>
 *
 * {@code (query, paging) -> query.repository("Hello-World", "octocat", r -> r.issues(paging, issue -> issue.title()))}:
 * the repository name comes before its owner, as in the schema.
 */
public final class GitHubGraphQL extends AbstractGraphQLClient<GitHubQuerySelector, GitHubMutationSelector> {

    private GitHubGraphQL(final GitHubCaller caller, final PaginationConfiguration pagination) {
        super(caller, caller::graphql, Selectors.PLANNER, pagination, GitHubGraphQLException::of);
    }

    /**
     * Creates a GraphQL client over a GitHub client. Its {@link GitHubClient#pagination() pagination settings} (page
     * size and page limit) apply to {@link #paginate(BiFunction)}.
     *
     * @param client the client that sends the requests; it stays open, and whoever created it closes it
     * @return the GraphQL client
     * @throws NullPointerException if the client is null
     */
    public static GitHubGraphQL of(final GitHubClient client) {
        requireNonNull(client, "client");
        return new GitHubGraphQL(GitHubCaller.of(client), client.pagination());
    }
}
