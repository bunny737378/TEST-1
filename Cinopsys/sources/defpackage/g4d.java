package defpackage;

import android.util.Log;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class g4d {
    public static final long w;
    public static final /* synthetic */ int x = 0;
    public final vv0 a;
    public final vx b;
    public final fsc c;
    public final bg2 d;
    public final hc3 e;
    public final ac3 f;
    public final akc g;
    public final wx3 h;
    public final k3d i;
    public final et5 j;
    public final gt5 k;
    public final boolean l;
    public final AtomicBoolean m;
    public final AtomicInteger n;
    public final Object o;
    public volatile Date p;
    public volatile Date q;
    public boolean r;
    public volatile String s;
    public volatile sv2 t;
    public final AtomicInteger u;
    public final CopyOnWriteArrayList v;

    static {
        xw2 xw2Var = uk4.t;
        w = bki.d0(1, yk4.MINUTES);
    }

    public g4d(vv0 vv0Var, vx vxVar, fsc fscVar, akc akcVar, wx3 wx3Var, k3d k3dVar, s54 s54Var, boolean z) {
        bg2 bg2Var = new bg2((byte) 5);
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3Var));
        v3d v3dVar = v3d.z;
        gx3Var.getClass();
        this.a = vv0Var;
        this.b = vxVar;
        this.c = fscVar;
        this.d = bg2Var;
        this.e = da3VarA;
        this.f = gx3Var;
        this.g = akcVar;
        this.h = wx3Var;
        this.i = k3dVar;
        this.j = s54Var;
        this.k = v3dVar;
        this.l = z;
        this.m = new AtomicBoolean(false);
        this.n = new AtomicInteger(0);
        this.o = new Object();
        this.u = new AtomicInteger(0);
        this.v = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(la3 la3Var) {
        w3d w3dVar;
        woi woiVar = woi.a;
        if (la3Var instanceof w3d) {
            w3dVar = (w3d) la3Var;
            int i = w3dVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w3dVar.x = i - Integer.MIN_VALUE;
            } else {
                w3dVar = new w3d(this, la3Var);
            }
        } else {
            w3dVar = new w3d(this, la3Var);
        }
        Object objB = w3dVar.v;
        Object obj = jc3.q;
        int i2 = w3dVar.x;
        String str = null;
        if (i2 == 0) {
            d26.N(objB);
            w3dVar.x = 1;
            objB = b(w3dVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objB);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objB);
        if (((Boolean) objB).booleanValue()) {
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v("[Purchases] - " + se8Var.name(), "Cold remote config read waiting on the refresh already in progress.");
                return woiVar;
            }
        } else {
            String str2 = this.s;
            if (str2 == null) {
                str2 = (String) this.j.b();
            }
            if (str2 != null && !xcg.X0(str2)) {
                str = str2;
            }
            if (!this.l || str == null) {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                    StringBuilder sb = new StringBuilder("Cold remote config read skipped on-demand sync (disabled=");
                    sb.append(!this.l);
                    sb.append(", user known=");
                    sb.append(str != null);
                    sb.append(").");
                    Log.v(strL, sb.toString());
                }
            } else {
                se8 se8Var3 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.v("[Purchases] - " + se8Var3.name(), "Cold remote config read requesting an on-demand sync.");
                }
                i(str, q3d.Read);
                w3dVar.x = 2;
                if (b(w3dVar) == obj) {
                    return obj;
                }
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        x3d x3dVar;
        sv2 sv2Var;
        if (la3Var instanceof x3d) {
            x3dVar = (x3d) la3Var;
            int i = x3dVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x3dVar.x = i - Integer.MIN_VALUE;
            } else {
                x3dVar = new x3d(this, la3Var);
            }
        } else {
            x3dVar = new x3d(this, la3Var);
        }
        Object obj = x3dVar.v;
        jc3 jc3Var = jc3.q;
        int i2 = x3dVar.x;
        if (i2 == 0) {
            d26.N(obj);
            synchronized (this.o) {
                sv2Var = this.t;
            }
            if (sv2Var == null) {
                return Boolean.FALSE;
            }
            x3dVar.x = 1;
            if (sv2Var.C(x3dVar) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(l4d l4dVar, String str, la3 la3Var) {
        y3d y3dVar;
        q4d q4dVar;
        if (la3Var instanceof y3d) {
            y3dVar = (y3d) la3Var;
            int i = y3dVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y3dVar.z = i - Integer.MIN_VALUE;
            } else {
                y3dVar = new y3d(this, la3Var);
            }
        } else {
            y3dVar = new y3d(this, la3Var);
        }
        Object obj = y3dVar.x;
        int i2 = y3dVar.z;
        akc akcVar = this.g;
        if (i2 == 0) {
            d26.N(obj);
            j33 j33VarA = akcVar.a(l4dVar);
            if (j33VarA != null && (q4dVar = (q4d) j33VarA.get(str)) != null) {
                return q4dVar;
            }
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Remote config item '" + str + "' not committed yet; awaiting config.");
            }
            y3dVar.v = l4dVar;
            y3dVar.w = str;
            y3dVar.z = 1;
            Object objA = a(y3dVar);
            Object obj2 = jc3.q;
            if (objA == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = y3dVar.w;
            l4dVar = y3dVar.v;
            d26.N(obj);
        }
        j33 j33VarA2 = akcVar.a(l4dVar);
        q4d q4dVar2 = j33VarA2 != null ? (q4d) j33VarA2.get(str) : null;
        if (q4dVar2 == null) {
            se8 se8Var2 = se8.VERBOSE;
            if (m23.a.compareTo(se8Var2) <= 0) {
                String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                StringBuilder sbU = lra.u("Remote config item '", str, "' not found in topic '");
                sbU.append(l4dVar.a());
                sbU.append("'.");
                Log.v(strL, sbU.toString());
            }
        }
        return q4dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0099, please report this as an issue */
    public final Object d(l4d l4dVar, la3 la3Var) {
        z3d z3dVar;
        j33 j33VarA;
        se8 se8Var;
        String str;
        if (la3Var instanceof z3d) {
            z3dVar = (z3d) la3Var;
            int i = z3dVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                z3dVar.z = i - Integer.MIN_VALUE;
            } else {
                z3dVar = new z3d(this, la3Var);
            }
        } else {
            z3dVar = new z3d(this, la3Var);
        }
        Object obj = z3dVar.x;
        int i2 = z3dVar.z;
        if (i2 == 0) {
            d26.N(obj);
            if (!this.l) {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.v(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Remote config disabled; skipping topic read '" + l4dVar.a() + "'.");
                }
                return null;
            }
            j33VarA = this.g.a(l4dVar);
            if (j33VarA == null) {
                z3dVar.v = l4dVar;
                z3dVar.w = this;
                z3dVar.z = 1;
                Object objA = a(z3dVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                String strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                if (j33VarA != null) {
                    str = j33VarA.q.size() + " items";
                } else {
                    str = "not cached";
                }
                Log.v(strL, "Reading remote config topic '" + l4dVar.a() + "': " + str + '.');
            }
            return j33VarA;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = z3dVar.w;
        l4dVar = z3dVar.v;
        d26.N(obj);
        j33VarA = this.g.a(l4dVar);
        se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            String strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
            if (j33VarA != null) {
                str = j33VarA.q.size() + " items";
            } else {
                str = "not cached";
            }
            Log.v(strL2, "Reading remote config topic '" + l4dVar.a() + "': " + str + '.');
        }
        return j33VarA;
    }

    public final Object e(l4d l4dVar, la3 la3Var) {
        return i53.T(this.f, new vi((byte) 15, null, this, l4dVar), la3Var);
    }

    public final int f() {
        return this.u.get();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(l4d l4dVar, List list, la3 la3Var) {
        e4d e4dVar;
        List<String> list2;
        if (la3Var instanceof e4d) {
            e4dVar = (e4d) la3Var;
            int i = e4dVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                e4dVar.z = i - Integer.MIN_VALUE;
            } else {
                e4dVar = new e4d(this, la3Var);
            }
        } else {
            e4dVar = new e4d(this, la3Var);
        }
        Object objQ = e4dVar.x;
        int i2 = e4dVar.z;
        if (i2 == 0) {
            d26.N(objQ);
            if (this.l) {
                List listF0 = ql2.F0(list);
                if (listF0.isEmpty()) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "No item keys requested for merged remote config read in topic '" + l4dVar.a() + "'.");
                        return null;
                    }
                } else {
                    yq4 yq4Var = new yq4(listF0, this, l4dVar, null);
                    e4dVar.v = l4dVar;
                    e4dVar.w = listF0;
                    e4dVar.z = 1;
                    objQ = bv3.q(e4dVar, yq4Var);
                    jc3 jc3Var = jc3.q;
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                    list2 = listF0;
                }
            } else {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.v(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Remote config disabled; skipping merged read for topic '" + l4dVar.a() + "'.");
                    return null;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list2 = e4dVar.w;
        l4dVar = e4dVar.v;
        d26.N(objQ);
        Map map = (Map) objQ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((byte[]) entry.getValue()) == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        if (!setKeySet.isEmpty()) {
            se8 se8Var3 = se8.WARN;
            if (m23.a.compareTo(se8Var3) <= 0) {
                Log.w(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), "Could not resolve remote config blob(s) for " + setKeySet.size() + " of " + map.size() + " requested item(s) in topic '" + l4dVar.a() + "': " + setKeySet + ". Returning null.");
            }
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (String str : list2) {
            try {
                hb7 hb7Var = dc7.a;
                Object objR = jk8.R(str, map);
                objR.getClass();
                linkedHashMap2.put(str, hb7Var.d(edg.t0((byte[]) objR)));
            } catch (o9e e) {
                StringBuilder sbU = lra.u("Remote config blob for item '", str, "' in topic '");
                sbU.append(l4dVar.a());
                sbU.append("' is not valid JSON.");
                Log.e("[Purchases] - ERROR", sbU.toString(), e);
                return null;
            }
        }
        return new pb7(linkedHashMap2);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef A[Catch: all -> 0x02f5, TRY_LEAVE, TryCatch #1 {, blocks: (B:27:0x00e8, B:29:0x00ef), top: B:107:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:36:0x014e  */
    /* JADX WARN: Code duplicated, block: B:39:0x015c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fe A[LOOP:3: B:64:0x01fc->B:65:0x01fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x023a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0252  */
    /* JADX WARN: Code duplicated, block: B:84:0x027b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0298  */
    /* JADX WARN: Code duplicated, block: B:93:0x02de A[LOOP:7: B:91:0x02d8->B:93:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x02ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x010b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0298, please report this as an issue */
    public final void h(qcb qcbVar, r4d r4dVar, qpc qpcVar, Date date) {
        Map map;
        qcb qcbVar2;
        Long l;
        Long lValueOf;
        boolean zI;
        se8 se8Var;
        fsc fscVar;
        File fileB;
        Iterator it;
        ArrayList arrayList;
        se8 se8Var2;
        int iIncrementAndGet;
        Iterator it2;
        String str;
        File[] fileArrListFiles;
        ArrayList arrayList2;
        int i;
        int i2;
        int size;
        String strA;
        se8 se8Var3 = se8.DEBUG;
        if (m23.a.compareTo(se8Var3) <= 0) {
            String strL = bjb.l(se8Var3, new StringBuilder("[Purchases] - "));
            String strR0 = ql2.R0(r4dVar.e().entrySet(), null, null, null, new ysc((byte) 18), 31);
            StringBuilder sb = new StringBuilder("Received remote config: active topics=");
            sb.append(r4dVar.a());
            sb.append("; changed topics: [");
            if (strR0.length() == 0) {
                strR0 = "none";
            }
            sb.append(strR0);
            sb.append("].");
            Log.d(strL, sb.toString());
        }
        if (qcbVar == null || (map = qcbVar.e) == null) {
            map = np4.q;
        }
        LinkedHashMap linkedHashMapW = jk8.W(map, r4dVar.e());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapW.entrySet()) {
            if (r4dVar.a().contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashSet linkedHashSetN0 = cce.n0(ql2.D1(r4dVar.d()), rl2.u0(p7b.t0(linkedHashMap).values()));
        vx vxVar = this.b;
        String strB = r4dVar.b();
        String strC = r4dVar.c();
        List listA = r4dVar.a();
        List listD = r4dVar.d();
        ja3 ja3Var = null;
        if (date == null) {
            if (qcbVar != null) {
                lValueOf = qcbVar.f;
            } else {
                l = null;
            }
            qcbVar2 = new qcb(strB, strC, listA, listD, linkedHashMap, l);
            synchronized (vxVar.c) {
                zI = vxVar.i(qcbVar2);
                if (zI) {
                    vxVar.d = qcbVar2;
                    vxVar.a = true;
                }
            }
            if (zI) {
                Log.e("[Purchases] - ERROR", "Skipping remote config blob sync: failed to persist the configuration.");
                return;
            }
            this.p = new Date();
            this.q = null;
            this.r = true;
            se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Persisted remote config (domain=" + r4dVar.b() + ", " + r4dVar.a().size() + " active topics, " + linkedHashSetN0.size() + " blobs wanted).");
            }
            if (qpcVar != null) {
                fsc fscVar2 = this.c;
                for (vpc vpcVar : qpcVar.b) {
                    strA = vpcVar.a();
                    if (!linkedHashSetN0.contains(strA) && !fscVar2.d(strA)) {
                        try {
                            byte[] bArrB = vpcVar.b();
                            if (fscVar2.u(strA, bArrB)) {
                                se8 se8Var4 = se8.VERBOSE;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    String strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                    StringBuilder sbU = lra.u("Stored inlined remote config blob '", strA, "' (");
                                    sbU.append(bArrB.length);
                                    sbU.append(" bytes).");
                                    Log.v(strL2, sbU.toString());
                                }
                            }
                        } catch (rpc e) {
                            Log.e("[Purchases] - ERROR", "Skipping remote config blob '" + strA + "': could not decode or verify its content.", e);
                        }
                    }
                }
            }
            fscVar = this.c;
            fileB = fscVar.b();
            if (fileB.exists() && (fileArrListFiles = fileB.listFiles()) != null) {
                arrayList2 = new ArrayList();
                i = 0;
                for (File file : fileArrListFiles) {
                    if (!file.isFile() && !linkedHashSetN0.contains(file.getName())) {
                        arrayList2.add(file);
                    }
                }
                size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    File file2 = (File) obj;
                    file2.getClass();
                    fsc.e(file2);
                }
            }
            synchronized (fscVar.u) {
                fscVar.j().retainAll(linkedHashSetN0);
            }
            this.h.g(j4d.BLOB);
            pw7 pw7VarW = bn1.w();
            pw7VarW.addAll(r4dVar.d());
            it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                for (q4d q4dVar : ((j33) it.next()).q.values()) {
                    if (!q4dVar.b && (str = q4dVar.a) != null) {
                        pw7VarW.add(str);
                    }
                }
            }
            List listF0 = ql2.F0(bn1.n(pw7VarW));
            arrayList = new ArrayList();
            for (Object obj2 : listF0) {
                if (!this.c.d((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            se8Var2 = se8.VERBOSE;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.v(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Prefetching " + arrayList.size() + " remote config blob(s).");
            }
            k3d k3dVar = this.i;
            i53.A(k3dVar.e, null, null, new t6a((byte) 10, ja3Var, arrayList, k3dVar), 3);
            iIncrementAndGet = this.u.incrementAndGet();
            it2 = this.v.iterator();
            while (it2.hasNext()) {
                ((l3d) it2.next()).a(iIncrementAndGet);
            }
        }
        lValueOf = Long.valueOf(date.getTime());
        l = lValueOf;
        qcbVar2 = new qcb(strB, strC, listA, listD, linkedHashMap, l);
        synchronized (vxVar.c) {
            zI = vxVar.i(qcbVar2);
            if (zI) {
                vxVar.d = qcbVar2;
                vxVar.a = true;
            }
            if (zI) {
                Log.e("[Purchases] - ERROR", "Skipping remote config blob sync: failed to persist the configuration.");
                return;
            }
            this.p = new Date();
            this.q = null;
            this.r = true;
            se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Persisted remote config (domain=" + r4dVar.b() + ", " + r4dVar.a().size() + " active topics, " + linkedHashSetN0.size() + " blobs wanted).");
            }
            if (qpcVar != null) {
                fsc fscVar3 = this.c;
                while (r1.hasNext()) {
                    strA = vpcVar.a();
                    if (!linkedHashSetN0.contains(strA)) {
                    }
                }
            }
            fscVar = this.c;
            fileB = fscVar.b();
            if (fileB.exists()) {
                arrayList2 = new ArrayList();
                i = 0;
                while (i2 < r4) {
                    if (!file.isFile()) {
                    }
                }
                size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    File file3 = (File) obj3;
                    file3.getClass();
                    fsc.e(file3);
                }
            }
            synchronized (fscVar.u) {
                fscVar.j().retainAll(linkedHashSetN0);
                this.h.g(j4d.BLOB);
                pw7 pw7VarW2 = bn1.w();
                pw7VarW2.addAll(r4dVar.d());
                it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    while (r2.hasNext()) {
                        if (!q4dVar.b) {
                        }
                    }
                }
                List listF1 = ql2.F0(bn1.n(pw7VarW2));
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (!this.c.d((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.v(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Prefetching " + arrayList.size() + " remote config blob(s).");
                }
                k3d k3dVar2 = this.i;
                i53.A(k3dVar2.e, null, null, new t6a((byte) 10, ja3Var, arrayList, k3dVar2), 3);
                iIncrementAndGet = this.u.incrementAndGet();
                it2 = this.v.iterator();
                while (it2.hasNext()) {
                    ((l3d) it2.next()).a(iIncrementAndGet);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [mp4] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    public final void i(String str, q3d q3dVar) {
        String str2;
        q3d q3dVar2;
        final int i;
        boolean z;
        Set setD1;
        String str3;
        Object arrayList;
        List list;
        Long l;
        String str4;
        q3dVar.getClass();
        boolean z2 = false;
        if (!iq3.a(this.p, false, this.d, this.k)) {
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Committed remote configuration is still fresh; skipping the " + q3dVar.a() + " refresh.");
                return;
            }
            return;
        }
        if (!this.l) {
            se8 se8Var2 = se8.DEBUG;
            if (m23.a.compareTo(se8Var2) <= 0) {
                q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Remote config is disabled for this SDK configuration. Skipping refresh.");
                return;
            }
            return;
        }
        synchronized (this.o) {
            Date date = new Date();
            if (this.m.get()) {
                se8 se8Var3 = se8.DEBUG;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.d("[Purchases] - " + se8Var3.name(), "Remote config refresh already in progress. Skipping.");
                }
            } else {
                Date date2 = this.q;
                if (date2 != null) {
                    xw2 xw2Var = uk4.t;
                    if (uk4.c(v7h.L(date2, date), w) < 0) {
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), "Remote config refresh was attempted recently. Skipping stale-gated refresh.");
                        }
                    }
                }
                this.q = date;
                this.m.set(true);
                int i2 = this.n.get();
                String str5 = this.s;
                if (str5 == null) {
                    str5 = str;
                }
                q3d q3dVar3 = this.r ? q3dVar : q3d.AppStart;
                this.t = e77.a();
                str2 = str5;
                q3dVar2 = q3dVar3;
                i = i2;
                z = true;
            }
            str2 = str;
            q3dVar2 = q3dVar;
            z = false;
            i = 0;
        }
        if (z) {
            final qcb qcbVarD = this.b.d();
            fsc fscVar = this.c;
            synchronized (fscVar.u) {
                setD1 = ql2.D1(fscVar.j());
            }
            if (qcbVarD == null || (str3 = qcbVarD.a) == null) {
                str3 = "app";
            }
            se8 se8Var5 = se8.VERBOSE;
            Date date3 = null;
            if (m23.a.compareTo(se8Var5) <= 0) {
                String strL = bjb.l(se8Var5, new StringBuilder("[Purchases] - "));
                StringBuilder sb = new StringBuilder("Refreshing remote config (domain=");
                if (qcbVarD == null || (str4 = qcbVarD.a) == null) {
                    str4 = "app";
                }
                sb.append(str4);
                sb.append(", manifest present=");
                Log.v(strL, lra.s(sb, (qcbVarD != null ? qcbVarD.b : null) != null, ", appInBackground=", false, ")."));
            }
            vv0 vv0Var = this.a;
            Object obj = qcbVarD != null ? qcbVarD.b : null;
            if (qcbVarD != null && (l = qcbVarD.f) != null) {
                date3 = new Date(l.longValue());
            }
            if (qcbVarD == null || (list = qcbVarD.d) == null) {
                arrayList = mp4.q;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (setD1.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
            }
            vt5 vt5Var = new vt5() { // from class: s3d
                @Override // defpackage.vt5
                public final Object g(Object obj3, Object obj4, Object obj5) {
                    g4d g4dVar = this.q;
                    hc3 hc3Var = g4dVar.e;
                    qpc qpcVar = (qpc) obj3;
                    Date date4 = (Date) obj4;
                    ((o2f) obj5).getClass();
                    int i3 = g4dVar.n.get();
                    int i4 = i;
                    if (i3 == i4) {
                        if (date4 == null) {
                            se8 se8Var6 = se8.WARN;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.w("[Purchases] - " + se8Var6.name(), "Remote config response carried no X-RevenueCat-Request-Time header. Keeping the previous refresh time; the server cannot see how fresh this client's configuration is.");
                            }
                        }
                        if (qpcVar == null) {
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                q8k.i(se8Var7, new StringBuilder("[Purchases] - "), "Remote config unchanged (204 Not Modified).");
                            }
                            i53.A(hc3Var, null, null, new b4d(g4dVar, i4, date4, null), 3);
                        } else {
                            i53.A(hc3Var, null, null, new k45(qpcVar, g4dVar, i4, qcbVarD, date4, (ja3) null), 3);
                        }
                    }
                    return woi.a;
                }
            };
            String str6 = str3;
            pi6 pi6Var = new pi6(this, i, z2, str6, qcbVarD);
            q3dVar2.getClass();
            mq4 mq4Var = new mq4(str6);
            v11 v11Var = new v11(bn1.O(mq4Var.f((3 & 1) == 0), str2), false);
            URL url = vv0Var.a.m;
            zi8 zi8Var = new zi8();
            zi8Var.put("app_user_id", str2);
            zi8Var.put("fetch_context", q3dVar2.a());
            if (obj != null) {
                zi8Var.put("manifest", obj);
            }
            zi8Var.put("prefetched_blobs", arrayList);
            zi8 zi8VarB = zi8Var.b();
            Map mapSingletonMap = (Map) vv0Var.e.w;
            if (date3 != null) {
                String strValueOf = String.valueOf(date3.getTime());
                if (mapSingletonMap.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap("X-RC-Last-Refresh-Time", strValueOf);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(mapSingletonMap);
                    linkedHashMap.put("X-RC-Last-Refresh-Time", strValueOf);
                    mapSingletonMap = linkedHashMap;
                }
            }
            sv0 sv0Var = new sv0(vv0Var, url, mq4Var, zi8VarB, mapSingletonMap, str2, v11Var);
            synchronized (vv0Var) {
                try {
                    lz3.Companion.getClass();
                    try {
                        vv0Var.a(vv0Var.o, sv0Var, vv0Var.f, v11Var, new k3b(vt5Var, pi6Var), lz3.NONE);
                    } catch (Throwable th) {
                        th = th;
                        vv0Var = vv0Var;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    public final void j(l3d l3dVar) {
        this.v.add(l3dVar);
    }

    public final boolean k(int i) {
        boolean z;
        synchronized (this.o) {
            z = this.n.get() == i;
            if (z) {
                this.m.set(false);
                sv2 sv2Var = this.t;
                if (sv2Var != null) {
                    sv2Var.g0(woi.a);
                }
                this.t = null;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f0, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable l(defpackage.l4d r8, java.lang.String r9, defpackage.la3 r10) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4d.l(l4d, java.lang.String, la3):java.io.Serializable");
    }
}
