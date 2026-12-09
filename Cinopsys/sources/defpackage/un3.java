package defpackage;

import java.util.AbstractMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class un3 implements Map.Entry {
    public final /* synthetic */ byte q = 1;
    public Object t;
    public Object u;
    public final /* synthetic */ AbstractMap v;

    public un3(wn3 wn3Var, pa5 pa5Var, Object obj) {
        this.v = wn3Var;
        this.u = pa5Var;
        obj.getClass();
        this.t = obj;
    }

    public final String a() {
        String str = ((pa5) this.u).d;
        return ((wn3) this.v).t.a ? str.toLowerCase(Locale.US) : str;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.q) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (a().equals(entry.getKey()) && this.t.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry2 = (Map.Entry) obj;
                    if (this.t.equals(entry2.getKey()) && this.u.equals(entry2.getValue())) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.q) {
            case 0:
                return a();
            default:
                return this.t;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.q) {
            case 0:
                return this.t;
            default:
                return this.u;
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        switch (this.q) {
            case 0:
                iHashCode = a().hashCode();
                iHashCode2 = this.t.hashCode();
                break;
            default:
                iHashCode = this.t.hashCode();
                iHashCode2 = this.u.hashCode();
                break;
        }
        return iHashCode ^ iHashCode2;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        byte b = this.q;
        AbstractMap abstractMap = this.v;
        switch (b) {
            case 0:
                Object obj2 = this.t;
                obj.getClass();
                this.t = obj;
                ((pa5) this.u).e(((wn3) abstractMap).q, obj);
                return obj2;
            default:
                Object objPut = ((dk8) abstractMap).put(this.t, obj);
                this.u = obj;
                return objPut;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 1:
                return getKey() + "=" + getValue();
            default:
                return super.toString();
        }
    }

    public un3(dk8 dk8Var, Object obj, Object obj2) {
        this.v = dk8Var;
        this.t = obj;
        this.u = obj2;
    }
}
