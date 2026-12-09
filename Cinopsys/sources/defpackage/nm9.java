package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nm9 extends rr9 implements s13, qh7 {
    public LinkedHashMap G;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        final int iMax;
        float f = ((cf4) bki.p(this, x57.c)).q;
        if (f < 0.0f) {
            f = 0.0f;
        }
        final lib libVarI = sa9Var.I(j);
        boolean z = this.F && !Float.isNaN(f) && cf4.b(f, 0.0f) > 0;
        int iN0 = !Float.isNaN(f) ? ab9Var.N0(f) : 0;
        final int iMax2 = libVarI.q;
        if (z) {
            iMax2 = Math.max(iMax2, iN0);
            iMax = Math.max(libVarI.t, iN0);
        } else {
            iMax = libVarI.t;
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.G;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.G = linkedHashMap;
            }
            gyi gyiVar = x57.b;
            int iRound = Math.round((iN0 - libVarI.q) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(gyiVar, Integer.valueOf(iRound));
            yk6 yk6Var = x57.a;
            int iRound2 = Math.round((iN0 - libVarI.t) / 2.0f);
            linkedHashMap.put(yk6Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.G;
        if (map == null) {
            map = np4.q;
        }
        return ab9Var.a0(iMax2, iMax, map, new gt5() { // from class: mm9
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                lib libVar = libVarI;
                ((kib) obj).g(libVar, ul8.R((iMax2 - libVar.q) / 2.0f), ul8.R((iMax - libVar.t) / 2.0f), 0.0f);
                return woi.a;
            }
        });
    }
}
