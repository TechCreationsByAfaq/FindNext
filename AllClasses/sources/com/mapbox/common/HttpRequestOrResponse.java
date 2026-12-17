package com.mapbox.common;

/* loaded from: classes.dex */
public class HttpRequestOrResponse {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type HTTP_REQUEST = null;
        public static final Type HTTP_RESPONSE = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{HTTP_REQUEST, HTTP_RESPONSE};
        }

        static {
            HTTP_REQUEST = new Type("HTTP_REQUEST", 0);
            HTTP_RESPONSE = new Type("HTTP_RESPONSE", 1);
            $VALUES = $values();
        }

        Type(String r12, int r22) {
        }

        public static Type valueOf(String r12) {
            return (Type) Enum.valueOf(Type.class, r12);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public HttpRequestOrResponse(HttpRequest r22) {
        this.type = Type.HTTP_REQUEST;
        this.value = r22;
    }

    public static HttpRequestOrResponse valueOf(HttpRequest r12) {
        return new HttpRequestOrResponse(r12);
    }

    public HttpRequest getHttpRequest() {
        if (isHttpRequest() == false) goto L7;
        return (HttpRequest) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (HttpRequest)");
    }

    public HttpResponse getHttpResponse() {
        if (isHttpResponse() == false) goto L7;
        return (HttpResponse) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (HttpResponse)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isHttpRequest() {
        if (this.type != Type.HTTP_REQUEST) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isHttpResponse() {
        if (this.type != Type.HTTP_RESPONSE) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static HttpRequestOrResponse valueOf(HttpResponse r12) {
        return new HttpRequestOrResponse(r12);
    }

    public HttpRequestOrResponse(HttpResponse r22) {
        this.type = Type.HTTP_RESPONSE;
        this.value = r22;
    }
}
