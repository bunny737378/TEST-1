package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public s(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.a, sVar.a) == 0 && Float.compare(this.b, sVar.b) == 0 && Float.compare(this.c, sVar.c) == 0 && Float.compare(this.d, sVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AbsolutePixelPadding(start=" + this.a + ", end=" + this.b + ", top=" + this.c + ", bottom=" + this.d + ')';
    }
}
