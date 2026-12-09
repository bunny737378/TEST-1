package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d9e extends e9e {
    public static b9e O(Iterator it) {
        it.getClass();
        return new s53(new df0(it, (byte) 3));
    }

    public static b9e P(b9e b9eVar, int i) {
        if (i < 0) {
            ds.g(tb2.k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return b9eVar;
        }
        return b9eVar instanceof gk4 ? ((gk4) b9eVar).b(i) : new fk4(b9eVar, i);
    }

    public static fd5 Q(b9e b9eVar, gt5 gt5Var) {
        return new fd5(b9eVar, true, gt5Var);
    }

    public static Object R(fd5 fd5Var) {
        ed5 ed5Var = new ed5(fd5Var);
        if (ed5Var.hasNext()) {
            return ed5Var.next();
        }
        return null;
    }

    public static final uf5 S(b9e b9eVar, gt5 gt5Var) {
        if (!(b9eVar instanceof hgi)) {
            return new uf5(b9eVar, new h1e((byte) 18), gt5Var);
        }
        hgi hgiVar = (hgi) b9eVar;
        return new uf5(hgiVar.a, hgiVar.b, gt5Var);
    }

    public static b9e T(gt5 gt5Var, Object obj) {
        return obj == null ? sp4.a : new uv5(new ok5(obj, (byte) 29), gt5Var);
    }

    public static String U(b9e b9eVar, String str) {
        b9eVar.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : b9eVar) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            bf3.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static hgi V(b9e b9eVar, gt5 gt5Var) {
        b9eVar.getClass();
        return new hgi(b9eVar, gt5Var);
    }

    public static fd5 W(b9e b9eVar, gt5 gt5Var) {
        return new fd5(new hgi(b9eVar, gt5Var), false, new h1e((byte) 19));
    }

    public static b9e X(b9e b9eVar, int i) {
        if (i < 0) {
            ds.g(tb2.k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return sp4.a;
        }
        return b9eVar instanceof gk4 ? ((gk4) b9eVar).a(i) : new pxg(b9eVar, i);
    }

    public static HashSet Y(hgi hgiVar) {
        HashSet hashSet = new HashSet();
        Iterator it = hgiVar.iterator();
        while (true) {
            ggi ggiVar = (ggi) it;
            if (!ggiVar.hasNext()) {
                return hashSet;
            }
            hashSet.add(ggiVar.next());
        }
    }

    public static List Z(b9e b9eVar) {
        b9eVar.getClass();
        Iterator it = b9eVar.iterator();
        if (!it.hasNext()) {
            return mp4.q;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return bn1.N(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
