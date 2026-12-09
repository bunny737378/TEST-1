package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vu9 extends ojg implements gt5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 1;
    public Object x;
    public boolean y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu9(mv9 mv9Var, String str, String str2, Integer num, Integer num2, String str3, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = mv9Var;
        this.x = str;
        this.A = str2;
        this.C = num;
        this.D = num2;
        this.B = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((vu9) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.D;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                return new vu9((mv9) this.z, (String) this.x, (String) this.A, (Integer) obj2, (Integer) obj, (String) obj3, ja3Var);
            case 1:
                return new vu9((HashMap) this.A, (vva) obj3, (uva) obj2, (ym9) obj, ja3Var);
            default:
                return new vu9((List) obj3, (kmg) obj2, (de6) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objH;
        HashMap map;
        String str;
        kmg kmgVar;
        de6 de6Var;
        Iterator it;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    this.y = true;
                    return mv9.d((mv9) this.z, (String) this.x, (String) this.A, (Integer) obj3, (Integer) obj2, (String) obj4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    HashMap map2 = (HashMap) this.A;
                    vva vvaVar = (vva) obj4;
                    String str2 = vvaVar.a;
                    uva uvaVar = (uva) obj3;
                    ym9 ym9Var = (ym9) obj2;
                    Object obj5 = map2.get(str2);
                    if (obj5 != null) {
                        return obj5;
                    }
                    String str3 = vvaVar.a;
                    this.z = map2;
                    this.x = str2;
                    this.y = true;
                    objH = uvaVar.h(this, ym9Var, str3);
                    if (objH == jc3Var) {
                        return jc3Var;
                    }
                    map = map2;
                    str = str2;
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) this.x;
                    HashMap map3 = (HashMap) this.z;
                    d26.N(obj);
                    map = map3;
                    objH = obj;
                }
                Map map4 = (Map) objH;
                map.put(str, map4);
                return map4;
            default:
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    kmgVar = (kmg) obj3;
                    de6Var = (de6) obj2;
                    it = ((List) obj4).iterator();
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.A;
                    de6Var = (de6) this.x;
                    kmgVar = (kmg) this.z;
                    d26.N(obj);
                }
                Iterator it2 = it;
                kmg kmgVar2 = kmgVar;
                while (it2.hasNext()) {
                    vtg vtgVar = (vtg) it2.next();
                    sc6 sc6Var = kmgVar2.e;
                    wh9 wh9Var = vtgVar.c;
                    String str4 = vtgVar.d;
                    Integer num = vtgVar.e;
                    int iIntValue = num != null ? num.intValue() : -1;
                    this.z = kmgVar2;
                    this.x = de6Var;
                    this.A = it2;
                    this.y = true;
                    if (sc6Var.a(de6Var, wh9Var, str4, iIntValue, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu9(HashMap map, vva vvaVar, uva uvaVar, ym9 ym9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = map;
        this.B = vvaVar;
        this.C = uvaVar;
        this.D = ym9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu9(List list, kmg kmgVar, de6 de6Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = list;
        this.C = kmgVar;
        this.D = de6Var;
    }
}
