package defpackage;

import android.view.inputmethod.BaseInputConnection;
import android.webkit.WebChromeClient;
import androidx.work.Worker;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qie implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ qie(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object obj;
        r0e r0eVar;
        byte b = this.q;
        int i = 0;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                rie rieVar = (rie) obj2;
                f4b f4bVar = rieVar.u;
                if (((ysf) f4bVar.getValue()).a == 9205357640488583168L || ysf.c(((ysf) f4bVar.getValue()).a)) {
                    return null;
                }
                return rieVar.q.b(((ysf) f4bVar.getValue()).a);
            case 1:
                sre sreVar = (sre) obj2;
                sreVar.e.j(Boolean.valueOf(!sreVar.d));
                return woiVar;
            case 2:
                loe loeVar = (loe) obj2;
                boolean z = loeVar.g;
                yz yzVar = loeVar.f;
                eqe eqeVar = loeVar.b;
                if (!z && eqeVar.b() && yzVar.e()) {
                    List listB = loeVar.b();
                    int size = listB.size();
                    while (true) {
                        if (i < size) {
                            obj = listB.get(i);
                            if (!((moe) obj).k()) {
                                i++;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    moe moeVar = (moe) obj;
                    if (moeVar != null) {
                        id5 id5Var = moeVar.f().f;
                        if (id5Var instanceof x3g) {
                            x3g x3gVar = (x3g) id5Var;
                            i53.A(eqeVar.t, null, null, new sbe((byte) 12, ja3Var, (Object) loeVar, (Object) new x3g(x3gVar.a, x3gVar.b, new rma(4575657222473777152L))), 3);
                        }
                        loeVar.g = true;
                    }
                }
                return (rma) yzVar.d();
            case 3:
                ((gvg) obj2).d.b();
                return woiVar;
            case 4:
                s0e s0eVar = (s0e) obj2;
                int iOrdinal = ((r0e) s0eVar.c.q.getValue()).ordinal();
                if (iOrdinal == 0) {
                    r0eVar = r0e.v;
                } else if (iOrdinal == 1) {
                    r0eVar = r0e.w;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    r0eVar = r0e.u;
                }
                i53.A(e9e.r(s0eVar), null, null, new lbc((byte) 24, ja3Var, (Object) s0eVar, (Object) r0eVar), 3);
                return woiVar;
            case 5:
                k9c k9cVar = (k9c) obj2;
                int i2 = k9cVar.c;
                return Float.valueOf(i2 > 0 ? zsk.t(k9cVar.b / i2, 0.0f, 1.0f) : 0.0f);
            case 6:
                m1d m1dVar = (m1d) obj2;
                int i3 = m1dVar.q + 1;
                m1dVar.q = i3;
                return Integer.valueOf(i3);
            case 7:
                i0h i0hVar = (i0h) obj2;
                return i0hVar.F ? h6e.b0(i0hVar) : pzg.b;
            case 8:
                j2h j2hVar = (j2h) obj2;
                return new rma(q6e.s(j2hVar.I, j2hVar.J, j2hVar.K, ((a57) j2hVar.M.getValue()).a));
            case 9:
                return new BaseInputConnection(((l4h) obj2).a, false);
            case 10:
                return new r47(((w47) obj2).d());
            case 11:
                ooh oohVar = (ooh) obj2;
                oohVar.f0.j(Boolean.valueOf(!oohVar.e0));
                return woiVar;
            case 12:
                ((axi) obj2).A.setValue(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((WebChromeClient.CustomViewCallback) obj2).onCustomViewHidden();
                return woiVar;
            default:
                return ((Worker) obj2).c();
        }
    }
}
