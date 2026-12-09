package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z64 {
    public final e0d a;
    public final boolean b;
    public final o37 c;

    public z64(e0d e0dVar, boolean z, o37 o37Var) {
        this.a = e0dVar;
        this.b = z;
        this.c = o37Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z64)) {
            return false;
        }
        z64 z64Var = (z64) obj;
        return this.a.equals(z64Var.a) && this.b == z64Var.b && e77.i(this.c, z64Var.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        o37 o37Var = this.c;
        return iD + (o37Var == null ? 0 : o37Var.hashCode());
    }

    public final String toString() {
        return "DiaryEntry(item=" + this.a + ", isMovie=" + this.b + ", watchedAt=" + this.c + ")";
    }
}
