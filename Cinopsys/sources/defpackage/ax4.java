package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ax4 extends ojg implements yt5 {
    public /* synthetic */ Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ax4(ja3 ja3Var, byte b) {
        super(6, ja3Var);
        this.w = b;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ax4 ax4Var = new ax4((ja3) obj6, (byte) 0);
                ax4Var.x = (Map) obj;
                ax4Var.y = (Map) obj2;
                ax4Var.z = (Map) obj3;
                ax4Var.A = (Map) obj4;
                ax4Var.B = (Map) obj5;
                return ax4Var.x(woiVar);
            case 1:
                ax4 ax4Var2 = new ax4((ja3) obj6, (byte) 1);
                ax4Var2.x = (List) obj;
                ax4Var2.y = (List) obj2;
                ax4Var2.z = (List) obj3;
                ax4Var2.A = (List) obj4;
                ax4Var2.B = (List) obj5;
                return ax4Var2.x(woiVar);
            default:
                ax4 ax4Var3 = new ax4((ja3) obj6, (byte) 2);
                ax4Var3.x = (h3j) obj;
                ax4Var3.y = (sza) obj2;
                ax4Var3.z = (List) obj3;
                ax4Var3.A = (List) obj4;
                ax4Var3.B = (List) obj5;
                return ax4Var3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        switch (this.w) {
            case 0:
                Map map = (Map) this.x;
                Map map2 = (Map) this.y;
                Map map3 = (Map) this.z;
                Map map4 = (Map) this.A;
                Map map5 = (Map) this.B;
                d26.N(obj);
                return new p9((Object) map, (Object) map2, (Object) map3, (Object) map4, (Object) map5, (byte) 7);
            case 1:
                List<yzd> list = (List) this.x;
                List list2 = (List) this.y;
                List list3 = (List) this.z;
                List<qt4> list4 = (List) this.A;
                List list5 = (List) this.B;
                d26.N(obj);
                int iQ = kk8.Q(rl2.t0(list2, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj2 : list2) {
                    linkedHashMap.put(new Integer(((pt4) obj2).a), obj2);
                }
                int iQ2 = kk8.Q(rl2.t0(list3, 10));
                if (iQ2 < 16) {
                    iQ2 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2);
                for (Object obj3 : list3) {
                    linkedHashMap2.put(new Integer(((rt4) obj3).a), obj3);
                }
                int iQ3 = kk8.Q(rl2.t0(list4, 10));
                if (iQ3 < 16) {
                    iQ3 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3);
                for (qt4 qt4Var : list4) {
                    linkedHashMap3.put(new Integer(qt4Var.a), new Integer(qt4Var.b));
                }
                Set setD1 = ql2.D1(list5);
                int iQ4 = kk8.Q(rl2.t0(list, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                for (yzd yzdVar : list) {
                    int i5 = yzdVar.a;
                    rt4 rt4Var = (rt4) cg5.i(i5, linkedHashMap2);
                    pt4 pt4Var = (pt4) cg5.i(i5, linkedHashMap);
                    int i6 = 0;
                    if (pt4Var != null) {
                        i2 = pt4Var.b;
                        i = pt4Var.c;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    if (i2 > 0) {
                        iIntValue = i2;
                    } else {
                        Integer num = (Integer) cg5.i(i5, linkedHashMap3);
                        iIntValue = num != null ? num.intValue() : 0;
                    }
                    if (rt4Var == null) {
                        i4 = 0;
                    } else {
                        if (i2 != 0 || (i3 = rt4Var.b) <= 0) {
                            i3 = rt4Var.c;
                        }
                        i4 = i3;
                    }
                    Integer num2 = new Integer(i5);
                    int i7 = yzdVar.a;
                    Integer num3 = yzdVar.d;
                    Double d = yzdVar.e;
                    boolean zContains = setD1.contains(new Integer(i7));
                    Integer num4 = new Integer(i2);
                    if (i2 == 0 && i == 0) {
                        num4 = null;
                    }
                    Integer num5 = num4;
                    if (rt4Var != null) {
                        i6 = rt4Var.b;
                    }
                    linkedHashMap4.put(num2, new h0e(i7, i4, iIntValue, num3, d, zContains, num5, i6, 8));
                }
                return linkedHashMap4;
            default:
                h3j h3jVar = (h3j) this.x;
                sza szaVar = (sza) this.y;
                List list6 = (List) this.z;
                List list7 = (List) this.A;
                List list8 = (List) this.B;
                d26.N(obj);
                return new xxa(h3jVar, szaVar, list6, ql2.f1(list7, list8));
        }
    }
}
