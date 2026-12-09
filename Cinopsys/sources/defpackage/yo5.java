package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yo5 implements zo5 {
    public final elc a;
    public final chc b;

    public yo5(elc elcVar, chc chcVar) {
        elcVar.getClass();
        chcVar.getClass();
        this.a = elcVar;
        this.b = chcVar;
    }

    public final chc a() {
        return this.b;
    }

    public final elc b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo5)) {
            return false;
        }
        yo5 yo5Var = (yo5) obj;
        return e77.i(this.a, yo5Var.a) && e77.i(this.b, yo5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ran(push=" + this.a + ", pull=" + this.b + ")";
    }
}
