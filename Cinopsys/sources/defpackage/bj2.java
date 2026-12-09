package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bj2 {
    public static final bj2 e = new bj2(null, null, null, null);
    public final t5h a;
    public final sr9 b;
    public final e6h c;
    public final Boolean d;

    public bj2(t5h t5hVar, sr9 sr9Var, e6h e6hVar, Boolean bool) {
        this.a = t5hVar;
        this.b = sr9Var;
        this.c = e6hVar;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj2)) {
            return false;
        }
        bj2 bj2Var = (bj2) obj;
        return e77.i(this.a, bj2Var.a) && e77.i(this.b, bj2Var.b) && e77.i(this.c, bj2Var.c) && e77.i(this.d, bj2Var.d);
    }

    public final int hashCode() {
        t5h t5hVar = this.a;
        int iHashCode = (t5hVar == null ? 0 : t5hVar.hashCode()) * 31;
        sr9 sr9Var = this.b;
        int iHashCode2 = (iHashCode + (sr9Var == null ? 0 : sr9Var.hashCode())) * 31;
        e6h e6hVar = this.c;
        int iHashCode3 = (iHashCode2 + (e6hVar == null ? 0 : Long.hashCode(e6hVar.a))) * 31;
        Boolean bool = this.d;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "CodeBlockStyle(textStyle=" + this.a + ", modifier=" + this.b + ", padding=" + this.c + ", wordWrap=" + this.d + ")";
    }
}
