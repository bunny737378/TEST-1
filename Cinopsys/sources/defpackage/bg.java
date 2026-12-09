package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bg implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ int u;

    public /* synthetic */ bg(ArrayList arrayList, int i, byte b) {
        this.q = b;
        this.t = arrayList;
        this.u = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = 0;
        int i2 = this.u;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int iIndexOf = arrayList.indexOf(Integer.valueOf(i2));
                if (iIntValue != iIndexOf) {
                    i = iIntValue < iIndexOf ? iIntValue + 1 : iIntValue;
                }
                return Integer.valueOf(i);
            case 1:
                kib kibVar = (kib) obj;
                kibVar.g((lib) arrayList.get(0), 0, 0, 0.0f);
                kibVar.g((lib) arrayList.get(1), ((lib) arrayList.get(0)).q + i2, 0, 0.0f);
                return woiVar;
            default:
                kib kibVar2 = (kib) obj;
                kibVar2.g((lib) arrayList.get(0), 0, 0, 0.0f);
                kibVar2.g((lib) arrayList.get(1), 0, ((lib) arrayList.get(0)).t + i2, 0.0f);
                return woiVar;
        }
    }
}
