package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h34 implements m34 {
    public final zd9 a;

    public h34(zd9 zd9Var) {
        this.a = zd9Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof h34) && this.a == ((h34) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetMediaFilter(filter=" + this.a + ")";
    }
}
