package com.useraccount.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.Collection;
import java.util.Set;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    private String status;
    private String message;
    private int  code;
    private String requestUrl;
    private Collection<DataEnvelop> data;
    private DataEnvelop error;
    private Set<DataEnvelop> errors;

    public Response(int code, String message, String status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public static Response status(final String status, int code, String message, String rquestUrl) {
        Response response = new Response(code, message, status);
        response.requestUrl = rquestUrl;
        return response;

    }

}
