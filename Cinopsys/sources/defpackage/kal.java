package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kal extends d5l {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;

    public /* synthetic */ kal(Object obj, byte b) {
        this.t = b;
        this.u = obj;
    }

    @Override // defpackage.d5l
    public final void a() {
        switch (this.t) {
            case 0:
                synchronized (((yel) this.u).f) {
                    if (((yel) this.u).k.get() > 0 && ((yel) this.u).k.decrementAndGet() > 0) {
                        ((yel) this.u).b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    yel yelVar = (yel) this.u;
                    if (yelVar.m != null) {
                        yelVar.b.a("Unbind from service.", new Object[0]);
                        yel yelVar2 = (yel) this.u;
                        yelVar2.a.unbindService(yelVar2.l);
                        yelVar = (yel) this.u;
                        yelVar.g = false;
                        yelVar.m = null;
                        yelVar.l = null;
                    }
                    yelVar.c();
                    return;
                }
            default:
                yel yelVar3 = (yel) ((fwk) this.u).t;
                yelVar3.b.a("unlinkToDeath", new Object[0]);
                yelVar3.m.asBinder().unlinkToDeath(yelVar3.j, 0);
                yelVar3.m = null;
                yelVar3.g = false;
                return;
        }
    }
}
