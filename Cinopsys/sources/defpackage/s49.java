package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class s49 implements dpe {
    public final /* synthetic */ byte a = 1;
    public final ef8 b;
    public final Object c;
    public final Object d;

    public s49(t69 t69Var, jm8 jm8Var) {
        t69Var.getClass();
        jm8Var.getClass();
        this.c = t69Var;
        this.d = jm8Var;
        this.b = new ef8("MdblistSharedLists");
    }

    public static jcf d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((pz7) obj).b == wh9.t) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add(e((pz7) obj2));
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = null;
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (((pz7) obj3).b == wh9.u) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj4 = arrayList4.get(i);
            i++;
            arrayList5.add(e((pz7) obj4));
        }
        return new jcf(arrayList3, arrayList5.isEmpty() ? null : arrayList5);
    }

    public static final gcf e(pz7 pz7Var) {
        Long lJ0 = edg.J0(pz7Var.a);
        Integer num = pz7Var.p;
        return new gcf(new krf(114, lJ0, null, pz7Var.o, num != null ? String.valueOf(num.intValue()) : null, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    @Override // defpackage.dpe
    public final Object a(uoe uoeVar, List list, ja3 ja3Var) {
        zmf zmfVar;
        switch (this.a) {
            case 0:
                return new acd(new UnsupportedOperationException("MDBList shared lists are read-only"));
            default:
                if (ja3Var instanceof zmf) {
                    zmfVar = (zmf) ja3Var;
                    int i = zmfVar.x;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        zmfVar.x = i - Integer.MIN_VALUE;
                    } else {
                        zmfVar = new zmf(this, (la3) ja3Var);
                    }
                } else {
                    zmfVar = new zmf(this, (la3) ja3Var);
                }
                zmf zmfVar2 = zmfVar;
                Object objE = zmfVar2.v;
                int i2 = zmfVar2.x;
                byte b = 1;
                try {
                    if (i2 == 0) {
                        d26.N(objE);
                        Long lJ0 = edg.J0(uoeVar.a);
                        if (lJ0 == null) {
                            return new acd(new IllegalArgumentException("Not a Simkl list id"));
                        }
                        long jLongValue = lJ0.longValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            wh9 wh9Var = ((pz7) obj).b;
                            if (wh9Var == wh9.t || wh9Var == wh9.u) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            eff effVar = (eff) this.c;
                            jcf jcfVarD = d(arrayList);
                            zmfVar2.x = 1;
                            bm2 bm2Var = effVar.a;
                            objE = bm2Var.e(qo6.c, "lists/{listId}/items/remove", new aff(jLongValue, jcfVarD, b), new dff(bm2Var, (byte) 6), zmfVar2);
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
                    if (!pbdVar.a()) {
                        g4f g4fVar = h4f.Companion;
                        v1 v1Var = pbdVar.e;
                        String str = v1Var != null ? v1Var.q : null;
                        g4fVar.getClass();
                        h4f h4fVarA = g4f.a(str);
                        return e77.i(h4fVarA != null ? h4fVarA.a : null, "no_access") ? new acd(new voe()) : new acd(new o71(pbdVar.a));
                    }
                    return woi.a;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    return new acd(e2);
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r0 == r8) goto L30;
     */
    @Override // defpackage.dpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable b(defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s49.b(la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x012b, code lost:
    
        if (r2.equals("max_items") != false) goto L80;
     */
    @Override // defpackage.dpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.uoe r10, java.util.List r11, defpackage.ja3 r12) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s49.c(uoe, java.util.List, ja3):java.lang.Object");
    }

    public s49(eff effVar, rpf rpfVar) {
        effVar.getClass();
        rpfVar.getClass();
        this.c = effVar;
        this.d = rpfVar;
        this.b = new ef8("SimklSharedLists");
    }
}
