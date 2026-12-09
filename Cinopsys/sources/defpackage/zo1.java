package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zo1 implements e4h {
    public final pie a;
    public final float b;

    public zo1(pie pieVar, float f) {
        this.a = pieVar;
        this.b = f;
    }

    @Override // defpackage.e4h
    public final float a() {
        return this.b;
    }

    @Override // defpackage.e4h
    public final long b() {
        float[] fArr = in2.a;
        return rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
    }

    @Override // defpackage.e4h
    public final xo1 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo1)) {
            return false;
        }
        zo1 zo1Var = (zo1) obj;
        return this.a.equals(zo1Var.a) && Float.compare(this.b, zo1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.a + ", alpha=" + this.b + ")";
    }
}
