package com.gateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.web.servlet.function.RequestPredicates.path;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;

@Configuration
public class GatewayConfig {

    private final AuthenticationFilter authFilter;

    public GatewayConfig(AuthenticationFilter authFilter) {
        this.authFilter = authFilter;
    }

    @Bean
    public RouterFunction<ServerResponse> configurarRutas() {
        return route("auth-service-route")
                .route(path("/api/auth/**"), http())
                .filter(lb("servicio-auth")) 
                .build()
                
                
                .and(route("admin-usuarios-route")
                .route(path("/api/admin/**"), http()).filter(authFilter).filter(lb("servicio-auth")).build())
                
               
                .and(route("ubicaciones-route")
                .route(path("/api/ubicaciones/**"), http()).filter(authFilter).filter(lb("ubicacion")).build())
                .and(route("colonias-route")
                .route(path("/api/colonias/**"), http()).filter(authFilter).filter(lb("ubicacion")).build())
                .and(route("geocoding-route")
                		.route(path("/api/geocoding/**"), http()).filter(authFilter).filter(lb("ubicacion")).build())
                		.and(route("localidades-route")
                		.route(path("/api/localidades/**"), http()).filter(authFilter).filter(lb("ubicacion")).build())

            
                .and(route("evidencias-problema-route")
                .route(path("/api/evidencias-problema/**"), http()).filter(authFilter).filter(lb("evidencias")).build())
                .and(route("evidencias-solucion-route")
                .route(path("/api/evidencias-solucion/**"), http()).filter(authFilter).filter(lb("evidencias")).build())

                
                .and(route("incidencias-route")
                .route(path("/api/incidencias/**"), http()).filter(authFilter).filter(lb("Incidencias")).build())
                .and(route("reportes-route")
                		.route(path("/api/reportes/**"), http()).filter(authFilter).filter(lb("reportes")).build())

                
                .and(route("comentarios-route")
                .route(path("/api/comentarios/**"), http()).filter(authFilter).filter(lb("comentarios")).build())

                
                .and(route("notificaciones-route")
                .route(path("/api/notificaciones/**"), http()).filter(authFilter).filter(lb("Notificaciones")).build())

               
                .and(route("personal-route")
                .route(path("/api/personal/**"), http()).filter(authFilter).filter(lb("GestionInstitucional")).build())
                .and(route("departamentos-route")
                .route(path("/api/departamentos/**"), http()).filter(authFilter).filter(lb("GestionInstitucional")).build())
                .and(route("puestos-route")
                .route(path("/api/puestos/**"), http()).filter(authFilter).filter(lb("GestionInstitucional")).build())
                .and(route("asignaciones-route")
                .route(path("/api/asignaciones/**"), http()).filter(authFilter).filter(lb("GestionInstitucional")).build());
    }
}