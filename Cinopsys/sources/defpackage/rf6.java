package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rf6 implements bh6 {
    public final na4 a;

    public rf6(na4 na4Var) {
        this.a = na4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof rf6) && this.a == ((rf6) obj).a;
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
