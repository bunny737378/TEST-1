package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kba implements nba {
    public final w81 a;
    public final Integer b;
    public final int c;
    public final Float d;
    public final w81 e;

    public kba(w81 w81Var, Integer num, int i, Float f, w81 w81Var2) {
        w81Var.getClass();
        w81Var2.getClass();
        this.a = w81Var;
        this.b = num;
        this.c = i;
        this.d = f;
        this.e = w81Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kba)) {
            return false;
        }
        kba kbaVar = (kba) obj;
        return this.a == kbaVar.a && e77.i(this.b, kbaVar.b) && this.c == kbaVar.c && e77.i(this.d, kbaVar.d) && this.e == kbaVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iB = bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        Float f = this.d;
        return this.e.hashCode() + ((iB + (f != null ? f.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Climbing(next=" + this.a + ", value=" + this.b + ", goal=" + this.c + ", fraction=" + this.d + ", color=" + this.e + ")";
    }
}
