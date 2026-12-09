package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yd0 implements Executor {
    public final /* synthetic */ byte q;

    public /* synthetic */ yd0(byte b) {
        this.q = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.q) {
            case 0:
                zd0.k0().f.g.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
