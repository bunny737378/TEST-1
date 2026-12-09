package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mzb implements z2c {
    public final th9 a;

    public mzb(th9 th9Var) {
        this.a = th9Var;
    }

    public final th9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mzb) && this.a == ((mzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMediaTab(tab=" + this.a + ")";
    }
}
