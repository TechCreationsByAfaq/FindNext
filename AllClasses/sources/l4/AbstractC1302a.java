package l4;

import D0.Y;
import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: l4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1302a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13118a;

    /* renamed from: b, reason: collision with root package name */
    public final WindowManager f13119b;

    /* renamed from: c, reason: collision with root package name */
    public final Y f13120c;

    /* renamed from: d, reason: collision with root package name */
    public MotionEvent f13121d;

    /* renamed from: e, reason: collision with root package name */
    public MotionEvent f13122e;

    /* renamed from: f, reason: collision with root package name */
    public long f13123f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public Object f13124h;

    public AbstractC1302a(Context r22, Y r32) {
        this.g = true;
        this.f13118a = r22;
        this.f13119b = (WindowManager) r22.getSystemService("window");
        this.f13120c = r32;
    }

    public abstract boolean a(MotionEvent r12);

    public boolean b(int r9) {
        if (this.f13124h != null) goto L5;
    L27:
        return false;
    L5:
        if (this.g == false) goto L27;
        Y r02 = this.f13120c;
        Iterator r22 = ((ArrayList) r02.f1201b).iterator();
    L9:
        if (r22.hasNext() == false) goto L25;
        Set r32 = (Set) r22.next();
        if (r32.contains(Integer.valueOf(r9)) == false) goto L9;
        Iterator r33 = r32.iterator();
    L14:
        if (r33.hasNext() == false) goto L9;
        Integer r42 = (Integer) r33.next();
        r42.getClass();
        Iterator r52 = ((CopyOnWriteArrayList) r02.f1202c).iterator();
    L17:
        if (r52.hasNext() == false) goto L14;
        AbstractC1302a r6 = (AbstractC1302a) r52.next();
        if ((r6 instanceof h) == false) goto L17;
        h r62 = (h) r6;
        if (r62.f13150p.contains(r42) == false) goto L17;
        if (r62.f13151q == false) goto L17;
        return false;
    L25:
        return true;
    }
}
