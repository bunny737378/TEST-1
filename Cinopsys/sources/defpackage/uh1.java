package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uh1 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Throwable t;

    public /* synthetic */ uh1(Throwable th, byte b) {
        this.q = b;
        this.t = th;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        Throwable th = this.t;
        switch (b) {
            case 0:
                throw th;
            default:
                throw th;
        }
    }
}
