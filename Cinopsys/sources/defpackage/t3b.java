package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t3b implements x30 {
    public final int b;
    public final int c;
    public final long d;
    public final h4h e;
    public final pjb f;
    public final yu7 g;
    public final int h;
    public final int i;
    public final e5h j;

    public t3b(int i, int i2, long j, h4h h4hVar, pjb pjbVar, yu7 yu7Var, int i3, int i4, e5h e5hVar) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = h4hVar;
        this.f = pjbVar;
        this.g = yu7Var;
        this.h = i3;
        this.i = i4;
        this.j = e5hVar;
        if (e6h.a(j, qt.M(Float.NaN, 0L))) {
            return;
        }
        if (e6h.c(j) >= 0.0f) {
            return;
        }
        k17.c("lineHeight can't be negative (" + e6h.c(j) + ")");
    }

    public final t3b a(t3b t3bVar) {
        return t3bVar == null ? this : u3b.a(this, t3bVar.b, t3bVar.c, t3bVar.d, t3bVar.e, t3bVar.f, t3bVar.g, t3bVar.h, t3bVar.i, t3bVar.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3b)) {
            return false;
        }
        t3b t3bVar = (t3b) obj;
        return this.b == t3bVar.b && this.c == t3bVar.c && e6h.a(this.d, t3bVar.d) && e77.i(this.e, t3bVar.e) && e77.i(this.f, t3bVar.f) && e77.i(this.g, t3bVar.g) && this.h == t3bVar.h && this.i == t3bVar.i && e77.i(this.j, t3bVar.j);
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.b(this.c, Integer.hashCode(this.b) * 31, 31), 31, this.d);
        h4h h4hVar = this.e;
        int iHashCode = (iD + (h4hVar != null ? h4hVar.hashCode() : 0)) * 31;
        pjb pjbVar = this.f;
        int iHashCode2 = (iHashCode + (pjbVar != null ? pjbVar.hashCode() : 0)) * 31;
        yu7 yu7Var = this.g;
        int iB = bjb.b(this.i, bjb.b(this.h, (iHashCode2 + (yu7Var != null ? yu7Var.hashCode() : 0)) * 31, 31), 31);
        e5h e5hVar = this.j;
        return iB + (e5hVar != null ? e5hVar.hashCode() : 0);
    }

    public final String toString() {
        String strB = xyg.b(this.b);
        String strA = n0h.a(this.c);
        String strE = e6h.e(this.d);
        String strA2 = ku7.a(this.h);
        String strA3 = fr6.a(this.i);
        StringBuilder sbT = tb2.t("ParagraphStyle(textAlign=", strB, ", textDirection=", strA, ", lineHeight=");
        sbT.append(strE);
        sbT.append(", textIndent=");
        sbT.append(this.e);
        sbT.append(", platformStyle=");
        sbT.append(this.f);
        sbT.append(", lineHeightStyle=");
        sbT.append(this.g);
        sbT.append(", lineBreak=");
        tb2.A(sbT, strA2, ", hyphens=", strA3, ", textMotion=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }

    public t3b(int i, h4h h4hVar, int i2) {
        this((i2 & 1) != 0 ? 0 : i, 0, qt.M(Float.NaN, 0L), (i2 & 8) != 0 ? null : h4hVar, null, null, 0, 0, null);
    }
}
