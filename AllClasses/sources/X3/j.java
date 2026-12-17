package x3;

import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final C3.t f16914c = null;

    /* renamed from: a, reason: collision with root package name */
    public int f16915a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16916b;

    static {
        f16914c = new C3.t(8);
    }

    public void a(Long r7) {
        PriorityQueue r02 = (PriorityQueue) this.f16916b;
        if (r02.size() >= this.f16915a) goto L5;
        r02.add(r7);
        return;
    L5:
        Long r12 = (Long) r02.peek();
        if (r7.longValue() >= r12.longValue()) goto L10;
        r02.poll();
        r02.add(r7);
        return;
    }
}
