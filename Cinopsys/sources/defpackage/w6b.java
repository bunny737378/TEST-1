package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w6b extends l7b {
    public final float c;
    public final float d;

    public w6b(float f, float f2) {
        super(3);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6b)) {
            return false;
        }
        w6b w6bVar = (w6b) obj;
        return Float.compare(this.c, w6bVar.c) == 0 && Float.compare(this.d, w6bVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        return lra.o("LineTo(x=", this.c, ", y=", this.d, ")");
    }
}
