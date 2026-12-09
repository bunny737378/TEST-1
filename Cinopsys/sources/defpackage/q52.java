package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q52 implements u52 {
    public final u82 a;

    public q52(u82 u82Var) {
        this.a = u82Var;
    }

    public final u82 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof q52) && this.a.equals(((q52) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InitiateCheckIn(target=" + this.a + ")";
    }
}
