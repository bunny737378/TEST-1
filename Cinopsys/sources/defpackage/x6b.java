package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x6b extends l7b {
    public final float c;
    public final float d;

    public x6b(float f, float f2) {
        super(3);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6b)) {
            return false;
        }
        x6b x6bVar = (x6b) obj;
        return Float.compare(this.c, x6bVar.c) == 0 && Float.compare(this.d, x6bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("MoveTo(x=", this.c, ", y=", this.d, ")");
    }
}
