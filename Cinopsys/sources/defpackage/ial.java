package defpackage;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class ial extends jal {
    public final /* synthetic */ jyg t;
    public final /* synthetic */ String u;
    public final /* synthetic */ sdl v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ial(jyg jygVar, jyg jygVar2, String str, sdl sdlVar) {
        super(jygVar);
        this.v = sdlVar;
        this.t = jygVar2;
        this.u = str;
    }

    @Override // defpackage.jal
    public final void a() {
        jyg jygVar = this.t;
        sdl sdlVar = this.v;
        try {
            sdlVar.a.m.C(sdlVar.b, sdl.b(), new pcl(sdlVar, new mu5("OnCompleteUpdateCallback"), jygVar));
        } catch (RemoteException e) {
            sdl.e.e(e, "completeUpdate(%s)", this.u);
            jygVar.a(new RuntimeException(e));
        }
    }
}
