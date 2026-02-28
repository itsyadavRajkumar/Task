package com.task.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.task.payload.ResponseBuilder;
import com.task.payload.ResponseDto;
import org.springframework.core.MethodParameter;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


@ControllerAdvice
@Component
public class GlobalResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    private final ObjectMapper objectMapper;

    public GlobalResponseBodyAdvice(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    // If controller already returns ResponseDto, we skip wrapping.
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // You can tighten this if needed (skip for certain controllers/packages)
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        HttpStatus status = HttpStatus.OK;

        if (response instanceof ServletServerHttpResponse servletResponse) {
            int sc = servletResponse.getServletResponse().getStatus();
            status = HttpStatus.valueOf(sc);

            // skip 204
            if (status == HttpStatus.NO_CONTENT) {
                return null;
            }
        }

        // already wrapped
        if (body instanceof ResponseDto) {
            return body;
        }

        // skip file downloads
        if (body instanceof byte[] || body instanceof Resource || body instanceof InputStreamResource) {
            return body;
        }

        ResponseDto<Object> wrapped = ResponseBuilder.wrapWithStatus(body, status, null);

        // handle plain text / String endpoints
        if (selectedContentType.includes(MediaType.TEXT_PLAIN) ||
                StringHttpMessageConverter.class.isAssignableFrom(selectedConverterType)) {
            try {
                return objectMapper.writeValueAsString(wrapped);
            } catch (Exception e) {
                return body;
            }
        }

        return wrapped;
    }

    private HttpStatus getHttpStatus(HttpHeaders headers) {
        // ServerHttpResponse#getStatusCode not always hard-set; best-effort only
        return null;
    }
}
