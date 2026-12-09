package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cra extends i53 {
    public final Throwable k;

    public cra(Throwable th) {
        this.k = th;
    }

    public final String toString() {
        return "FAILURE (" + this.k.getMessage() + ")";
    }
}
