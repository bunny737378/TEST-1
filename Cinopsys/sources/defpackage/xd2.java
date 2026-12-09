package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xd2 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ xd2(nn6 nn6Var) {
        this.q = (byte) 20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                ((n00) obj).getClass();
                return rn3.e0(y5a.h, y5a.i);
            case 1:
                ((n00) obj).getClass();
                return rn3.e0(y5a.j, y5a.k);
            case 2:
                ((n00) obj).getClass();
                return rn3.e0(y5a.a, y5a.i);
            case 3:
                ((ond) obj).getClass();
                return "cinopsys_scaffold";
            case 4:
                ((n00) obj).getClass();
                return rn3.e0(y5a.d, y5a.e);
            case 5:
                ((n00) obj).getClass();
                return rn3.e0(y5a.a, y5a.b);
            case 6:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(150, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2));
            case 7:
                u03 u03Var = (u03) obj;
                ci7 ci7Var = u03Var instanceof ci7 ? (ci7) u03Var : null;
                if (ci7Var != null && ci7Var.j0) {
                    j17.c("Apply is called on deactivated node " + u03Var);
                }
                return woiVar;
            case 8:
                return Boolean.valueOf(!(((qr9) obj) instanceof z03));
            case 9:
                scb scbVar = (scb) obj;
                l6g l6gVar = x13.k;
                scbVar.getClass();
                return (kd8) ql2.J0((Iterable) e9e.z(scbVar, l6gVar));
            case 10:
                scb scbVar2 = (scb) obj;
                zk4 zk4Var = x13.a;
                scbVar2.getClass();
                return ((gt) ((t0b) e9e.z(scbVar2, zk4Var))).getUriHandler();
            case 11:
                scb scbVar3 = (scb) obj;
                zk4 zk4Var2 = x13.a;
                scbVar3.getClass();
                return ((gt) ((t0b) e9e.z(scbVar3, zk4Var2))).getSoundEffect();
            case 12:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                wb3 wb3Var = (wb3) obj;
                if (wb3Var instanceof ac3) {
                    return (ac3) wb3Var;
                }
                return null;
            case 14:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                String lowerCase = za8Var.e.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case 15:
                za8 za8Var2 = (za8) obj;
                za8Var2.getClass();
                return za8Var2.n;
            case 16:
                za8 za8Var3 = (za8) obj;
                za8Var3.getClass();
                return za8Var3.b;
            case 17:
                ((jg3) obj).getClass();
                return woiVar;
            case 18:
                ((Context) obj).getClass();
                return bn1.N(new vc2());
            case 19:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new qx3(((Float) obj3).floatValue(), iIntValue, new px3(list, (byte) 0));
            case 20:
                ym6 ym6Var = (ym6) obj;
                ym6Var.getClass();
                ym6Var.c = false;
                ym6Var.a.add(new xx3(2, null));
                return woiVar;
            case 21:
                return Boolean.valueOf(tl8.i(obj));
            case 22:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                zh2Var.a.y.f(ap6.f, new jl(3, objArr == true ? 1 : 0));
                return woiVar;
            case 23:
                return woiVar;
            case 24:
                return ayc.e0(0.0f, 0.0f, null, 7);
            case 25:
                return new r47(0L);
            case 26:
                return (a57) obj;
            case 27:
                yfi yfiVar = (yfi) obj;
                return new g30(Float.intBitsToFloat((int) (yfiVar.a >> 32)), Float.intBitsToFloat((int) (yfiVar.a & 4294967295L)));
            case 28:
                g30 g30Var = (g30) obj;
                return new yfi(v7h.I(g30Var.a, g30Var.b));
            default:
                return qr4.g;
        }
    }

    public /* synthetic */ xd2(byte b) {
        this.q = b;
    }
}
