package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s02 implements Map.Entry, cd7 {
    public final /* synthetic */ byte q = 1;
    public Object t;
    public Object u;
    public final /* synthetic */ zc7 v;

    public s02(u5g u5gVar) {
        this.v = u5gVar;
        Map.Entry entry = (Map.Entry) u5gVar.w;
        entry.getClass();
        this.t = entry.getKey();
        Map.Entry entry2 = (Map.Entry) u5gVar.w;
        entry2.getClass();
        this.u = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.q) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.u).equals(entry.getKey()) && this.t.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.q) {
            case 0:
                return (String) this.u;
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
        switch (this.q) {
            case 0:
                return ((String) this.u).hashCode() ^ this.t.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        byte b = this.q;
        zc7 zc7Var = this.v;
        switch (b) {
            case 0:
                obj.getClass();
                Object obj2 = this.t;
                this.t = obj;
                v02 v02Var = (v02) zc7Var;
                int iA = v02Var.a((String) this.u);
                if (iA >= 0) {
                    v02Var.t[iA] = obj;
                }
                return obj2;
            default:
                u5g u5gVar = (u5g) zc7Var;
                mzf mzfVar = (mzf) u5gVar.u;
                if (mzfVar.c().d != u5gVar.t) {
                    ds.f();
                    return null;
                }
                Object obj3 = this.u;
                mzfVar.put(this.t, obj);
                this.u = obj;
                return obj3;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return ((String) this.u) + '=' + this.t;
            default:
                return super.toString();
        }
    }

    public s02(v02 v02Var, String str, Object obj) {
        this.v = v02Var;
        this.u = str;
        this.t = obj;
    }
}
