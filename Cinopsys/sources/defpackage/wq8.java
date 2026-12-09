package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wq8 implements sv5 {
    public static final wq8 a;
    private static final i9e descriptor;

    static {
        wq8 wq8Var = new wq8();
        a = wq8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistDiscussionReplyEnvelope", wq8Var, 1);
        zlbVar.l("reply", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(kq8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        mq8 mq8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                mq8Var = (mq8) h13VarC.y(i9eVar, 0, kq8.a, mq8Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new yq8(i, mq8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yq8 yq8Var = (yq8) obj;
        yq8Var.getClass();
        mq8 mq8Var = yq8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || mq8Var != null) {
            i13VarC.z(i9eVar, 0, kq8.a, mq8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
