package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ov7 extends pv7 {
    public final String b;
    public final a5h c;
    public final x23 d;

    public ov7(String str, a5h a5hVar, x23 x23Var) {
        this.b = str;
        this.c = a5hVar;
        this.d = x23Var;
    }

    @Override // defpackage.pv7
    public final x23 a() {
        return this.d;
    }

    @Override // defpackage.pv7
    public final a5h b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov7)) {
            return false;
        }
        ov7 ov7Var = (ov7) obj;
        return e77.i(this.b, ov7Var.b) && e77.i(this.c, ov7Var.c) && e77.i(this.d, ov7Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        a5h a5hVar = this.c;
        int iHashCode2 = (iHashCode + (a5hVar != null ? a5hVar.hashCode() : 0)) * 31;
        x23 x23Var = this.d;
        return iHashCode2 + (x23Var != null ? x23Var.hashCode() : 0);
    }

    public final String toString() {
        return lra.p("LinkAnnotation.Url(url=", this.b, ")");
    }

    public /* synthetic */ ov7(String str, a5h a5hVar) {
        this(str, a5hVar, null);
    }
}
