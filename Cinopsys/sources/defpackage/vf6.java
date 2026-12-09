package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vf6 implements bh6 {
    public final zb4 a;

    public vf6(zb4 zb4Var) {
        this.a = zb4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vf6) && this.a == ((vf6) obj).a;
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
