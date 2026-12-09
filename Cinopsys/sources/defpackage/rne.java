package defpackage;

import android.renderscript.RenderScript;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rne implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ rne(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l8e) obj).getClass();
                return woiVar;
            case 1:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
            case 2:
                RenderScript renderScript = (RenderScript) obj;
                renderScript.getClass();
                renderScript.destroy();
                return woiVar;
            case 3:
                return Boolean.valueOf(((kr4) obj) == kr4.t);
            case 4:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, 4, null, pyk.c0, 6);
                return woiVar;
            case 5:
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                mn7.v0(mn7Var2, 3, null, pyk.d0, 6);
                return woiVar;
            case 6:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 7:
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                mn7.v0(mn7Var3, 5, null, f81.W, 6);
                return woiVar;
            case 8:
                lf9 lf9Var = (lf9) obj;
                lf9Var.getClass();
                return lf9Var.a.a;
            case 9:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 10:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                return qh9Var.a;
            case 11:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 12:
                ((nx4) obj).getClass();
                return "episode";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 14:
                ((l8e) obj).getClass();
                return woiVar;
            case 15:
                ((l8e) obj).getClass();
                return woiVar;
            case 16:
                ((l8e) obj).getClass();
                return woiVar;
            case 17:
                ((ph4) obj).getClass();
                return woiVar;
            case 18:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.d(l8eVar2);
                return woiVar;
            case 19:
                lv4 lv4Var = (lv4) obj;
                return new k3b(Integer.valueOf(lv4Var.c), Integer.valueOf(lv4Var.d));
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 21:
                return Integer.valueOf((-((Integer) obj).intValue()) / 4);
            case 22:
                oba obaVar = (oba) obj;
                if (obaVar != null) {
                    return new k3b(Integer.valueOf(obaVar.a), Integer.valueOf(obaVar.b));
                }
                return null;
            case 23:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return (CharSequence) k3bVar.q;
            case 24:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 25:
                k3b k3bVar2 = (k3b) obj;
                k3bVar2.getClass();
                return cg5.m((String) k3bVar2.q, "=", as4.g0((String) k3bVar2.t));
            case 26:
                shh shhVar = (shh) obj;
                shhVar.getClass();
                yhh yhhVar = (yhh) ql2.M0(shhVar.b());
                if (yhhVar != null) {
                    return Integer.valueOf(yhhVar.a());
                }
                return null;
            case 27:
                o6f o6fVar = (o6f) obj;
                o6fVar.getClass();
                return o6fVar.c;
            case 28:
                o6f o6fVar2 = (o6f) obj;
                o6fVar2.getClass();
                return Integer.valueOf(o6fVar2.d());
            default:
                o6f o6fVar3 = (o6f) obj;
                o6fVar3.getClass();
                return Integer.valueOf(o6fVar3.c());
        }
    }
}
