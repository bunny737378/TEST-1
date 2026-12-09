package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gl1 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ gl1(il1 il1Var, b1d b1dVar, rua ruaVar, xo1 xo1Var, qi qiVar, long j, ew ewVar) {
        this.u = il1Var;
        this.v = b1dVar;
        this.w = ruaVar;
        this.x = xo1Var;
        this.y = qiVar;
        this.t = j;
        this.z = ewVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        switch (b) {
            case 0:
                b1d b1dVar = (b1d) obj7;
                rua ruaVar = (rua) obj6;
                xo1 xo1Var = (xo1) obj5;
                qi qiVar = (qi) obj4;
                long j = this.t;
                ew ewVar = (ew) obj3;
                ph4 ph4Var = (ph4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ((il1) obj8).getClass();
                if (!b1dVar.j()) {
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    float fMin = Math.min((float) Math.ceil(fFloatValue), (float) Math.ceil(b1dVar.e() / 2.0f));
                    float f = fMin < 0.0f ? 0.0f : fMin;
                    if (2.0f * f > b1dVar.e()) {
                        ph4.z0(ph4Var, ruaVar.a, xo1Var, 0.0f, null, 0, 60);
                    } else {
                        j56 j56Var = (j56) qiVar.b();
                        j56Var.j(1);
                        float f2 = b1dVar.a;
                        float f3 = b1dVar.b;
                        ((p26) ph4Var.E0().t).E(f2, f3);
                        try {
                            ph4Var.A(j, new hl1(b1dVar, ruaVar, xo1Var, f, ewVar), j56Var);
                            qt.t(ph4Var, j56Var);
                        } finally {
                            ((p26) ph4Var.E0().t).E(-f2, -f3);
                        }
                    }
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                bgk.a((mx6) obj8, (nz1) obj7, this.t, (Float) obj6, (sr9) obj5, (List) obj4, (u47) obj3, (uu5) obj, nal.K(24577));
                return woiVar;
        }
    }

    public /* synthetic */ gl1(mx6 mx6Var, nz1 nz1Var, long j, Float f, sr9 sr9Var, List list, u47 u47Var, int i) {
        this.u = mx6Var;
        this.v = nz1Var;
        this.t = j;
        this.w = f;
        this.x = sr9Var;
        this.y = list;
        this.z = u47Var;
    }
}
