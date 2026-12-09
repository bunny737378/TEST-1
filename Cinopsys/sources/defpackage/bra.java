package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class bra extends jra {
    public static final bra c = new bra(0, 1, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        f0d f0dVar = (f0d) hj2Var.c(0);
        y3a y3aVar = (y3a) htaVar.i;
        s7b s7bVar = y3aVar != null ? (s7b) y3aVar.g(f0dVar) : null;
        if (s7bVar != null) {
            ArrayList arrayList = (ArrayList) htaVar.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                htaVar.j = arrayList;
            }
            arrayList.add((h4a) htaVar.e);
            htaVar.e = s7bVar.b();
        }
    }
}
