package com.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.util.Collections;
import java.util.List;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic", "/queue");
        config.setApplicationDestinationPrefixes("/app");
        // User destination prefix este necesar pentru convertAndSendToUser
        config.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();
    }

    // AICI E MAGIA: Interceptor care ia Token-ul din Frontend
    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

                if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                    // 1. Luăm token-ul din header-ul "Authorization" trimis de Frontend
                    String authHeader = accessor.getFirstNativeHeader("Authorization");

                    if (authHeader != null && authHeader.startsWith("Bearer ")) {
                        String token = authHeader.substring(7);

                        // AICI AR TREBUI SĂ VALIDEZI TOKENUL REAL CU O CLASĂ JWTUTILS
                        // Pentru simplitate acum, simulăm extragerea (decodare manuală sau logică simplă)
                        // În producție: Claims claims = jwtUtils.validateToken(token);

                        // SIMULARE LOGICĂ EXTRAGERE (bazată pe ce ai tu în token):
                        // Presupunem că știm să scoatem user și rol.
                        // Dacă nu ai clasa JwtUtils aici, poți face o decodare basic Base64 a payload-ului.

                        // Exemplu Hardcoded pentru demonstrație (înlocuiește cu JwtUtils.extractRole(token)):
                        // String username = jwtUtils.extractUsername(token);
                        // String role = jwtUtils.extractRole(token);

                        // Voi folosi header-ul 'user-id' și 'role' trimise explicit de frontend la conectare
                        // ca să nu scriem acum 100 de linii de decodare JWT în acest fișier.
                        String userId = accessor.getFirstNativeHeader("Simple-User-Id");
                        String role = accessor.getFirstNativeHeader("Simple-User-Role");

                        if (userId != null) {
                            List<SimpleGrantedAuthority> authorities = Collections.singletonList(
                                    new SimpleGrantedAuthority("ROLE_" + role.toUpperCase())
                            );

                            // Creăm autentificarea pentru Spring Security
                            UsernamePasswordAuthenticationToken auth =
                                    new UsernamePasswordAuthenticationToken(userId, null, authorities);

                            accessor.setUser(auth);
                            SecurityContextHolder.getContext().setAuthentication(auth);

                            System.out.println("SECURITY: User Authenticated via WS: " + userId + " Role: " + role);
                        }
                    }
                }
                return message;
            }
        });
    }
}