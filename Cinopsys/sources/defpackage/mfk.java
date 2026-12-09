package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mfk implements l3d {
    public final g4d a;
    public final et5 b;
    public final et5 c;
    public final kp1 d;
    public final hc3 e;
    public final tv5 f;
    public final q8e g;

    public mfk(g4d g4dVar, ckc ckcVar, ckc ckcVar2, kp1 kp1Var) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = g4dVar;
        this.b = ckcVar;
        this.c = ckcVar2;
        this.d = kp1Var;
        this.e = da3VarA;
        this.f = new tv5();
        int i = r8e.a;
        this.g = new q8e(4);
    }

    public static ygc d(String str, byte[] bArr) {
        try {
            ygc ygcVarY = c2i.y(edg.t0(bArr));
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d("[Purchases] - " + se8Var.name(), "Parsed workflow '" + str + "' (" + ygcVarY.b().size() + " step(s))");
            }
            return ygcVarY;
        } catch (Exception e) {
            Log.e("[Purchases] - ERROR", "Failed to parse workflow '" + str + "' body.", e);
            return null;
        }
    }

    @Override // defpackage.l3d
    public final void a(int i) {
        i53.A(this.e, null, null, new fl0(this, i, null, (byte) 17), 3);
    }

    @Override // defpackage.l3d
    public final void b(int i) {
        this.f.a(i);
    }

    public final void c(LinkedHashMap linkedHashMap) {
        LinkedHashSet linkedHashSet;
        if (linkedHashMap != null) {
            Iterable iterable = (Iterable) this.c.b();
            linkedHashSet = new LinkedHashSet();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String str = (String) linkedHashMap.get((String) it.next());
                if (str != null) {
                    linkedHashSet.add(str);
                }
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null || linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            i53.A(this.e, null, null, new fd6(this, this.d, (String) it2.next(), null), 3);
        }
    }

    public final boolean e() {
        gfk gfkVar = (gfk) this.f.b;
        if (gfkVar == null) {
            return false;
        }
        String str = (String) this.b.b();
        String str2 = str != null ? (String) gfkVar.b.get(str) : null;
        return str2 == null || gfkVar.a.containsKey(str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, ja3 ja3Var) {
        hfk hfkVar;
        if (ja3Var instanceof hfk) {
            hfkVar = (hfk) ja3Var;
            int i = hfkVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hfkVar.y = i - Integer.MIN_VALUE;
            } else {
                hfkVar = new hfk(this, ja3Var);
            }
        } else {
            hfkVar = new hfk(this, ja3Var);
        }
        Object objG = hfkVar.w;
        int i2 = hfkVar.y;
        if (i2 == 0) {
            d26.N(objG);
            hfkVar.v = str;
            hfkVar.y = 1;
            objG = g(str, hfkVar);
            Object obj = jc3.q;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = hfkVar.v;
            d26.N(objG);
        }
        byte[] bArr = (byte[]) objG;
        if (bArr == null) {
            return null;
        }
        return d(str, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v5, types: [byte[], java.io.Serializable] */
    public final Serializable g(String str, ja3 ja3Var) {
        ifk ifkVar;
        String str2;
        if (ja3Var instanceof ifk) {
            ifkVar = (ifk) ja3Var;
            int i = ifkVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ifkVar.y = i - Integer.MIN_VALUE;
            } else {
                ifkVar = new ifk(this, ja3Var);
            }
        } else {
            ifkVar = new ifk(this, ja3Var);
        }
        Object objT = ifkVar.w;
        int i2 = ifkVar.y;
        if (i2 == 0) {
            d26.N(objT);
            l4d l4dVar = l4d.Workflows;
            wwi wwiVar = new wwi((byte) 13);
            ifkVar.v = str;
            ifkVar.y = 1;
            g4d g4dVar = this.a;
            objT = i53.T(g4dVar.f, new ub2(g4dVar, l4dVar, str, wwiVar, null, (byte) 5), ifkVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = ifkVar.v;
            d26.N(objT);
        }
        ?? r12 = (byte[]) objT;
        if (r12 != 0) {
            return r12;
        }
        Log.e("[Purchases] - ERROR", "Workflow '" + str2 + "' is unavailable from remote config.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x011e  */
    /* JADX WARN: Code duplicated, block: B:69:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x0144, please report this as an issue */
    public final Object h(int i, la3 la3Var) {
        jfk jfkVar;
        boolean z;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String strD;
        ArrayList arrayList;
        Map mapB0;
        se8 se8Var;
        String str;
        byte[] bArr;
        k3b k3bVar;
        if (la3Var instanceof jfk) {
            jfkVar = (jfk) la3Var;
            int i2 = jfkVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jfkVar.A = i2 - Integer.MIN_VALUE;
            } else {
                jfkVar = new jfk(this, la3Var);
            }
        } else {
            jfkVar = new jfk(this, la3Var);
        }
        Object objE = jfkVar.y;
        jc3 jc3Var = jc3.q;
        int i3 = jfkVar.A;
        byte b = 0;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(objE);
            tv5 tv5Var = this.f;
            synchronized (tv5Var.a) {
                z = tv5Var.c >= i;
            }
            if (z && e()) {
                return woi.a;
            }
            g4d g4dVar = this.a;
            l4d l4dVar = l4d.Workflows;
            jfkVar.v = i;
            jfkVar.A = 1;
            objE = g4dVar.e(l4dVar, jfkVar);
            if (objE != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            i = jfkVar.v;
            d26.N(objE);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = jfkVar.v;
            linkedHashMap2 = jfkVar.x;
            linkedHashMap = jfkVar.w;
            d26.N(objE);
        }
        arrayList = new ArrayList();
        for (k3b k3bVar2 : (Iterable) objE) {
            str = (String) k3bVar2.q;
            bArr = (byte[]) k3bVar2.t;
            if (bArr != null) {
                k3bVar = new k3b(str, e77.H(ip7.q, new f6a(this, str, bArr)));
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        mapB0 = jk8.b0(arrayList);
        se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed workflows cache: " + mapB0.size() + " eligible workflow(s), " + linkedHashMap.size() + " offering mapping(s).");
        }
        this.f.c(i, new gfk(mapB0, linkedHashMap, linkedHashMap2));
        c(linkedHashMap);
        return woi.a;
        j33 j33Var = (j33) objE;
        if (j33Var == null) {
            return woi.a;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        String str2 = (String) this.b.b();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : j33Var.q.entrySet()) {
            String str3 = (String) entry.getKey();
            q4d q4dVar = (q4d) entry.getValue();
            Object obj = q4dVar.c.get("offering_identifier");
            zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
            if (zb7Var == null) {
                strD = null;
            } else {
                if (!zb7Var.f()) {
                    zb7Var = null;
                }
                if (zb7Var != null) {
                    strD = zb7Var.d();
                } else {
                    strD = null;
                }
            }
            if (strD != null) {
                linkedHashMap3.put(strD, str3);
            }
            String str4 = q4dVar.a;
            if (str4 != null) {
                linkedHashMap4.put(str3, str4);
            }
            if (q4dVar.b || (strD != null && strD.equals(str2))) {
                arrayList2.add(str3);
            }
        }
        lfk lfkVar = new lfk(arrayList2, this, ja3Var, b);
        jfkVar.w = linkedHashMap3;
        jfkVar.x = linkedHashMap4;
        jfkVar.v = i;
        jfkVar.A = 2;
        objE = bv3.q(jfkVar, lfkVar);
        if (objE != jc3Var) {
            linkedHashMap = linkedHashMap3;
            linkedHashMap2 = linkedHashMap4;
            arrayList = new ArrayList();
            while (r15.hasNext()) {
                str = (String) k3bVar2.q;
                bArr = (byte[]) k3bVar2.t;
                if (bArr != null) {
                    k3bVar = new k3b(str, e77.H(ip7.q, new f6a(this, str, bArr)));
                } else {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    arrayList.add(k3bVar);
                }
            }
            mapB0 = jk8.b0(arrayList);
            se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed workflows cache: " + mapB0.size() + " eligible workflow(s), " + linkedHashMap.size() + " offering mapping(s).");
            }
            this.f.c(i, new gfk(mapB0, linkedHashMap, linkedHashMap2));
            c(linkedHashMap);
            return woi.a;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        kfk kfkVar;
        if (la3Var instanceof kfk) {
            kfkVar = (kfk) la3Var;
            int i = kfkVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kfkVar.x = i - Integer.MIN_VALUE;
            } else {
                kfkVar = new kfk(this, la3Var);
            }
        } else {
            kfkVar = new kfk(this, la3Var);
        }
        Object obj = kfkVar.v;
        int i2 = kfkVar.x;
        ja3 ja3Var = null;
        Object obj2 = woi.a;
        g4d g4dVar = this.a;
        Object obj3 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            kfkVar.x = 1;
            Object objT = i53.T(g4dVar.f, new sec((byte) 4, ja3Var, (Object) g4dVar, (Object) l4d.Workflows), kfkVar);
            if (objT != obj3) {
                objT = obj2;
            }
            if (objT != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        int i3 = g4dVar.u.get();
        kfkVar.x = 2;
        return h(i3, kfkVar) == obj3 ? obj3 : obj2;
    }

    public final void j(int i) {
        i53.A(this.e, null, null, new hl0(this, i, null, (byte) 6), 3);
    }
}
