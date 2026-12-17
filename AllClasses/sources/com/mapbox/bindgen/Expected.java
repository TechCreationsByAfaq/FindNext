package com.mapbox.bindgen;

/* loaded from: classes.dex */
public class Expected<E, V> {
    private final E error;
    private final V value;

    @FunctionalInterface
    public interface Action<T> {
        void run(T r12);
    }

    @FunctionalInterface
    public interface Transformer<T, R> {
        R invoke(T r12);
    }

    public Expected(E r12, V r22) {
        this.value = r22;
        this.error = r12;
    }

    public <R> R fold(Transformer<E, R> r22, Transformer<V, R> r32) {
        if (isValue() == false) goto L7;
        return r32.invoke(getValue());
    L7:
        return r22.invoke(getError());
    }

    public E getError() {
        return this.error;
    }

    public V getValue() {
        return this.value;
    }

    public V getValueOrElse(Transformer<E, V> r22) {
        if (isValue() == false) goto L7;
        return getValue();
    L7:
        return r22.invoke(getError());
    }

    public boolean isError() {
        return !isValue();
    }

    public boolean isValue() {
        if (this.value == null) goto L5;
        return true;
    L5:
        return false;
    }

    public <E1, V1> Expected<E1, V1> map(Transformer<E, E1> r22, Transformer<V, V1> r32) {
        if (isValue() == false) goto L7;
        return ExpectedFactory.createValue(r32.invoke(getValue()));
    L7:
        return ExpectedFactory.createError(r22.invoke(getError()));
    }

    public <E1> Expected<E1, V> mapError(Transformer<E, E1> r22) {
        if (isValue() == false) goto L7;
        return ExpectedFactory.createValue(getValue());
    L7:
        return ExpectedFactory.createError(r22.invoke(getError()));
    }

    public <V1> Expected<E, V1> mapValue(Transformer<V, V1> r22) {
        if (isValue() == false) goto L7;
        return ExpectedFactory.createValue(r22.invoke(getValue()));
    L7:
        return ExpectedFactory.createError(getError());
    }

    public Expected<E, V> onError(Action<E> r22) {
        if (isError() == false) goto L5;
        r22.run(getError());
    L5:
        return this;
    }

    public Expected<E, V> onValue(Action<V> r22) {
        if (isValue() == false) goto L5;
        r22.run(getValue());
    L5:
        return this;
    }
}
