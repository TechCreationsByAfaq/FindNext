package q4;

import com.google.gson.annotations.SerializedName;
import o5.InterfaceC1501a;

@InterfaceC1501a
/* renamed from: q4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1577b extends Enum<EnumC1577b> {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("partial")
    public static final EnumC1577b f14960a = null;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("full")
    public static final EnumC1577b f14961b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1577b[] f14962c = null;

    static {
        EnumC1577b r22 = new EnumC1577b("PARTIAL", 0);
        f14960a = r22;
        EnumC1577b r32 = new EnumC1577b("FULL", 1);
        f14961b = r32;
        f14962c = new EnumC1577b[]{r22, r32};
    }

    public static EnumC1577b valueOf(String r12) {
        return (EnumC1577b) Enum.valueOf(EnumC1577b.class, r12);
    }

    public static EnumC1577b[] values() {
        return (EnumC1577b[]) f14962c.clone();
    }
}
