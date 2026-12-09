package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wee implements pfe {
    public final boolean a;

    public wee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wee) && this.a == ((wee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetQuickRateEnabled(enabled=", ")", this.a);
    }
}
