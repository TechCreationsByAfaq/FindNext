package Q4;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.view.WindowManager;
import com.mapbox.maps.MapboxLogger;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class n implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final WindowManager f5906a;

    /* renamed from: b, reason: collision with root package name */
    public final SensorManager f5907b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f5908c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f5909d;

    /* renamed from: e, reason: collision with root package name */
    public final Sensor f5910e;

    /* renamed from: f, reason: collision with root package name */
    public final Sensor f5911f;
    public final Sensor g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f5912h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f5913i;
    public long j;

    /* renamed from: k, reason: collision with root package name */
    public float[] f5914k;

    /* renamed from: l, reason: collision with root package name */
    public float[] f5915l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f5916m;

    public n(Context r32) {
        Object r02 = r32.getApplicationContext().getSystemService("window");
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type android.view.WindowManager");
        this.f5906a = (WindowManager) r02;
        Object r33 = r32.getApplicationContext().getSystemService("sensor");
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager r34 = (SensorManager) r33;
        this.f5907b = r34;
        this.f5908c = new LinkedHashSet();
        this.f5909d = new LinkedHashSet();
        this.f5912h = new float[9];
        this.f5914k = new float[3];
        this.f5915l = new float[3];
        this.f5916m = new float[3];
        Sensor r03 = r34.getDefaultSensor(11);
        this.f5910e = r03;
        if (r03 != null) goto L6;
        MapboxLogger.logW("LocationCompassProvider", "Rotation vector sensor not supported on device, falling back to accelerometer and magnetic field.");
        this.f5911f = r34.getDefaultSensor(1);
        this.g = r34.getDefaultSensor(2);
        return;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r12, int r22) {
        if (r22 != 0) goto L8;
        MapboxLogger.logW("LocationCompassProvider", "Compass sensor is unreliable, device calibration is needed.");
        Iterator r13 = this.f5909d.iterator();
        if (r13.hasNext() == true) goto L7;
        return;
    L7:
        throw S0.r.o(r13);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r21) {
        kotlin.jvm.internal.l.g(r21, "event");
        int r22 = r21.sensor.getType();
        int r52 = 1;
        if (r22 == 1) goto L17;
        if (r22 != 2) goto L6;
        float[] r12 = r21.values;
        kotlin.jvm.internal.l.f(r12, "event.values");
        float[] r23 = this.f5915l;
        if (r23 == null) goto L16;
        int r6 = r12.length;
        int r8 = 0;
    L13:
        if (r8 >= r6) goto L15;
        float r9 = r23[r8];
        r23[r8] = ((r12[r8] - r9) * 0.45f) + r9;
        r8 = r8 + 1;
        goto L13
    L15:
        r12 = r23;
    L16:
        this.f5915l = r12;
    L25:
        long r13 = SystemClock.elapsedRealtime();
        if (r13 < this.j) goto L81;
        float[] r32 = this.f5913i;
        float[] r62 = this.f5912h;
        if (r32 == null) goto L31;
        SensorManager.getRotationMatrixFromVector(r62, r32);
    L32:
        WindowManager r33 = this.f5906a;
        int r82 = r33.getDefaultDisplay().getRotation();
        int r92 = 3;
        if (r82 == 1) goto L39;
        if (r82 == 2) goto L38;
        if (r82 == 3) goto L37;
        int r83 = 1;
        int r122 = 2;
    L40:
        float[] r132 = new float[9];
        SensorManager.remapCoordinateSystem(r62, r83, r122, r132);
        float[] r14 = this.f5916m;
        SensorManager.getOrientation(r132, r14);
        double r10 = r14[1];
        if (r10 >= (-0.7853981633974483d)) goto L53;
        int r34 = r33.getDefaultDisplay().getRotation();
        if (r34 == 1) goto L50;
        if (r34 == 2) goto L48;
        if (r34 != 3) goto L72;
        r92 = 1;
        r52 = 131;
    L72:
        SensorManager.remapCoordinateSystem(r62, r52, r92, r132);
        SensorManager.getOrientation(r132, r14);
        float r35 = (float) Math.toDegrees(r14[0]);
        Iterator r42 = this.f5908c.iterator();
    L74:
        if (r42.hasNext() == false) goto L76;
        k r53 = (k) r42.next();
        K2.h.S(r53.f5899a, Double.valueOf(r35));
        goto L74
    L76:
        this.j = r13 + 500;
        return;
    L48:
        r92 = 131;
    L49:
        r52 = 129;
        goto L72
    L50:
        r52 = 3;
    L51:
        r92 = 129;
        goto L72
    L53:
        if (r10 <= 0.7853981633974483d) goto L62;
        int r36 = r33.getDefaultDisplay().getRotation();
        if (r36 == 1) goto L60;
        if (r36 == 2) goto L49;
        if (r36 == 3) goto L59;
        r92 = 131;
        goto L72
    L59:
        r92 = 1;
        r52 = 3;
        goto L72
    L60:
        r52 = 131;
        goto L51
    L62:
        if (Math.abs(r14[2]) <= 1.5707963267948966d) goto L71;
        int r37 = r33.getDefaultDisplay().getRotation();
        if (r37 == 1) goto L70;
        if (r37 == 2) goto L69;
        if (r37 == 3) goto L68;
        r92 = 130;
        goto L72
    L68:
        r92 = 1;
        r52 = 2;
        goto L72
    L69:
        r92 = 2;
        goto L49
    L70:
        r52 = 130;
        goto L51
    L71:
        r52 = r83;
        r92 = r122;
        goto L72
    L37:
        r122 = 1;
        r83 = 130;
        goto L40
    L38:
        r83 = 129;
        r122 = 130;
        goto L40
    L39:
        r83 = 2;
        r122 = 129;
        goto L40
    L31:
        SensorManager.getRotationMatrix(r62, null, this.f5914k, this.f5915l);
        goto L32
    L81:
        return;
    L6:
        if (r22 != 11) goto L25;
        this.f5913i = r21.values;
        goto L25
    L17:
        float[] r15 = r21.values;
        kotlin.jvm.internal.l.f(r15, "event.values");
        float[] r24 = this.f5914k;
        if (r24 == null) goto L24;
        int r63 = r15.length;
        int r84 = 0;
    L21:
        if (r84 >= r63) goto L23;
        float r93 = r24[r84];
        r24[r84] = ((r15[r84] - r93) * 0.45f) + r93;
        r84 = r84 + 1;
        goto L21
    L23:
        r15 = r24;
    L24:
        this.f5914k = r15;
        goto L25
    }
}
