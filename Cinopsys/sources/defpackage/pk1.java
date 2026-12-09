package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pk1 {
    public final float a;
    public final w06 b;
    public final float c;
    public final w06 d;

    public pk1(float f, w06 w06Var, float f2, w06 w06Var2) {
        this.a = f;
        this.b = w06Var;
        this.c = f2;
        this.d = w06Var2;
    }

    public final w06 a() {
        return this.d;
    }

    public final float b() {
        return this.c;
    }

    public final w06 c() {
        return this.b;
    }

    public final float d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk1)) {
            return false;
        }
        pk1 pk1Var = (pk1) obj;
        return Float.compare(this.a, pk1Var.a) == 0 && this.b.equals(pk1Var.b) && Float.compare(this.c, pk1Var.c) == 0 && this.d.equals(pk1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fk2.b(this.c, (this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "BlurTopologyTransition(belowScale=" + this.a + ", belowPlan=" + this.b + ", aboveScale=" + this.c + ", abovePlan=" + this.d + ")";
    }
}
