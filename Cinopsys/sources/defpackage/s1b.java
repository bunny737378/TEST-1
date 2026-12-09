package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s1b implements q1b {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public s1b(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            h17.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.q1b
    public final float a() {
        return this.d;
    }

    @Override // defpackage.q1b
    public final float b(eh7 eh7Var) {
        return eh7Var == eh7.q ? this.a : this.c;
    }

    @Override // defpackage.q1b
    public final float c(eh7 eh7Var) {
        return eh7Var == eh7.q ? this.c : this.a;
    }

    @Override // defpackage.q1b
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s1b)) {
            return false;
        }
        s1b s1bVar = (s1b) obj;
        return cf4.c(this.a, s1bVar.a) && cf4.c(this.b, s1bVar.b) && cf4.c(this.c, s1bVar.c) && cf4.c(this.d, s1bVar.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strD = cf4.d(this.a);
        String strD2 = cf4.d(this.b);
        return cg5.r(tb2.t("PaddingValues(start=", strD, ", top=", strD2, ", end="), cf4.d(this.c), ", bottom=", cf4.d(this.d), ")");
    }
}
