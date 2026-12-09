package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aee implements pfe {
    public final boolean a;

    public aee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aee) && this.a == ((aee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideCaughtUp(hide=", ")", this.a);
    }
}
