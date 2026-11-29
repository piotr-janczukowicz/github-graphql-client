package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.AssignableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.AssignableSuggestedActorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.AssignableSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.AssigneeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.UserSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class AssignableSelectorImpl implements AssignableSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    AssignableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R> Page<R> assignedActors(final Paging paging, final Function<AssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.pageRequired(
                "assignedActors",
                child -> selection.apply(new AssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()));
    }

    @Override
    public <R> Page<R> assignees(final Paging paging, final Function<UserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.pageRequired(
                "assignees",
                child -> selection.apply(new UserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()));
    }

    @Override
    public <R> Page<R> suggestedActors(
            final Paging paging,
            final AssignableSuggestedActorsFilter arguments,
            final Function<AssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, "arguments");
        return cursor.pageRequired(
                "suggestedActors",
                child -> selection.apply(new AssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of("query", TYPE_STRING, arguments.query()));
    }

    @Override
    public <R> Page<R> suggestedActors(final Paging paging, final Function<AssigneeSelector, R> selection) {
        return suggestedActors(
                paging, AssignableSuggestedActorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean viewerCanAssign() {
        return cursor.getRequired("viewerCanAssign", ScalarType.BOOLEAN);
    }

    @Override
    public <S, R> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Branches.on(cursor, AssignableSelector.class, type, selection);
    }
}
