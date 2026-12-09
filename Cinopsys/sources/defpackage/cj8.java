package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class cj8 implements Map.Entry, zc7 {
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;

    public /* synthetic */ cj8(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && e77.i(entry.getKey(), obj2) && e77.i(entry.getValue(), getValue());
            default:
                entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && e77.i(entry.getKey(), obj2) && e77.i(entry.getValue(), getValue());
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.t;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.u;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode;
        byte b = this.q;
        Object obj = this.t;
        int iHashCode2 = 0;
        switch (b) {
            case 0:
                iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                if (value != null) {
                    iHashCode2 = value.hashCode();
                }
                break;
            default:
                iHashCode = obj != null ? obj.hashCode() : 0;
                Object value2 = getValue();
                if (value2 != null) {
                    iHashCode2 = value2.hashCode();
                }
                break;
        }
        return iHashCode ^ iHashCode2;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final String toString() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return obj + "=" + getValue();
            default:
                StringBuilder sb = new StringBuilder();
                sb.append(obj);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
        }
    }
}
