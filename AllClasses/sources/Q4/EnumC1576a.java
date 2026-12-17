package q4;

import com.google.gson.annotations.SerializedName;
import o5.InterfaceC1501a;

@InterfaceC1501a
/* renamed from: q4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1576a extends Enum<EnumC1576a> {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("style")
    public static final EnumC1576a f14954a = null;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("sprite")
    public static final EnumC1576a f14955b = null;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("source")
    public static final EnumC1576a f14956c = null;

    /* renamed from: d, reason: collision with root package name */
    @SerializedName("tile")
    public static final EnumC1576a f14957d = null;

    /* renamed from: e, reason: collision with root package name */
    @SerializedName("glyphs")
    public static final EnumC1576a f14958e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC1576a[] f14959f = null;

    static {
        EnumC1576a r52 = new EnumC1576a("STYLE", 0);
        f14954a = r52;
        EnumC1576a r6 = new EnumC1576a("SPRITE", 1);
        f14955b = r6;
        EnumC1576a r7 = new EnumC1576a("SOURCE", 2);
        f14956c = r7;
        EnumC1576a r8 = new EnumC1576a("TILE", 3);
        f14957d = r8;
        EnumC1576a r9 = new EnumC1576a("GLYPHS", 4);
        f14958e = r9;
        f14959f = new EnumC1576a[]{r52, r6, r7, r8, r9};
    }

    public static EnumC1576a valueOf(String r12) {
        return (EnumC1576a) Enum.valueOf(EnumC1576a.class, r12);
    }

    public static EnumC1576a[] values() {
        return (EnumC1576a[]) f14959f.clone();
    }
}
