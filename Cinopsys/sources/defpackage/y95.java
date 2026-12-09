package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y95 {
    public final String a;
    public final String b;
    public final ea8 c;
    public final r85 d;
    public final v85 e;
    public final m95 f;
    public final int g;
    public final float h;
    public final float i;
    public final boolean j;
    public final List k;
    public final v85 l;

    public y95(String str, String str2, ea8 ea8Var, r85 r85Var, v85 v85Var, m95 m95Var, int i, float f, float f2, boolean z, List list, v85 v85Var2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = ea8Var;
        this.d = r85Var;
        this.e = v85Var;
        this.f = m95Var;
        this.g = i;
        this.h = f;
        this.i = f2;
        this.j = z;
        this.k = list;
        this.l = v85Var2;
    }

    public final ea8 a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y95)) {
            return false;
        }
        y95 y95Var = (y95) obj;
        return e77.i(this.a, y95Var.a) && e77.i(this.b, y95Var.b) && this.c.equals(y95Var.c) && e77.i(this.d, y95Var.d) && this.e == y95Var.e && this.f == y95Var.f && this.g == y95Var.g && Float.compare(this.h, y95Var.h) == 0 && Float.compare(this.i, y95Var.i) == 0 && this.j == y95Var.j && this.k.equals(y95Var.k) && this.l == y95Var.l;
    }

    public final int hashCode() {
        int iHashCode = (this.c.q.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31;
        r85 r85Var = this.d;
        int iF = bjb.f(tb2.d(fk2.b(this.i, fk2.b(this.h, bjb.b(this.g, (this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (r85Var == null ? 0 : r85Var.hashCode())) * 31)) * 31)) * 31, 31), 31), 31), 31, this.j), 31, this.k);
        v85 v85Var = this.l;
        return iF + (v85Var != null ? v85Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FestiveTheme(id=", this.a, ", name=", this.b, ", endsOn=");
        sbT.append(this.c);
        sbT.append(", accent=");
        sbT.append(this.d);
        sbT.append(", sprite=");
        sbT.append(this.e);
        sbT.append(", motion=");
        sbT.append(this.f);
        sbT.append(", count=");
        sbT.append(this.g);
        sbT.append(", tilt=");
        sbT.append(this.h);
        sbT.append(", glow=");
        sbT.append(this.i);
        sbT.append(", flicker=");
        sbT.append(this.j);
        sbT.append(", palette=");
        sbT.append(this.k);
        sbT.append(", flyby=");
        sbT.append(this.l);
        sbT.append(")");
        return sbT.toString();
    }
}
