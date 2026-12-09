package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k0l implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ n0l b;

    public k0l(n0l n0lVar, String str) {
        this.b = n0lVar;
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.d().x.b(this.a, th);
    }
}
