package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k84 implements w84 {
    public final bx1 a;

    public k84(bx1 bx1Var) {
        this.a = bx1Var;
    }

    public final bx1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof k84) && this.a == ((k84) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowType(type=" + this.a + ")";
    }
}
