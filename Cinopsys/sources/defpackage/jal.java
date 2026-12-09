package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class jal implements Runnable {
    public final jyg q;

    public jal() {
        this.q = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            jyg jygVar = this.q;
            if (jygVar != null) {
                jygVar.a(e);
            }
        }
    }

    public jal(jyg jygVar) {
        this.q = jygVar;
    }
}
