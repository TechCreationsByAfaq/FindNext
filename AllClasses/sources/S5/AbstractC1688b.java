package s5;

/* renamed from: s5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1688b implements InterfaceC1695i {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f15459a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1695i f15460b;

    public AbstractC1688b(InterfaceC1695i r22, B5.c r32) {
        kotlin.jvm.internal.l.g(r22, "baseKey");
        this.f15459a = r32;
        if ((r22 instanceof AbstractC1688b) == false) goto L5;
        r22 = ((AbstractC1688b) r22).f15460b;
    L5:
        this.f15460b = r22;
    }
}
