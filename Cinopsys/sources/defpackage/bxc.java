package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bxc extends ojg implements xt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxc() {
        super(5, null);
        this.w = (byte) 1;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 5;
        switch (b) {
            case 0:
                bxc bxcVar = new bxc(i, (ja3) obj5, (byte) 0);
                bxcVar.x = (List) obj;
                bxcVar.y = (List) obj2;
                bxcVar.z = (List) obj3;
                bxcVar.A = (List) obj4;
                return bxcVar.x(woiVar);
            case 1:
                bxc bxcVar2 = new bxc(i, (ja3) obj5, (byte) 1);
                bxcVar2.x = (String) obj;
                bxcVar2.y = (String) obj2;
                bxcVar2.z = (String) obj3;
                bxcVar2.A = (String) obj4;
                return bxcVar2.x(woiVar);
            default:
                bxc bxcVar3 = new bxc(i, (ja3) obj5, (byte) 2);
                bxcVar3.x = (Map) obj;
                bxcVar3.y = (Map) obj2;
                bxcVar3.z = (Map) obj3;
                bxcVar3.A = (Map) obj4;
                return bxcVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                List list = (List) this.x;
                List<rtc> list2 = (List) this.y;
                List<rtc> list3 = (List) this.z;
                List<rtc> list4 = (List) this.A;
                d26.N(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list.iterator();
                while (true) {
                    int iIntValue = 0;
                    if (!it.hasNext()) {
                        for (rtc rtcVar : list2) {
                            Integer num = new Integer(rtcVar.a);
                            Integer num2 = (Integer) cg5.i(rtcVar.a, linkedHashMap);
                            linkedHashMap.put(num, new Integer((num2 != null ? num2.intValue() : 0) + rtcVar.b));
                        }
                        for (rtc rtcVar2 : list3) {
                            Integer num3 = new Integer(rtcVar2.a);
                            Integer num4 = (Integer) cg5.i(rtcVar2.a, linkedHashMap);
                            linkedHashMap.put(num3, new Integer((num4 != null ? num4.intValue() : 0) + rtcVar2.b));
                        }
                        for (rtc rtcVar3 : list4) {
                            Integer num5 = new Integer(rtcVar3.a);
                            Integer num6 = (Integer) cg5.i(rtcVar3.a, linkedHashMap);
                            linkedHashMap.put(num5, new Integer((num6 != null ? num6.intValue() : 0) + rtcVar3.b));
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            int iIntValue2 = ((Number) entry.getKey()).intValue();
                            if (1 <= iIntValue2 && iIntValue2 < 11) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Map mapB0 = jk8.b0(ql2.n1(jk8.Z(linkedHashMap2), new fvc((byte) 2)));
                        return new stc(ql2.p1(mapB0.values()), mapB0);
                    }
                    rtc rtcVar4 = (rtc) it.next();
                    Integer num7 = new Integer(rtcVar4.a);
                    Integer num8 = (Integer) cg5.i(rtcVar4.a, linkedHashMap);
                    if (num8 != null) {
                        iIntValue = num8.intValue();
                    }
                    linkedHashMap.put(num7, new Integer(iIntValue + rtcVar4.b));
                }
                break;
            case 1:
                String str = (String) this.x;
                String str2 = (String) this.y;
                String str3 = (String) this.z;
                String str4 = (String) this.A;
                d26.N(obj);
                List list5 = t24.a;
                mx6 mx6VarH0 = ayc.h0(t24.d(str, list5));
                List list6 = t24.b;
                return new t6d(mx6VarH0, ayc.h0(t24.d(str2, list6)), ayc.m0(t24.c(str3, list5)), ayc.m0(t24.c(str4, list6)));
            default:
                Map map = (Map) this.x;
                Map map2 = (Map) this.y;
                Map map3 = (Map) this.z;
                Map map4 = (Map) this.A;
                d26.N(obj);
                return new wyd(map, map2, map3, map4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bxc(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
