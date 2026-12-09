package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nee implements pfe {
    public final boolean a;

    public nee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nee) && this.a == ((nee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetInstantSync(enabled=", ")", this.a);
    }
}
