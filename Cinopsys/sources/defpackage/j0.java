package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.CancellationSignal;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ j0(gm4 gm4Var, oj8 oj8Var) {
        this.q = (byte) 27;
        this.t = gm4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strConcat;
        int length;
        int i;
        String str;
        byte b = this.q;
        boolean zBooleanValue = true;
        zBooleanValue = true;
        zBooleanValue = true;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                return obj == ((k0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                l2 l2Var = (l2) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == l2Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != l2Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                w7 w7Var = (w7) obj2;
                if (((Throwable) obj) != null) {
                    w7Var.k.set(false);
                    w7Var.c.a(((o7) w7Var.j.getAndSet(w7.p)).b.size(), null, null);
                }
                return woiVar;
            case 3:
                ri riVar = (ri) obj2;
                nzg nzgVar = (nzg) obj;
                ut5 ut5Var = riVar.I;
                Context context = (Context) riVar.K.getValue();
                if (context == null) {
                    context = (Context) bki.p(riVar, st.b);
                }
                ut5Var.p(nzgVar, context);
                return woiVar;
            case 4:
                di7 di7Var = (di7) obj2;
                an anVar = (an) obj;
                if (anVar.v() != Integer.MAX_VALUE) {
                    if (anVar.c().b) {
                        if (di7Var.a.h()) {
                            boolean zH = anVar.h();
                            anVar.g(true);
                            anVar.R();
                            anVar.g(zH);
                        } else {
                            anVar.R();
                        }
                    }
                    for (Map.Entry entry2 : anVar.c().i.entrySet()) {
                        di7Var.a((vm) entry2.getKey(), ((Number) entry2.getValue()).intValue(), anVar.k());
                    }
                    gca gcaVar = anVar.k().Q;
                    gcaVar.getClass();
                    while (!gcaVar.equals(di7Var.a.k())) {
                        for (vm vmVar : di7Var.b(gcaVar).keySet()) {
                            di7Var.a(vmVar, di7Var.c(gcaVar, vmVar), gcaVar);
                        }
                        gcaVar = gcaVar.Q;
                        gcaVar.getClass();
                    }
                }
                return woiVar;
            case 5:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                p26 p26VarK = ((vn) obj2).k();
                if (p26VarK != null) {
                    p26VarK.t(ujcVar);
                }
                return woiVar;
            case 6:
                return Boolean.valueOf(((lk5) obj).A1(((fj5) obj2).a));
            case 7:
                return Boolean.valueOf(((p47) obj2).a(((d8e) obj).f));
            case 8:
                ((l8e) obj).b(l7e.a, new k7e(y66.q, ((cna) obj2).a(), j7e.t, true));
                return woiVar;
            case 9:
                ((ci7) obj2).d0((w04) obj);
                return woiVar;
            case 10:
                ((x00) obj2).c.b();
                return woiVar;
            case 11:
                return new mu((re1) obj2, (byte) 4);
            case 12:
                return new mu((lqh) obj2, (byte) 6);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                fo1 fo1Var = (fo1) obj2;
                b1d b1dVar = (b1d) obj;
                if (fo1Var.F) {
                    i53.A(fo1Var.h1(), null, null, new a0((byte) 13, (ja3) (null == true ? 1 : 0), (Object) fo1Var, (Object) b1dVar), 3);
                }
                return woiVar;
            case 14:
                l1d l1dVar = (l1d) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.o(l1dVar.q);
                xcdVar.p(l1dVar.q);
                xcdVar.v(v7h.I(0.5f, 0.0f));
                return woiVar;
            case 15:
                bh3 bh3Var = (bh3) obj2;
                ah3 ah3Var = (ah3) obj;
                ah3Var.getClass();
                String str2 = bh3Var.c;
                return (str2 != null ? "crew_".concat(str2) : bh3Var.a.name()) + "_" + ah3Var.a;
            case 16:
                String str3 = (String) obj;
                str3.getClass();
                ((v12) obj2).f(new e12(str3));
                return woiVar;
            case 17:
                wv0 wv0Var = (wv0) obj;
                wv0Var.getClass();
                String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                gc2 gc2VarN = ez1.n((sc2) obj2, wv0Var);
                return lowerCase + "=" + (gc2VarN != null ? gc2VarN.n() : 0);
            case 18:
                ni2 ni2Var = (ni2) obj2;
                sj5.a((sj5) bki.p(ni2Var, x13.f));
                i53.A(ni2Var.h1(), null, null, new ki2(ni2Var, (rma) obj, null == true ? 1 : 0, true ? (byte) 1 : (byte) 0), 3);
                return woiVar;
            case 19:
                d2 d2Var = (d2) obj2;
                ep1 ep1Var = (ep1) obj;
                ep1Var.getClass();
                while (!ep1Var.t()) {
                    cj2.a((StringBuilder) d2Var.t, ep1Var.readByte());
                }
                return Boolean.TRUE;
            case 20:
                ((vn2) obj2).j(Float.valueOf(Float.intBitsToFloat((int) (((rma) obj).a >> 32))));
                return woiVar;
            case 21:
                CancellationSignal cancellationSignal = (CancellationSignal) obj2;
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return woiVar;
            case 22:
                ((xcd) obj).c(((Number) ((ngi) obj2).B.getValue()).floatValue());
                return woiVar;
            case 23:
                Activity activity = (Activity) obj2;
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                if (weakReference.get() != null && !e77.i(weakReference.get(), activity)) {
                    zBooleanValue = false;
                }
                break;
            case 24:
                iji ijiVar = (iji) obj2;
                ccb ccbVar = (ccb) obj;
                ecb ecbVar = ccbVar.b;
                return ccb.a(ccbVar, null, ecbVar != null ? ecb.a(ecbVar, null, null, null, null, null, null, null, null, null, null, null, null, (mx6) ijiVar.q, (mx6) ijiVar.t, (mx6) ijiVar.u, null, null, null, null, null, null, null, null, -114689, 31) : null, false, null, 13);
            case 25:
                hf4 hf4Var = (hf4) obj2;
                nf4 nf4Var = (nf4) obj;
                if (!nf4Var.q.F) {
                    return thi.t;
                }
                of4 of4Var = nf4Var.I;
                if (of4Var != null) {
                    of4Var.P(hf4Var);
                }
                nf4Var.I = null;
                nf4Var.H = null;
                return thi.q;
            case 26:
                ya yaVar = (ya) obj2;
                iw5 iw5Var = (iw5) obj;
                if (iw5Var instanceof zg4) {
                    zBooleanValue = ((Boolean) yaVar.j(iw5Var)).booleanValue();
                }
                break;
            case 27:
                gm4 gm4Var = (gm4) obj;
                String str4 = ((gm4) obj2) == gm4Var ? " > " : "   ";
                if (!(gm4Var instanceof dv2)) {
                    if (gm4Var instanceof ace) {
                        ace aceVar = (ace) gm4Var;
                        length = aceVar.a.t.length();
                        i = aceVar.b;
                        str = "SetComposingTextCommand(text.length=";
                    } else if (gm4Var instanceof zbe) {
                        strConcat = ((zbe) gm4Var).toString();
                    } else if (gm4Var instanceof n04) {
                        strConcat = ((n04) gm4Var).toString();
                    } else if (gm4Var instanceof o04) {
                        strConcat = ((o04) gm4Var).toString();
                    } else if (gm4Var instanceof bce) {
                        strConcat = ((bce) gm4Var).toString();
                    } else if (gm4Var instanceof hd5) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (gm4Var instanceof i04) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strD = r1d.a(gm4Var.getClass()).d();
                        if (strD == null) {
                            strD = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strD);
                    }
                    return str4.concat(strConcat);
                }
                dv2 dv2Var = (dv2) gm4Var;
                length = dv2Var.a.t.length();
                i = dv2Var.b;
                str = "CommitTextCommand(text.length=";
                strConcat = cg5.j(length, i, str, ", newCursorPosition=", ")");
                return str4.concat(strConcat);
            case 28:
                a57 a57Var = (a57) obj;
                ((d24) obj2).j(Integer.valueOf((int) (a57Var.a >> 32)));
                Integer num = 0;
                return new a57((((long) num.intValue()) << 32) | (((long) ((int) (a57Var.a & 4294967295L))) & 4294967295L));
            default:
                long j = ((a57) obj).a;
                int i2 = (int) (j >> 32);
                ((d24) obj2).j(Integer.valueOf((int) (j & 4294967295L)));
                Integer num2 = 0;
                return new a57((((long) i2) << 32) | (((long) num2.intValue()) & 4294967295L));
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public /* synthetic */ j0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
