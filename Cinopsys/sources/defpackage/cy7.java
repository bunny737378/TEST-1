package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cy7 implements gz7 {
    public final pz7 a;

    public cy7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof cy7) && this.a.equals(((cy7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PosterFailed(item=" + this.a + ")";
    }
}
