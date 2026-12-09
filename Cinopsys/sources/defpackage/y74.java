package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class y74 implements Executor {
    public static final y74 t = new y74(0);
    public static final /* synthetic */ y74 u = new y74(2);
    public final /* synthetic */ byte q;

    public /* synthetic */ y74(byte b) {
        this.q = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.q) {
            case 0:
                runnable.run();
                break;
            case 1:
                new Thread(runnable).start();
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
