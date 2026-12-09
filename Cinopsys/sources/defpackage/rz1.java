package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rz1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ rz1(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = i;
        this.x = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = null;
        int i = this.t;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj6;
                l1d l1dVar = (l1d) obj5;
                o1d o1dVar = (o1d) obj4;
                m1d m1dVar = (m1d) obj3;
                kib kibVar = (kib) obj;
                kibVar.getClass();
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj7 = arrayList.get(i2);
                        i2++;
                        kibVar.g((lib) obj7, 0, 0, 0.0f);
                    }
                }
                float f = l1dVar.q;
                Object obj8 = o1dVar.q;
                int i3 = this.t;
                if (f == 1.0f) {
                    kibVar.g((lib) obj8, m1dVar.q, i3, 0.0f);
                } else {
                    kib.s(kibVar, (lib) obj8, m1dVar.q, i3, new j0(l1dVar, (byte) 14), 4);
                }
                return woiVar;
            case 1:
                id5 id5Var = (id5) obj6;
                id5 id5Var2 = (id5) obj5;
                id5 id5Var3 = (id5) obj4;
                n00 n00Var = (n00) obj;
                return n00Var.a(((cd4) n00Var.d()).a == 1 ? rn3.e0(qr4.n(id5Var, new v52((byte) 29)).a(qr4.f(id5Var2, 0.0f, 2)), qr4.g(id5Var3, 0.0f, 2).a(qr4.q(id5Var, new ss(i, (byte) 14)))) : rn3.e0(qr4.n(id5Var, new ss(i, (byte) 14)).a(qr4.f(id5Var2, 0.0f, 2)), qr4.q(id5Var, new v52((byte) 29)).a(qr4.g(id5Var3, 0.0f, 2))), new auf(true, new f6((id5) obj3, (byte) 18)));
            case 2:
                gt5 gt5Var = (gt5) obj5;
                wt5 wt5Var = (wt5) obj4;
                String str = (String) obj3;
                String str2 = (String) obj;
                str2.getClass();
                for (Object obj9 : (v2) obj6) {
                    if (e77.i(((nx4) obj9).f, str2)) {
                        obj2 = obj9;
                        nx4 nx4Var = (nx4) obj2;
                        gt5Var.j(jvd.a);
                        wt5Var.n(str2, str, Integer.valueOf(i), Integer.valueOf(nx4Var != null ? nx4Var.a : 0));
                        return woiVar;
                    }
                }
                nx4 nx4Var2 = (nx4) obj2;
                gt5Var.j(jvd.a);
                wt5Var.n(str2, str, Integer.valueOf(i), Integer.valueOf(nx4Var2 != null ? nx4Var2.a : 0));
                return woiVar;
            default:
                lk5 lk5Var = (lk5) obj5;
                b1d b1dVar = (b1d) obj4;
                sm4 sm4Var = (sm4) obj3;
                mg1 mg1Var = (mg1) obj;
                if (((lk5) obj6) != ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean zH = sqh.H(i, sm4Var, lk5Var, b1dVar);
                Boolean boolValueOf = Boolean.valueOf(zH);
                if (zH || !mg1Var.a()) {
                    return boolValueOf;
                }
                return null;
        }
    }

    public /* synthetic */ rz1(List list, Object obj, Object obj2, Serializable serializable, int i, byte b) {
        this.q = b;
        this.u = list;
        this.v = obj;
        this.w = obj2;
        this.x = serializable;
        this.t = i;
    }
}
