package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rc5 {
    public final mx6 a;
    public final mx6 b;
    public final ti2 c;
    public final u47 d;
    public final u47 e;
    public final mx6 f;
    public final mx6 g;
    public final mx6 h;
    public final mx6 i;
    public final mx6 j;
    public final mx6 k;

    /* JADX WARN: Illegal instructions before constructor call */
    public rc5(v2 v2Var, v2 v2Var2, ti2 ti2Var, u47 u47Var, u47 u47Var2, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, mx6 mx6Var5, mx6 mx6Var6, int i) {
        int i2 = i & 1;
        dvf dvfVar = dvf.t;
        this(i2 != 0 ? dvfVar : v2Var, (i & 2) != 0 ? dvfVar : v2Var2, (i & 4) != 0 ? null : ti2Var, (i & 8) != 0 ? null : u47Var, (i & 16) != 0 ? null : u47Var2, (i & 32) != 0 ? dvfVar : mx6Var, (i & 64) != 0 ? dvfVar : mx6Var2, (i & 128) != 0 ? dvfVar : mx6Var3, (i & 256) != 0 ? dvfVar : mx6Var4, (i & 512) != 0 ? dvfVar : mx6Var5, (i & 1024) != 0 ? dvfVar : mx6Var6);
    }

    public static rc5 a(rc5 rc5Var, v2 v2Var, v2 v2Var2, ti2 ti2Var, u47 u47Var, u47 u47Var2, v2 v2Var3, v2 v2Var4, v2 v2Var5, v2 v2Var6, v2 v2Var7, v2 v2Var8, int i) {
        mx6 mx6Var = v2Var;
        if ((i & 1) != 0) {
            mx6Var = rc5Var.a;
        }
        mx6 mx6Var2 = mx6Var;
        mx6 mx6Var3 = v2Var2;
        if ((i & 2) != 0) {
            mx6Var3 = rc5Var.b;
        }
        mx6 mx6Var4 = mx6Var3;
        if ((i & 4) != 0) {
            ti2Var = rc5Var.c;
        }
        ti2 ti2Var2 = ti2Var;
        u47 u47Var3 = (i & 8) != 0 ? rc5Var.d : u47Var;
        u47 u47Var4 = (i & 16) != 0 ? rc5Var.e : u47Var2;
        mx6 mx6Var5 = (i & 32) != 0 ? rc5Var.f : v2Var3;
        mx6 mx6Var6 = (i & 64) != 0 ? rc5Var.g : v2Var4;
        mx6 mx6Var7 = (i & 128) != 0 ? rc5Var.h : v2Var5;
        mx6 mx6Var8 = (i & 256) != 0 ? rc5Var.i : v2Var6;
        mx6 mx6Var9 = (i & 512) != 0 ? rc5Var.j : v2Var7;
        mx6 mx6Var10 = (i & 1024) != 0 ? rc5Var.k : v2Var8;
        rc5Var.getClass();
        mx6Var2.getClass();
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        mx6Var7.getClass();
        mx6Var8.getClass();
        mx6Var9.getClass();
        mx6Var10.getClass();
        return new rc5(mx6Var2, mx6Var4, ti2Var2, u47Var3, u47Var4, mx6Var5, mx6Var6, mx6Var7, mx6Var8, mx6Var9, mx6Var10);
    }

    public final int b() {
        int i = this.c != null ? 1 : 0;
        if (this.d != null) {
            i++;
        }
        if (this.e != null) {
            i++;
        }
        if (!this.f.isEmpty()) {
            i++;
        }
        if (!this.g.isEmpty()) {
            i++;
        }
        if (!this.h.isEmpty()) {
            i++;
        }
        if (!this.i.isEmpty()) {
            i++;
        }
        if (!this.j.isEmpty()) {
            i++;
        }
        return !this.k.isEmpty() ? i + 1 : i;
    }

    public final boolean c() {
        return (this.a.isEmpty() && this.b.isEmpty() && this.c == null && this.d == null && this.e == null && this.f.isEmpty() && this.g.isEmpty() && this.h.isEmpty() && this.i.isEmpty() && this.j.isEmpty() && this.k.isEmpty()) ? false : true;
    }

    public final String d() {
        pw7 pw7VarW = bn1.w();
        ti2 ti2Var = this.c;
        if (ti2Var != null) {
            pw7VarW.add("rating=" + Float.valueOf(ti2Var.a) + "," + Float.valueOf(ti2Var.b));
        }
        u47 u47Var = this.d;
        if (u47Var != null) {
            pw7VarW.add("year=" + u47Var.q + "," + u47Var.t);
        }
        u47 u47Var2 = this.e;
        if (u47Var2 != null) {
            pw7VarW.add("runtime=" + u47Var2.q + "," + u47Var2.t);
        }
        if (!this.f.isEmpty()) {
            pw7VarW.add("languages=".concat(ql2.R0(this.f, ",", null, null, null, 62)));
        }
        if (!this.g.isEmpty()) {
            pw7VarW.add("countries=".concat(ql2.R0(this.g, ",", null, null, null, 62)));
        }
        if (!this.h.isEmpty()) {
            pw7VarW.add("certifications=".concat(ql2.R0(this.h, ",", null, null, null, 62)));
        }
        if (!this.i.isEmpty()) {
            pw7VarW.add("statuses=".concat(ql2.R0(this.i, ",", null, null, null, 62)));
        }
        if (!this.j.isEmpty()) {
            pw7VarW.add("episodeTypes=".concat(ql2.R0(this.j, ",", null, null, null, 62)));
        }
        if (!this.k.isEmpty()) {
            pw7VarW.add("providers=".concat(ql2.R0(this.k, ",", null, null, null, 62)));
        }
        return ql2.R0(bn1.n(pw7VarW), "|", null, null, null, 62);
    }

    public final zi8 e() {
        zi8 zi8Var = new zi8();
        if (!this.a.isEmpty()) {
            zi8Var.put("genres", ql2.R0(this.a, ",", null, null, null, 62));
        }
        ti2 ti2Var = this.c;
        if (ti2Var != null) {
            zi8Var.put("ratings", ((int) (ti2Var.a * 10.0f)) + "-" + ((int) (ti2Var.b * 10.0f)));
        }
        u47 u47Var = this.d;
        if (u47Var != null) {
            zi8Var.put("years", u47Var.q + "-" + u47Var.t);
        }
        u47 u47Var2 = this.e;
        if (u47Var2 != null) {
            zi8Var.put("runtimes", u47Var2.q + "-" + u47Var2.t);
        }
        if (!this.f.isEmpty()) {
            zi8Var.put("languages", ql2.R0(this.f, ",", null, null, null, 62));
        }
        if (!this.g.isEmpty()) {
            zi8Var.put("countries", ql2.R0(this.g, ",", null, null, null, 62));
        }
        if (!this.h.isEmpty()) {
            zi8Var.put("certifications", ql2.R0(this.h, ",", null, null, null, 62));
        }
        if (!this.i.isEmpty()) {
            zi8Var.put("statuses", ql2.R0(this.i, ",", null, null, null, 62));
        }
        if (!this.j.isEmpty()) {
            zi8Var.put("episode_types", ql2.R0(this.j, ",", null, null, null, 62));
        }
        return zi8Var.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc5)) {
            return false;
        }
        rc5 rc5Var = (rc5) obj;
        return e77.i(this.a, rc5Var.a) && e77.i(this.b, rc5Var.b) && e77.i(this.c, rc5Var.c) && e77.i(this.d, rc5Var.d) && e77.i(this.e, rc5Var.e) && e77.i(this.f, rc5Var.f) && e77.i(this.g, rc5Var.g) && e77.i(this.h, rc5Var.h) && e77.i(this.i, rc5Var.i) && e77.i(this.j, rc5Var.j) && e77.i(this.k, rc5Var.k);
    }

    public final zi8 f() {
        dvf dvfVar = dvf.t;
        return a(this, null, null, null, null, null, dvfVar, null, null, null, dvfVar, null, 1495).e();
    }

    public final rc5 g() {
        return a(this, ayc.k0(dr4.Z(this.a)), null, null, null, null, null, ayc.k0(dr4.Z(this.g)), ayc.k0(dr4.Z(this.h)), ayc.k0(dr4.Z(this.i)), null, null, 1598);
    }

    public final int hashCode() {
        int iD = fk2.d(this.b, this.a.hashCode() * 31, 31);
        ti2 ti2Var = this.c;
        int iHashCode = (iD + (ti2Var == null ? 0 : ti2Var.hashCode())) * 31;
        u47 u47Var = this.d;
        int iHashCode2 = (iHashCode + (u47Var == null ? 0 : u47Var.hashCode())) * 31;
        u47 u47Var2 = this.e;
        return this.k.hashCode() + fk2.d(this.j, fk2.d(this.i, fk2.d(this.h, fk2.d(this.g, fk2.d(this.f, (iHashCode2 + (u47Var2 != null ? u47Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterParams(genres=");
        sb.append(this.a);
        sb.append(", networkIds=");
        sb.append(this.b);
        sb.append(", ratingRange=");
        sb.append(this.c);
        sb.append(", yearRange=");
        sb.append(this.d);
        sb.append(", runtimeRange=");
        sb.append(this.e);
        sb.append(", languages=");
        sb.append(this.f);
        sb.append(", countries=");
        fk2.w(sb, this.g, ", certifications=", this.h, ", statuses=");
        fk2.w(sb, this.i, ", episodeTypes=", this.j, ", providerIds=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }

    public rc5(mx6 mx6Var, mx6 mx6Var2, ti2 ti2Var, u47 u47Var, u47 u47Var2, mx6 mx6Var3, mx6 mx6Var4, mx6 mx6Var5, mx6 mx6Var6, mx6 mx6Var7, mx6 mx6Var8) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        mx6Var7.getClass();
        mx6Var8.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = ti2Var;
        this.d = u47Var;
        this.e = u47Var2;
        this.f = mx6Var3;
        this.g = mx6Var4;
        this.h = mx6Var5;
        this.i = mx6Var6;
        this.j = mx6Var7;
        this.k = mx6Var8;
    }
}
