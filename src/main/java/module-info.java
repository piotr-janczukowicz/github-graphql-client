module io.github.piotr_janczukowicz.githubgraphqlclient {
    requires transitive io.github.piotr_janczukowicz.githubclient;
    requires transitive common.graphql;
    requires static org.jspecify;
    requires static java.compiler;

    exports io.github.piotr_janczukowicz.github.graphql;
    exports io.github.piotr_janczukowicz.github.graphql.model;
}
