package x1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.Editable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class p implements ActionMode.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final ActionMode.Callback f16820a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f16821b;

    /* renamed from: c, reason: collision with root package name */
    public Class f16822c;

    /* renamed from: d, reason: collision with root package name */
    public Method f16823d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16824e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16825f;

    public p(ActionMode.Callback r12, TextView r22) {
        this.f16820a = r12;
        this.f16821b = r22;
        this.f16825f = false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode r22, MenuItem r32) {
        return this.f16820a.onActionItemClicked(r22, r32);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode r22, Menu r32) {
        return this.f16820a.onCreateActionMode(r22, r32);
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode r22) {
        this.f16820a.onDestroyActionMode(r22);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode r14, Menu r15) {
        TextView r22 = this.f16821b;
        Context r32 = r22.getContext();
        PackageManager r42 = r32.getPackageManager();
        if (this.f16825f == true) goto L58;
        this.f16825f = true;
        Class<?> r52 = Class.forName("com.android.internal.view.menu.MenuBuilder");     // Catch: Throwable -> L7
        this.f16822c = r52;     // Catch: Throwable -> L7
        this.f16823d = r52.getDeclaredMethod("removeItemAt", new Class[]{Integer.TYPE});     // Catch: Throwable -> L7
        this.f16824e = true;     // Catch: Throwable -> L7
    L7:
        this.f16822c = null;
        this.f16823d = null;
        this.f16824e = false;
    L58:
        if (this.f16824e == true) goto L11;
    L13:
        Method r53 = r15.getClass().getDeclaredMethod("removeItemAt", new Class[]{Integer.TYPE});     // Catch: Throwable -> L55
    L15:
        int r6 = r15.size() - 1;
    L17:
        if (r6 < 0) goto L24;
        MenuItem r8 = r15.getItem(r6);     // Catch: Throwable -> L55 Throwable -> L55 Throwable -> L55
        if (r8.getIntent() == null) goto L23;
        if ("android.intent.action.PROCESS_TEXT".equals(r8.getIntent().getAction()) == false) goto L23;
        r53.invoke(r15, new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L55 Throwable -> L55 Throwable -> L55
    L23:
        r6 = r6 - 1;
        goto L17
    L24:
        ArrayList r54 = new ArrayList();
        if ((r32 instanceof Activity) == false) goto L41;
        Iterator<ResolveInfo> r62 = r42.queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0).iterator();
    L29:
        if (r62.hasNext() == false) goto L41;
        ResolveInfo r9 = r62.next();
        if (r32.getPackageName().equals(r9.activityInfo.packageName) == true) goto L40;
        ActivityInfo r10 = r9.activityInfo;
        if (r10.exported == false) goto L29;
        String r102 = r10.permission;
        if (r102 == null) goto L40;
        if (r32.checkSelfPermission(r102) != 0) goto L29;
    L40:
        r54.add(r9);
    L41:
        int r33 = 0;
    L43:
        if (r33 >= r54.size()) goto L54;
        ResolveInfo r63 = (ResolveInfo) r54.get(r33);
        MenuItem r92 = r15.add(0, 0, r33 + 100, r63.loadLabel(r42));
        Intent r103 = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        if ((r22 instanceof Editable) == true) goto L47;
    L51:
        boolean r11 = false;
    L52:
        Intent r104 = r103.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !r11);
        ActivityInfo r64 = r63.activityInfo;
        r92.setIntent(r104.setClassName(r64.packageName, r64.name)).setShowAsAction(1);
        r33 = r33 + 1;
        goto L43
    L47:
        if (r22.onCheckIsTextEditor() == false) goto L51;
        if (r22.isEnabled() == false) goto L51;
        r11 = true;
        goto L52
    L11:
        if (this.f16822c.isInstance(r15) == false) goto L13;
        r53 = this.f16823d;     // Catch: Throwable -> L55
    L54:
        return this.f16820a.onPrepareActionMode(r14, r15);
    }
}
