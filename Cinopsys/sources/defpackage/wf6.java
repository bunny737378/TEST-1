package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wf6 implements bh6 {
    public final jqf a;

    public wf6(jqf jqfVar) {
        this.a = jqfVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wf6) && this.a == ((wf6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSimklAnimeTrendingWindow(window=" + this.a + ")";
    }
}
