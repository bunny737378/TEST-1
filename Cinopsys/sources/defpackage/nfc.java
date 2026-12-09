package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nfc implements lh0 {
    public final u3a q;
    public final String t;

    public nfc(u3a u3aVar, String str) {
        u3aVar.getClass();
        this.q = u3aVar;
        this.t = str;
    }

    public final Object a(Object obj) {
        Object obj2 = this.q.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        ds.r(tb2.q(new StringBuilder("Field "), this.t, " is not set"));
        return null;
    }

    @Override // defpackage.lh0
    public final Object i(Object obj, Object obj2) {
        u3a u3aVar = this.q;
        Object obj3 = u3aVar.get(obj);
        if (obj3 == null) {
            u3aVar.l(obj, obj2);
            return null;
        }
        if (obj3.equals(obj2)) {
            return null;
        }
        return obj3;
    }

    public nfc(u3a u3aVar) {
        this(u3aVar, u3aVar.v);
    }
}
