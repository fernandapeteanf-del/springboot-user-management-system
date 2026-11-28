package com.foodtech.pweb.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador centralizado de tratamento de erros HTTP (403, 404 e erros inesperados).
 */
@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object statusAttr = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int statusCode = 500;
        if (statusAttr != null) {
            try {
                statusCode = Integer.parseInt(statusAttr.toString());
            } catch (NumberFormatException ignored) {
                statusCode = 500;
            }
        }

        Object requestUri = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
        model.addAttribute("statusCode", statusCode);
        model.addAttribute("requestUri", requestUri != null ? requestUri.toString() : request.getRequestURI());

        if (statusCode == HttpStatus.FORBIDDEN.value()) {
            return "error/403";
        }
        if (statusCode == HttpStatus.NOT_FOUND.value()) {
            return "error/404";
        }

        model.addAttribute("errorMessage", "Ocorreu um erro inesperado ao processar sua solicitação.");
        return "error/erro";
    }
}
