package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x5a implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ x5a(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        byte b = this.q;
        Object obj2 = null;
        boolean z = false;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.15f));
            case 1:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 2:
                ((rba) obj).c();
                return woiVar;
            case 3:
                gca gcaVar = (gca) obj;
                ci7 ci7Var = gcaVar.M;
                try {
                    if (gcaVar.E()) {
                        gcaVar.R1(true);
                        break;
                    }
                    return woiVar;
                } catch (Throwable th) {
                    ci7Var.c0(th);
                    throw null;
                }
            case 4:
                s0b s0bVar = ((gca) obj).n0;
                if (s0bVar != null) {
                    ((m56) s0bVar).c();
                }
                return woiVar;
            case 5:
                ela elaVar = (ela) obj;
                if (elaVar.E()) {
                    elaVar.q.I0();
                }
                return woiVar;
            case 6:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", String.format("Error updating product entitlement mappings. Error: %s.", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                return woiVar;
            case 7:
                ma7 ma7Var2 = (ma7) obj;
                ma7Var2.getClass();
                ma7Var2.c = true;
                return woiVar;
            case 8:
                gna gnaVar = (gna) obj;
                gnaVar.getClass();
                gnaVar.i = false;
                gnaVar.j = false;
                gnaVar.f = true;
                return woiVar;
            case 9:
                ((hna) obj).getClass();
                return woiVar;
            case 10:
                ((nn6) obj).getClass();
                return woiVar;
            case 11:
                ma7 ma7Var3 = (ma7) obj;
                ma7Var3.getClass();
                ma7Var3.c = true;
                return woiVar;
            case 12:
                scb scbVar = (scb) obj;
                int i = wv.a;
                l6g l6gVar = st.b;
                scbVar.getClass();
                Context context = (Context) e9e.z(scbVar, l6gVar);
                w04 w04Var = (w04) e9e.z(scbVar, x13.e);
                bwa bwaVar = (bwa) e9e.z(scbVar, cwa.a);
                if (bwaVar != null) {
                    return new wu(context, w04Var, bwaVar.a);
                }
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                obj.getClass();
                return Boolean.valueOf(!((u0b) obj).E());
            case 14:
                ci7 ci7Var2 = (ci7) obj;
                if (ci7Var2.J()) {
                    ci7.X(ci7Var2, false, 7);
                }
                return woiVar;
            case 15:
                ci7 ci7Var3 = (ci7) obj;
                if (ci7Var3.J()) {
                    ci7.Z(ci7Var3, false, 7);
                }
                return woiVar;
            case 16:
                ci7 ci7Var4 = (ci7) obj;
                if (ci7Var4.J()) {
                    ci7Var4.H();
                }
                return woiVar;
            case 17:
                ci7 ci7Var5 = (ci7) obj;
                if (ci7Var5.J()) {
                    ci7Var5.Y(false);
                }
                return woiVar;
            case 18:
                ci7 ci7Var6 = (ci7) obj;
                if (ci7Var6.J()) {
                    ci7Var6.Y(false);
                }
                return woiVar;
            case 19:
                ci7 ci7Var7 = (ci7) obj;
                if (ci7Var7.J()) {
                    ci7Var7.W(false);
                }
                return woiVar;
            case 20:
                ci7 ci7Var8 = (ci7) obj;
                if (ci7Var8.J()) {
                    ci7Var8.W(false);
                }
                return woiVar;
            case 21:
                return woiVar;
            case 22:
                return woiVar;
            case 23:
                ((Context) obj).getClass();
                return mp4.q;
            case 24:
                irb irbVar = (irb) obj;
                irbVar.getClass();
                return Boolean.valueOf(!(irbVar.b.v() instanceof yca));
            case 25:
                ae7 ae7Var = (ae7) obj;
                ae7Var.a = (short) 6000;
                Float fValueOf = Float.valueOf(90.0f);
                ae7Var.a(fValueOf, 300).b = new sh3(0.05f, 0.7f, 0.1f, 1.0f);
                ae7Var.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                ae7Var.a(fValueOf2, 1800);
                ae7Var.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                ae7Var.a(fValueOf3, 3300);
                ae7Var.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                ae7Var.a(fValueOf4, 4800);
                ae7Var.a(fValueOf4, 6000);
                return woiVar;
            case 26:
                j8e.q((l8e) obj, a3c.d);
                return woiVar;
            case 27:
                ei7 ei7Var = (ei7) obj;
                ai2 ai2Var = ei7Var.q.t;
                long jO = ai2Var.O();
                ai2Var.H().j();
                try {
                    ((p26) ai2Var.t).h(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    ei7Var.a();
                    return woiVar;
                } finally {
                    lra.v(ai2Var, jO);
                }
            case 28:
                Float f = (Float) obj;
                f.getClass();
                return new whc(new yz(f, ick.i, obj2, 12));
            default:
                File file = (File) obj;
                if (file.isFile()) {
                    z1d z1dVar = m4d.a;
                    String name = file.getName();
                    name.getClass();
                    if (m4d.a.e(name)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
