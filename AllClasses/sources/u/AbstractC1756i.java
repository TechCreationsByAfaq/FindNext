package u;

/* renamed from: u.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1756i {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f15770a = null;

    static {
        f15770a = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};
    }

    public static boolean a(InterfaceC1755h r22, long r32) {
        if (r32 < r22.d()) goto L5;
        return true;
    L5:
        return false;
    }

    public static /* synthetic */ int b(int r02, int r12) {
        if (r02 == 0) goto L7;
        if (r12 == 0) goto L7;
        return r02 - r12;
    L7:
        throw null;
    }

    public static /* synthetic */ boolean c(int r02, int r12) {
        if (r02 == 0) goto L8;
        if (r02 != r12) goto L5;
        return true;
    L5:
        return false;
    L8:
        throw null;
    }

    public static ClassCastException d(Object r02) {
        r02.getClass();
        return new ClassCastException();
    }

    public static /* synthetic */ int e(int r02) {
        if (r02 == 0) goto L6;
        return r02 - 1;
    L6:
        throw null;
    }

    public static /* synthetic */ int[] f(int r32) {
        int[] r02 = new int[r32];
        System.arraycopy(f15770a, 0, r02, 0, r32);
        return r02;
    }
}
