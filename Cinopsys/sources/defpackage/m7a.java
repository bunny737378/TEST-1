package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m7a extends pzi {
    public static final hb7 h = dtk.b(new x5a(1));
    public final z6a b;
    public final s77 c;
    public final tmd d;
    public final kzf e = new kzf();
    public final n5g f;
    public final n5g g;

    public m7a(z6a z6aVar, s77 s77Var, tmd tmdVar) {
        Object value;
        List list;
        this.b = z6aVar;
        this.c = s77Var;
        this.d = tmdVar;
        n5g n5gVarA = o5g.a(Boolean.FALSE);
        this.f = n5gVarA;
        this.g = n5gVarA;
        bm2 bm2Var = tmdVar.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) bm2Var.t;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) bm2Var.w;
        ja3 ja3Var = null;
        try {
            n5g n5gVar = (n5g) linkedHashMap2.get("nav_back_stack");
            if (n5gVar == null || (value = n5gVar.getValue()) == null) {
                value = linkedHashMap.get("nav_back_stack");
            }
        } catch (ClassCastException unused) {
            linkedHashMap.remove("nav_back_stack");
            ((LinkedHashMap) bm2Var.v).remove("nav_back_stack");
            linkedHashMap2.remove("nav_back_stack");
            value = null;
        }
        String str = (String) value;
        if (str == null) {
            list = null;
        } else {
            try {
                hb7 hb7Var = h;
                hb7Var.getClass();
                Object objB = hb7Var.b(new le0(uc2.Companion.serializer()), str);
                list = (List) (((List) objB).isEmpty() ? null : objB);
            } catch (Exception e) {
                vc7 vc7Var = ef8.b;
                leg.X0("NavigatorViewModel", null, "Discarding unreadable saved back stack: " + e.getMessage(), false);
                list = null;
            }
        }
        if (list != null) {
            this.e.addAll(list);
            n5g n5gVar2 = this.f;
            Boolean bool = Boolean.TRUE;
            n5gVar2.getClass();
            n5gVar2.n(null, bool);
        } else {
            bn1.i++;
            i53.A(e9e.r(this), null, null, new vo3(this, ja3Var, (byte) 2), 3);
        }
        i53.A(e9e.r(this), null, null, new x40(this, ja3Var, (byte) 10), 3);
    }

    public static void h(m7a m7aVar, sm1 sm1Var) {
        kzf kzfVar = m7aVar.e;
        kzfVar.getClass();
        List listI0 = rpe.i0(tl8.q(kzfVar).c, sm1Var);
        kzfVar.clear();
        kzfVar.addAll(listI0);
    }

    public final void e() {
        kzf kzfVar = this.e;
        kzfVar.getClass();
        List listV = rpe.V(tl8.q(kzfVar).c);
        kzfVar.clear();
        kzfVar.addAll(listV);
    }

    public final void f(uc2 uc2Var) {
        uc2Var.getClass();
        kzf kzfVar = this.e;
        kzfVar.getClass();
        List listX = rpe.X(tl8.q(kzfVar).c, uc2Var);
        kzfVar.clear();
        kzfVar.addAll(listX);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        l7a l7aVar;
        if (la3Var instanceof l7a) {
            l7aVar = (l7a) la3Var;
            int i = l7aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l7aVar.x = i - Integer.MIN_VALUE;
            } else {
                l7aVar = new l7a(this, la3Var);
            }
        } else {
            l7aVar = new l7a(this, la3Var);
        }
        Object objQ = l7aVar.v;
        int i2 = l7aVar.x;
        kzf kzfVar = this.e;
        woi woiVar = woi.a;
        if (i2 == 0) {
            d26.N(objQ);
            kzfVar.getClass();
            w2 w2Var = tl8.q(kzfVar).c;
            w2Var.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : w2Var) {
                uc2 uc2Var = (uc2) obj;
                if (!(uc2Var instanceof ond) && !(uc2Var instanceof pge) && !(uc2Var instanceof ekg)) {
                    break;
                }
                arrayList.add(obj);
            }
            if (!arrayList.isEmpty()) {
                kzfVar.clear();
                kzfVar.addAll(arrayList);
                return woiVar;
            }
            l7aVar.x = 1;
            objQ = ayc.Q(this.b, l7aVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objQ);
        }
        r6a r6aVar = (r6a) objQ;
        List listY = v76.Y(r6aVar.a, r6aVar.b);
        kzfVar.clear();
        kzfVar.addAll(listY);
        return woiVar;
    }
}
