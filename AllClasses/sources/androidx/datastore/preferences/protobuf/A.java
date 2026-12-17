package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* loaded from: classes.dex */
public enum A extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final A f9151b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final A f9152c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final A f9153d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final A f9154e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final A f9155f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final A f9156l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final A f9157m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final A f9158n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final A f9159o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final A f9160p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ A[] f9161q = null;

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f9162a;

    static {
        A r02 = new A("VOID", 0, Void.class, null);
        f9151b = r02;
        A r12 = new A("INT", 1, Integer.class, 0);
        f9152c = r12;
        A r32 = new A("LONG", 2, Long.class, 0L);
        f9153d = r32;
        A r52 = new A("FLOAT", 3, Float.class, Float.valueOf(0.0f));
        f9154e = r52;
        A r9 = new A("DOUBLE", 4, Double.class, Double.valueOf(0.0d));
        f9155f = r9;
        A r11 = new A("BOOLEAN", 5, Boolean.class, Boolean.FALSE);
        f9156l = r11;
        A r122 = new A("STRING", 6, String.class, "");
        f9157m = r122;
        A r10 = new A("BYTE_STRING", 7, C0666g.class, C0666g.f9239c);
        f9158n = r10;
        A r8 = new A("ENUM", 8, Integer.class, null);
        f9159o = r8;
        A r7 = new A("MESSAGE", 9, Object.class, null);
        f9160p = r7;
        f9161q = new A[]{r02, r12, r32, r52, r9, r11, r122, r10, r8, r7};
    }

    A(String r12, int r22, Class r32, Serializable r42) {
        this.f9162a = r42;
    }

    public static A valueOf(String r12) {
        return (A) Enum.valueOf(A.class, r12);
    }

    public static A[] values() {
        return (A[]) f9161q.clone();
    }
}
