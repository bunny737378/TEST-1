package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xee implements pfe {
    public final boolean a;

    public xee(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xee) && this.a == ((xee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetRestoreSettings(enabled=", ")", this.a);
    }
}
