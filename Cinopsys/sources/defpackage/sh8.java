package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sh8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ MainActivity t;

    public /* synthetic */ sh8(MainActivity mainActivity, byte b) {
        this.q = b;
        this.t = mainActivity;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        bp bpVar;
        byte b = this.q;
        woi woiVar = woi.a;
        MainActivity mainActivity = this.t;
        switch (b) {
            case 0:
                gri griVar = (gri) obj;
                int i = MainActivity.M0;
                griVar.getClass();
                mainActivity.s().b(new dq(griVar.a));
                hri hriVar = mainActivity.x0;
                if (hriVar != null) {
                    hriVar.a.e.j(null);
                    return woiVar;
                }
                e77.X("updateAnnouncementManager");
                throw null;
            default:
                wv0 wv0Var = (wv0) obj;
                int i2 = MainActivity.M0;
                wv0Var.getClass();
                ce5 ce5VarS = mainActivity.s();
                int iOrdinal = wv0Var.ordinal();
                if (iOrdinal == 0) {
                    bpVar = bp.v;
                } else if (iOrdinal == 1) {
                    bpVar = bp.x;
                } else if (iOrdinal == 2) {
                    bpVar = bp.z;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    bpVar = bp.B;
                }
                ce5VarS.b(new ap(bpVar));
                Map map = mainActivity.r0;
                if (map != null) {
                    ez1.P(mainActivity, ((xv0) jk8.R(wv0Var, map)).c());
                    return woiVar;
                }
                e77.X("authControllers");
                throw null;
        }
    }
}
