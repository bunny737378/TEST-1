package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class on2 {
    public final float a;
    public final float b;
    public final float c;

    public on2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on2)) {
            return false;
        }
        on2 on2Var = (on2) obj;
        return Float.compare(this.a, on2Var.a) == 0 && Float.compare(this.b, on2Var.b) == 0 && Float.compare(this.c, on2Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bvc.k(cg5.t("ColumnBands(top=", this.a, ", plot=", this.b, ", bottom="), this.c, ")");
    }
}
