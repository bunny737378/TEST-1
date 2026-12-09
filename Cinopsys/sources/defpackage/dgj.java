package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dgj extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgj(wh9 wh9Var, wgj wgjVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 0;
        this.z = wh9Var;
        this.y = wgjVar;
        this.A = str;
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
        return ((dgj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new dgj(this.z, this.y, this.A, ja3Var);
            case 1:
                return new dgj(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new dgj(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0192  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [tdb] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objC0;
        Long l;
        String strConcat;
        Object objC1;
        Long lJ0;
        byte b = this.w;
        wgj wgjVar = this.y;
        String str = this.A;
        wh9 wh9Var = this.z;
        jc3 jc3Var = jc3.q;
        Object ce9Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                List list = mp4.q;
                if (!z) {
                    d26.N(obj);
                    if (wh9Var != wh9.t) {
                        return list;
                    }
                    this.x = true;
                    objC0 = wgjVar.c0(this, wh9Var, str);
                    if (objC0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objC0 = obj;
                }
                ucj ucjVar = ((r2k) objC0).K;
                if (ucjVar != null && (l = ucjVar.a) != null) {
                    long jLongValue = l.longValue();
                    List list2 = ucjVar.d;
                    if (list2 != null) {
                        list = list2;
                    }
                    String strM = tb2.m("collection:", jLongValue);
                    String str2 = ucjVar.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    String str4 = ucjVar.c;
                    String str5 = (str4 == null || xcg.X0(str4)) ? null : str4;
                    int size = list.size();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str6 = ((r2k) it.next()).h;
                        if (str6 == null) {
                            strConcat = null;
                        } else {
                            if (xcg.X0(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str6);
                            } else {
                                strConcat = null;
                            }
                        }
                        if (strConcat != null) {
                            arrayList.add(strConcat);
                        }
                    }
                    ce9Var = new ce9(strM, str3, str5, null, size, true, false, ayc.k0(arrayList));
                }
                return bn1.P(ce9Var);
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        objC1 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                this.x = true;
                objC1 = wgjVar.c0(this, wh9Var, str);
                if (objC1 == jc3Var) {
                    return jc3Var;
                }
                r2k r2kVar = (r2k) objC1;
                vxj vxjVar = r2kVar.H;
                if (vxjVar != null) {
                    s25 s25VarU = bgd.u(r2kVar);
                    Double d = vxjVar.a;
                    if (d != null) {
                        if (d.doubleValue() <= 0.0d) {
                            d = null;
                        }
                        if (d != null) {
                            double dDoubleValue = d.doubleValue();
                            Map map = vxjVar.c;
                            if (map == null) {
                                map = np4.q;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Map.Entry entry : map.entrySet()) {
                                String str7 = (String) entry.getKey();
                                int iIntValue = ((Number) entry.getValue()).intValue();
                                Integer numH0 = edg.H0(str7);
                                k3b k3bVar = numH0 != null ? new k3b(Integer.valueOf(numH0.intValue()), Integer.valueOf(iIntValue)) : null;
                                if (k3bVar != null) {
                                    arrayList2.add(k3bVar);
                                }
                            }
                            Object objL0 = ayc.l0(jk8.b0(arrayList2));
                            Integer num = vxjVar.b;
                            int iIntValue2 = num != null ? num.intValue() : 0;
                            ce9Var = ((l2) objL0).isEmpty() ? null : objL0;
                            if (ce9Var == null) {
                                ce9Var = vdb.v;
                                ce9Var.getClass();
                            }
                            return new kf9(dDoubleValue, iIntValue2, ce9Var, s25VarU);
                        }
                    }
                }
                return null;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String strW = wgj.W(wh9Var);
                if (strW == null || (lJ0 = edg.J0(str)) == null) {
                    return null;
                }
                long jLongValue2 = lJ0.longValue();
                wgj wgjVar2 = this.y;
                qgj qgjVar = new qgj(wgjVar2, strW, jLongValue2, null);
                this.x = true;
                Object objB = wgjVar2.p.b(strW + ":" + jLongValue2, false, qgjVar, this);
                return objB == jc3Var ? jc3Var : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dgj(wgj wgjVar, wh9 wh9Var, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wgjVar;
        this.z = wh9Var;
        this.A = str;
    }
}
