package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m9 {
    public final s6 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final Object i;

    public m9(s6 s6Var, int i, int i2, int i3, int i4, String str, Integer num, Integer num2, Object obj) {
        obj.getClass();
        this.a = s6Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = str;
        this.g = num;
        this.h = num2;
        this.i = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9)) {
            return false;
        }
        m9 m9Var = (m9) obj;
        return this.a == m9Var.a && this.b == m9Var.b && this.c == m9Var.c && this.d == m9Var.d && this.e == m9Var.e && e77.i(this.f, m9Var.f) && e77.i(this.g, m9Var.g) && e77.i(this.h, m9Var.h) && e77.i(this.i, m9Var.i);
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        String str = this.f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        return this.i.hashCode() + ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AchievementUnlock(achievement=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", to=");
        lra.B(sb, this.c, ", value=", this.d, ", more=");
        fk2.u(this.e, ", title=", this.f, ", season=", sb);
        fk2.y(sb, this.g, ", episode=", this.h, ", origin=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
