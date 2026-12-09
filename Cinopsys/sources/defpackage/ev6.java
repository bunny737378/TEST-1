package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ev6 {
    public static final ev6 d = new ev6(0.0f, 0.0f, 1.0f);
    public final float a;
    public final float b;
    public final float c;

    public ev6(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean a() {
        return this.a == 0.0f && this.b == 0.0f && this.c == 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev6)) {
            return false;
        }
        ev6 ev6Var = (ev6) obj;
        return Float.compare(this.a, ev6Var.a) == 0 && Float.compare(this.b, ev6Var.b) == 0 && Float.compare(this.c, ev6Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bvc.k(cg5.t("ImagePlacement(x=", this.a, ", y=", this.b, ", zoom="), this.c, ")");
    }
}
