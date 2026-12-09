package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m43 implements jpb {
    public final ArrayList a;

    public m43(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.jpb
    public final boolean test(Object obj) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!((jpb) obj2).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
