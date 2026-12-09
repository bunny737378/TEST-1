package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mf6 implements bh6 {
    public final e84 a;

    public mf6(e84 e84Var) {
        this.a = e84Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mf6) && this.a == ((mf6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeAnimeType(type=" + this.a + ")";
    }
}
