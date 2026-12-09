package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class y2e extends ojg implements ut5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ z3e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2e(z3e z3eVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = z3eVar;
        this.A = arrayList;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((y2e) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        z3e z3eVar = this.z;
        switch (b) {
            case 0:
                y2e y2eVar = new y2e(z3eVar, arrayList, ja3Var, (byte) 0);
                y2eVar.y = obj;
                return y2eVar;
            default:
                y2e y2eVar2 = new y2e(z3eVar, arrayList, ja3Var, (byte) 1);
                y2eVar2.y = obj;
                return y2eVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        rb9 rb9Var;
        Object objG;
        Object acdVar2;
        Object value2;
        rb9 rb9Var2;
        Object objH;
        byte b = this.w;
        Object obj2 = np4.q;
        ArrayList arrayList = this.A;
        jc3 jc3Var = jc3.q;
        z3e z3eVar = this.z;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                n5g n5gVar = z3eVar.J;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        cd9 cd9Var = z3eVar.d;
                        this.y = null;
                        this.x = true;
                        objG = cd9Var.g(arrayList, null, this);
                        if (objG == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objG = obj;
                    }
                    acdVar = (Map) objG;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(z3eVar.t.a, "Failed to fetch missing movie info", thA);
                }
                if (!(acdVar instanceof acd)) {
                    obj2 = acdVar;
                }
                Map map = (Map) obj2;
                if (!map.isEmpty()) {
                    mx6<rvb> mx6Var = ((p2e) n5gVar.getValue()).f;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
                    for (rvb rvbVarA : mx6Var) {
                        String str = rvbVarA.d;
                        String str2 = rvbVarA.e;
                        if ((str == null || str2 == null) && (rb9Var = (rb9) map.get(rvbVarA.a)) != null) {
                            String str3 = rvbVarA.d;
                            if (str3 == null) {
                                str3 = rb9Var.m;
                            }
                            String str4 = str3;
                            if (str2 == null) {
                                str2 = rb9Var.n;
                            }
                            String str5 = str2;
                            String str6 = rb9Var.i;
                            if (str6 == null) {
                                str6 = rvbVarA.f;
                            }
                            rvbVarA = rvb.a(rvbVarA, null, str4, str5, str6, 65479);
                        }
                        arrayList2.add(rvbVarA);
                    }
                    mx6 mx6VarH0 = ayc.h0(arrayList2);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -65, 16383)));
                    z3eVar.y();
                }
                return woiVar;
            default:
                n5g n5gVar2 = z3eVar.J;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        cd9 cd9Var2 = z3eVar.d;
                        this.y = null;
                        this.x = true;
                        objH = cd9Var2.h(arrayList, null, this);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objH = obj;
                    }
                    acdVar2 = (Map) objH;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    leg.g0(z3eVar.t.a, "Failed to fetch missing show info", thA2);
                }
                if (!(acdVar2 instanceof acd)) {
                    obj2 = acdVar2;
                }
                Map map2 = (Map) obj2;
                if (!map2.isEmpty()) {
                    mx6<rvb> mx6Var2 = ((p2e) n5gVar2.getValue()).g;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(mx6Var2, 10));
                    for (rvb rvbVarA2 : mx6Var2) {
                        String str7 = rvbVarA2.d;
                        String str8 = rvbVarA2.e;
                        if ((str7 == null || str8 == null) && (rb9Var2 = (rb9) map2.get(rvbVarA2.a)) != null) {
                            String str9 = rvbVarA2.d;
                            if (str9 == null) {
                                str9 = rb9Var2.m;
                            }
                            String str10 = str9;
                            if (str8 == null) {
                                str8 = rb9Var2.n;
                            }
                            String str11 = str8;
                            String str12 = rb9Var2.i;
                            if (str12 == null) {
                                str12 = rvbVarA2.f;
                            }
                            rvbVarA2 = rvb.a(rvbVarA2, null, str10, str11, str12, 65479);
                        }
                        arrayList3.add(rvbVarA2);
                    }
                    mx6 mx6VarH1 = ayc.h0(arrayList3);
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, p2e.a((p2e) value2, false, false, null, null, null, null, mx6VarH1, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -129, 16383)));
                    z3eVar.y();
                }
                return woiVar;
        }
    }
}
