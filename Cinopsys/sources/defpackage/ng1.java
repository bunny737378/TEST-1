package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ng1 implements rm {
    public final float a;

    public ng1(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ng1) && Float.compare(this.a, ((ng1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
