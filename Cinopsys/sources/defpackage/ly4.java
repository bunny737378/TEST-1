package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ly4 extends ny4 {
    public final int a;
    public final int b;

    public ly4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly4)) {
            return false;
        }
        ly4 ly4Var = (ly4) obj;
        return this.a == ly4Var.a && this.b == ly4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Success(processedCount=", ", notFoundCount=", ")");
    }
}
