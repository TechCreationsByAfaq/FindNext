package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class c implements I5.b, Serializable {
    public static final Object NO_RECEIVER = null;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient I5.b reflected;
    private final String signature;

    static {
        NO_RECEIVER = b.f12969a;
    }

    public c(Object r12, Class r22, String r32, String r42, boolean r52) {
        this.receiver = r12;
        this.owner = r22;
        this.name = r32;
        this.signature = r42;
        this.isTopLevel = r52;
    }

    @Override // I5.b
    public Object call(Object... r22) {
        return getReflected().call(r22);
    }

    @Override // I5.b
    public Object callBy(Map r22) {
        return getReflected().callBy(r22);
    }

    public I5.b compute() {
        I5.b r02 = this.reflected;
        if (r02 != null) goto L6;
        I5.b r03 = computeReflected();
        this.reflected = r03;
        return r03;
    L6:
        return r02;
    }

    public abstract I5.b computeReflected();

    @Override // I5.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // I5.b
    public String getName() {
        return this.name;
    }

    public I5.d getOwner() {
        Class r02 = this.owner;
        if (r02 != null) goto L6;
        return null;
    L6:
        if (this.isTopLevel == false) goto L9;
        y.f12982a.getClass();
        return new p(r02);
    L9:
        return y.a(r02);
    }

    @Override // I5.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract I5.b getReflected();

    @Override // I5.b
    public I5.k getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // I5.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // I5.b
    public I5.l getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // I5.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // I5.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // I5.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
