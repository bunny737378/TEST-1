package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f84 implements w84 {
    public final bx1 a;

    public f84(bx1 bx1Var) {
        this.a = bx1Var;
    }

    public final bx1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof f84) && this.a == ((f84) obj).a;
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
