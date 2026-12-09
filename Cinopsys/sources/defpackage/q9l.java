package defpackage;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class q9l extends jal {
    public final /* synthetic */ byte t = 0;
    public final /* synthetic */ jyg u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9l(jyg jygVar, jyg jygVar2, String str, sdl sdlVar) {
        super(jygVar);
        this.w = sdlVar;
        this.v = str;
        this.u = jygVar2;
    }

    @Override // defpackage.jal
    public final void a() {
        switch (this.t) {
            case 0:
                jyg jygVar = this.u;
                sdl sdlVar = (sdl) this.w;
                String str = (String) this.v;
                try {
                    sdlVar.a.m.q(sdlVar.b, sdl.a(sdlVar, str), new edl(sdlVar, jygVar, str));
                    return;
                } catch (RemoteException e) {
                    sdl.e.e(e, "requestUpdateInfo(%s)", str);
                    jygVar.a(new RuntimeException(e));
                    return;
                }
            default:
                synchronized (((sfl) this.w).f) {
                    sfl sflVar = (sfl) this.w;
                    jyg jygVar2 = this.u;
                    sflVar.e.add(jygVar2);
                    jygVar2.a.b(new y9e(sflVar, jygVar2, (byte) 21));
                    if (((sfl) this.w).k.getAndIncrement() > 0) {
                        ((sfl) this.w).b.f("Already connected to the service.", new Object[0]);
                    }
                    sfl.b((sfl) this.w, (jal) this.v);
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9l(sfl sflVar, jyg jygVar, jyg jygVar2, jal jalVar) {
        super(jygVar);
        this.w = sflVar;
        this.u = jygVar2;
        this.v = jalVar;
    }
}
