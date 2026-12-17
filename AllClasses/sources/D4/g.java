package D4;

import B.J;
import B3.RunnableC0079d;
import android.animation.Animator;
import android.animation.TypeEvaluator;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxCameraAnimationException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.threading.AnimationThreadController;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import o5.C1514n;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1605a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f1606b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Animator f1607c;

    public /* synthetic */ g(h r12, Animator r22, int r32) {
        this.f1605a = r32;
        this.f1606b = r12;
        this.f1607c = r22;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1605a) {
            case 0: goto L97;
            case 1: goto L95;
            default: goto L4;
        };
    L4:
        h r02 = this.f1606b;
        Animator r12 = this.f1607c;
        C1514n r32 = null;
        if ((r12 instanceof E4.d) == false) goto L7;
        E4.d r13 = (E4.d) r12;
    L8:
        C1514n r22 = C1514n.f14137a;
        if (r13 != null) goto L11;
    L91:
        if (r32 == null) goto L94;
    L92:
        return r22;
    L94:
        throw new MapboxCameraAnimationException("Could not start animation as it must be an instance of CameraAnimator and not null!");
    L11:
        if (r13.f2212o == true) goto L92;
        m r03 = (m) r02.f1609b;
        J r42 = r03.f1623A;
        kotlin.jvm.internal.l.g(r42, "getStartCameraState");
        if (r13.f2214q == true) goto L48;
        if (r13.f2206d.length != 0) goto L19;
        MapboxLogger.logE("Mbgl-CameraManager", "Skipped animation " + r13.o().name() + " with no targets!");
        r13.f2214q = true;
        goto L48
    L19:
        int r52 = r13.o().ordinal();
        if (r52 == 0) goto L37;
        if (r52 != 1) goto L23;
        Serializable r43 = Double.valueOf(((CameraState) r42.invoke()).getZoom());
    L38:
        Serializable r53 = r13.f2205c;
        if (r53 != null) goto L41;
        r53 = r43;
    L41:
        Object[] r7 = r13.r(r53);
        TypeEvaluator r8 = r13.f2203a;
        if ((r8 instanceof E4.i) == true) goto L44;
    L46:
        r13.setObjectValues(Arrays.copyOf(r7, r7.length));
        goto L48
    L44:
        if (((E4.i) r8).a(r43, r53, r7) == false) goto L46;
        r13.f2214q = true;
        goto L48
    L23:
        if (r52 != 2) goto L25;
        r43 = Double.valueOf(((CameraState) r42.invoke()).getBearing());
        goto L38
    L25:
        if (r52 != 3) goto L27;
        r43 = Double.valueOf(((CameraState) r42.invoke()).getPitch());
        goto L38
    L27:
        if (r52 != 4) goto L29;
        r43 = E4.d.f2202r;
        goto L38
    L29:
        if (r52 != 5) goto L32;
        r43 = ((CameraState) r42.invoke()).getPadding();
        kotlin.jvm.internal.l.f(r43, "cameraState().padding");
        goto L38
    L32:
        throw new I0.f();
    L37:
        r43 = ((CameraState) r42.invoke()).getCenter();
        kotlin.jvm.internal.l.f(r43, "cameraState().center");
    L48:
        if (r13.f2214q == true) goto L92;
        CopyOnWriteArraySet r44 = r03.f1635o;
        Iterator r54 = r44.iterator();
    L52:
        if (r54.hasNext() == false) goto L67;
        Y4.a r72 = (Y4.a) r54.next();
        o r9 = r13.o();
        String r10 = r13.f2204b;
        r72.getClass();
        kotlin.jvm.internal.l.g(r9, "type");
        if (kotlin.jvm.internal.l.c(r10, "VIEWPORT_CAMERA_OWNER") == true) goto L52;
        if (kotlin.jvm.internal.l.c(r10, "Maps-Gestures") == false) goto L52;
        Y4.b r73 = r72.f7521a;
        r73.f7527f.getClass();
        Y4.c r82 = Y4.c.f7528a;
        if (r82.equals(r73.f7526e) == true) goto L52;
        Y4.c r92 = r73.f7526e;
        r73.f7526e = r82;
        Iterator r83 = r73.f7523b.iterator();
    L61:
        if (r83.hasNext() == false) goto L52;
        if (r83.next() != null) goto L66;
        r73.f7522a.post(new RunnableC0079d(r92, 12));
        goto L61
    L66:
        throw new ClassCastException();
    L67:
        MapboxMap r55 = r03.f1646z;
        if (r55 == null) goto L89;
        r55.setUserAnimationInProgress(true);
        Iterator r33 = new HashSet(r03.f1626a).iterator();
    L71:
        if (r33.hasNext() == false) goto L84;
        E4.d r56 = (E4.d) r33.next();
        if (r56.o() != r13.o()) goto L71;
        if (r56.isRunning() == false) goto L71;
        if (r56.equals(r13) == true) goto L71;
        Iterator r6 = r44.iterator();
    L80:
        if (r6.hasNext() == false) goto L82;
        Y4.a r74 = (Y4.a) r6.next();
        o r93 = r13.o();
        r74.getClass();
        kotlin.jvm.internal.l.g(r93, "type");
        goto L80
    L82:
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d(r56, 1));
        goto L71
    L84:
        if (AnimationThreadController.INSTANCE.getUsingBackgroundThread() == true) goto L86;
    L87:
        r13.m(new b(new i(r03, r13), 0));
    L88:
        r32 = r22;
        goto L91
    L86:
        if (r13.getDuration() == 0) goto L88;
    L89:
        kotlin.jvm.internal.l.l("mapTransformDelegate");
        throw null;
    L7:
        r13 = null;
        goto L8
    L95:
        h.a(this.f1606b, this.f1607c, 2);
        return C1514n.f14137a;
    L97:
        h.a(this.f1606b, this.f1607c, 1);
        return C1514n.f14137a;
    }
}
