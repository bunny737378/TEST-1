package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e7b extends l7b {
    public final float c;
    public final float d;

    public e7b(float f, float f2) {
        super(3);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7b)) {
            return false;
        }
        e7b e7bVar = (e7b) obj;
        return Float.compare(this.c, e7bVar.c) == 0 && Float.compare(this.d, e7bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("RelativeLineTo(dx=", this.c, ", dy=", this.d, ")");
    }
}
