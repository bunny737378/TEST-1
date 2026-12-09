package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j2f extends e77 {
    public final ztk h;

    public j2f(ztk ztkVar) {
        this.h = ztkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j2f) && this.h == ((j2f) obj).h;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return "Informational(intermediateSignatureHelper=" + this.h + ')';
    }

    @Override // defpackage.e77
    public final ztk y() {
        return this.h;
    }
}
