package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eh {
    public final fh a;
    public final mx6 b;
    public final mx6 c;
    public final mx6 d;
    public final mx6 e;
    public final ea8 f;
    public final mx6 g;
    public final mx6 h;
    public final int i;
    public final kg7 j;

    public eh(fh fhVar, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, ea8 ea8Var, mx6 mx6Var5, mx6 mx6Var6, int i, kg7 kg7Var) {
        mx6Var4.getClass();
        this.a = fhVar;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = mx6Var3;
        this.e = mx6Var4;
        this.f = ea8Var;
        this.g = mx6Var5;
        this.h = mx6Var6;
        this.i = i;
        this.j = kg7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh)) {
            return false;
        }
        eh ehVar = (eh) obj;
        return this.a.equals(ehVar.a) && e77.i(this.b, ehVar.b) && e77.i(this.c, ehVar.c) && e77.i(this.d, ehVar.d) && e77.i(this.e, ehVar.e) && e77.i(this.f, ehVar.f) && e77.i(this.g, ehVar.g) && e77.i(this.h, ehVar.h) && this.i == ehVar.i && e77.i(this.j, ehVar.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mx6 mx6Var = this.b;
        int iHashCode2 = (iHashCode + (mx6Var == null ? 0 : mx6Var.hashCode())) * 31;
        mx6 mx6Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (mx6Var2 == null ? 0 : mx6Var2.hashCode())) * 31;
        mx6 mx6Var3 = this.d;
        int iD = fk2.d(this.e, (iHashCode3 + (mx6Var3 == null ? 0 : mx6Var3.hashCode())) * 31, 31);
        ea8 ea8Var = this.f;
        int iHashCode4 = (iD + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        mx6 mx6Var4 = this.g;
        int iHashCode5 = (iHashCode4 + (mx6Var4 == null ? 0 : mx6Var4.hashCode())) * 31;
        mx6 mx6Var5 = this.h;
        int iB = bjb.b(this.i, (iHashCode5 + (mx6Var5 == null ? 0 : mx6Var5.hashCode())) * 31, 31);
        kg7 kg7Var = this.j;
        return iB + (kg7Var != null ? kg7Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityStats(summary=");
        sb.append(this.a);
        sb.append(", monthCells=");
        sb.append(this.b);
        sb.append(", miniMonths=");
        fk2.w(sb, this.c, ", yearMatrix=", this.d, ", trend=");
        sb.append(this.e);
        sb.append(", firstDay=");
        sb.append(this.f);
        sb.append(", monthDays=");
        fk2.w(sb, this.g, ", yearMonthMinutes=", this.h, ", earlierPlays=");
        sb.append(this.i);
        sb.append(", lately=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
