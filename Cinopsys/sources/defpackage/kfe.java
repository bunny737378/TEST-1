package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kfe implements pfe {
    public final boolean a;

    public kfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kfe) && this.a == ((kfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetUse24HourTime(enabled=", ")", this.a);
    }
}
