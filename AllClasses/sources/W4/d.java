package W4;

import android.content.DialogInterface;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7182a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7183b;

    public /* synthetic */ d() {
        this.f7182a = 1;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r52) {
        switch(this.f7182a) {
            case 0: goto L36;
            case 1: goto L24;
            default: goto L5;
        };
    L24:
        int r02 = r52.what;
        if (r02 != (-3)) goto L27;
    L34:
        ((DialogInterface.OnClickListener) r52.obj).onClick((DialogInterface) ((WeakReference) this.f7183b).get(), r52.what);
        return;
    L27:
        if (r02 == (-2)) goto L34;
        if (r02 == (-1)) goto L34;
        if (r02 != 1) goto L57;
        ((DialogInterface) r52.obj).dismiss();
        return;
    L57:
        return;
    L36:
        l.g(r52, "msg");
        g r03 = (g) ((WeakReference) this.f7183b).get();
        if (r03 == null) goto L58;
        int r53 = r52.what;
        if (r53 != 0) goto L41;
        r03.invalidate();
        return;
    L41:
        if (r53 != 1) goto L60;
        Canvas r54 = r03.f7200q;
        if (r54 != null) goto L46;
        r03.invalidate();
    L47:
        sendEmptyMessageDelayed(1, r03.getSettings().f7334u);
        return;
    L46:
        r03.draw(r54);
        goto L47
    L60:
        return;
    L58:
        return;
    L5:
        if (r52.what == 1) goto L7;
        super.handleMessage(r52);
        return;
    L7:
        T1.a r55 = (T1.a) this.f7183b;
    L8:
        HashMap r04 = r55.f6868b;
        monitor-enter(r04);
        int r12 = r55.f6870d.size();     // Catch: Throwable -> L14
        if (r12 <= 0) goto L12;
        AbstractC1693g[] r22 = new AbstractC1693g[r12];     // Catch: Throwable -> L14
        r55.f6870d.toArray(r22);     // Catch: Throwable -> L14
        r55.f6870d.clear();     // Catch: Throwable -> L14
        monitor-exit(r04);     // Catch: Throwable -> L14
        if (r12 <= 0) goto L8;
        AbstractC1693g r56 = r22[0];
        throw null;
    L12:
        monitor-exit(r04);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public /* synthetic */ d(Looper r22) {
        this.f7182a = 0;
        super(r22);
    }

    public d(T1.a r22, Looper r32) {
        this.f7182a = 2;
        this.f7183b = r22;
        super(r32);
    }
}
