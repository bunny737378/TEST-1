package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cv7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public cv7(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv7)) {
            return false;
        }
        cv7 cv7Var = (cv7) obj;
        return Float.compare(this.a, cv7Var.a) == 0 && Float.compare(this.b, cv7Var.b) == 0 && Float.compare(this.c, cv7Var.c) == 0 && Float.compare(this.d, cv7Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("LineSpacing(gap=", this.a, ", clearance=", this.b, ", marker=");
        sbT.append(this.c);
        sbT.append(", nudge=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
