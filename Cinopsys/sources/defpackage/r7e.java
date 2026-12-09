package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r7e {
    public final float a;
    public final float b;

    public r7e(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static r7e a(r7e r7eVar, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = r7eVar.a;
        }
        if ((i & 2) != 0) {
            f2 = r7eVar.b;
        }
        return new r7e(f, f2);
    }

    public final float b() {
        return this.a;
    }

    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7e)) {
            return false;
        }
        r7e r7eVar = (r7e) obj;
        return Float.compare(this.a, r7eVar.a) == 0 && Float.compare(this.b, r7eVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return lra.o("Tap(offsetPx=", this.a, ", weight=", this.b, ")");
    }
}
