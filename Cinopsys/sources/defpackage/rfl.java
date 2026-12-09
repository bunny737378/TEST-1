package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rfl {
    public final boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public rfl(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static lfl a(int i) {
        lfl lflVar = new lfl();
        lflVar.a = i;
        lflVar.b = (byte) (((byte) (lflVar.b | 1)) | 2);
        return lflVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof rfl) && this.a == ((rfl) obj).a;
    }

    public final int hashCode() {
        return (((this.a ? 1 : 0) ^ 1000003) * 1000003) ^ 1237;
    }

    public final String toString() {
        return tb2.k(this.a ? 1 : 0, "AppUpdateOptions{appUpdateType=", ", allowAssetPackDeletion=false}");
    }
}
