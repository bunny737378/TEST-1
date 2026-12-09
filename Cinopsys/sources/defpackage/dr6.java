package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dr6 {
    public final mge a;
    public final ak b;

    public dr6(mge mgeVar, ak akVar) {
        this.a = mgeVar;
        this.b = akVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr6)) {
            return false;
        }
        dr6 dr6Var = (dr6) obj;
        return this.a == dr6Var.a && this.b == dr6Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HubScope(home=" + this.a + ", advanced=" + this.b + ")";
    }
}
