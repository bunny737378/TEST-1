package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class t3a {
    public final LinkedHashMap a;
    public final vgl b;

    public t3a(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new vgl(z);
    }

    public final Map a() {
        k3b k3bVar;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iQ = kk8.Q(rl2.t0(setEntrySet, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                k3bVar = new k3b(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                k3bVar = new k3b(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(k3bVar.q, k3bVar.t);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.t).get()) {
            ds.r("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(qpb qpbVar) {
        qpbVar.getClass();
        Object obj = this.a.get(qpbVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(qpb qpbVar) {
        qpbVar.getClass();
        b();
        this.a.remove(qpbVar);
    }

    public final void e(qpb qpbVar, Object obj) {
        qpbVar.getClass();
        f(qpbVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    public final boolean equals(Object obj) {
        boolean zI;
        if (obj instanceof t3a) {
            LinkedHashMap linkedHashMap = ((t3a) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zI = e77.i(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zI = true;
                                } else {
                                    zI = false;
                                }
                            } else {
                                zI = false;
                            }
                            if (!zI) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(qpb qpbVar, Object obj) {
        qpbVar.getClass();
        b();
        if (obj == null) {
            d(qpbVar);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(ql2.D1((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(qpbVar, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(qpbVar, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(qpbVar, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final t3a g() {
        return new t3a(new LinkedHashMap(a()), false);
    }

    public final t3a h() {
        return new t3a(new LinkedHashMap(a()), true);
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return ql2.R0(this.a.entrySet(), ",\n", "{\n", "\n}", new md9((byte) 23), 24);
    }

    public /* synthetic */ t3a(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
