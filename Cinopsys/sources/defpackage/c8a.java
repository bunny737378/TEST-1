package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c8a {
    public final Map a;
    public final fq1 b;
    public final tdb c;
    public final ll8 d;
    public final gx4 e;
    public final wib f;
    public final int g;
    public final int h;

    public c8a(Map map, fq1 fq1Var, tdb tdbVar, ll8 ll8Var, gx4 gx4Var, wib wibVar, int i, int i2) {
        this.a = map;
        this.b = fq1Var;
        this.c = tdbVar;
        this.d = ll8Var;
        this.e = gx4Var;
        this.f = wibVar;
        this.g = i;
        this.h = i2;
    }

    public static c8a a(c8a c8aVar, Map map, fq1 fq1Var, tdb tdbVar, ll8 ll8Var, gx4 gx4Var, wib wibVar, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            map = c8aVar.a;
        }
        Map map2 = map;
        if ((i3 & 2) != 0) {
            fq1Var = c8aVar.b;
        }
        fq1 fq1Var2 = fq1Var;
        if ((i3 & 4) != 0) {
            tdbVar = c8aVar.c;
        }
        tdb tdbVar2 = tdbVar;
        if ((i3 & 8) != 0) {
            ll8Var = c8aVar.d;
        }
        ll8 ll8Var2 = ll8Var;
        if ((i3 & 16) != 0) {
            gx4Var = c8aVar.e;
        }
        gx4 gx4Var2 = gx4Var;
        if ((i3 & 32) != 0) {
            wibVar = c8aVar.f;
        }
        wib wibVar2 = wibVar;
        int i4 = (i3 & 64) != 0 ? c8aVar.g : i;
        int i5 = (i3 & 128) != 0 ? c8aVar.h : i2;
        c8aVar.getClass();
        tdbVar2.getClass();
        return new c8a(map2, fq1Var2, tdbVar2, ll8Var2, gx4Var2, wibVar2, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8a)) {
            return false;
        }
        c8a c8aVar = (c8a) obj;
        return this.a.equals(c8aVar.a) && e77.i(this.b, c8aVar.b) && this.c.equals(c8aVar.c) && e77.i(this.d, c8aVar.d) && e77.i(this.e, c8aVar.e) && e77.i(this.f, c8aVar.f) && this.g == c8aVar.g && this.h == c8aVar.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        fq1 fq1Var = this.b;
        int iF = fk2.f(this.c, (iHashCode + (fq1Var == null ? 0 : fq1Var.hashCode())) * 31, 31);
        ll8 ll8Var = this.d;
        int iHashCode2 = (iF + (ll8Var == null ? 0 : ll8Var.hashCode())) * 31;
        gx4 gx4Var = this.e;
        int iHashCode3 = (iHashCode2 + (gx4Var == null ? 0 : gx4Var.hashCode())) * 31;
        wib wibVar = this.f;
        return Integer.hashCode(this.h) + bjb.b(this.g, (iHashCode3 + (wibVar != null ? wibVar.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ephemeral(retrying=");
        sb.append(this.a);
        sb.append(", bulk=");
        sb.append(this.b);
        sb.append(", suggestions=");
        sb.append(this.c);
        sb.append(", match=");
        sb.append(this.d);
        sb.append(", episodes=");
        sb.append(this.e);
        sb.append(", placement=");
        sb.append(this.f);
        sb.append(", undoToken=");
        return cg5.p(sb, this.g, ", undoCount=", this.h, ")");
    }
}
