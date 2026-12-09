package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e95 {
    public final float a;
    public final float b;
    public final float c;

    public e95(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e95)) {
            return false;
        }
        e95 e95Var = (e95) obj;
        return Float.compare(this.a, e95Var.a) == 0 && Float.compare(this.b, e95Var.b) == 0 && Float.compare(this.c, e95Var.c) == 0;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31)) * 31) + 1061997773;
    }

    public final String toString() {
        return bvc.k(cg5.t("FestiveFlyby(x=", this.a, ", y=", this.b, ", rotation="), this.c, ", alpha=0.8)");
    }
}
