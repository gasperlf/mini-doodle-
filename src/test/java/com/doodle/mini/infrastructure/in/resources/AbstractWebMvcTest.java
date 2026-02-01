package com.doodle.mini.infrastructure.in.resources;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import tools.jackson.databind.ObjectMapper;

public abstract class AbstractWebMvcTest {

    @Autowired MockMvc mockMvc;

    @Autowired ObjectMapper mapper;

    protected ResultActions executeRequest(MockHttpServletRequestBuilder httpMethod)
            throws Exception {
        return mockMvc.perform(httpMethod.contentType(APPLICATION_JSON_VALUE)).andDo(print());
    }

    protected ResultActions executeRequestWithBody(
            MockHttpServletRequestBuilder httpMethod, String body) throws Exception {
        return mockMvc.perform(httpMethod.contentType(APPLICATION_JSON_VALUE).content(body))
                .andDo(print());
    }

    protected void validateStatusAndHeaders(ResultActions resultActions, int status)
            throws Exception {
        resultActions
                .andExpect(status().is(status))
                .andExpect(header().string(CONTENT_TYPE, APPLICATION_JSON_VALUE));
    }

    protected void validateStatusAndHeaderFailed(ResultActions resultActions, int status)
            throws Exception {
        resultActions
                .andExpect(status().is(status))
                .andExpect(header().string(CONTENT_TYPE, "application/problem+json"));
    }
}
