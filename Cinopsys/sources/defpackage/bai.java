package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class bai implements dpe {
    public final x9i a;
    public final ydi b;
    public final aq1 c;
    public final ef8 d;

    public bai(x9i x9iVar, ydi ydiVar, aq1 aq1Var) {
        x9iVar.getClass();
        ydiVar.getClass();
        aq1Var.getClass();
        this.a = x9iVar;
        this.b = ydiVar;
        this.c = aq1Var;
        this.d = new ef8("TraktSharedLists");
    }

    public static int d(l48 l48Var) {
        f48 f48Var = l48Var.d;
        if (f48Var == null) {
            return 0;
        }
        List list = f48Var.a;
        List list2 = mp4.q;
        if (list == null) {
            list = list2;
        }
        int size = list.size();
        List list3 = f48Var.b;
        if (list3 == null) {
            list3 = list2;
        }
        int size2 = list3.size() + size;
        List list4 = f48Var.c;
        if (list4 == null) {
            list4 = list2;
        }
        int size3 = list4.size() + size2;
        List list5 = f48Var.d;
        if (list5 == null) {
            list5 = list2;
        }
        int size4 = list5.size() + size3;
        List list6 = f48Var.e;
        if (list6 != null) {
            list2 = list6;
        }
        return list2.size() + size4;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.dpe
    public final Object a(uoe uoeVar, List list, ja3 ja3Var) {
        aai aaiVar;
        if (ja3Var instanceof aai) {
            aaiVar = (aai) ja3Var;
            int i = aaiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaiVar.x = i - Integer.MIN_VALUE;
            } else {
                aaiVar = new aai(this, (la3) ja3Var);
            }
        } else {
            aaiVar = new aai(this, (la3) ja3Var);
        }
        aai aaiVar2 = aaiVar;
        Object objE = aaiVar2.v;
        int i2 = aaiVar2.x;
        byte b = 1;
        try {
            if (i2 == 0) {
                d26.N(objE);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (edg.H0(((pz7) obj).a) != null) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    aq1 aq1Var = this.c;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        pz7 pz7Var = (pz7) obj2;
                        arrayList2.add(new k3b(pz7Var.b, pz7Var.a));
                    }
                    aq1Var.getClass();
                    i48 i48VarA = aq1.a(arrayList2);
                    ydi ydiVar = this.b;
                    String str = uoeVar.c;
                    String str2 = uoeVar.a;
                    aaiVar2.x = 1;
                    bm2 bm2Var = ydiVar.a;
                    objE = bm2Var.e(qo6.c, "users/{id}/lists/{list_id}/items/remove", new sdi(str, str2, i48VarA, b), new wdi(bm2Var, (byte) 28), aaiVar2);
                    jc3 jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
            pbd pbdVar = (pbd) objE;
            boolean zA = pbdVar.a();
            int i4 = pbdVar.a;
            if (!zA && i4 != 404) {
                return i4 == 403 ? new acd(new voe()) : new acd(new o71(i4));
            }
            return woi.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.dpe
    public final Serializable b(la3 la3Var) {
        z9i z9iVar;
        if (la3Var instanceof z9i) {
            z9iVar = (z9i) la3Var;
            int i = z9iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z9iVar.x = i - Integer.MIN_VALUE;
            } else {
                z9iVar = new z9i(this, la3Var);
            }
        } else {
            z9iVar = new z9i(this, la3Var);
        }
        z9i z9iVar2 = z9iVar;
        Object objE = z9iVar2.v;
        int i2 = z9iVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                z9iVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/me/lists/collaborations", tw.v, new s9i(bm2Var, (byte) 14), z9iVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            Object obj = pbdVar.d;
            int i3 = pbdVar.a;
            List list = (List) obj;
            if (!pbdVar.a() || list == null) {
                this.d.b("Collaborations failed: " + i3);
                return new acd(new o71(i3));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uoe uoeVarU = nsh.u((nzh) it.next());
                if (uoeVarU != null) {
                    arrayList.add(uoeVarU);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.dpe
    public final Object c(uoe uoeVar, List list, ja3 ja3Var) {
        y9i y9iVar;
        ArrayList arrayList;
        c48 c48Var;
        if (ja3Var instanceof y9i) {
            y9iVar = (y9i) ja3Var;
            int i = y9iVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y9iVar.z = i - Integer.MIN_VALUE;
            } else {
                y9iVar = new y9i(this, (la3) ja3Var);
            }
        } else {
            y9iVar = new y9i(this, (la3) ja3Var);
        }
        y9i y9iVar2 = y9iVar;
        Object obj = y9iVar2.x;
        int i2 = y9iVar2.z;
        byte b = 0;
        try {
            if (i2 == 0) {
                d26.N(obj);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (edg.H0(((pz7) obj2).a) != null) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return new doe(0, 0, list.size());
                }
                aq1 aq1Var = this.c;
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList2.get(i3);
                    i3++;
                    pz7 pz7Var = (pz7) obj3;
                    arrayList3.add(new k3b(pz7Var.b, pz7Var.a));
                }
                aq1Var.getClass();
                i48 i48VarA = aq1.a(arrayList3);
                ydi ydiVar = this.b;
                String str = uoeVar.c;
                String str2 = uoeVar.a;
                y9iVar2.v = list;
                y9iVar2.w = arrayList2;
                y9iVar2.z = 1;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.c, "users/{id}/lists/{list_id}/items", new sdi(str, str2, i48VarA, b), new w9i(bm2Var, (byte) 9), y9iVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
                obj = objE;
                arrayList = arrayList2;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = y9iVar2.w;
                list = y9iVar2.v;
                d26.N(obj);
            }
            pbd pbdVar = (pbd) obj;
            boolean zA = pbdVar.a();
            int i4 = pbdVar.a;
            if (zA) {
                l48 l48Var = (l48) pbdVar.d;
                return new doe((l48Var == null || (c48Var = l48Var.a) == null) ? arrayList.size() : c48Var.a + c48Var.b + c48Var.c + c48Var.d + c48Var.e, 0, (list.size() - arrayList.size()) + (l48Var != null ? d(l48Var) : 0));
            }
            if (i4 == 420) {
                return new doe(0, list.size(), 0);
            }
            return i4 == 403 ? new acd(new voe()) : new acd(new o71(i4));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }
}
