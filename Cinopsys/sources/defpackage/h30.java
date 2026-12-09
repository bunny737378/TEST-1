package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h30 extends j30 {
    public float a;
    public float b;
    public float c;

    public h30(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.j30
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.j30
    public final int b() {
        return 3;
    }

    @Override // defpackage.j30
    public final j30 c() {
        return new h30(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.j30
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.j30
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h30)) {
            return false;
        }
        h30 h30Var = (h30) obj;
        return h30Var.a == this.a && h30Var.b == this.b && h30Var.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder sbT = cg5.t("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbT.append(f3);
        return sbT.toString();
    }
}
