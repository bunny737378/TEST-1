package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hg6 implements bh6 {
    public final String a;

    public hg6(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hg6) && e77.i(this.a, ((hg6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("HideShowRecommendation(backendId=", this.a, ")");
    }
}
