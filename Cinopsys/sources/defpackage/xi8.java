package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xi8 implements Map.Entry, cd7 {
    public final zi8 q;
    public final int t;
    public final int u;

    public xi8(zi8 zi8Var, int i) {
        zi8Var.getClass();
        this.q = zi8Var;
        this.t = i;
        this.u = zi8Var.z;
    }

    public final void a() {
        if (this.q.z != this.u) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return e77.i(entry.getKey(), getKey()) && e77.i(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.q.q[this.t];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.q.t;
        objArr.getClass();
        return objArr[this.t];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        zi8 zi8Var = this.q;
        zi8Var.c();
        Object[] objArr = zi8Var.t;
        if (objArr == null) {
            int length = zi8Var.q.length;
            if (length < 0) {
                ds.i("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            zi8Var.t = objArr;
        }
        int i = this.t;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
