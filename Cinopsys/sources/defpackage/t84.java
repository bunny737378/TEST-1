package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t84 implements w84 {
    public final rc5 a;

    public t84(rc5 rc5Var) {
        this.a = rc5Var;
    }

    public final rc5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t84) && this.a.equals(((t84) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UpdateAnimeFilters(filters=" + this.a + ")";
    }
}
