package com.springuser.exception;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomAccessDeniedHandler implements AccessDeniedHandler {

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		response.setStatus(403);
		response.setContentType("application/json");
		String json = """
				{
				                 "status": 403,
				                 "error": "Forbidden",
				                 "message": "You don't have access to this resource.",
				                 "path": "%s"
				             }
				""".formatted(request.getRequestURI());
		response.getWriter().print(json);

	}

}
