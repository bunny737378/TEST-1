package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class o0l {
    public static final /* synthetic */ int c = 0;
    public final a4l a = new a4l();
    public boolean b;

    static {
        new o0l(0);
    }

    public o0l(int i) {
        a();
        a();
    }

    public static void b(ij2 ij2Var, q5l q5lVar, int i, Object obj) throws kj2 {
        if (q5lVar == q5l.v) {
            ij2Var.z(i, 3);
            ((dzk) obj).a(ij2Var);
            ij2Var.z(i, 4);
            return;
        }
        ij2Var.z(i, q5lVar.t);
        s5l s5lVar = s5l.q;
        switch (q5lVar.ordinal()) {
            case 0:
                ij2Var.v(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                ij2Var.t(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                ij2Var.D(((Long) obj).longValue());
                break;
            case 3:
                ij2Var.D(((Long) obj).longValue());
                break;
            case 4:
                ij2Var.x(((Integer) obj).intValue());
                break;
            case 5:
                ij2Var.v(((Long) obj).longValue());
                break;
            case 6:
                ij2Var.t(((Integer) obj).intValue());
                break;
            case 7:
                ij2Var.q(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof rzk)) {
                    ij2Var.y((String) obj);
                } else {
                    rzk rzkVar = (rzk) obj;
                    ij2Var.B(rzkVar.e());
                    rzkVar.k(ij2Var);
                }
                break;
            case 9:
                ((dzk) obj).a(ij2Var);
                break;
            case 10:
                dzk dzkVar = (dzk) obj;
                ij2Var.B(dzkVar.d());
                dzkVar.a(ij2Var);
                break;
            case 11:
                if (!(obj instanceof rzk)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    ij2Var.B(length);
                    ij2Var.r(bArr, 0, length);
                } else {
                    rzk rzkVar2 = (rzk) obj;
                    ij2Var.B(rzkVar2.e());
                    rzkVar2.k(ij2Var);
                }
                break;
            case 12:
                ij2Var.B(((Integer) obj).intValue());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (!(obj instanceof w6l)) {
                    ij2Var.x(((Integer) obj).intValue());
                } else {
                    ij2Var.x(((w6l) obj).q);
                }
                break;
            case 14:
                ij2Var.t(((Integer) obj).intValue());
                break;
            case 15:
                ij2Var.v(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                ij2Var.B((iIntValue << 1) ^ (iIntValue >> 31));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                ij2Var.D((jLongValue << 1) ^ (jLongValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        a4l a4lVar = this.a;
        int i = a4lVar.t;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = a4lVar.c(i2).q;
            if (obj instanceof a1l) {
                a1l a1lVar = (a1l) obj;
                p3l.b.a(a1lVar.getClass()).a(a1lVar);
                a1lVar.e();
            }
        }
        Iterator it = a4lVar.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof a1l) {
                a1l a1lVar2 = (a1l) value;
                p3l.b.a(a1lVar2.getClass()).a(a1lVar2);
                a1lVar2.e();
            }
        }
        if (!a4lVar.v) {
            if (a4lVar.t > 0) {
                a4lVar.c(0).getClass();
                throw null;
            }
            Iterator it2 = a4lVar.a().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                w46.o();
                return;
            }
        }
        if (!a4lVar.v) {
            a4lVar.u = a4lVar.u.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a4lVar.u);
            a4lVar.x = a4lVar.x.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a4lVar.x);
            a4lVar.v = true;
        }
        this.b = true;
    }

    public final Object clone() {
        o0l o0lVar = new o0l();
        a4l a4lVar = this.a;
        if (a4lVar.t > 0) {
            a4lVar.c(0).getClass();
            throw null;
        }
        Iterator it = a4lVar.a().iterator();
        if (!it.hasNext()) {
            return o0lVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            w46.o();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0l)) {
            return false;
        }
        a4l a4lVar = ((o0l) obj).a;
        a4l a4lVar2 = this.a;
        if (a4lVar2.size() != a4lVar.size() || !a4lVar2.keySet().equals(a4lVar.keySet())) {
            return false;
        }
        for (Map.Entry entry : (oe0) a4lVar2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = a4lVar.get(key);
            if (value == obj2) {
                zEquals = true;
            } else if (value == null || obj2 == null) {
                zEquals = false;
            } else if (value instanceof s1l) {
                zEquals = value.equals(obj2);
            } else {
                zEquals = obj2 instanceof s1l ? obj2.equals(value) : value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public o0l() {
    }
}
