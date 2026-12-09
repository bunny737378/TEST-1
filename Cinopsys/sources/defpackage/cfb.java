package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cfb implements gfb {
    public final qhb a;

    public cfb(qhb qhbVar) {
        this.a = qhbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cfb) && this.a == ((cfb) obj).a;
    }

    public final int hashCode() {
        qhb qhbVar = this.a;
        if (qhbVar == null) {
            return 0;
        }
        return qhbVar.hashCode();
    }

    public final String toString() {
        return "SetRole(role=" + this.a + ")";
    }
}
