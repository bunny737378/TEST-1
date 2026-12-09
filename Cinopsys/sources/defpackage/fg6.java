package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fg6 implements bh6 {
    public final String a;

    public fg6(String str) {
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
        return (obj instanceof fg6) && e77.i(this.a, ((fg6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("HideMovieRecommendation(backendId=", this.a, ")");
    }
}
