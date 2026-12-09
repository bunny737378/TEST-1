package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rz4 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ rz4(et5 et5Var, ut5 ut5Var, String str, int i) {
        this.q = (byte) 3;
        this.u = et5Var;
        this.v = ut5Var;
        this.w = str;
        this.t = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.w;
        Object obj2 = this.v;
        Object obj3 = this.u;
        int i = this.t;
        switch (b) {
            case 0:
                vz4 vz4Var = (vz4) obj3;
                vz4Var.b.n(((List) obj2).size());
                vz4Var.b(i + 1, (lz3) obj);
                return woiVar;
            case 1:
                StringBuilder sbU = lra.u("Can not interpret the string '", (String) obj3, "' as ");
                sbU.append(((ika) ((lka) obj2).a.get(i)).b);
                sbU.append(": ");
                sbU.append(((kka) obj).f());
                return sbU.toString();
            case 2:
                ((e4a) obj).setValue(Integer.valueOf(i));
                ((gt5) obj3).j(obj2);
                return woiVar;
            case 3:
                ((et5) obj3).b();
                ((ut5) obj2).p((String) obj, Integer.valueOf(i));
                return woiVar;
            case 4:
                return "Expected " + ((qcg) obj3).b + " but got " + ((CharSequence) obj2).subSequence(i, ((m1d) obj).q).toString();
            case 5:
                return Float.valueOf(((Number) ((et5) obj).b()).floatValue() * jlg.l(((Number) ((et5) obj3).b()).floatValue(), ((Number) ((gt5) obj2).j(Integer.valueOf(i))).floatValue()));
            default:
                et5 et5Var = (et5) obj3;
                hc3 hc3Var = (hc3) obj2;
                qx3 qx3Var = (qx3) obj;
                if (i == 0) {
                    et5Var.b();
                } else {
                    i53.A(hc3Var, null, null, new mj6(qx3Var, i, null, (byte) 10), 3);
                }
                return woiVar;
        }
    }

    public /* synthetic */ rz4(byte b, int i, qt5 qt5Var, Object obj, Object obj2) {
        this.q = b;
        this.t = i;
        this.u = qt5Var;
        this.v = obj;
        this.w = obj2;
    }

    public /* synthetic */ rz4(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
        this.w = obj3;
    }
}
