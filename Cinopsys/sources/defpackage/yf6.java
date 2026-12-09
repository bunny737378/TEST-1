package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yf6 implements bh6 {
    public final jqf a;

    public yf6(jqf jqfVar) {
        this.a = jqfVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yf6) && this.a == ((yf6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSimklShowTrendingWindow(window=" + this.a + ")";
    }
}
