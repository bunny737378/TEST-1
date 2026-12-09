package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vq4 {
    public final qt6 a;
    public final boolean b;
    public final bo3 c;
    public final String d;

    public vq4(qt6 qt6Var, boolean z, bo3 bo3Var, String str) {
        this.a = qt6Var;
        this.b = z;
        this.c = bo3Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq4)) {
            return false;
        }
        vq4 vq4Var = (vq4) obj;
        return e77.i(this.a, vq4Var.a) && this.b == vq4Var.b && this.c == vq4Var.c && e77.i(this.d, vq4Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", diskCacheKey=" + this.d + ")";
    }
}
