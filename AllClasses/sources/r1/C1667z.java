package r1;

import android.text.TextUtils;
import android.view.View;

/* renamed from: r1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1667z extends J1.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15363e;

    public C1667z(int r12, Class r22, int r32, int r42, int r52) {
        this.f15363e = r52;
        this.f3107a = r12;
        this.f3110d = r22;
        this.f3109c = r32;
        this.f3108b = r42;
    }

    @Override // J1.c
    public final Object b(View r22) {
        switch(this.f15363e) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return Boolean.valueOf(G.c(r22));
    L7:
        return G.b(r22);
    L9:
        return Boolean.valueOf(G.d(r22));
    }

    @Override // J1.c
    public final void c(View r22, Object r32) {
        switch(this.f15363e) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        G.g(r22, ((Boolean) r32).booleanValue());
        return;
    L6:
        G.h(r22, (CharSequence) r32);
        return;
    L8:
        G.j(r22, ((Boolean) r32).booleanValue());
    }

    @Override // J1.c
    public final boolean e(Object r32, Object r42) {
        switch(this.f15363e) {
            case 0: goto L21;
            case 1: goto L20;
            default: goto L4;
        };
    L4:
        Boolean r33 = (Boolean) r32;
        Boolean r43 = (Boolean) r42;
        boolean r12 = false;
        if (r33 != null) goto L7;
    L9:
        boolean r34 = false;
    L10:
        if (r43 != null) goto L12;
    L14:
        boolean r44 = false;
    L15:
        if (r34 != r44) goto L18;
        r12 = true;
    L18:
        return !r12;
    L12:
        if (r43.booleanValue() == false) goto L14;
        r44 = true;
        goto L15
    L7:
        if (r33.booleanValue() == false) goto L9;
        r34 = true;
        goto L10
    L21:
        Boolean r35 = (Boolean) r32;
        Boolean r45 = (Boolean) r42;
        boolean r13 = false;
        if (r35 != null) goto L24;
    L26:
        boolean r36 = false;
    L27:
        if (r45 != null) goto L29;
    L31:
        boolean r46 = false;
    L32:
        if (r36 != r46) goto L35;
        r13 = true;
    L35:
        return !r13;
    L29:
        if (r45.booleanValue() == false) goto L31;
        r46 = true;
        goto L32
    L24:
        if (r35.booleanValue() == false) goto L26;
        r36 = true;
        goto L27
    L20:
        return !TextUtils.equals((CharSequence) r32, (CharSequence) r42);
    }
}
