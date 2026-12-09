package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class a8h {
    public static final ThreadLocal a = new ThreadLocal();

    public static ez4 a() {
        ThreadLocal threadLocal = a;
        ez4 ez4Var = (ez4) threadLocal.get();
        if (ez4Var != null) {
            return ez4Var;
        }
        bk1 bk1Var = new bk1(Thread.currentThread());
        threadLocal.set(bk1Var);
        return bk1Var;
    }
}
