package M1;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.EnumC0699o;
import c.AbstractActivityC0756l;
import e.C0988a;
import f1.InterfaceC1106b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public abstract class p extends AbstractActivityC0756l implements InterfaceC1106b {

    /* renamed from: A, reason: collision with root package name */
    public boolean f3991A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f3992B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f3993C;

    /* renamed from: y, reason: collision with root package name */
    public final L3.c f3994y;

    /* renamed from: z, reason: collision with root package name */
    public final C0705v f3995z;

    public p() {
        this.f3994y = new L3.c(new o(this), 6);
        this.f3995z = new C0705v(this);
        this.f3993C = true;
        ((V1.d) this.f9600d.f3188d).f("android:support:fragments", new m(this));
        n r02 = new n(this);
        C0988a r12 = this.f9598b;
        r12.getClass();
        AbstractActivityC0756l r22 = (AbstractActivityC0756l) r12.f11134b;
        if (r22 == null) goto L5;
        r02.a(r22);
    L5:
        ((CopyOnWriteArraySet) r12.f11133a).add(r02);
    }

    public static boolean k(z r6) {
        EnumC0699o r02 = EnumC0699o.f9403c;
        Iterator r62 = r6.f4020c.t().iterator();
        boolean r12 = false;
    L4:
        if (r62.hasNext() == false) goto L17;
        l r22 = (l) r62.next();
        if (r22 == null) goto L4;
        o r32 = r22.f3980x;
        if (r32 != null) goto L11;
        p r33 = null;
    L12:
        if (r33 == null) goto L15;
        r12 = r12 | k(r22.l());
    L15:
        if (r22.f3958P.f9412c.compareTo(EnumC0699o.f9404d) < 0) goto L4;
        r22.f3958P.g(r02);
        r12 = true;
        goto L4
    L11:
        r33 = r32.f3986A;
        goto L12
    L17:
        return r12;
    }

    @Override // android.app.Activity
    public final void dump(String r42, FileDescriptor r52, PrintWriter r6, String[] r7) {
        super.dump(r42, r52, r6, r7);
        r6.print(r42);
        r6.print("Local FragmentActivity ");
        r6.print(Integer.toHexString(System.identityHashCode(this)));
        r6.println(" State:");
        String r02 = r42 + "  ";
        r6.print(r02);
        r6.print("mCreated=");
        r6.print(this.f3991A);
        r6.print(" mResumed=");
        r6.print(this.f3992B);
        r6.print(" mStopped=");
        r6.print(this.f3993C);
        if (getApplication() == null) goto L5;
        new I.v(this, g()).H(r02, r6);
    L5:
        ((o) this.f3994y.f3528b).f3990z.p(r42, r52, r6, r7);
    }

    public final z j() {
        return ((o) this.f3994y.f3528b).f3990z;
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity
    public void onActivityResult(int r22, int r32, Intent r42) {
        this.f3994y.s();
        super.onActivityResult(r22, r32, r42);
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r22) {
        L3.c r02 = this.f3994y;
        r02.s();
        super.onConfigurationChanged(r22);
        Iterator r23 = ((o) r02.f3528b).f3990z.f4020c.t().iterator();
    L4:
        if (r23.hasNext() == false) goto L8;
        l r03 = (l) r23.next();
        if (r03 == null) goto L4;
        r03.z();
        goto L4
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public void onCreate(Bundle r32) {
        super.onCreate(r32);
        this.f3995z.d(EnumC0698n.ON_CREATE);
        z r33 = ((o) this.f3994y.f3528b).f3990z;
        r33.f4040y = false;
        r33.f4041z = false;
        r33.f4016F.g = false;
        r33.o(1);
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int r22, Menu r32) {
        if (r22 != 0) goto L6;
        super.onCreatePanelMenu(r22, r32);
        getMenuInflater();
        ((o) this.f3994y.f3528b).f3990z.i();
        return true;
    L6:
        super.onCreatePanelMenu(r22, r32);
        return true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View r22, String r32, Context r42, AttributeSet r52) {
        q r02 = (q) ((o) this.f3994y.f3528b).f3990z.f4023f.onCreateView(r22, r32, r42, r52);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return super.onCreateView(r22, r32, r42, r52);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((o) this.f3994y.f3528b).f3990z.j();
        this.f3995z.d(EnumC0698n.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        Iterator r02 = ((o) this.f3994y.f3528b).f3990z.f4020c.t().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        l r12 = (l) r02.next();
        if (r12 == null) goto L4;
        r12.B();
        goto L4
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int r22, MenuItem r32) {
        if (super.onMenuItemSelected(r22, r32) == false) goto L6;
        return true;
    L6:
        L3.c r33 = this.f3994y;
        if (r22 == 0) goto L15;
        if (r22 == 6) goto L13;
        return false;
    L13:
        return ((o) r33.f3528b).f3990z.h();
    L15:
        return ((o) r33.f3528b).f3990z.k();
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity
    public final void onMultiWindowModeChanged(boolean r22) {
        Iterator r23 = ((o) this.f3994y.f3528b).f3990z.f4020c.t().iterator();
    L4:
        if (r23.hasNext() == false) goto L8;
        l r02 = (l) r23.next();
        if (r02 == null) goto L4;
        r02.C();
        goto L4
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity
    public void onNewIntent(Intent r22) {
        this.f3994y.s();
        super.onNewIntent(r22);
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int r22, Menu r32) {
        if (r22 != 0) goto L4;
        ((o) this.f3994y.f3528b).f3990z.l();
    L4:
        super.onPanelClosed(r22, r32);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f3992B = false;
        ((o) this.f3994y.f3528b).f3990z.o(5);
        this.f3995z.d(EnumC0698n.ON_PAUSE);
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean r22) {
        Iterator r23 = ((o) this.f3994y.f3528b).f3990z.f4020c.t().iterator();
    L4:
        if (r23.hasNext() == false) goto L8;
        l r02 = (l) r23.next();
        if (r02 == null) goto L4;
        r02.D();
        goto L4
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f3995z.d(EnumC0698n.ON_RESUME);
        z r02 = ((o) this.f3994y.f3528b).f3990z;
        r02.f4040y = false;
        r02.f4041z = false;
        r02.f4016F.g = false;
        r02.o(7);
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int r22, View r32, Menu r42) {
        if (r22 != 0) goto L6;
        super.onPreparePanel(0, r32, r42);
        ((o) this.f3994y.f3528b).f3990z.n();
        return true;
    L6:
        super.onPreparePanel(r22, r32, r42);
        return true;
    }

    @Override // c.AbstractActivityC0756l, android.app.Activity
    public final void onRequestPermissionsResult(int r22, String[] r32, int[] r42) {
        this.f3994y.s();
        super.onRequestPermissionsResult(r22, r32, r42);
    }

    @Override // android.app.Activity
    public void onResume() {
        L3.c r02 = this.f3994y;
        r02.s();
        super.onResume();
        this.f3992B = true;
        ((o) r02.f3528b).f3990z.s(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        L3.c r02 = this.f3994y;
        r02.s();
        super.onStart();
        this.f3993C = false;
        boolean r22 = this.f3991A;
        o r03 = (o) r02.f3528b;
        if (r22 == true) goto L5;
        this.f3991A = true;
        z r23 = r03.f3990z;
        r23.f4040y = false;
        r23.f4041z = false;
        r23.f4016F.g = false;
        r23.o(4);
    L5:
        r03.f3990z.s(true);
        this.f3995z.d(EnumC0698n.ON_START);
        z r04 = r03.f3990z;
        r04.f4040y = false;
        r04.f4041z = false;
        r04.f4016F.g = false;
        r04.o(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f3994y.s();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f3993C = true;
    L4:
        if (k(j()) == true) goto L4;
        z r12 = ((o) this.f3994y.f3528b).f3990z;
        r12.f4041z = true;
        r12.f4016F.g = true;
        r12.o(4);
        this.f3995z.d(EnumC0698n.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String r32, Context r42, AttributeSet r52) {
        q r02 = (q) ((o) this.f3994y.f3528b).f3990z.f4023f.onCreateView(null, r32, r42, r52);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return super.onCreateView(r32, r42, r52);
    }
}
