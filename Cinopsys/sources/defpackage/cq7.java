package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class cq7 implements zmd {
    public final void a(cnd cndVar) {
        if (!(cndVar instanceof wzi)) {
            w46.r("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ", cndVar);
            return;
        }
        uzi uziVarE = ((wzi) cndVar).e();
        pq6 pq6VarF = cndVar.f();
        LinkedHashMap linkedHashMap = uziVarE.a;
        LinkedHashMap linkedHashMap2 = uziVarE.a;
        Iterator it = ql2.D1(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            pzi pziVar = (pzi) linkedHashMap2.get(it.next());
            if (pziVar != null) {
                yg7.x(pziVar, pq6VarF, cndVar.h());
            }
        }
        if (ql2.D1(linkedHashMap2.keySet()).isEmpty()) {
            return;
        }
        pq6VarF.J();
    }
}
