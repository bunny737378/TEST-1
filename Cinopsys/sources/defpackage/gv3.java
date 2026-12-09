package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gv3 {
    public final qt6 a;
    public final boolean b;

    public gv3(qt6 qt6Var, boolean z) {
        this.a = qt6Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv3)) {
            return false;
        }
        gv3 gv3Var = (gv3) obj;
        return this.a.equals(gv3Var.a) && this.b == gv3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DecodeResult(image=" + this.a + ", isSampled=" + this.b + ")";
    }
}
