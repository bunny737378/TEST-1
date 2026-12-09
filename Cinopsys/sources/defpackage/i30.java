package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i30 extends j30 {
    public float a;
    public float b;
    public float c;
    public float d;

    public i30(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.j30
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.j30
    public final int b() {
        return 4;
    }

    @Override // defpackage.j30
    public final j30 c() {
        return new i30(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.j30
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.j30
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i30)) {
            return false;
        }
        i30 i30Var = (i30) obj;
        return i30Var.a == this.a && i30Var.b == this.b && i30Var.c == this.c && i30Var.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder sbT = cg5.t("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbT.append(f3);
        sbT.append(", v4 = ");
        sbT.append(f4);
        return sbT.toString();
    }
}
