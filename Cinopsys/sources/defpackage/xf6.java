package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xf6 implements bh6 {
    public final jqf a;

    public xf6(jqf jqfVar) {
        this.a = jqfVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xf6) && this.a == ((xf6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSimklMovieTrendingWindow(window=" + this.a + ")";
    }
}
