package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zuc implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;

    public /* synthetic */ zuc(ArrayList arrayList, byte b) {
        this.q = b;
        this.t = arrayList;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    wtc wtcVar = (wtc) arrayList.get(iIntValue);
                    uu5Var.i0(-1917191631);
                    avc.c(wtcVar, uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    wtc wtcVar2 = (wtc) arrayList.get(iIntValue3);
                    uu5Var2.i0(854683860);
                    fcb.a(wtcVar2, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
