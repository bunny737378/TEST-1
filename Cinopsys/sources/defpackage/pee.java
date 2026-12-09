package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pee implements pfe {
    public final boolean a;

    public pee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pee) && this.a == ((pee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetLocalBackupEnabled(enabled=", ")", this.a);
    }
}
