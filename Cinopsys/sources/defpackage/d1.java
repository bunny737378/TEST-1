package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public static final d1 d = new d1();
    public final Runnable a;
    public final Executor b;
    public d1 c;

    public d1() {
        this.a = null;
        this.b = null;
    }

    public d1(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
