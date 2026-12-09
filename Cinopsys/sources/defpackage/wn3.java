package defpackage;

import java.lang.reflect.Field;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class wn3 extends AbstractMap {
    public final Object q;
    public final jg2 t;

    public wn3(Object obj, boolean z) {
        this.q = obj;
        this.t = jg2.b(obj.getClass(), z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new oe0(this, (byte) 2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        pa5 pa5VarA;
        if ((obj instanceof String) && (pa5VarA = this.t.a((String) obj)) != null) {
            return pa5.a(pa5VarA.b, this.q);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        pa5 pa5VarA = this.t.a(str);
        qgl.x("no field of key " + str, pa5VarA);
        Field field = pa5VarA.b;
        Object obj3 = this.q;
        Object objA = pa5.a(field, obj3);
        obj2.getClass();
        pa5VarA.e(obj3, obj2);
        return objA;
    }
}
