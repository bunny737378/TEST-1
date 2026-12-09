package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class me0 implements Map.Entry {
    public final int q;
    public final /* synthetic */ ue0 t;

    public me0(ue0 ue0Var, int i) {
        this.t = ue0Var;
        this.q = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return k2a.z(getKey(), entry.getKey()) && k2a.z(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        int i = this.q;
        if (i < 0) {
            return null;
        }
        ue0 ue0Var = this.t;
        if (i < ue0Var.q) {
            return ue0Var.t[i << 1];
        }
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        int i;
        int i2 = this.q;
        if (i2 < 0) {
            return null;
        }
        ue0 ue0Var = this.t;
        if (i2 >= ue0Var.q || (i = (i2 << 1) + 1) < 0) {
            return null;
        }
        return ue0Var.t[i];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        ue0 ue0Var = this.t;
        int i = ue0Var.q;
        int i2 = this.q;
        if (i2 < 0 || i2 >= i) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = (i2 << 1) + 1;
        Object obj2 = i3 < 0 ? null : ue0Var.t[i3];
        ue0Var.t[i3] = obj;
        return obj2;
    }
}
