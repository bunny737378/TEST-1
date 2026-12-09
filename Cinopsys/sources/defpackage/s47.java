package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class s47 implements Iterable, zc7 {
    public final int q;
    public final int t;
    public final int u;

    public s47(int i, int i2, int i3) {
        if (i3 == 0) {
            ds.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ds.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.q = i;
        this.t = ul8.D(i, i2, i3);
        this.u = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s47)) {
            return false;
        }
        if (isEmpty() && ((s47) obj).isEmpty()) {
            return true;
        }
        s47 s47Var = (s47) obj;
        return this.q == s47Var.q && this.t == s47Var.t && this.u == s47Var.u;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.q * 31) + this.t) * 31) + this.u;
    }

    public boolean isEmpty() {
        int i = this.t;
        int i2 = this.u;
        int i3 = this.q;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t47(this.q, this.t, this.u);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.q;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
