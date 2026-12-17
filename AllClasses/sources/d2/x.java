package d2;

import android.util.SparseArray;

/* loaded from: classes.dex */
public enum x extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final x f11113a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ x[] f11114b = null;

    static {
        x r6 = new x("DEFAULT", 0);
        f11113a = r6;
        x r7 = new x("UNMETERED_ONLY", 1);
        x r8 = new x("UNMETERED_OR_DAILY", 2);
        x r9 = new x("FAST_IF_RADIO_AWAKE", 3);
        x r10 = new x("NEVER", 4);
        x r11 = new x("UNRECOGNIZED", 5);
        f11114b = new x[]{r6, r7, r8, r9, r10, r11};
        SparseArray r02 = new SparseArray();
        r02.put(0, r6);
        r02.put(1, r7);
        r02.put(2, r8);
        r02.put(3, r9);
        r02.put(4, r10);
        r02.put(-1, r11);
    }

    public static x valueOf(String r12) {
        return (x) Enum.valueOf(x.class, r12);
    }

    public static x[] values() {
        return (x[]) f11114b.clone();
    }
}
