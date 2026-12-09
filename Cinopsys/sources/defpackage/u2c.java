package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u2c implements z2c {
    public final String a;

    public u2c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof u2c) && this.a.equals(((u2c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateMovieCalendarSearchQuery(query=", this.a, ")");
    }
}
