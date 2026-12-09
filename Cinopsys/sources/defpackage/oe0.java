package defpackage;

import j$.util.Collection;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class oe0 extends AbstractSet implements Collection {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ oe0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* synthetic */ boolean add(Object obj) {
        switch (this.q) {
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                a4l a4lVar = (a4l) this.t;
                if (entry.getKey() == null) {
                    a4lVar.b(entry.getValue());
                    return true;
                }
                w46.o();
                return false;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 2:
                wn3 wn3Var = (wn3) obj;
                jg2 jg2Var = wn3Var.t;
                Iterator it = jg2Var.c.iterator();
                while (it.hasNext()) {
                    jg2Var.a((String) it.next()).e(wn3Var.q, null);
                }
                break;
            case 7:
                ((a4l) obj).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                ((hvf) obj2).get(entry.getKey());
                return entry.getValue() == null;
            case 4:
                Map.Entry entry2 = (Map.Entry) obj;
                ((ivf) obj2).get(entry2.getKey());
                return entry2.getValue() == null;
            case 5:
            default:
                return super.contains(obj);
            case 6:
                Map.Entry entry3 = (Map.Entry) obj;
                ((opk) obj2).get(entry3.getKey());
                return entry3.getValue() == null;
            case 7:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj3 = ((a4l) obj2).get(entry4.getKey());
                Object value = entry4.getValue();
                if (obj3 != value) {
                    return obj3 != null && obj3.equals(value);
                }
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.q) {
            case 2:
                wn3 wn3Var = (wn3) this.t;
                jg2 jg2Var = wn3Var.t;
                Iterator it = jg2Var.c.iterator();
                while (it.hasNext()) {
                    pa5 pa5VarA = jg2Var.a((String) it.next());
                    if (pa5.a(pa5VarA.b, wn3Var.q) != null) {
                        return false;
                    }
                }
                return true;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.q;
        byte b2 = 0;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new ne0((ue0) obj);
            case 1:
                return new re0((ve0) obj);
            case 2:
                return new vn3((wn3) obj);
            case 3:
                hvf hvfVar = (hvf) obj;
                hvfVar.d();
                return new gvf(hvfVar, b2);
            case 4:
                ivf ivfVar = (ivf) obj;
                ivfVar.d();
                return new gvf(ivfVar, (byte) 1);
            case 5:
                return new olk(this, b2);
            case 6:
                opk opkVar = (opk) obj;
                opkVar.c();
                return new gvf(opkVar);
            default:
                return new d4l((a4l) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.q) {
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((a4l) this.t).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ue0) obj).q;
            case 1:
                return ((ve0) obj).u;
            case 2:
                wn3 wn3Var = (wn3) obj;
                jg2 jg2Var = wn3Var.t;
                Iterator it = jg2Var.c.iterator();
                int i = 0;
                while (it.hasNext()) {
                    pa5 pa5VarA = jg2Var.a((String) it.next());
                    if (pa5.a(pa5VarA.b, wn3Var.q) != null) {
                        i++;
                    }
                }
                return i;
            case 3:
                hvf hvfVar = (hvf) obj;
                hvfVar.d();
                return hvfVar.t;
            case 4:
                ivf ivfVar = (ivf) obj;
                ivfVar.d();
                return ivfVar.t;
            case 5:
                return ((qlk) obj).e;
            case 6:
                opk opkVar = (opk) obj;
                opkVar.c();
                return opkVar.t;
            default:
                return ((a4l) obj).size();
        }
    }
}
