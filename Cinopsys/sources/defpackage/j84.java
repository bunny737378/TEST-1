package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j84 implements w84 {
    public final ew1 a;

    public j84(ew1 ew1Var) {
        this.a = ew1Var;
    }

    public final ew1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof j84) && this.a == ((j84) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMovieType(type=" + this.a + ")";
    }
}
