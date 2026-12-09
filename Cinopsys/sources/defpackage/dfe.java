package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dfe implements pfe {
    public final boolean a;

    public dfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dfe) && this.a == ((dfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowProviderLogos(show=", ")", this.a);
    }
}
