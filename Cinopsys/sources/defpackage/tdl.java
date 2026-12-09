package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tdl extends jal {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;

    public /* synthetic */ tdl(Object obj, byte b) {
        this.t = b;
        this.u = obj;
    }

    @Override // defpackage.jal
    public final void a() {
        switch (this.t) {
            case 0:
                synchronized (((sfl) this.u).f) {
                    if (((sfl) this.u).k.get() > 0 && ((sfl) this.u).k.decrementAndGet() > 0) {
                        ((sfl) this.u).b.f("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    sfl sflVar = (sfl) this.u;
                    if (sflVar.m != null) {
                        sflVar.b.f("Unbind from service.", new Object[0]);
                        sfl sflVar2 = (sfl) this.u;
                        sflVar2.a.unbindService(sflVar2.l);
                        sflVar = (sfl) this.u;
                        sflVar.g = false;
                        sflVar.m = null;
                        sflVar.l = null;
                    }
                    sflVar.d();
                    return;
                }
            default:
                sfl sflVar3 = ((ofl) this.u).q;
                sflVar3.b.f("unlinkToDeath", new Object[0]);
                sflVar3.m.asBinder().unlinkToDeath(sflVar3.j, 0);
                sflVar3.m = null;
                sflVar3.g = false;
                return;
        }
    }
}
