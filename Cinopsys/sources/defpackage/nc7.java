package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nc7 extends kc7 {
    public String i;
    public boolean j;

    @Override // defpackage.kc7, defpackage.f2
    public final wa7 J() {
        return new pb7((LinkedHashMap) this.h);
    }

    @Override // defpackage.kc7, defpackage.f2
    public final void M(wa7 wa7Var, String str) {
        str.getClass();
        wa7Var.getClass();
        if (!this.j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
            String str2 = this.i;
            if (str2 == null) {
                e77.X("tag");
                throw null;
            }
            linkedHashMap.put(str2, wa7Var);
            this.j = true;
            return;
        }
        if (wa7Var instanceof zb7) {
            this.i = ((zb7) wa7Var).d();
            this.j = false;
        } else {
            if (wa7Var instanceof pb7) {
                throw zsk.d(sb7.b);
            }
            if (wa7Var instanceof ja7) {
                throw zsk.d(la7.b);
            }
            qp3.c();
        }
    }
}
