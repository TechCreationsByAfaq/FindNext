package a2;

import v.AbstractC1816w;

/* renamed from: a2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0554a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0554a f8161a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0554a f8162b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0554a f8163c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC0554a[] f8164d = null;

    static {
        EnumC0554a r32 = new EnumC0554a("None", 0);
        f8161a = r32;
        EnumC0554a r42 = new EnumC0554a("Approximate", 1);
        f8162b = r42;
        EnumC0554a r52 = new EnumC0554a("Precise", 2);
        f8163c = r52;
        EnumC0554a[] r6 = {r32, r42, r52};
        f8164d = r6;
        AbstractC1816w.e(r6);
    }

    public static EnumC0554a valueOf(String r12) {
        return (EnumC0554a) Enum.valueOf(EnumC0554a.class, r12);
    }

    public static EnumC0554a[] values() {
        return (EnumC0554a[]) f8164d.clone();
    }
}
