package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g30 extends j30 {
    public float a;
    public float b;

    public g30(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.j30
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // defpackage.j30
    public final int b() {
        return 2;
    }

    @Override // defpackage.j30
    public final j30 c() {
        return new g30(0.0f, 0.0f);
    }

    @Override // defpackage.j30
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // defpackage.j30
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g30)) {
            return false;
        }
        g30 g30Var = (g30) obj;
        return g30Var.a == this.a && g30Var.b == this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
