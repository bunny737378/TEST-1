package defpackage;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ur3 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ Serializable u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ur3(j1d j1dVar, long j, n1d n1dVar, qyc qycVar, n1d n1dVar2, n1d n1dVar3, o1d o1dVar, o1d o1dVar2, o1d o1dVar3) {
        this.u = j1dVar;
        this.t = j;
        this.v = n1dVar;
        this.w = qycVar;
        this.x = n1dVar2;
        this.y = n1dVar3;
        this.z = o1dVar;
        this.A = o1dVar2;
        this.B = o1dVar3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws IOException {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.x;
        Object obj8 = this.w;
        Object obj9 = this.v;
        Serializable serializable = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                us3.c((Long) serializable, this.t, (gt5) obj9, (gt5) obj8, (vv1) obj7, (u47) obj6, (lr3) obj5, (er3) obj4, (cr3) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                j1d j1dVar = (j1d) serializable;
                n1d n1dVar = (n1d) obj9;
                qyc qycVar = (qyc) obj8;
                n1d n1dVar2 = (n1d) obj7;
                n1d n1dVar3 = (n1d) obj6;
                o1d o1dVar = (o1d) obj5;
                o1d o1dVar2 = (o1d) obj4;
                o1d o1dVar3 = (o1d) obj3;
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 1) {
                    if (iIntValue != 10) {
                        return woiVar;
                    }
                    if (jLongValue >= 4) {
                        qycVar.B(4L);
                        qsh.C(qycVar, (int) (jLongValue - 4), new hhk(o1dVar, qycVar, o1dVar2, o1dVar3));
                        return woiVar;
                    }
                    w46.k("bad zip: NTFS extra too short");
                } else if (j1dVar.q) {
                    w46.k("bad zip: zip64 extra repeated");
                } else {
                    j1dVar.q = true;
                    if (jLongValue >= this.t) {
                        long jP = n1dVar.q;
                        if (jP == 4294967295L) {
                            jP = qycVar.p();
                        }
                        n1dVar.q = jP;
                        n1dVar2.q = n1dVar2.q == 4294967295L ? qycVar.p() : 0L;
                        n1dVar3.q = n1dVar3.q == 4294967295L ? qycVar.p() : 0L;
                        return woiVar;
                    }
                    w46.k("bad zip: zip64 extra too short");
                }
                return null;
        }
    }

    public /* synthetic */ ur3(Long l, long j, gt5 gt5Var, gt5 gt5Var2, vv1 vv1Var, u47 u47Var, lr3 lr3Var, er3 er3Var, cr3 cr3Var, int i) {
        this.u = l;
        this.t = j;
        this.v = gt5Var;
        this.w = gt5Var2;
        this.x = vv1Var;
        this.y = u47Var;
        this.z = lr3Var;
        this.A = er3Var;
        this.B = cr3Var;
    }
}
