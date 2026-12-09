package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qg1 {
    public final float a;

    public qg1(float f) {
        this.a = f;
    }

    public final int a(int i, int i2) {
        return lra.d(1.0f, this.a, (i2 - i) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qg1) && Float.compare(this.a, ((qg1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Vertical(bias=" + this.a + ")";
    }
}
