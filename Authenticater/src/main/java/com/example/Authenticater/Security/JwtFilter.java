package com.example.Authenticater.Security;

import com.example.Authenticater.DTO.Response.UserResponseDto;
import com.example.Authenticater.Exception.UserNotFoundException;
import com.example.Authenticater.Model.User;
import com.example.Authenticater.Services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer ")){// if token is not given and doesn't start with Bearer
            filterChain.doFilter(request,response);
            return ;
        }

        String token = authHeader.substring(7);
        String email = jwtUtil.extractEmail(token);

        if(email!= null && SecurityContextHolder.getContext().getAuthentication() == null){
            UserResponseDto user = userService.findByEmailId(email);
            if(jwtUtil.isTokenValid(token,email)){
                UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(user,null,null);
                SecurityContextHolder.getContext().setAuthentication(authtoken);
            }
        }

        filterChain.doFilter(request,response);

    }

}