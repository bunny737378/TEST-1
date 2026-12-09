package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class io6 extends sx3 {
    @Override // defpackage.sx3
    public final Object c(Object obj) {
        ta6 ta6Var = (ta6) obj;
        ArrayList arrayList = ta6Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ko6.a.U((int[]) obj2);
        }
        arrayList.clear();
        return ta6Var;
    }

    @Override // defpackage.sx3
    public final Object g() {
        ta6 ta6Var = new ta6();
        ta6Var.a = new ArrayList();
        return ta6Var;
    }
}
