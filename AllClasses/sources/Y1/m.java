package Y1;

/* loaded from: classes.dex */
public abstract class m extends l {

    /* renamed from: a, reason: collision with root package name */
    public j1.f[] f7409a;

    /* renamed from: b, reason: collision with root package name */
    public String f7410b;

    /* renamed from: c, reason: collision with root package name */
    public int f7411c;

    public m() {
        this.f7409a = null;
        this.f7411c = 0;
    }

    public j1.f[] getPathData() {
        return this.f7409a;
    }

    public String getPathName() {
        return this.f7410b;
    }

    public void setPathData(j1.f[] r7) {
        if (v0.c.m(this.f7409a, r7) == true) goto L5;
        this.f7409a = v0.c.E(r7);
        return;
    L5:
        j1.f[] r02 = this.f7409a;
        int r22 = 0;
    L7:
        if (r22 >= r7.length) goto L16;
        r02[r22].f12673a = r7[r22].f12673a;
        int r32 = 0;
    L9:
        float[] r42 = r7[r22].f12674b;
        if (r32 >= r42.length) goto L12;
        r02[r22].f12674b[r32] = r42[r32];
        r32 = r32 + 1;
        goto L9
    L12:
        r22 = r22 + 1;
        goto L7
    }

    public m(m r22) {
        this.f7409a = null;
        this.f7411c = 0;
        this.f7410b = r22.f7410b;
        this.f7409a = v0.c.E(r22.f7409a);
    }
}
