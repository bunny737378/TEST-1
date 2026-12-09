package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pv3 implements jd4 {
    public final /* synthetic */ Set a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ e4a d;

    public pv3(Set set, Object obj, Set set2, e4a e4aVar) {
        this.a = set;
        this.b = obj;
        this.c = set2;
        this.d = e4aVar;
    }

    @Override // defpackage.jd4
    public final void a() {
        Set set = this.a;
        Object obj = this.b;
        boolean zRemove = set.remove(obj);
        if (this.c.contains(obj) || !zRemove) {
            return;
        }
        List list = (List) this.d.getValue();
        if (!(list instanceof RandomAccess)) {
            Iterator it = ql2.j1(list).iterator();
            while (it.hasNext()) {
                ((w5a) it.next()).a.j(obj);
            }
            return;
        }
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ((w5a) list.get(size)).a.j(obj);
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }
}
