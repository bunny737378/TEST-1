package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sr7 {
    public final String a;
    public final int b;

    public sr7(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr7)) {
            return false;
        }
        sr7 sr7Var = (sr7) obj;
        return e77.i(this.a, sr7Var.a) && this.b == sr7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("LibraryStatusCount(status=", this.a, ", count=", this.b, ")");
    }
}
