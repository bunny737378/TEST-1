package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wu6 implements ka5 {
    public final qt6 a;
    public final boolean b;
    public final bo3 c;

    public wu6(qt6 qt6Var, boolean z, bo3 bo3Var) {
        this.a = qt6Var;
        this.b = z;
        this.c = bo3Var;
    }

    public final bo3 a() {
        return this.c;
    }

    public final qt6 b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu6)) {
            return false;
        }
        wu6 wu6Var = (wu6) obj;
        return this.a.equals(wu6Var.a) && this.b == wu6Var.b && this.c == wu6Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ")";
    }
}
