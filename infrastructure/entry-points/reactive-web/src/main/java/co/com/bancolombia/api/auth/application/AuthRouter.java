package co.com.bancolombia.api.auth.application;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class AuthRouter {
    @Bean
    RouterFunction<ServerResponse> routes(SignUpHandler su, SignInHandler si) {
        return route(POST("/signup"), su::handle).andRoute(POST("/signin"), si::handle);
    }
}
