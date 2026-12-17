package o5;

import v.AbstractC1816w;

/* renamed from: o5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1502b extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1502b f14121a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1502b[] f14122b = null;

    static {
        EnumC1502b r32 = new EnumC1502b("WARNING", 0);
        f14121a = r32;
        EnumC1502b[] r6 = {r32, new EnumC1502b("ERROR", 1), new EnumC1502b("HIDDEN", 2)};
        f14122b = r6;
        AbstractC1816w.e(r6);
    }

    public static EnumC1502b valueOf(String r12) {
        return (EnumC1502b) Enum.valueOf(EnumC1502b.class, r12);
    }

    public static EnumC1502b[] values() {
        return (EnumC1502b[]) f14122b.clone();
    }
}
