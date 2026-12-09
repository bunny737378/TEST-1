package defpackage;

import j$.util.Collection;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qj8 extends AbstractSet implements Collection {
    public final /* synthetic */ byte q;
    public final /* synthetic */ dk8 t;

    public /* synthetic */ qj8(dk8 dk8Var, byte b) {
        this.q = b;
        this.t = dk8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                dk8Var.clear();
                break;
            default:
                dk8Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        boolean zEquals;
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = dk8Var.get(key)) == null) {
                    return false;
                }
                dk8Var.x.getClass();
                Object value = entry.getValue();
                if (value == obj2) {
                    zEquals = true;
                } else {
                    zEquals = value != null ? value.equals(obj2) : false;
                }
                return zEquals;
            default:
                return dk8Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                break;
        }
        return dk8Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                return new pj8(dk8Var, (byte) 0);
            default:
                return new pj8(dk8Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && dk8Var.remove(key, entry.getValue());
            default:
                return dk8Var.remove(obj) != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.q;
        dk8 dk8Var = this.t;
        switch (b) {
            case 0:
                break;
        }
        return dk8Var.size();
    }
}
