package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lah implements wa9 {
    public final /* synthetic */ float a;

    public lah(float f) {
        this.a = f;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, final long j) {
        hh7 hh7Var;
        hh7 hh7Var2;
        Object obj;
        Object obj2;
        final float fG = g63.g(j) * this.a;
        int i = 0;
        long jA = g63.a(j, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        while (true) {
            hh7Var = hh7.t;
            hh7Var2 = hh7.q;
            if (i2 >= size) {
                break;
            }
            Object obj3 = list.get(i2);
            sa9 sa9Var = (sa9) obj3;
            if (f81.j(sa9Var) != hh7Var2 && f81.j(sa9Var) != hh7Var) {
                arrayList.add(obj3);
            }
            i2++;
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList2.add(((sa9) arrayList.get(i3)).I(jA));
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (f81.j((sa9) obj) == hh7Var2) {
                break;
            }
            i4++;
        }
        sa9 sa9Var2 = (sa9) obj;
        int size4 = list.size();
        while (true) {
            if (i >= size4) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i);
            if (f81.j((sa9) obj2) == hh7Var) {
                break;
            }
            i++;
        }
        sa9 sa9Var3 = (sa9) obj2;
        final float size5 = 6.2831855f / arrayList2.size();
        lib libVarI = sa9Var2 != null ? sa9Var2.I(jA) : null;
        final lib libVarI2 = sa9Var3 != null ? sa9Var3.I(jA) : null;
        final lib libVar = libVarI;
        return ab9Var.a0(g63.j(j), g63.i(j), np4.q, new gt5() { // from class: kah
            @Override // defpackage.gt5
            public final Object j(Object obj4) {
                long j2;
                kib kibVar = (kib) obj4;
                int i5 = 0;
                lib libVar2 = libVar;
                if (libVar2 != null) {
                    kibVar.g(libVar2, 0, 0, 0.0f);
                }
                ArrayList arrayList3 = arrayList2;
                int size6 = arrayList3.size();
                while (true) {
                    j2 = j;
                    if (i5 >= size6) {
                        break;
                    }
                    lib libVar3 = (lib) arrayList3.get(i5);
                    int iH = (g63.h(j2) / 2) - (libVar3.q / 2);
                    int iG = (g63.g(j2) / 2) - (libVar3.t / 2);
                    double d = fG;
                    double d2 = ((double) (size5 * i5)) - 1.5707963267948966d;
                    kibVar.g(libVar3, ul8.Q((Math.cos(d2) * d) + ((double) iH)), ul8.Q((Math.sin(d2) * d) + ((double) iG)), 0.0f);
                    i5++;
                    arrayList3 = arrayList3;
                }
                lib libVar4 = libVarI2;
                if (libVar4 != null) {
                    kibVar.g(libVar4, (g63.j(j2) - libVar4.q) / 2, (g63.i(j2) - libVar4.t) / 2, 0.0f);
                }
                return woi.a;
            }
        });
    }
}
