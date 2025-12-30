package dev.ramadhani.network_tunneler.admin;

import io.vertx.config.ConfigRetriever;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.http.HttpServer;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.StaticHandler;

public class UiController extends AbstractVerticle {
    private ConfigRetriever configRetriever;
    private HttpServer httpServer;
    private Integer port;
    public UiController(HttpServer httpServer, ConfigRetriever configRetriever) {
        this.configRetriever = configRetriever;
        this.httpServer = httpServer;
    }

    @Override
    public void start() {
        Integer port = config().getInteger("server.admin.port", 8080);
        Router router = Router.router(vertx);
        router.route("/tunneler/ui")
            .handler(StaticHandler.create("ui"));
        httpServer.requestHandler(router);
        httpServer.listen(port, "localhost");
    }
}
