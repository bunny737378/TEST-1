package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cfe implements pfe {
    public final boolean a;

    public cfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cfe) && this.a == ((cfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowNoteBadge(show=", ")", this.a);
    }
}
