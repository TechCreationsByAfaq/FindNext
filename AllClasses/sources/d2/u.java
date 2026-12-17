package d2;

import android.util.SparseArray;

/* loaded from: classes.dex */
public enum u extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f11109a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ u[] f11110b = null;

    static {
        u r52 = new u("UNKNOWN_MOBILE_SUBTYPE", 0);
        u r6 = new u("GPRS", 1);
        u r42 = new u("EDGE", 2);
        u r32 = new u("UMTS", 3);
        u r22 = new u("CDMA", 4);
        u r12 = new u("EVDO_0", 5);
        u r02 = new u("EVDO_A", 6);
        u r15 = new u("RTT", 7);
        u r14 = new u("HSDPA", 8);
        u r13 = new u("HSUPA", 9);
        u r122 = new u("HSPA", 10);
        u r11 = new u("IDEN", 11);
        u r10 = new u("EVDO_B", 12);
        u r9 = new u("LTE", 13);
        u r8 = new u("EHRPD", 14);
        u r7 = new u("HSPAP", 15);
        u r82 = new u("GSM", 16);
        u r72 = new u("TD_SCDMA", 17);
        u r83 = new u("IWLAN", 18);
        u r73 = new u("LTE_CA", 19);
        f11110b = new u[]{r52, r6, r42, r32, r22, r12, r02, r15, r14, r13, r122, r11, r10, r9, r8, r7, r82, r72, r83, r73, new u("COMBINED", 20)};
        SparseArray r74 = new SparseArray();
        f11109a = r74;
        r74.put(0, r52);
        r74.put(1, r6);
        r74.put(2, r42);
        r74.put(3, r32);
        r74.put(4, r22);
        r74.put(5, r12);
        r74.put(6, r02);
        r74.put(7, r15);
        r74.put(8, r14);
        r74.put(9, r13);
        r74.put(10, r122);
        r74.put(11, r11);
        r74.put(12, r10);
        r74.put(13, r9);
        r74.put(14, r8);
        r74.put(15, r7);
        r74.put(16, r82);
        r74.put(17, r72);
        r74.put(18, r83);
        r74.put(19, r73);
    }

    public static u valueOf(String r12) {
        return (u) Enum.valueOf(u.class, r12);
    }

    public static u[] values() {
        return (u[]) f11110b.clone();
    }
}
