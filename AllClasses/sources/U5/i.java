package U5;

import C.y;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final int f7071a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final y f7072b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final y f7073c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final y f7074d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final y f7075e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final int f7076f = 0;

    static {
        f7071a = Q5.a.l(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
        int r32 = 7;
        f7072b = new y("PERMIT", r32);
        f7073c = new y("TAKEN", r32);
        f7074d = new y("BROKEN", r32);
        f7075e = new y("CANCELLED", r32);
        f7076f = Q5.a.l(16, 12, "kotlinx.coroutines.semaphore.segmentSize");
    }
}
