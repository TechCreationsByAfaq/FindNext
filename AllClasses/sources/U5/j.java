package U5;

import C.y;
import Q5.r;
import java.util.concurrent.atomic.AtomicReferenceArray;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class j extends r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f7077e;

    public j(long r12, j r32, int r42) {
        super(r12, r32, r42);
        this.f7077e = new AtomicReferenceArray(i.f7076f);
    }

    @Override // Q5.r
    public final int g() {
        return i.f7076f;
    }

    @Override // Q5.r
    public final void h(int r22, InterfaceC1696j r32) {
        y r33 = i.f7075e;
        this.f7077e.set(r22, r33);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f5997c + ", hashCode=" + hashCode() + ']';
    }
}
