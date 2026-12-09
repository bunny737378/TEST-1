package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z99 {
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;

    public z99(Integer num, Integer num2, Integer num3, Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
    }

    public static String a(Integer num, Integer num2, String str) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        int iIntValue = num2 != null ? num2.intValue() : 0;
        if (iIntValue >= num.intValue()) {
            return null;
        }
        return str + " sent=" + num + " updated=" + iIntValue;
    }

    public final void b(p99 p99Var, ef8 ef8Var, String str) {
        str.getClass();
        pw7 pw7VarW = bn1.w();
        String strA = a(this.a, p99Var != null ? p99Var.a : null, "movies");
        if (strA != null) {
            pw7VarW.add(strA);
        }
        String strA2 = a(this.b, p99Var != null ? p99Var.b : null, "shows");
        if (strA2 != null) {
            pw7VarW.add(strA2);
        }
        String strA3 = a(this.c, p99Var != null ? p99Var.c : null, "seasons");
        if (strA3 != null) {
            pw7VarW.add(strA3);
        }
        String strA4 = a(this.d, p99Var != null ? p99Var.d : null, "episodes");
        if (strA4 != null) {
            pw7VarW.add(strA4);
        }
        pw7 pw7VarN = bn1.n(pw7VarW);
        if (pw7VarN.isEmpty()) {
            return;
        }
        ef8Var.b(str + " wrote fewer rows than sent — " + ql2.R0(pw7VarN, null, null, null, null, 63) + ". Nested form rejected?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z99)) {
            return false;
        }
        z99 z99Var = (z99) obj;
        return this.a.equals(z99Var.a) && e77.i(this.b, z99Var.b) && e77.i(this.c, z99Var.c) && e77.i(this.d, z99Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(bvc.m("MdblistWriteExpectation(movies=", this.a, ", shows=", this.b, ", seasons="), this.c, ", episodes=", this.d, ")");
    }
}
