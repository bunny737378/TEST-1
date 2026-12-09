package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class fyk extends a1l {
    private static final fyk zzb;
    private l1l zzd = q3l.w;

    static {
        fyk fykVar = new fyk();
        zzb = fykVar;
        a1l.f(fyk.class, fykVar);
    }

    public static eyk q() {
        return (eyk) zzb.k();
    }

    public static void r(fyk fykVar, ArrayList arrayList) {
        l1l l1lVarG = fykVar.zzd;
        if (!((ezk) l1lVarG).q) {
            l1lVarG = l1lVarG.g(l1lVarG.size() << 1);
            fykVar.zzd = l1lVarG;
        }
        int size = arrayList.size();
        if (l1lVarG instanceof ArrayList) {
            ((ArrayList) l1lVarG).ensureCapacity(l1lVarG.size() + size);
        } else if (l1lVarG instanceof q3l) {
            q3l q3lVar = (q3l) l1lVarG;
            int i = q3lVar.u + size;
            int length = q3lVar.t.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = bjb.c(length, 3, 2, 1, 10);
                    }
                    q3lVar.t = Arrays.copyOf(q3lVar.t, length);
                } else {
                    q3lVar.t = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = l1lVarG.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String strK = tb2.k(l1lVarG.size() - size2, "Element at index ", " is null.");
                int size4 = l1lVarG.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        vbd.s(strK);
                        return;
                    }
                    l1lVarG.remove(size4);
                }
            } else {
                l1lVarG.add(obj);
            }
        }
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", byk.class});
        }
        if (i2 == 3) {
            return new fyk();
        }
        if (i2 == 4) {
            return new eyk(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
