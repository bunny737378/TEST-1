package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d34 implements m34 {
    public final y9h a;

    public d34(y9h y9hVar) {
        this.a = y9hVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d34) && this.a.equals(((d34) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenPeriod(period=" + this.a + ")";
    }
}
