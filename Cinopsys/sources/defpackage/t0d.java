package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class t0d {
    public final zsg a;

    public t0d(zsg zsgVar) {
        zsgVar.getClass();
        this.a = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wv0 wv0Var, Collection collection, la3 la3Var) {
        q0d q0dVar;
        Set setD1;
        if (la3Var instanceof q0d) {
            q0dVar = (q0d) la3Var;
            int i = q0dVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                q0dVar.z = i - Integer.MIN_VALUE;
            } else {
                q0dVar = new q0d(this, la3Var);
            }
        } else {
            q0dVar = new q0d(this, la3Var);
        }
        Object objV = q0dVar.x;
        int i2 = q0dVar.z;
        zsg zsgVar = this.a;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            if (!collection.isEmpty()) {
                setD1 = ql2.D1(collection);
                q0dVar.v = wv0Var;
                q0dVar.w = setD1;
                q0dVar.z = 1;
                objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 3), q0dVar);
                if (objV != jc3Var) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = q0dVar.w;
            d26.N(objV);
            return woiVar;
        }
        Set set2 = q0dVar.w;
        wv0 wv0Var2 = q0dVar.v;
        d26.N(objV);
        setD1 = set2;
        wv0Var = wv0Var2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objV) {
            Set set3 = setD1;
            iji ijiVarX = ual.x((String) obj);
            if (!ql2.E0(set3, ijiVarX != null ? (String) ijiVarX.q : null)) {
                arrayList.add(obj);
            }
        }
        Set setD2 = ql2.D1(arrayList);
        q0dVar.v = null;
        q0dVar.w = null;
        q0dVar.z = 2;
        return zsgVar.l0(wv0Var, setD2, q0dVar) == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(wv0 wv0Var, long j, la3 la3Var) {
        r0d r0dVar;
        if (la3Var instanceof r0d) {
            r0dVar = (r0d) la3Var;
            int i = r0dVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0dVar.y = i - Integer.MIN_VALUE;
            } else {
                r0dVar = new r0d(this, la3Var);
            }
        } else {
            r0dVar = new r0d(this, la3Var);
        }
        Object objV = r0dVar.w;
        int i2 = r0dVar.y;
        if (i2 == 0) {
            d26.N(objV);
            r0dVar.v = j;
            r0dVar.y = 1;
            zsg zsgVar = this.a;
            objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 3), r0dVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = r0dVar.v;
            d26.N(objV);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objV).iterator();
        while (it.hasNext()) {
            iji ijiVarX = ual.x((String) it.next());
            if (ijiVarX != null) {
                arrayList.add(ijiVarX);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            iji ijiVar = (iji) obj;
            int iIntValue = ((Number) ijiVar.t).intValue();
            long jLongValue = ((Number) ijiVar.u).longValue();
            if (iIntValue >= 3) {
                long j2 = j - jLongValue;
                if (0 <= j2 && j2 < 86400000) {
                    arrayList2.add(obj);
                }
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add((String) ((iji) obj2).q);
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection, wv0] */
    public final Object c(wv0 wv0Var, Collection collection, long j, la3 la3Var) {
        s0d s0dVar;
        long j2;
        Object obj;
        Collection<String> collection2;
        wv0 wv0Var2 = wv0Var;
        if (la3Var instanceof s0d) {
            s0dVar = (s0d) la3Var;
            int i = s0dVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                s0dVar.A = i - Integer.MIN_VALUE;
            } else {
                s0dVar = new s0d(this, la3Var);
            }
        } else {
            s0dVar = new s0d(this, la3Var);
        }
        Object obj2 = s0dVar.y;
        int i2 = s0dVar.A;
        zsg zsgVar = this.a;
        woi woiVar = woi.a;
        Object obj3 = null;
        boolean z = true;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            if (!collection.isEmpty()) {
                s0dVar.v = wv0Var2;
                s0dVar.w = collection;
                j2 = j;
                s0dVar.x = j2;
                s0dVar.A = 1;
                Object objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var2, (byte) 3), s0dVar);
                if (objV != jc3Var) {
                    obj = objV;
                    collection2 = collection;
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Collection collection3 = s0dVar.w;
            d26.N(obj2);
            return woiVar;
        }
        j2 = s0dVar.x;
        Collection collection4 = s0dVar.w;
        wv0 wv0Var3 = s0dVar.v;
        d26.N(obj2);
        collection2 = collection4;
        wv0Var2 = wv0Var3;
        obj = obj2;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            iji ijiVarX = ual.x((String) it.next());
            if (ijiVarX != null) {
                arrayList.add(ijiVarX);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            boolean z2 = z;
            if (i3 >= size) {
                break;
            }
            Object obj4 = arrayList.get(i3);
            i3++;
            linkedHashMap.put((String) ((iji) obj4).q, obj4);
            z = z2;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (String str : collection2) {
            iji ijiVar = (iji) linkedHashMap2.get(str);
            linkedHashMap2.put(str, new iji(str, new Integer((ijiVar != null ? ((Number) ijiVar.t).intValue() : 0) + 1), new Long(j2)));
        }
        Collection collectionValues = linkedHashMap2.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : collectionValues) {
            long jLongValue = j2 - ((Number) ((iji) obj5).u).longValue();
            if (0 <= jLongValue && jLongValue < 2592000000L) {
                arrayList2.add(obj5);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj6 = arrayList2.get(i4);
            i4++;
            iji ijiVar2 = (iji) obj6;
            String str2 = (String) ijiVar2.q;
            int iIntValue = ((Number) ijiVar2.t).intValue();
            long jLongValue2 = ((Number) ijiVar2.u).longValue();
            str2.getClass();
            hashSet.add(iIntValue + "|" + jLongValue2 + "|" + str2);
            obj3 = null;
        }
        ?? r6 = obj3;
        s0dVar.v = r6;
        s0dVar.w = r6;
        s0dVar.x = j2;
        s0dVar.A = 2;
        return zsgVar.l0(wv0Var2, hashSet, s0dVar) == jc3Var ? jc3Var : woiVar;
    }
}
