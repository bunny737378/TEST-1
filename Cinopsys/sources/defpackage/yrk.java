package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class yrk implements dsk, frk {
    public final HashMap q = new HashMap();

    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.TRUE;
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return new nqk(this.q.keySet().iterator());
    }

    @Override // defpackage.dsk
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yrk) {
            return this.q.equals(((yrk) obj).q);
        }
        return false;
    }

    @Override // defpackage.dsk
    public final String f() {
        return "[object Object]";
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // defpackage.frk
    public final dsk i(String str) {
        HashMap map = this.q;
        return map.containsKey(str) ? (dsk) map.get(str) : dsk.i;
    }

    @Override // defpackage.frk
    public final void k(String str, dsk dskVar) {
        HashMap map = this.q;
        if (dskVar == null) {
            map.remove(str);
        } else {
            map.put(str, dskVar);
        }
    }

    @Override // defpackage.frk
    public final boolean m(String str) {
        return this.q.containsKey(str);
    }

    @Override // defpackage.dsk
    public dsk o(String str, gi giVar, ArrayList arrayList) {
        return "toString".equals(str) ? new lsk(toString()) : frk.l(this, new lsk(str), giVar, arrayList);
    }

    @Override // defpackage.dsk
    public final dsk p() {
        yrk yrkVar = new yrk();
        for (Map.Entry entry : this.q.entrySet()) {
            boolean z = entry.getValue() instanceof frk;
            HashMap map = yrkVar.q;
            if (z) {
                map.put((String) entry.getKey(), (dsk) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((dsk) entry.getValue()).p());
            }
        }
        return yrkVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.q;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append('}');
        return sb.toString();
    }
}
