package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a7b extends l7b {
    public final float c;
    public final float d;

    public a7b(float f, float f2) {
        super(1);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7b)) {
            return false;
        }
        a7b a7bVar = (a7b) obj;
        return Float.compare(this.c, a7bVar.c) == 0 && Float.compare(this.d, a7bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("ReflectiveQuadTo(x=", this.c, ", y=", this.d, ")");
    }
}
