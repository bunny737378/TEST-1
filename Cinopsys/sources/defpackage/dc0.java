package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dc0 {
    public final int a;
    public final int b;
    public final Integer c;

    public dc0(int i, int i2, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc0)) {
            return false;
        }
        dc0 dc0Var = (dc0) obj;
        return this.a == dc0Var.a && this.b == dc0Var.b && e77.i(this.c, dc0Var.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return fk2.n(cg5.s(this.a, this.b, "AppUpdateDetails(availableVersionCode=", ", updatePriority=", ", clientVersionStalenessDays="), this.c, ")");
    }
}
