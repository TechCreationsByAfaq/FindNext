package Y1;

import B.K;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import r.C1596e;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: p, reason: collision with root package name */
    public static final Matrix f7412p = null;

    /* renamed from: a, reason: collision with root package name */
    public final Path f7413a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f7414b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f7415c;

    /* renamed from: d, reason: collision with root package name */
    public Paint f7416d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f7417e;

    /* renamed from: f, reason: collision with root package name */
    public PathMeasure f7418f;
    public final k g;

    /* renamed from: h, reason: collision with root package name */
    public float f7419h;

    /* renamed from: i, reason: collision with root package name */
    public float f7420i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f7421k;

    /* renamed from: l, reason: collision with root package name */
    public int f7422l;

    /* renamed from: m, reason: collision with root package name */
    public String f7423m;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f7424n;

    /* renamed from: o, reason: collision with root package name */
    public final C1596e f7425o;

    static {
        f7412p = new Matrix();
    }

    public n() {
        this.f7415c = new Matrix();
        this.f7419h = 0.0f;
        this.f7420i = 0.0f;
        this.j = 0.0f;
        this.f7421k = 0.0f;
        this.f7422l = 255;
        this.f7423m = null;
        this.f7424n = null;
        this.f7425o = new C1596e(0);
        this.g = new k();
        this.f7413a = new Path();
        this.f7414b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v18 */
    public final void a(k r19, Matrix r20, Canvas r21, int r22, int r23) {
        int r9 = 1;
        r19.f7400a.set(r20);
        Matrix r10 = r19.f7400a;
        r10.preConcat(r19.j);
        r21.save();
        ?? r11 = 0;
        int r12 = 0;
    L3:
        ArrayList r02 = r19.f7401b;
        if (r12 >= r02.size()) goto L84;
        l r03 = (l) r02.get(r12);
        if ((r03 instanceof k) == false) goto L9;
        a((k) r03, r10, r21, r22, r23);
        int r04 = r9;
        Matrix r17 = r10;
    L83:
        r12 = r12 + r04;
        r9 = r04;
        r10 = r17;
        r11 = 0;
        goto L3
    L9:
        if ((r03 instanceof m) == false) goto L82;
        m r05 = (m) r03;
        float r24 = r22 / this.j;
        float r42 = r23 / this.f7421k;
        float r52 = Math.min(r24, r42);
        Matrix r13 = this.f7415c;
        r13.set(r10);
        r13.postScale(r24, r42);
        float[] r14 = {0.0f, 1.0f, 1.0f, 0.0f};
        r10.mapVectors(r14);
        float r25 = (float) Math.hypot(r14[r11], r14[r9]);
        r17 = r10;
        float r32 = (float) Math.hypot(r14[2], r14[3]);
        float r43 = (r14[r11] * r14[3]) - (r14[1] * r14[2]);
        float r26 = Math.max(r25, r32);
        if (r26 <= 0.0f) goto L13;
        float r27 = Math.abs(r43) / r26;
    L15:
        if (r27 == 0.0f) goto L81;
        r05.getClass();
        Path r33 = this.f7413a;
        r33.reset();
        j1.f[] r44 = r05.f7409a;
        if (r44 == null) goto L20;
        j1.f.b(r44, r33);
    L20:
        Path r45 = this.f7414b;
        r45.reset();
        if ((r05 instanceof i) == true) goto L23;
        j r06 = (j) r05;
        float r53 = r06.f7395i;
        if (r53 != 0.0f) goto L32;
        float r102 = 1.0f;
        if (r06.j != 1.0f) goto L33;
    L41:
        r45.addPath(r33, r13);
        K r34 = r06.f7393f;
        if (((Shader) r34.f295c) == null) goto L45;
    L46:
        boolean r54 = true;
    L49:
        if (r54 == true) goto L51;
    L62:
        K r35 = r06.f7391d;
        if (((Shader) r35.f295c) != null) goto L68;
        if (r35.f294b == 0) goto L81;
    L68:
        if (this.f7416d != null) goto L70;
        Paint r55 = new Paint(1);
        this.f7416d = r55;
        r55.setStyle(Paint.Style.STROKE);
    L70:
        Paint r56 = this.f7416d;
        Paint.Join r112 = r06.f7398m;
        if (r112 == null) goto L73;
        r56.setStrokeJoin(r112);
    L73:
        Paint.Cap r113 = r06.f7397l;
        if (r113 == null) goto L76;
        r56.setStrokeCap(r113);
    L76:
        r56.setStrokeMiter(r06.f7399n);
        Shader r114 = (Shader) r35.f295c;
        if (r114 == null) goto L79;
        r114.setLocalMatrix(r13);
        r56.setShader(r114);
        r56.setAlpha(Math.round(r06.g * 255.0f));
    L80:
        r56.setColorFilter(null);
        r56.setStrokeWidth(r06.f7392e * (r27 * r52));
        r21.drawPath(r45, r56);
        goto L81
    L79:
        r56.setShader(null);
        r56.setAlpha(255);
        int r36 = r35.f294b;
        float r115 = r06.g;
        PorterDuff.Mode r132 = q.f7437o;
        r56.setColor((r36 & 16777215) | (((int) (Color.alpha(r36) * r115)) << 24));
        goto L80
    L51:
        if (this.f7417e != null) goto L53;
        Paint r57 = new Paint(1);
        this.f7417e = r57;
        r57.setStyle(Paint.Style.FILL);
    L53:
        Paint r58 = this.f7417e;
        Shader r116 = (Shader) r34.f295c;
        if (r116 == null) goto L56;
        r116.setLocalMatrix(r13);
        r58.setShader(r116);
        r58.setAlpha(Math.round(r06.f7394h * 255.0f));
    L57:
        r58.setColorFilter(null);
        if (r06.f7411c != 0) goto L60;
        Path.FillType r37 = Path.FillType.WINDING;
    L61:
        r45.setFillType(r37);
        r21.drawPath(r45, r58);
        goto L62
    L60:
        r37 = Path.FillType.EVEN_ODD;
        goto L61
    L56:
        r58.setShader(null);
        r58.setAlpha(255);
        int r38 = r34.f294b;
        float r117 = r06.f7394h;
        PorterDuff.Mode r16 = q.f7437o;
        r58.setColor((r38 & 16777215) | (((int) (Color.alpha(r38) * r117)) << 24));
        goto L57
    L45:
        if (r34.f294b != 0) goto L46;
        r54 = r11;
    L33:
        float r92 = r06.f7396k;
        float r59 = (r53 + r92) % r102;
        float r142 = (r06.j + r92) % r102;
        if (this.f7418f != null) goto L36;
        this.f7418f = new PathMeasure();
    L36:
        this.f7418f.setPath(r33, r11);
        float r93 = this.f7418f.getLength();
        float r510 = r59 * r93;
        float r143 = r142 * r93;
        r33.reset();
        if (r510 <= r143) goto L39;
        this.f7418f.getSegment(r510, r93, r33, true);
        float r94 = 0.0f;
        this.f7418f.getSegment(0.0f, r143, r33, true);
    L40:
        r33.rLineTo(r94, r94);
        goto L41
    L39:
        r94 = 0.0f;
        this.f7418f.getSegment(r510, r143, r33, true);
        goto L40
    L32:
        r102 = 1.0f;
        goto L33
    L23:
        if (r05.f7411c != 0) goto L25;
        Path.FillType r07 = Path.FillType.WINDING;
    L26:
        r45.setFillType(r07);
        r45.addPath(r33, r13);
        r21.clipPath(r45);
        goto L81
    L25:
        r07 = Path.FillType.EVEN_ODD;
    L81:
        r04 = 1;
        goto L83
    L13:
        r27 = 0.0f;
        goto L15
    L82:
        r17 = r10;
        r04 = r9;
        goto L83
    L84:
        r21.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f7422l;
    }

    public void setAlpha(float r22) {
        setRootAlpha((int) (r22 * 255.0f));
    }

    public void setRootAlpha(int r12) {
        this.f7422l = r12;
    }

    public n(n r42) {
        this.f7415c = new Matrix();
        this.f7419h = 0.0f;
        this.f7420i = 0.0f;
        this.j = 0.0f;
        this.f7421k = 0.0f;
        this.f7422l = 255;
        this.f7423m = null;
        this.f7424n = null;
        C1596e r02 = new C1596e(0);
        this.f7425o = r02;
        this.g = new k(r42.g, r02);
        this.f7413a = new Path(r42.f7413a);
        this.f7414b = new Path(r42.f7414b);
        this.f7419h = r42.f7419h;
        this.f7420i = r42.f7420i;
        this.j = r42.j;
        this.f7421k = r42.f7421k;
        this.f7422l = r42.f7422l;
        this.f7423m = r42.f7423m;
        String r12 = r42.f7423m;
        if (r12 == null) goto L5;
        r02.put(r12, this);
    L5:
        this.f7424n = r42.f7424n;
    }
}
