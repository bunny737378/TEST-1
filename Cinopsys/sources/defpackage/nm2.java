package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nm2 {
    public static final mm2 Companion = new mm2();
    public final int a;
    public final float b;

    public /* synthetic */ nm2(float f, int i, int i2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, lm2.a.e());
            throw null;
        }
        this.a = i2;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm2)) {
            return false;
        }
        nm2 nm2Var = (nm2) obj;
        return this.a == nm2Var.a && Float.compare(this.b, nm2Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a * 31);
    }

    public final String toString() {
        return "Point(color=" + this.a + ", percent=" + this.b + ')';
    }
}
