package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class os implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ o1d t;

    public /* synthetic */ os(o1d o1dVar, byte b) {
        this.q = b;
        this.t = o1dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = true;
        o1d o1dVar = this.t;
        switch (b) {
            case 0:
                o1dVar.q = (lk5) obj;
                return Boolean.TRUE;
            case 1:
                o1dVar.q = (di0) obj;
                return woiVar;
            case 2:
                iw5 iw5Var = (iw5) obj;
                if (e77.i(iw5Var.g0(), "waiting")) {
                    o1dVar.q = iw5Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                o1dVar.q = d9e.Z(d9e.X(b9eVar, 200));
                return woiVar;
            case 4:
                il6 il6Var = (il6) obj;
                if (o1dVar.q != null) {
                    il6Var.getClass();
                } else if (il6Var.I) {
                    o1dVar.q = il6Var;
                }
                return Boolean.TRUE;
            case 5:
                pz3 pz3Var = (uhi) obj;
                if (((rr9) pz3Var).q.F) {
                    o1dVar.q = pz3Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                uhi uhiVar = (uhi) obj;
                uhiVar.getClass();
                ym7 ym7Var = ((whi) uhiVar).G;
                List listR = (List) o1dVar.q;
                if (listR != null) {
                    listR.add(ym7Var);
                } else {
                    listR = bn1.R(ym7Var);
                }
                o1dVar.q = listR;
                return thi.t;
        }
    }
}
