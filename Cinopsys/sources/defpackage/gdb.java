package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gdb extends t2 {
    public final /* synthetic */ byte q;
    public final cdb t;

    public /* synthetic */ gdb(cdb cdbVar, byte b) {
        this.q = b;
        this.t = cdbVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.t2
    public final int b() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.t.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.q) {
            case 0:
                this.t.clear();
                break;
            default:
                this.t.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.q) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                cdb cdbVar = this.t;
                Object obj2 = cdbVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cdbVar.containsKey(entry.getKey());
            default:
                return this.t.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.q;
        cdb cdbVar = this.t;
        switch (b) {
            case 0:
                return new hdb(cdbVar);
            default:
                hii[] hiiVarArr = new hii[8];
                for (int i = 0; i < 8; i++) {
                    hiiVarArr[i] = new kii((byte) 0);
                }
                return new jdb(cdbVar, hiiVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.q) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.t.remove(entry.getKey(), entry.getValue());
            default:
                cdb cdbVar = this.t;
                if (!cdbVar.containsKey(obj)) {
                    return false;
                }
                cdbVar.remove(obj);
                return true;
        }
    }
}
