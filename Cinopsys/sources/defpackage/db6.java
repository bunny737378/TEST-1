package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class db6 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final byte e;
    public final int f;
    public final eh7 g;

    /* JADX WARN: Multi-variable type inference failed */
    public db6(float f, float f2, float f3, float f4, int i, int i2, eh7 eh7Var) {
        eh7Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = i2;
        this.g = eh7Var;
    }

    public final float a(int i) {
        return ((i / this.e) * this.c) + this.b;
    }

    public final float b() {
        return this.c - this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db6)) {
            return false;
        }
        db6 db6Var = (db6) obj;
        return Float.compare(this.a, db6Var.a) == 0 && Float.compare(this.b, db6Var.b) == 0 && Float.compare(this.c, db6Var.c) == 0 && Float.compare(this.d, db6Var.d) == 0 && this.e == db6Var.e && this.f == db6Var.f && this.g == db6Var.g;
    }

    public final int hashCode() {
        return this.g.hashCode() + bjb.b(this.f, bjb.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("HeatFrame(left=", this.a, ", top=", this.b, ", pitch=");
        tb2.z(sbT, this.c, ", gap=", this.d, ", columns=");
        lra.B(sbT, this.e, ", rows=", this.f, ", direction=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
