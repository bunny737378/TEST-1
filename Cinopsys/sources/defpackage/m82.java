package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m82 extends o82 {
    public final yd9 a;

    public m82(yd9 yd9Var) {
        this.a = yd9Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof m82) && this.a.equals(((m82) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.a + ")";
    }
}
