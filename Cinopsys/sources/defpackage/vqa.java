package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vqa extends jra {
    public static final vqa c = new vqa(0, 1, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        f0d f0dVar = (f0d) hj2Var.c(0);
        Set set = (Set) htaVar.a;
        if (set != null) {
            s7b s7bVar = new s7b(set);
            y3a y3aVar = (y3a) htaVar.i;
            if (y3aVar == null) {
                long[] jArr = cod.a;
                y3aVar = new y3a();
                htaVar.i = y3aVar;
            }
            y3aVar.m(f0dVar, s7bVar);
            ((h4a) htaVar.e).b(new yu5(s7bVar, -1));
        }
    }
}
