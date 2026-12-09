package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b8a {
    public final wv0 a;
    public final boolean b;
    public final mx6 c;
    public final tdb d;
    public final fq1 e;
    public final ll8 f;
    public final gx4 g;
    public final wib h;
    public final int i;
    public final int j;

    public b8a(wv0 wv0Var, boolean z, mx6 mx6Var, tdb tdbVar, fq1 fq1Var, ll8 ll8Var, gx4 gx4Var, wib wibVar, int i, int i2) {
        wv0Var.getClass();
        mx6Var.getClass();
        this.a = wv0Var;
        this.b = z;
        this.c = mx6Var;
        this.d = tdbVar;
        this.e = fq1Var;
        this.f = ll8Var;
        this.g = gx4Var;
        this.h = wibVar;
        this.i = i;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8a)) {
            return false;
        }
        b8a b8aVar = (b8a) obj;
        return this.a == b8aVar.a && this.b == b8aVar.b && e77.i(this.c, b8aVar.c) && this.d.equals(b8aVar.d) && e77.i(this.e, b8aVar.e) && e77.i(this.f, b8aVar.f) && e77.i(this.g, b8aVar.g) && e77.i(this.h, b8aVar.h) && this.i == b8aVar.i && this.j == b8aVar.j;
    }

    public final int hashCode() {
        int iF = fk2.f(this.d, fk2.d(this.c, tb2.d(this.a.hashCode() * 31, 31, this.b), 31), 31);
        fq1 fq1Var = this.e;
        int iHashCode = (iF + (fq1Var == null ? 0 : fq1Var.hashCode())) * 31;
        ll8 ll8Var = this.f;
        int iHashCode2 = (iHashCode + (ll8Var == null ? 0 : ll8Var.hashCode())) * 31;
        gx4 gx4Var = this.g;
        int iHashCode3 = (iHashCode2 + (gx4Var == null ? 0 : gx4Var.hashCode())) * 31;
        wib wibVar = this.h;
        return Integer.hashCode(this.j) + bjb.b(this.i, (iHashCode3 + (wibVar != null ? wibVar.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NeedsAttentionState(backend=");
        sb.append(this.a);
        sb.append(", loaded=");
        sb.append(this.b);
        sb.append(", sections=");
        sb.append(this.c);
        sb.append(", suggestions=");
        sb.append(this.d);
        sb.append(", bulk=");
        sb.append(this.e);
        sb.append(", match=");
        sb.append(this.f);
        sb.append(", episodes=");
        sb.append(this.g);
        sb.append(", placement=");
        sb.append(this.h);
        sb.append(", undoToken=");
        return cg5.p(sb, this.i, ", undoCount=", this.j, ")");
    }
}
