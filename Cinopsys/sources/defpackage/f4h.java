package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f4h {
    public static final f4h c = new f4h(1.0f, 0.0f);
    public final float a;
    public final float b;

    public f4h(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4h)) {
            return false;
        }
        f4h f4hVar = (f4h) obj;
        return this.a == f4hVar.a && this.b == f4hVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("TextGeometricTransform(scaleX=", this.a, ", skewX=", this.b, ")");
    }
}
