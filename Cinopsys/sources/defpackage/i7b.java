package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i7b extends l7b {
    public final float c;
    public final float d;

    public i7b(float f, float f2) {
        super(1);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7b)) {
            return false;
        }
        i7b i7bVar = (i7b) obj;
        return Float.compare(this.c, i7bVar.c) == 0 && Float.compare(this.d, i7bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("RelativeReflectiveQuadTo(dx=", this.c, ", dy=", this.d, ")");
    }
}
