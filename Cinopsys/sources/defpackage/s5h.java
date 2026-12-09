package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s5h {
    public final ym2 a;
    public final e6h b;
    public final no5 c;

    public s5h(ym2 ym2Var, e6h e6hVar, no5 no5Var, int i) {
        e6hVar = (i & 2) != 0 ? null : e6hVar;
        no5Var = (i & 4) != 0 ? null : no5Var;
        this.a = ym2Var;
        this.b = e6hVar;
        this.c = no5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5h)) {
            return false;
        }
        s5h s5hVar = (s5h) obj;
        return e77.i(this.a, s5hVar.a) && e77.i(this.b, s5hVar.b) && e77.i(this.c, s5hVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        e6h e6hVar = this.b;
        int iHashCode2 = (iHashCode + (e6hVar != null ? Long.hashCode(e6hVar.a) : 0)) * 31;
        no5 no5Var = this.c;
        return (iHashCode2 + (no5Var != null ? Integer.hashCode(no5Var.a) : 0)) * 923521;
    }

    public final String toString() {
        return "TextStyle(color=" + this.a + ", fontSize=" + this.b + ", fontWeight=" + this.c + ", fontStyle=null, textDecoration=null, textAlign=null, fontFamily=null)";
    }
}
