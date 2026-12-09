package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dn8 {
    public final iyc a;

    public dn8(iyc iycVar) {
        this.a = iycVar;
    }

    public final iyc a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dn8) && this.a == ((dn8) obj).a;
    }

    public final int hashCode() {
        iyc iycVar = this.a;
        if (iycVar == null) {
            return 0;
        }
        return iycVar.hashCode();
    }

    public final String toString() {
        return "Held(type=" + this.a + ")";
    }
}
