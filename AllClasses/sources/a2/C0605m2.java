package a2;

import android.content.SharedPreferences;
import com.google.firebase.firestore.FirebaseFirestore;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.m2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0605m2 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N1 f8434c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f8435d;

    public C0605m2(String r12, N1 r22, SharedPreferences r32, InterfaceC1690d r42) {
        this.f8433b = r12;
        this.f8434c = r22;
        this.f8435d = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        N1 r12 = this.f8434c;
        SharedPreferences r22 = this.f8435d;
        return new C0605m2(this.f8433b, r12, r22, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0605m2) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8432a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L11:
        SharedPreferences.Editor r03 = this.f8435d.edit();
        r03.putString("createdCircle", (String) r52).apply();
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        FirebaseFirestore r53 = FirebaseFirestore.b();
        this.f8432a = 1;
        N1 r13 = this.f8434c;
        r52 = AbstractC0567d0.b(r53, this.f8433b, r13, null, this);
        if (r52 != r02) goto L11;
        return r02;
    }
}
