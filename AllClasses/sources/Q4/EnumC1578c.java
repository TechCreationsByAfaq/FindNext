package q4;

import com.google.gson.annotations.SerializedName;
import o5.InterfaceC1501a;

@InterfaceC1501a
/* renamed from: q4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1578c extends Enum<EnumC1578c> {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("metadata")
    public static final EnumC1578c f14963a = null;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("tile")
    public static final EnumC1578c f14964b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1578c[] f14965c = null;

    static {
        EnumC1578c r22 = new EnumC1578c("METADATA", 0);
        f14963a = r22;
        EnumC1578c r32 = new EnumC1578c("TILE", 1);
        f14964b = r32;
        f14965c = new EnumC1578c[]{r22, r32};
    }

    public static EnumC1578c valueOf(String r12) {
        return (EnumC1578c) Enum.valueOf(EnumC1578c.class, r12);
    }

    public static EnumC1578c[] values() {
        return (EnumC1578c[]) f14965c.clone();
    }
}
