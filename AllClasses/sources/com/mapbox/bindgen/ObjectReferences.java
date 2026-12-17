package com.mapbox.bindgen;

import f5.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
class ObjectReferences {
    private ArrayList<Object> additionalReferences;
    private Object mainReference;
    private int referenceCount;

    public ObjectReferences(Object r22) {
        this.additionalReferences = null;
        this.mainReference = r22;
        this.referenceCount = 1;
    }

    private void deleteAdditionalReference(int r32) {
        int r33 = r32 - 1;
        ArrayList<Object> r02 = this.additionalReferences;
        if (r02 == null) goto L11;
        if (r33 >= r02.size()) goto L11;
        if (this.additionalReferences.get(r33) == null) goto L12;
        this.referenceCount--;
        this.additionalReferences.set(r33, null);
        return;
    L12:
        return;
    L11:
        throw new IndexOutOfBoundsException(f.q(r33, "Attempted to delete an invalid reference index: "));
    }

    private void deleteMainReference() {
        if (this.mainReference == null) goto L6;
        this.referenceCount--;
        this.mainReference = null;
        return;
    }

    public int addAdditional(Object r32) {
        this.referenceCount++;
        if (this.additionalReferences != null) goto L5;
        this.additionalReferences = new ArrayList(3);
    L5:
        this.additionalReferences.add(r32);
        return this.additionalReferences.size();
    }

    public void delete(int r12) {
        if (r12 != 0) goto L4;
        deleteMainReference();
        return;
    L4:
        if (r12 <= 0) goto L8;
        deleteAdditionalReference(r12);
        return;
    }

    public Object get(int r32) {
        if (r32 == 0) goto L4;
        if (r32 >= 0) goto L8;
        return null;
    L8:
        int r33 = r32 - 1;
        ArrayList<Object> r02 = this.additionalReferences;
        if (r02 == null) goto L15;
        if (r33 >= r02.size()) goto L15;
        return this.additionalReferences.get(r33);
    L15:
        throw new IndexOutOfBoundsException(f.q(r33, "Attempted to access an invalid reference index: "));
    L4:
        return this.mainReference;
    }

    public int getReferenceCount() {
        return this.referenceCount;
    }
}
