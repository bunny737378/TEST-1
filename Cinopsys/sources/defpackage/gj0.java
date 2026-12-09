package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gj0 implements hj0 {
    public final h3b a;
    public final lfg b;

    public gj0(h3b h3bVar, lfg lfgVar) {
        this.a = h3bVar;
        this.b = lfgVar;
    }

    @Override // defpackage.hj0
    public final h3b a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj0)) {
            return false;
        }
        gj0 gj0Var = (gj0) obj;
        return this.a.equals(gj0Var.a) && this.b.equals(gj0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.a + ", result=" + this.b + ")";
    }
}
