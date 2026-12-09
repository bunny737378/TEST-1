package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dqa extends jra {
    public static final dqa c = new dqa(0, 2, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        int i = ((x47) hj2Var.c(0)).a;
        List list = (List) hj2Var.c(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            dd0Var.a(i3, obj);
            dd0Var.v(i3, obj);
        }
    }
}
