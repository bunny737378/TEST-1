package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class vvk {
    public static final vvk d = new vvk();
    public final Runnable a;
    public final Executor b;
    public vvk c;

    public vvk() {
        this.a = null;
        this.b = null;
    }

    public vvk(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
