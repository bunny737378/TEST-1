package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lqa extends jra {
    public static final lqa c = new lqa(0, 1, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        h4a h4aVar;
        f0d f0dVar = (f0d) hj2Var.c(0);
        y3a y3aVar = (y3a) htaVar.i;
        if (y3aVar == null || ((s7b) y3aVar.g(f0dVar)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) htaVar.j;
        if (arrayList != null && (h4aVar = (h4a) arrayList.remove(arrayList.size() - 1)) != null) {
            htaVar.e = h4aVar;
        }
        y3aVar.k(f0dVar);
    }
}
