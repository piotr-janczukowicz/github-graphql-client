package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.concurrent.atomic.AtomicInteger;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class SelectorReadsTest {

    private static @Nullable String readName(final Cursor selector) {
        return selector.get("name", ScalarType.STRING);
    }

    @Test
    void mapped_shouldGiveASelectorThatReadsTheResponse_whenTheReadsSelectTheField() {
        final String response = "{\"name\":\"octocat\"}";
        final Cursor selector = SelectorReads.mapped(response, cursor -> cursor, SelectorReadsTest::readName);

        final String name = readName(selector);

        assertThat(name).isEqualTo("octocat");
    }

    @Test
    void mapped_shouldRunTheReadsOnce_whenCalled() {
        final AtomicInteger runs = new AtomicInteger();
        final String response = "{\"name\":\"octocat\"}";

        SelectorReads.mapped(response, cursor -> cursor, selector -> {
            readName(selector);
            runs.incrementAndGet();
        });

        assertThat(runs).hasValue(1);
    }
}
