package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fse {
    public final cze a;
    public final int b;

    public fse(cze czeVar, int i) {
        this.a = czeVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fse)) {
            return false;
        }
        fse fseVar = (fse) obj;
        return this.a.equals(fseVar.a) && this.b == fseVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowWithWatchedCount(show=" + this.a + ", watchedCount=" + this.b + ")";
    }
}
