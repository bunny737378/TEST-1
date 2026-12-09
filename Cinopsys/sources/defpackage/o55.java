package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o55 implements t55 {
    public final w35 a;

    public o55(w35 w35Var) {
        this.a = w35Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof o55) && this.a.equals(((o55) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowQuickMenu(item=" + this.a + ")";
    }
}
