package r5;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final a f15417b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final a f15418c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15419a;

    static {
        f15417b = new a(0);
        f15418c = new a(1);
    }

    public /* synthetic */ a(int r12) {
        this.f15419a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r22, Object r32) {
        switch(this.f15419a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        Comparable r23 = (Comparable) r22;
        Comparable r33 = (Comparable) r32;
        l.g(r23, "a");
        l.g(r33, "b");
        return r33.compareTo(r23);
    L6:
        Comparable r24 = (Comparable) r22;
        Comparable r34 = (Comparable) r32;
        l.g(r24, "a");
        l.g(r34, "b");
        return r24.compareTo(r34);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch(this.f15419a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return f15417b;
    L7:
        return f15418c;
    }
}
