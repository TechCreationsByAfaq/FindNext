package B3;

import M1.DialogInterfaceOnCancelListenerC0342i;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import c5.AbstractC0834w;
import c5.j0;
import com.google.android.gms.common.api.internal.Y;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import e.C0988a;
import e5.C1035e;
import e5.C1049i1;
import e5.C1055k1;
import e5.C1077s0;
import e5.G0;
import e5.J0;
import e5.J1;
import e5.L1;
import e5.Q0;
import e5.Q1;
import e5.R0;
import e5.RunnableC1057l0;
import e5.Z0;
import f5.C1116c;
import java.io.IOException;
import java.net.Socket;
import java.util.Date;
import java.util.WeakHashMap;
import java.util.logging.Level;
import k.C1240e;
import k2.C1262h;
import o.C1448i;
import o.C1475v0;

/* renamed from: B3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0078c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f602a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f603b;

    public /* synthetic */ RunnableC0078c(Object r12, int r22) {
        this.f602a = r22;
        this.f603b = r12;
    }

    private final void a() {
        Object r02 = ((androidx.lifecycle.A) this.f603b).f9309a;
        monitor-enter(r02);
        Object r12 = ((androidx.lifecycle.A) this.f603b).f9314f;     // Catch: Throwable -> L8
        androidx.lifecycle.A r22 = (androidx.lifecycle.A) this.f603b;     // Catch: Throwable -> L8
        r22.f9314f = androidx.lifecycle.A.f9308k;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        ((androidx.lifecycle.A) this.f603b).h(r12);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void b() {
        ((f5.n) this.f603b).getClass();
        f5.n r02 = (f5.n) this.f603b;
        r02.f12071o.execute(r02.f12076t);
        Object r03 = ((f5.n) this.f603b).f12067k;
        monitor-enter(r03);
        f5.n r12 = (f5.n) this.f603b;     // Catch: Throwable -> L8
        r12.f12049C = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;     // Catch: Throwable -> L8
        r12.v();     // Catch: Throwable -> L8
        monitor-exit(r03);     // Catch: Throwable -> L8
        ((f5.n) this.f603b).getClass();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r02 = 5;
        int r52 = 0;
        switch(this.f602a) {
            case 0: goto L145;
            case 1: goto L125;
            case 2: goto L123;
            case 3: goto L121;
            case 4: goto L103;
            case 5: goto L101;
            case 6: goto L99;
            case 7: goto L97;
            case 8: goto L95;
            case 9: goto L93;
            case 10: goto L91;
            case 11: goto L89;
            case 12: goto L87;
            case 13: goto L83;
            case 14: goto L81;
            case 15: goto L77;
            case 16: goto L75;
            case 17: goto L71;
            case 18: goto L69;
            case 19: goto L67;
            case 20: goto L45;
            case 21: goto L41;
            case 22: goto L39;
            case 23: goto L37;
            case 24: goto L35;
            case 25: goto L33;
            case 26: goto L27;
            default: goto L4;
        };
    L4:
        x1.g r03 = (x1.g) this.f603b;
        if (r03.f16816t == false) goto L158;
        boolean r32 = r03.f16814r;
        x1.a r42 = r03.f16802a;
        if (r32 == false) goto L11;
        r03.f16814r = false;
        long r6 = AnimationUtils.currentAnimationTimeMillis();
        r42.f16797e = r6;
        r42.g = -1;
        r42.f16798f = r6;
        r42.f16799h = 0.5f;
    L11:
        if (r42.g <= 0) goto L16;
        if (AnimationUtils.currentAnimationTimeMillis() <= (r42.g + r42.f16800i)) goto L16;
    L17:
        r03.f16816t = false;
        return;
    L16:
        if (r03.e() == false) goto L17;
        boolean r33 = r03.f16815s;
        ListView r62 = r03.f16804c;
        if (r33 == false) goto L22;
        r03.f16815s = false;
        long r9 = SystemClock.uptimeMillis();
        MotionEvent r34 = MotionEvent.obtain(r9, r9, 3, 0.0f, 0.0f, 0);
        r62.onTouchEvent(r34);
        r34.recycle();
    L22:
        if (r42.f16798f == 0) goto L26;
        long r12 = AnimationUtils.currentAnimationTimeMillis();
        float r35 = r42.a(r12);
        long r7 = r12 - r42.f16798f;
        r42.f16798f = r12;
        r03.f16818v.scrollListBy((int) ((r7 * ((r35 * 4.0f) + (((-4.0f) * r35) * r35))) * r42.f16796d));
        WeakHashMap r04 = r1.N.f15274a;
        r62.postOnAnimation(this);
        return;
    L26:
        throw new RuntimeException("Cannot compute scroll delta before calling start()");
    L158:
        return;
    L27:
        ActionMenuView r05 = ((Toolbar) this.f603b).f8893a;
        if (r05 == null) goto L159;
        C1448i r06 = r05.f8818y;
        if (r06 == null) goto L160;
        r06.l();
        return;
    L160:
        return;
    L159:
        return;
    L33:
        C1475v0 r07 = (C1475v0) this.f603b;
        r07.f13956q = null;
        r07.drawableStateChanged();
        return;
    L35:
        C1240e r08 = (C1240e) this.f603b;
        r08.a(true);
        r08.invalidateSelf();
        return;
    L37:
        j2.i r09 = (j2.i) this.f603b;
        ((C1262h) r09.f12722d).e(new L3.c(r09, 21));
        return;
    L39:
        b();
        return;
    L41:
        C0077b r010 = (C0077b) this.f603b;
        long r13 = r010.f600a;
        long r72 = Math.max(2 * r13, r13);
        C1035e r011 = (C1035e) r010.f601b;
        if (r011.f11655b.compareAndSet(r13, r72) == false) goto L161;
        C1035e.f11653c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{r011.f11654a, Long.valueOf(r72)});
        return;
    L161:
        return;
    L45:
        C1116c r012 = (C1116c) this.f603b;
        f5.n r36 = r012.f11969d;
        Y5.c r43 = r012.f11974n;     // Catch: IOException -> L52
        if (r43 == null) goto L149;
        Y5.g r53 = r012.f11967b;     // Catch: IOException -> L52
        long r63 = r53.f7555b;     // Catch: IOException -> L52
        if (r63 <= 0) goto L149;
        r43.i(r63, r53);     // Catch: IOException -> L52
    L149:
        Y5.c r14 = r012.f11974n;     // Catch: IOException -> L58
        if (r14 == null) goto L151;
        r14.close();     // Catch: IOException -> L58
    L151:
        Socket r013 = r012.f11975o;     // Catch: IOException -> L64
        if (r013 == null) goto L162;
        r013.close();     // Catch: IOException -> L64
        return;
    L162:
        return;
    L64:
        e = move-exception;
        r36.q(e);
        return;
    L58:
        e = move-exception;
        r36.q(e);
    L52:
        e = move-exception;
        r36.q(e);
        goto L149
    L67:
        ((Q1) this.f603b).p();
        return;
    L69:
        J1 r014 = (J1) this.f603b;
        G0 r15 = (G0) r014.f11314c.f11681c;
        L1 r015 = r014.f11313b;
        c5.U r22 = G0.f11251E;
        r15.r(r015);
        return;
    L71:
        G0 r016 = (G0) this.f603b;
        if (r016.f11282z == true) goto L164;
        r016.f11277u.a();
        return;
    L164:
        return;
    L75:
        ((AbstractC0834w) ((C1049i1) this.f603b).f11699c).m();
        return;
    L77:
        C1055k1 r017 = (C1055k1) this.f603b;
        r017.f11721k = null;
        if (r017.f11719h.b() == false) goto L165;
        r017.e();
        return;
    L165:
        return;
    L81:
        C1077s0 r018 = ((Q0) this.f603b).f11392f;
        j0 r16 = R0.f11402k0;
        r018.getClass();
        r018.f11797k.execute(new RunnableC1057l0(r018, r16, r52));
        return;
    L83:
        R0 r019 = ((J0) this.f603b).f11311e;
        r019.f11445p.d();
        if (r019.f11455z == false) goto L166;
        r019.f11454y.p();
        return;
    L166:
        return;
    L87:
        ((R0) ((C0988a) this.f603b).f11133a).C();
        return;
    L89:
        C1077s0 r020 = (C1077s0) ((e5.D) this.f603b).f11235b;
        Z0 r17 = r020.f11804r;
        r020.f11803q = null;
        r020.f11804r = null;
        r17.f(j0.f9992n.g("InternalSubchannel closed transport due to address change"));
        return;
    L91:
        ((e5.N) this.f603b).f11346a.a();
        return;
    L93:
        ((e5.H) this.f603b).f11286a.k();
        return;
    L95:
        ((Y) this.f603b).f10231h.e(new com.google.android.gms.common.a(4));
        return;
    L97:
        com.google.android.gms.common.api.g r021 = ((com.google.android.gms.common.api.internal.I) ((C.y) this.f603b).f877b).f10189b;
        r021.disconnect(r021.getClass().getName().concat(" disconnecting because it was signed out."));
        return;
    L99:
        ((com.google.android.gms.common.api.internal.I) this.f603b).h();
        return;
    L101:
        a();
        return;
    L103:
        N3.n r18 = (N3.n) this.f603b;
        monitor-enter(r18);
        boolean r23 = r18.a();     // Catch: Throwable -> L109
        if (r23 == false) goto L111;
        r18.j(true);     // Catch: Throwable -> L109
    L111:
        monitor-exit(r18);
        if (r23 == false) goto L168;
        N3.o r24 = r18.f4207q.c();
        r18.f4206p.getClass();
        if (new Date(System.currentTimeMillis()).before(r24.f4210b) == false) goto L117;
        r18.i();
        return;
    L117:
        F3.d r25 = (F3.d) r18.f4201k;
        Task r44 = r25.e();
        Task r26 = r25.d();
        Task r27 = Tasks.whenAllComplete(new Task[]{r44, r26}).continueWithTask(r18.f4199h, new C0095u(r18, r44, r26, r02));
        Tasks.whenAllComplete(new Task[]{r27}).continueWith(r18.f4199h, new D(r02, r18, r27));
        return;
    L168:
        return;
    L109:
        th = move-exception;
        throw th;
    L121:
        ((M1.z) this.f603b).s(true);
        return;
    L123:
        DialogInterfaceOnCancelListenerC0342i r022 = (DialogInterfaceOnCancelListenerC0342i) this.f603b;
        r022.f3923V.onDismiss(r022.f3931d0);
        return;
    L125:
        E0.B r023 = (E0.B) this.f603b;
        r023.removeCallbacks(this);
        MotionEvent r8 = r023.f1776s0;
        if (r8 != null) goto L128;
        return;
    L128:
        if (r8.getToolType(0) != 3) goto L130;
        r52 = 1;
    L130:
        int r024 = r8.getActionMasked();
        if (r52 != 0) goto L133;
        if (r024 != 1) goto L138;
        return;
    L138:
        if (r024 != 7) goto L140;
    L142:
        int r92 = 7;
    L143:
        E0.B r73 = (E0.B) this.f603b;
        r73.K(r8, r92, r73.f1778t0, false);
        return;
    L140:
        if (r024 == 9) goto L142;
        r92 = 2;
        goto L143
    L133:
        if (r024 == 10) goto L170;
        if (r024 != 1) goto L138;
        return;
    L170:
        return;
    L145:
        AbstractC0082g r025 = (AbstractC0082g) this.f603b;
        if (r025.c() == false) goto L173;
        r025.a(M.f559a, j0.f9985e);
        return;
    }
}
