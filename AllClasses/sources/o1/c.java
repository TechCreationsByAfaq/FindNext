package O1;

import S.E;
import a2.J1;
import androidx.lifecycle.InterfaceC0703t;
import b0.C0718f;
import b0.C0719g;
import java.util.Map;
import kotlin.jvm.internal.x;

/* loaded from: classes.dex */
public final class c implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4465a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4466b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4467c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4468d;

    public /* synthetic */ c(Object r12, Object r22, Object r32, int r42) {
        this.f4465a = r42;
        this.f4466b = r12;
        this.f4467c = r22;
        this.f4468d = r32;
    }

    @Override // S.E
    public final void a() {
        switch(this.f4465a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        C0719g r02 = (C0719g) this.f4467c;
        Map r12 = r02.f9452a;
        C0718f r22 = (C0718f) this.f4466b;
        if (r22.f9449b == false) goto L10;
        Map r32 = r22.f9450c.a();
        boolean r42 = r32.isEmpty();
        Object r23 = r22.f9448a;
        if (r42 == false) goto L9;
        r12.remove(r23);
        goto L10
    L9:
        r12.put(r23, r32);
    L10:
        r02.f9453b.remove(this.f4468d);
        return;
    L12:
        ((InterfaceC0703t) this.f4466b).h().f((a) this.f4467c);
        J1 r03 = (J1) ((x) this.f4468d).f12981a;
    }
}
