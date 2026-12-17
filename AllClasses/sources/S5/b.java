package S5;

import v.AbstractC1816w;

/* loaded from: classes.dex */
public enum b extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final b f6775a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final b f6776b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final b f6777c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final b f6778d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final b f6779e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f6780f = null;

    static {
        b r52 = new b("CPU_ACQUIRED", 0);
        f6775a = r52;
        b r6 = new b("BLOCKING", 1);
        f6776b = r6;
        b r7 = new b("PARKING", 2);
        f6777c = r7;
        b r8 = new b("DORMANT", 3);
        f6778d = r8;
        b r9 = new b("TERMINATED", 4);
        f6779e = r9;
        b[] r10 = {r52, r6, r7, r8, r9};
        f6780f = r10;
        AbstractC1816w.e(r10);
    }

    public static b valueOf(String r12) {
        return (b) Enum.valueOf(b.class, r12);
    }

    public static b[] values() {
        return (b[]) f6780f.clone();
    }
}
