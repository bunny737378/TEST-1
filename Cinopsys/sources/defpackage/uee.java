package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uee implements pfe {
    public final boolean a;

    public uee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uee) && this.a == ((uee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetNuvioButtonEnabled(enabled=", ")", this.a);
    }
}
