package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dj8 implements Map.Entry, zc7 {
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;

    public dj8(String str, List list) {
        this.q = (byte) 2;
        str.getClass();
        list.getClass();
        this.t = str;
        this.u = list;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        byte b = this.q;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 1:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return e77.i(entry.getKey(), (kg2) obj3) && e77.i(entry.getValue(), (n37) obj2);
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return e77.i(entry2.getKey(), (String) obj3) && e77.i(entry2.getValue(), (List) obj2);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return obj;
            case 1:
                return (kg2) obj;
            default:
                return (String) obj;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                return obj;
            case 1:
                return (n37) obj;
            default:
                return (List) obj;
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        byte b = this.q;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 1:
                iHashCode = ((kg2) obj2).hashCode();
                iHashCode2 = ((n37) obj).hashCode();
                break;
            case 2:
                iHashCode = ((String) obj2).hashCode();
                iHashCode2 = ((List) obj).hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final String toString() {
        byte b = this.q;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                return obj2 + "=" + obj;
            case 1:
                return ((kg2) obj2) + "=" + ((n37) obj);
            default:
                return ((String) obj2) + '=' + ((List) obj);
        }
    }

    public /* synthetic */ dj8(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
