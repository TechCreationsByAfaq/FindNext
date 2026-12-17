package q4;

import com.google.gson.annotations.SerializedName;
import o5.InterfaceC1501a;

@InterfaceC1501a
/* renamed from: q4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1579d extends Enum<EnumC1579d> {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("style")
    public static final EnumC1579d f14966a = null;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("sprite")
    public static final EnumC1579d f14967b = null;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("sources")
    public static final EnumC1579d f14968c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1579d[] f14969d = null;

    static {
        EnumC1579d r32 = new EnumC1579d("STYLE", 0);
        f14966a = r32;
        EnumC1579d r42 = new EnumC1579d("SPRITE", 1);
        f14967b = r42;
        EnumC1579d r52 = new EnumC1579d("SOURCES", 2);
        f14968c = r52;
        f14969d = new EnumC1579d[]{r32, r42, r52};
    }

    public static EnumC1579d valueOf(String r12) {
        return (EnumC1579d) Enum.valueOf(EnumC1579d.class, r12);
    }

    public static EnumC1579d[] values() {
        return (EnumC1579d[]) f14969d.clone();
    }
}
