package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n48 implements i9e {
    public final i9e a;

    public n48(i9e i9eVar) {
        this.a = i9eVar;
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        Integer numG0 = edg.G0(10, str);
        if (numG0 == null) {
            return -3;
        }
        if (numG0.intValue() < 0) {
            numG0 = null;
        }
        if (numG0 != null) {
            return numG0.intValue();
        }
        return -3;
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return idg.F;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n48)) {
            return false;
        }
        n48 n48Var = (n48) obj;
        return e77.i(this.a, n48Var.a) && e77.i(a(), n48Var.a());
    }

    @Override // defpackage.i9e
    public final int f() {
        return 1;
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        qt.Q(i, a());
        return String.valueOf(i);
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        qt.Q(i, a());
        return mp4.q;
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        qt.Q(i, a());
        return this.a;
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        qt.Q(i, a());
        return false;
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
