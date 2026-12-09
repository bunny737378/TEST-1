package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class tjd implements Iterable {
    public qjd q;
    public qjd t;
    public final WeakHashMap u = new WeakHashMap();
    public int v = 0;

    public final Object b(cla claVar, c88 c88Var) {
        for (qjd qjdVar = this.q; qjdVar != null; qjdVar = qjdVar.u) {
            if (qjdVar.q.equals(claVar)) {
                return qjdVar.t;
            }
        }
        qjd qjdVar2 = new qjd(claVar, c88Var);
        this.v++;
        qjd qjdVar3 = this.t;
        if (qjdVar3 == null) {
            this.q = qjdVar2;
            this.t = qjdVar2;
            return null;
        }
        qjdVar3.u = qjdVar2;
        qjdVar2.v = qjdVar3;
        this.t = qjdVar2;
        return null;
    }

    public final boolean equals(Object obj) {
        pjd pjdVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tjd)) {
            return false;
        }
        tjd tjdVar = (tjd) obj;
        if (this.v != tjdVar.v) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = tjdVar.iterator();
        while (true) {
            pjdVar = (pjd) it;
            if (!pjdVar.hasNext()) {
                break;
            }
            pjd pjdVar2 = (pjd) it2;
            if (!pjdVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) pjdVar.next();
            Object next = pjdVar2.next();
            if (entry == null) {
                if (next != null) {
                    return false;
                }
            } else if (!entry.equals(next)) {
                return false;
            }
        }
        return (pjdVar.hasNext() || ((pjd) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            pjd pjdVar = (pjd) it;
            if (!pjdVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) pjdVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        pjd pjdVar = new pjd(this.q, this.t);
        this.u.put(pjdVar, Boolean.FALSE);
        return pjdVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            pjd pjdVar = (pjd) it;
            if (!pjdVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) pjdVar.next()).toString());
            if (pjdVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
