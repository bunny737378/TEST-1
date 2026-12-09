package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qb1 {
    public final s6 a;
    public final int b;
    public final z8h c;
    public final Integer d;
    public final Integer e;

    public qb1(s6 s6Var, int i, z8h z8hVar, Integer num, Integer num2) {
        s6Var.getClass();
        this.a = s6Var;
        this.b = i;
        this.c = z8hVar;
        this.d = num;
        this.e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb1)) {
            return false;
        }
        qb1 qb1Var = (qb1) obj;
        return this.a == qb1Var.a && this.b == qb1Var.b && this.c == qb1Var.c && e77.i(this.d, qb1Var.d) && e77.i(this.e, qb1Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.b(this.b, this.a.hashCode() * 31, 31)) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeTile(achievement=");
        sb.append(this.a);
        sb.append(", tier=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", value=");
        sb.append(this.d);
        sb.append(", next=");
        return fk2.n(sb, this.e, ")");
    }
}
