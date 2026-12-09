package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aw7 extends l0 {
    public final id7 a;
    public final id7 b;
    public final zv7 c;

    public aw7(id7 id7Var, id7 id7Var2) {
        id7Var.getClass();
        id7Var2.getClass();
        this.a = id7Var;
        this.b = id7Var2;
        this.c = new zv7(id7Var.e(), id7Var2.e());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i(obj);
        zv7 zv7Var = this.c;
        i13 i13VarC = yp4Var.c(zv7Var);
        Iterator itH = h(obj);
        int i = 0;
        while (itH.hasNext()) {
            Map.Entry entry = (Map.Entry) itH.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            i13VarC.o(zv7Var, i, this.a, key);
            i += 2;
            i13VarC.o(zv7Var, i2, this.b, value);
        }
        i13VarC.a(zv7Var);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.c;
    }

    @Override // defpackage.l0
    public final Object f() {
        return new LinkedHashMap();
    }

    @Override // defpackage.l0
    public final int g(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() << 1;
    }

    @Override // defpackage.l0
    public final Iterator h(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.l0
    public final int i(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        id7 id7Var = this.a;
        zv7 zv7Var = this.c;
        Object objS = h13Var.s(zv7Var, i, id7Var, null);
        int iK = h13Var.k(zv7Var);
        if (iK != i + 1) {
            ds.g(bjb.i(i, iK, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objS);
        id7 id7Var2 = this.b;
        map.put(objS, (!zContainsKey || (id7Var2.e().e() instanceof zqb)) ? h13Var.s(zv7Var, iK, id7Var2, null) : h13Var.s(zv7Var, iK, id7Var2, jk8.R(objS, map)));
    }

    @Override // defpackage.l0
    public final Object l(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
