package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hi6 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ki6 y;
    public final /* synthetic */ zi8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi6(ki6 ki6Var, zi8 zi8Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ki6Var;
        this.z = zi8Var;
        this.A = str;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((hi6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new hi6(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new hi6(this.y, this.z, this.A, ja3Var, (byte) 1);
            case 2:
                return new hi6(this.y, this.z, this.A, ja3Var, (byte) 2);
            default:
                return new hi6(this.y, this.z, this.A, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objR;
        Object objR2;
        Object objS;
        Object objS2;
        byte b = this.w;
        ki6 ki6Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        objR = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar = ki6Var.a;
                this.x = true;
                objR = x9i.r(x9iVar, "anticipated", "", 1, 12, this.z, this.A, this, 16);
                if (objR == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) objR;
                if (pbdVar.a()) {
                    List list = (List) pbdVar.d;
                    if (list != null) {
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((f2i) it.next()).h);
                        }
                        return arrayList;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar);
                }
                return null;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        objR2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar2 = ki6Var.a;
                this.x = true;
                objR2 = x9i.r(x9iVar2, "trending", "", 1, 50, this.z, this.A, this, 16);
                if (objR2 == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar2 = (pbd) objR2;
                if (pbdVar2.a()) {
                    List list2 = (List) pbdVar2.d;
                    if (list2 != null) {
                        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((f2i) it2.next()).h);
                        }
                        return arrayList2;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar2);
                }
                return null;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        objS = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar3 = ki6Var.a;
                this.x = true;
                objS = x9i.s(x9iVar3, "anticipated", "", 1, 12, this.z, this.A, this, 16);
                if (objS == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar3 = (pbd) objS;
                if (pbdVar3.a()) {
                    List list3 = (List) pbdVar3.d;
                    if (list3 != null) {
                        ArrayList arrayList3 = new ArrayList(rl2.t0(list3, 10));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((sbi) it3.next()).g);
                        }
                        return arrayList3;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar3);
                }
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        objS2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar4 = ki6Var.a;
                this.x = true;
                objS2 = x9i.s(x9iVar4, "trending", "", 1, 50, this.z, this.A, this, 16);
                if (objS2 == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar4 = (pbd) objS2;
                if (pbdVar4.a()) {
                    List list4 = (List) pbdVar4.d;
                    if (list4 != null) {
                        ArrayList arrayList4 = new ArrayList(rl2.t0(list4, 10));
                        Iterator it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(((sbi) it4.next()).g);
                        }
                        return arrayList4;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar4);
                }
                return null;
        }
    }
}
