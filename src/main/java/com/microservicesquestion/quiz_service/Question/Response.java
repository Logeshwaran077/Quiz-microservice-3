package com.microservicesquestion.quiz_service.Question;

public class Response {
    public Integer getId() {
        return id;
    }

    public Response(String response, Integer id) {
        this.response = response;
        this.id = id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    private Integer id;
    private String response;
}
