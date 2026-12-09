package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sp7 implements wp7 {
    public final mj4 a;

    public sp7(mj4 mj4Var) {
        this.a = mj4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sp7) && this.a.equals(((sp7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(info=" + this.a + ")";
    }
}
