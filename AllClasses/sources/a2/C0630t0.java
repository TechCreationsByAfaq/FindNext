package a2;

import com.findnext.app.LiveLocationService;
import com.google.firebase.firestore.FirebaseFirestore;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0630t0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiveLocationService f8601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f8602c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0638v0 f8603d;

    public C0630t0(LiveLocationService r12, FirebaseFirestore r22, C0638v0 r32, InterfaceC1690d r42) {
        this.f8601b = r12;
        this.f8602c = r22;
        this.f8603d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        FirebaseFirestore r02 = this.f8602c;
        C0638v0 r12 = this.f8603d;
        return new C0630t0(this.f8601b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0630t0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8600a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f8600a = 1;
        if (LiveLocationService.a(this.f8601b, this.f8602c, this.f8603d, this) != r02) goto L12;
        return r02;
    }
}
