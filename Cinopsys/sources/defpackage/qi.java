package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.Window;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qi implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ qi(bm0 bm0Var, zoh zohVar) {
        this.q = (byte) 10;
        this.t = bm0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        int i = 0;
        Object[] objArr = 0;
        woi woiVar = woi.a;
        Object obj = this.t;
        switch (b) {
            case 0:
                ri riVar = (ri) obj;
                riVar.J.setValue((Configuration) bki.p(riVar, st.a));
                riVar.K.setValue((Context) bki.p(riVar, st.b));
                return woiVar;
            case 1:
                return ((u54) ((oj8) obj).t).j() + ".amazon.tokens";
            case 2:
                yfi yfiVar = (yfi) ((hk4) obj).x.getValue();
                long j = yfiVar.a;
                return yfiVar;
            case 3:
                bv3.j(((lw) obj).u, null);
                return woiVar;
            case 4:
                leg.u0((ex) obj);
                return woiVar;
            case 5:
                return ((qzg) obj).i0();
            case 7:
                ((rc0) obj).h.getValue();
            case 6:
                return woiVar;
            case 8:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(((wv0) obj2).name());
                }
                return tl8.B(ql2.D1(arrayList2));
            case 9:
                return tl8.B((kf0) obj);
            case 10:
                e77.i(null, ((bm0) obj).b.b());
                return woiVar;
            case 11:
                bu0 bu0Var = (bu0) obj;
                return tl8.B(bu0Var != null ? bu0Var.b() : null);
            case 12:
                return tl8.B(((w21) obj).a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Window window = (Window) obj;
                if (window != null) {
                    window.setDimAmount(0.0f);
                    window.setWindowAnimations(0);
                }
                return woiVar;
            case 14:
                return (b40) obj;
            case 15:
                jl1 jl1Var = (jl1) obj;
                j56 j56Var = jl1Var.H;
                if (j56Var != null) {
                    return j56Var;
                }
                j56 j56VarB = rn3.Q(jl1Var).b();
                jl1Var.H = j56VarB;
                return j56VarB;
            case 16:
                return (b1d) obj;
            case 17:
                ((v12) obj).f(d12.a);
                return woiVar;
            case 18:
                ni2 ni2Var = (ni2) obj;
                i53.A(ni2Var.h1(), null, null, new k6((Object) ni2Var, (ja3) (objArr == true ? 1 : 0), (byte) 13), 3);
                return woiVar;
            case 19:
                nu2 nu2Var = (nu2) obj;
                nu2Var.getClass();
                return (!nu2Var.b && nu2Var.p == null && nu2Var.q && nu2Var.j == br2.q && !nu2Var.a.isEmpty()) ? ual.a0(fch.A) : tp4.q;
            case 20:
                ctg ctgVar = (ctg) obj;
                int i2 = ctgVar.e;
                return Float.valueOf(i2 > 0 ? ctgVar.d / i2 : 0.0f);
            case 21:
                return ((eq7) obj).e();
            case 22:
                return new r2h((dsa) obj, 0.0f);
            case 23:
                ((wd3) obj).f("");
                return woiVar;
            case 24:
                return ((yh3) obj).a();
            case 25:
                ((f0h) obj).close();
                return woiVar;
            case 26:
                return new wh4((xh4) obj);
            case 27:
                return Integer.valueOf(((v2) obj).b());
            case 28:
                n1d n1dVar = (n1d) obj;
                long j2 = ((n1dVar.q * 1103515245) + 12345) & 2147483647L;
                n1dVar.q = j2;
                return Float.valueOf(((j2 >> 8) % 10000) / 10000.0f);
            default:
                return Boolean.valueOf(!((t95) obj).b.isEmpty());
        }
    }

    public /* synthetic */ qi(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
