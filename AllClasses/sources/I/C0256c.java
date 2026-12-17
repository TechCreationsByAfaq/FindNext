package I;

import B0.InterfaceC0066p;
import l0.G;
import o5.C1514n;

/* renamed from: I.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0256c extends kotlin.jvm.internal.j implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f2868a;

    public C0256c(x r7) {
        this.f2868a = r7;
        super(1, kotlin.jvm.internal.k.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        float[] r33 = ((G) r32).f12992a;
        InterfaceC0066p r02 = (InterfaceC0066p) this.f2868a.f2910v.getValue();
        if (r02 == null) goto L12;
        if (r02.E() == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L12;
        r02.I(r33);
    L12:
        return C1514n.f14137a;
    }
}
