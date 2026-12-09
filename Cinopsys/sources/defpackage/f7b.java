package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f7b extends l7b {
    public final float c;
    public final float d;

    public f7b(float f, float f2) {
        super(3);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7b)) {
            return false;
        }
        f7b f7bVar = (f7b) obj;
        return Float.compare(this.c, f7bVar.c) == 0 && Float.compare(this.d, f7bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("RelativeMoveTo(dx=", this.c, ", dy=", this.d, ")");
    }
}
