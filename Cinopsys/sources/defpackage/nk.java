package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nk implements qk {
    public final boolean a;

    public nk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nk) && this.a == ((nk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetSyncDeletions(enabled=", ")", this.a);
    }
}
