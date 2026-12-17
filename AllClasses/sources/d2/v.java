package d2;

import android.util.SparseArray;

/* loaded from: classes.dex */
public enum v extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f11111a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ v[] f11112b = null;

    static {
        v r32 = new v("MOBILE", 0);
        v r42 = new v("WIFI", 1);
        v r22 = new v("MOBILE_MMS", 2);
        v r12 = new v("MOBILE_SUPL", 3);
        v r02 = new v("MOBILE_DUN", 4);
        v r15 = new v("MOBILE_HIPRI", 5);
        v r14 = new v("WIMAX", 6);
        v r13 = new v("BLUETOOTH", 7);
        v r122 = new v("DUMMY", 8);
        v r11 = new v("ETHERNET", 9);
        v r10 = new v("MOBILE_FOTA", 10);
        v r9 = new v("MOBILE_IMS", 11);
        v r8 = new v("MOBILE_CBS", 12);
        v r7 = new v("WIFI_P2P", 13);
        v r6 = new v("MOBILE_IA", 14);
        v r52 = new v("MOBILE_EMERGENCY", 15);
        v r62 = new v("PROXY", 16);
        v r53 = new v("VPN", 17);
        v r63 = new v("NONE", 18);
        f11112b = new v[]{r32, r42, r22, r12, r02, r15, r14, r13, r122, r11, r10, r9, r8, r7, r6, r52, r62, r53, r63};
        SparseArray r54 = new SparseArray();
        f11111a = r54;
        r54.put(0, r32);
        r54.put(1, r42);
        r54.put(2, r22);
        r54.put(3, r12);
        r54.put(4, r02);
        r54.put(5, r15);
        r54.put(6, r14);
        r54.put(7, r13);
        r54.put(8, r122);
        r54.put(9, r11);
        r54.put(10, r10);
        r54.put(11, r9);
        r54.put(12, r8);
        r54.put(13, r7);
        r54.put(14, r6);
        r54.put(15, r52);
        r54.put(16, r62);
        r54.put(17, r53);
        r54.put(-1, r63);
    }

    public static v valueOf(String r12) {
        return (v) Enum.valueOf(v.class, r12);
    }

    public static v[] values() {
        return (v[]) f11112b.clone();
    }
}
