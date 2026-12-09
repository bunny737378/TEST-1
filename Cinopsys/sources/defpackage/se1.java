package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class se1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ se1(MainActivity mainActivity, boolean z) {
        this.q = (byte) 6;
        this.u = mainActivity;
        this.t = z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    @Override // defpackage.et5
    public final Object b() {
        c4a c4aVarI;
        fw1 fw1Var;
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        boolean z2 = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                c4a c4aVar = (c4a) obj;
                if (z2) {
                    c4aVar.l(woiVar);
                }
                return woiVar;
            case 1:
                mv mvVar = (mv) obj;
                if (z2 && (c4aVarI = mvVar.i()) != null) {
                    ((roe) c4aVarI).l(woiVar);
                }
                return woiVar;
            case 2:
                e4a e4aVar = (e4a) obj;
                int iOrdinal = ((u94) e4aVar.getValue()).a.ordinal();
                if (iOrdinal == 0) {
                    fw1Var = ((u94) e4aVar.getValue()).k;
                } else if (iOrdinal == 1) {
                    fw1Var = ((u94) e4aVar.getValue()).l;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    fw1Var = ((u94) e4aVar.getValue()).m;
                }
                if (!z2 ? !(!fw1Var.d || fw1Var.f) : !(!fw1Var.c || fw1Var.e)) {
                    if (!((u94) e4aVar.getValue()).h) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                f75 f75Var = (f75) obj;
                if (z2 && f75Var.d && !f75Var.e) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                vm1 vm1Var = (vm1) obj;
                if (!z2) {
                    vm1Var.b();
                }
                return woiVar;
            case 5:
                d18 d18Var = (d18) obj;
                if (z2 && d18Var.A && !d18Var.x && !d18Var.v) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ((MainActivity) obj).I0.setValue(Boolean.valueOf(z2));
                return woiVar;
        }
    }

    public /* synthetic */ se1(boolean z, Object obj, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
    }
}
