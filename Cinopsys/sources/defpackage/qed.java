package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qed implements sed {
    public final wu3 a;

    public qed(wu3 wu3Var) {
        this.a = wu3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qed) && this.a.equals(((qed) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BiggestDay(day=" + this.a + ")";
    }
}
