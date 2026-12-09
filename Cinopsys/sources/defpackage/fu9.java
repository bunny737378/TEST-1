package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fu9 {
    public final String a;
    public final int b;

    public fu9(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu9)) {
            return false;
        }
        fu9 fu9Var = (fu9) obj;
        return e77.i(this.a, fu9Var.a) && this.b == fu9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("MovieRating(backendId=", this.a, ", userRating=", this.b, ")");
    }
}
