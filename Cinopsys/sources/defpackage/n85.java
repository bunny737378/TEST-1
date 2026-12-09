package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n85 {
    public final eg a;
    public final int b;

    public n85(eg egVar, int i) {
        egVar.getClass();
        this.a = egVar;
        this.b = i;
    }

    public static n85 a(n85 n85Var, int i) {
        eg egVar = n85Var.a;
        egVar.getClass();
        return new n85(egVar, i);
    }

    public final int b() {
        return this.b;
    }

    public final eg c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n85)) {
            return false;
        }
        n85 n85Var = (n85) obj;
        return e77.i(this.a, n85Var.a) && this.b == n85Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FeedRowUi(item=" + this.a + ", extraEpisodes=" + this.b + ")";
    }
}
