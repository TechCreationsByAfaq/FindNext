package x0;

import K.K;
import android.view.MotionEvent;
import c5.p0;
import java.util.List;

/* renamed from: x0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1918g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16734a;

    /* renamed from: b, reason: collision with root package name */
    public final K f16735b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16736c;

    /* renamed from: d, reason: collision with root package name */
    public int f16737d;

    public C1918g(List r7, K r8) {
        this.f16734a = r7;
        this.f16735b = r8;
        MotionEvent r02 = null;
        if (r8 == null) goto L5;
        MotionEvent r12 = (MotionEvent) ((p0) r8.f3188d).f10033c;
    L6:
        int r22 = 0;
        if (r12 == null) goto L9;
        int r13 = r12.getButtonState();
    L10:
        this.f16736c = r13;
        if (r8 == null) goto L13;
        MotionEvent r14 = (MotionEvent) ((p0) r8.f3188d).f10033c;
    L14:
        if (r14 == null) goto L16;
        r14.getMetaState();
    L16:
        if (r8 == null) goto L18;
        r02 = (MotionEvent) ((p0) r8.f3188d).f10033c;
    L18:
        int r82 = 1;
        if (r02 == null) goto L33;
        int r72 = r02.getActionMasked();
        if (r72 == 0) goto L31;
        if (r72 == 1) goto L30;
        if (r72 == 2) goto L29;
        switch(r72) {
            case 5: goto L31;
            case 6: goto L30;
            case 7: goto L29;
            case 8: goto L28;
            case 9: goto L27;
            case 10: goto L26;
            default: goto L32;
        };
    L26:
        r22 = 5;
        goto L32
    L27:
        r22 = 4;
        goto L32
    L28:
        r22 = 6;
    L32:
        r82 = r22;
    L43:
        this.f16737d = r82;
        return;
    L29:
        r22 = 3;
    L30:
        r22 = 2;
    L31:
        r22 = 1;
        goto L32
    L33:
        int r03 = r7.size();
    L34:
        if (r22 >= r03) goto L42;
        C1927p r42 = (C1927p) r7.get(r22);
        if (AbstractC1925n.c(r42) == true) goto L37;
        if (AbstractC1925n.a(r42) == true) goto L43;
        r22 = r22 + 1;
        goto L34
    L37:
        r82 = 2;
        goto L43
    L42:
        r82 = 3;
        goto L43
    L13:
        r14 = null;
        goto L14
    L9:
        r13 = 0;
        goto L10
    L5:
        r12 = null;
        goto L6
    }
}
