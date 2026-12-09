package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jyg {
    public final nfl a = new nfl();

    public jyg(z8a z8aVar) {
        z8aVar.m(new z8a(this, (byte) 23));
    }

    public final boolean a(Exception exc) {
        nfl nflVar = this.a;
        nflVar.getClass();
        ual.q("Exception must not be null", exc);
        synchronized (nflVar.a) {
            if (nflVar.c) {
                return false;
            }
            nflVar.c = true;
            nflVar.f = exc;
            nflVar.b.d(nflVar);
            return true;
        }
    }

    public final void b(Object obj) {
        this.a.m(obj);
    }

    public jyg() {
    }
}
