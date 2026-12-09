package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oie {
    public final long a;
    public final float b;

    public oie(float f, long j) {
        this.a = j;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oie)) {
            return false;
        }
        oie oieVar = (oie) obj;
        return ili.a(this.a, oieVar.a) && Float.compare(this.b, oieVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Shade(color=" + wl2.i(this.a) + ", alpha=" + this.b + ")";
    }
}
