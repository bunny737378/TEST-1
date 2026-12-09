package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g84 implements w84 {
    public final lv1 a;

    public g84(lv1 lv1Var) {
        this.a = lv1Var;
    }

    public final lv1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof g84) && this.a == ((g84) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeDateFilter(filter=" + this.a + ")";
    }
}
