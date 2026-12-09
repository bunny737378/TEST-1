package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rv6 implements yv6 {
    public final qub a;

    public rv6(qub qubVar) {
        qubVar.getClass();
        this.a = qubVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rv6) && this.a == ((rv6) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Automatic(rule=" + this.a + ")";
    }
}
