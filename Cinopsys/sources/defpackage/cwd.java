package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cwd implements ywd {
    public final String a;

    public cwd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof cwd) && this.a.equals(((cwd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("RewatchSeason(watchedAt=", this.a, ")");
    }
}
