package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: i.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1172u implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f12453a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12454b;

    /* renamed from: c, reason: collision with root package name */
    public Method f12455c;

    /* renamed from: d, reason: collision with root package name */
    public Context f12456d;

    public ViewOnClickListenerC1172u(View r12, String r22) {
        this.f12453a = r12;
        this.f12454b = r22;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r9) {
        if (this.f12455c != null) goto L36;
        View r22 = this.f12453a;
        Context r32 = r22.getContext();
    L5:
        String r42 = this.f12454b;
        if (r32 == null) goto L17;
        if (r32.isRestricted() == true) goto L14;
        Method r43 = r32.getClass().getMethod(r42, new Class[]{View.class});     // Catch: NoSuchMethodException -> L33
        if (r43 == null) goto L14;
        this.f12455c = r43;     // Catch: NoSuchMethodException -> L33
        this.f12456d = r32;     // Catch: NoSuchMethodException -> L33
    L14:
        if ((r32 instanceof ContextWrapper) == true) goto L15;
        r32 = null;
        goto L5
    L15:
        r32 = ((ContextWrapper) r32).getBaseContext();
        goto L5
    L17:
        int r92 = r22.getId();
        if (r92 != (-1)) goto L20;
        String r93 = "";
    L21:
        StringBuilder r12 = S0.r.v("Could not find method ", r42, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
        r12.append(r22.getClass());
        r12.append(r93);
        throw new IllegalStateException(r12.toString());
    L20:
        r93 = " with id '" + r22.getContext().getResources().getResourceEntryName(r92) + "'";
    L36:
        this.f12455c.invoke(this.f12456d, new Object[]{r9});     // Catch: InvocationTargetException -> L25 IllegalAccessException -> L27
        return;
    L27:
        e = move-exception;
        throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
    L25:
        e = move-exception;
        throw new IllegalStateException("Could not execute method for android:onClick", e);
    }
}
