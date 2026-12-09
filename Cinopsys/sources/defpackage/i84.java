package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i84 implements w84 {
    public final tv1 a;

    public i84(tv1 tv1Var) {
        this.a = tv1Var;
    }

    public final tv1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof i84) && this.a == ((i84) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMediaType(type=" + this.a + ")";
    }
}
