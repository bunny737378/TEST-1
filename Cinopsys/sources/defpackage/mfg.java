package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mfg implements qfg {
    public final qh9 a;
    public final List b;

    public mfg(qh9 qh9Var, List list) {
        qh9Var.getClass();
        this.a = qh9Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mfg)) {
            return false;
        }
        mfg mfgVar = (mfg) obj;
        return e77.i(this.a, mfgVar.a) && this.b.equals(mfgVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Confident(match=" + this.a + ", results=" + this.b + ")";
    }
}
