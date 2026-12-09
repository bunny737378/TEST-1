package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bmh implements fmh {
    public final String a;

    public bmh(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bmh) && e77.i(this.a, ((bmh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("AnimeShow(firstCourId=", this.a, ")");
    }
}
