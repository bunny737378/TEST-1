package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fs2 implements it2 {
    public final wq2 a;

    public fs2(wq2 wq2Var) {
        this.a = wq2Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fs2) && this.a == ((fs2) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSort(sort=" + this.a + ")";
    }
}
