package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lld implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;

    public /* synthetic */ lld(ArrayList arrayList) {
        this.q = (byte) 1;
        this.t = arrayList;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                aab.u(nal.K(1), (uu5) obj, arrayList);
                break;
            case 1:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 0;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-1851679374, new old(arrayList, b2), uu5Var), uu5Var, 1573296, 57);
                    String strD0 = ual.d0(R.string.smart_list_passthrough_hint, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                c2i.c(nal.K(1), (uu5) obj, arrayList);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lld(ArrayList arrayList, int i, byte b) {
        this.q = b;
        this.t = arrayList;
    }
}
