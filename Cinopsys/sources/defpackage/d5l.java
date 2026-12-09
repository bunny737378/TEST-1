package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d5l implements Runnable {
    public final jyg q;

    public d5l() {
        this.q = null;
    }

    public abstract void a();

    public final jyg b() {
        return this.q;
    }

    public final void c(Exception exc) {
        jyg jygVar = this.q;
        if (jygVar != null) {
            jygVar.a(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            c(e);
        }
    }

    public d5l(jyg jygVar) {
        this.q = jygVar;
    }
}
