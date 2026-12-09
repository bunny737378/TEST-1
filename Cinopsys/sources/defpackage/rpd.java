package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rpd {
    public final float a;
    public final float b;

    public rpd(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rpd)) {
            return false;
        }
        rpd rpdVar = (rpd) obj;
        return Float.compare(this.a, rpdVar.a) == 0 && Float.compare(this.b, rpdVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ScrollAreaOffsets(start=" + this.a + ", end=" + this.b + ')';
    }
}
