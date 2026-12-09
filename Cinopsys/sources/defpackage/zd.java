package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zd {
    public final float a;
    public final int b;

    public zd(int i, float f) {
        this.a = f;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd)) {
            return false;
        }
        zd zdVar = (zd) obj;
        return cf4.c(this.a, zdVar.a) && this.b == zdVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.n("ActionLabelMetrics(width=", cf4.d(this.a), ", lineCount=", this.b, ")");
    }
}
