package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class ko4 extends yy1 {
    public final /* synthetic */ yy1 i;
    public final /* synthetic */ ThreadPoolExecutor j;

    public ko4(yy1 yy1Var, ThreadPoolExecutor threadPoolExecutor) {
        this.i = yy1Var;
        this.j = threadPoolExecutor;
    }

    @Override // defpackage.yy1
    public final void o0(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.o0(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.yy1
    public final void p0(sl9 sl9Var) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.p0(sl9Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
