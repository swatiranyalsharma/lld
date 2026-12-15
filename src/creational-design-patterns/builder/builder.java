class HttpRequest {
    private String url;
    private String method;
    private String body;

    @Override
    public String toString(){
        return "url: "+this.url+" method: "+this.method+" body:"+this.body;
    }

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.body = builder.body;
    }

    static class Builder {
        private String url;
        private String method;
        private String body;


        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public Builder method(String method) {
            if(method == "GET" || method =="POST" || method == "PUT" || method == "DELETE" || method == "PATCH" )
            this.method = method;
            else{
                throw new IllegalStateException("Provide valid method type");
            }
            return this;
        }
        public Builder body(String body) {
            this.body = body;
            return this;
        }
        public HttpRequest build() {
            return new HttpRequest(this);
        }
    }
}

class BuilderDemo {
    public static void main(String[] args) {
        HttpRequest http = new HttpRequest.Builder()
        .url("www.example.com")
        .method("GET").body("{key: value}")
        .build();
        System.out.println(http.toString());

    }
}