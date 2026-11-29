package io.github.piotr_janczukowicz.github.graphql.internal;

import java.util.function.Consumer;
import java.util.function.Function;
import tools.jackson.databind.json.JsonMapper;

/** Builds a selector that reads a canned GraphQL response, selecting the fields a reader asks for. */
final class SelectorReads {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();

    private SelectorReads() {
        throw new UnsupportedOperationException();
    }

    /**
     * Records the fields {@code reads} selects on a selector, then gives a selector that reads {@code response} with
     * that selection.
     *
     * @param response the JSON response, holding a value for every selected field
     * @param selector creates the selector on a cursor
     * @param reads the reads whose fields are selected
     * @param <S> the selector
     * @return the selector that reads {@code response}
     */
    static <S> S mapped(final String response, final Function<Cursor, S> selector, final Consumer<S> reads) {
        final FieldSelection root = FieldSelection.root();
        reads.accept(selector.apply(new RecordingCursor(root)));
        return selector.apply(new MappingCursor(MAPPER.readTree(response), root));
    }
}
