package m;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import r1.V;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13314a;

    /* renamed from: b, reason: collision with root package name */
    public long f13315b;

    /* renamed from: c, reason: collision with root package name */
    public BaseInterpolator f13316c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC1693g f13317d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13318e;

    /* renamed from: f, reason: collision with root package name */
    public final i f13319f;

    public j() {
        this.f13315b = -1;
        this.f13319f = new i(this);
        this.f13314a = new ArrayList();
    }

    public final void a() {
        if (this.f13318e == true) goto L5;
        return;
    L5:
        Iterator r02 = this.f13314a.iterator();
    L7:
        if (r02.hasNext() == false) goto L9;
        ((V) r02.next()).b();
        goto L7
    L9:
        this.f13318e = false;
    }

    public final void b() {
        if (this.f13318e == false) goto L5;
        return;
    L5:
        Iterator r02 = this.f13314a.iterator();
    L7:
        if (r02.hasNext() == false) goto L22;
        V r12 = (V) r02.next();
        long r22 = this.f13315b;
        if (r22 < 0) goto L11;
        r12.c(r22);
    L11:
        BaseInterpolator r23 = this.f13316c;
        if (r23 == null) goto L17;
        View r32 = (View) r12.f15281a.get();
        if (r32 == null) goto L17;
        r32.animate().setInterpolator(r23);
    L17:
        if (this.f13317d == null) goto L19;
        r12.d(this.f13319f);
    L19:
        View r13 = (View) r12.f15281a.get();
        if (r13 == null) goto L7;
        r13.animate().start();
        goto L7
    L22:
        this.f13318e = true;
    }
}
