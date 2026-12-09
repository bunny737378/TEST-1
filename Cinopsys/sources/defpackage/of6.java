package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class of6 implements bh6 {
    public final ma4 a;

    public of6(ma4 ma4Var) {
        this.a = ma4Var;
    }

    public final ma4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof of6) && this.a == ((of6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeListSortType(sortType=" + this.a + ")";
    }
}
