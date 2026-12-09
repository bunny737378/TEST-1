package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u00 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;

    public /* synthetic */ u00(ArrayList arrayList, byte b) {
        this.q = b;
        this.t = arrayList;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                kib kibVar = (kib) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    kibVar.g((lib) arrayList.get(i), 0, 0, 0.0f);
                }
                break;
            case 1:
                kib kibVar2 = (kib) obj;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    bb9 bb9Var = (bb9) arrayList.get(i2);
                    List list = bb9Var.b;
                    boolean z = bb9Var.g;
                    if (bb9Var.k == Integer.MIN_VALUE) {
                        m17.a("position() should be called first");
                    }
                    int size3 = list.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        lib libVar = (lib) list.get(i3);
                        int[] iArr = bb9Var.i;
                        int i4 = i3 << 1;
                        int i5 = size2;
                        long jD = r47.d((((long) iArr[i4]) << 32) | (((long) iArr[i4 + 1]) & 4294967295L), bb9Var.c);
                        if (z) {
                            kib.u(kibVar2, libVar, jD);
                        } else {
                            kib.p(kibVar2, libVar, jD);
                        }
                        i3++;
                        size2 = i5;
                    }
                }
                break;
            default:
                kib kibVar3 = (kib) obj;
                int size4 = arrayList.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    kib.o(kibVar3, (lib) arrayList.get(i6), 0, 0, null, 12);
                }
                break;
        }
        return woiVar;
    }
}
