package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ nl1(e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
    }

    @Override // defpackage.et5
    public final Object b() {
        cv1 cv1Var;
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        e4a e4aVar2 = this.t;
        switch (b) {
            case 0:
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.TRUE);
                }
                return woiVar;
            case 1:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 2:
                int iOrdinal = ((u94) e4aVar2.getValue()).a.ordinal();
                if (iOrdinal == 0) {
                    cv1Var = cv1.t;
                } else if (iOrdinal == 1) {
                    cv1Var = cv1.u;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    cv1Var = cv1.v;
                }
                e4aVar.setValue(cv1Var);
                return woiVar;
            case 3:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue(null);
                return woiVar;
            case 4:
                e4aVar2.setValue(Boolean.valueOf(!((Boolean) e4aVar2.getValue()).booleanValue()));
                Boolean bool = (Boolean) e4aVar2.getValue();
                bool.getClass();
                e4aVar.setValue(bool);
                return woiVar;
            case 5:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 6:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue(null);
                return woiVar;
            case 7:
                e4aVar2.setValue(Boolean.FALSE);
                roc.n(e4aVar, false);
                return woiVar;
            case 8:
                Boolean bool2 = Boolean.FALSE;
                e4aVar2.setValue(bool2);
                e4aVar.setValue(bool2);
                return woiVar;
            case 9:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 10:
                e4aVar2.setValue(Boolean.FALSE);
                e4aVar.setValue("");
                return woiVar;
            case 11:
                nxe nxeVar = (nxe) e4aVar2.getValue();
                List list = (List) e4aVar.getValue();
                nxeVar.getClass();
                list.getClass();
                if (nxeVar.b || nxeVar.c != null) {
                    return tp4.q;
                }
                ybe ybeVar = new ybe();
                if (!nxeVar.g.isEmpty() && list.contains(k24.x)) {
                    ybeVar.add(fch.y);
                }
                if (!nxeVar.N && nxeVar.M.b() >= 2 && list.contains(k24.y)) {
                    ybeVar.add(fch.x);
                }
                return ual.f(ybeVar);
            default:
                if (e4aVar2.getValue() != null && e4aVar.getValue() != null) {
                    Object value = e4aVar2.getValue();
                    value.getClass();
                    long jF = ((dh7) value).F(0L);
                    Object value2 = e4aVar.getValue();
                    value2.getClass();
                    long j = ((rma) value2).a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    long j2 = j & 4294967295L;
                    if (fIntBitsToFloat <= Float.intBitsToFloat((int) (jF >> 32))) {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jF & 4294967295L)) ? 1 : 3;
                    } else {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jF & 4294967295L)) ? 2 : 4;
                    }
                }
                return Integer.valueOf(i);
        }
    }
}
