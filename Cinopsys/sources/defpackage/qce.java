package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qce implements pfe {
    public final boolean a;

    public qce(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qce) && this.a == ((qce) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("ConfirmDisconnectGoogleDrive(deleteBackup=", ")", this.a);
    }
}
