package D;

import D0.d0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.j implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f1024a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f1025b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1026c;

    /* JADX WARN: Multi-variable type inference failed */
    public e(i r7, d0 r8, B5.a r9) {
        this.f1024a = r7;
        this.f1025b = r8;
        this.f1026c = (m) r9;
        super(0, k.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.a
    public final Object invoke() {
        ?? r02 = this.f1026c;
        d0 r12 = this.f1025b;
        return i.u0(this.f1024a, r12, r02);
    }
}
