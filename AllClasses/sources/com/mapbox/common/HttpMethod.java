package com.mapbox.common;

/* loaded from: classes.dex */
public enum HttpMethod extends Enum<HttpMethod> {
    private static final /* synthetic */ HttpMethod[] $VALUES = null;
    public static final HttpMethod GET = null;
    public static final HttpMethod HEAD = null;
    public static final HttpMethod POST = null;
    private String str;

    private static /* synthetic */ HttpMethod[] $values() {
        return new HttpMethod[]{GET, HEAD, POST};
    }

    static {
        GET = new HttpMethod("GET", 0, "Get");
        HEAD = new HttpMethod("HEAD", 1, "Head");
        POST = new HttpMethod("POST", 2, "Post");
        $VALUES = $values();
    }

    HttpMethod(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static HttpMethod valueOf(String r12) {
        return (HttpMethod) Enum.valueOf(HttpMethod.class, r12);
    }

    public static HttpMethod[] values() {
        return (HttpMethod[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
