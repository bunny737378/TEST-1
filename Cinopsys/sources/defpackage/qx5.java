package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qx5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ag2 t;
    public final /* synthetic */ int[] u;

    public /* synthetic */ qx5(ag2 ag2Var, int[] iArr, byte b) {
        this.q = b;
        this.t = ag2Var;
        this.u = iArr;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int[] iArr = this.u;
        ag2 ag2Var = this.t;
        ri7 ri7Var = (ri7) obj;
        switch (b) {
            case 0:
                si7 si7VarQ = ti7.q();
                String canonicalName = ag2Var.getClass().getCanonicalName();
                si7VarQ.d();
                ((ti7) si7VarQ.t).r(canonicalName);
                List listD1 = ze0.d1(iArr);
                si7VarQ.d();
                ((ti7) si7VarQ.t).m(listD1);
                ti7 ti7Var = (ti7) si7VarQ.b();
                ri7Var.d();
                ((ej7) ri7Var.t).z(ti7Var);
                break;
            default:
                cj7 cj7VarQ = dj7.q();
                String canonicalName2 = ag2Var.getClass().getCanonicalName();
                cj7VarQ.d();
                ((dj7) cj7VarQ.t).r(canonicalName2);
                List listD2 = ze0.d1(iArr);
                cj7VarQ.d();
                ((dj7) cj7VarQ.t).m(listD2);
                dj7 dj7Var = (dj7) cj7VarQ.b();
                ri7Var.d();
                ((ej7) ri7Var.t).E(dj7Var);
                break;
        }
        return woiVar;
    }
}
