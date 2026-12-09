package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zk5 implements al5 {
    public final il5 a;

    public zk5(il5 il5Var) {
        this.a = il5Var;
    }

    public final il5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zk5) && this.a == ((zk5) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectTab(tab=" + this.a + ")";
    }
}
