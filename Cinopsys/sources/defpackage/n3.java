package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n3 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ n3(byte b) {
        this.q = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 2;
        byte b2 = 3;
        Object[] objArr = 0;
        ja3 ja3Var = null;
        byte b3 = 1;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                smb smbVar = (smb) obj;
                return Boolean.valueOf(!(smbVar != null ? smb.b(smbVar.d(), 2) : false));
            case 1:
                return Boolean.TRUE;
            case 2:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 3:
                return Boolean.TRUE;
            case 4:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str.substring(1));
                return sb.toString();
            case 5:
                return Boolean.valueOf(bki.J((d8e) obj));
            case 6:
                return (jkb) obj;
            case 7:
                scb scbVar = (scb) obj;
                l6g l6gVar = st.b;
                scbVar.getClass();
                return ((Context) e9e.z(scbVar, l6gVar)).getResources().getConfiguration();
            case 8:
                scb scbVar2 = (scb) obj;
                z13 z13Var = st.a;
                scbVar2.getClass();
                e9e.z(scbVar2, z13Var);
                return ((Context) e9e.z(scbVar2, st.b)).getResources();
            case 9:
                return obj;
            case 10:
                return null;
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 12:
                return Boolean.valueOf(!(((x30) obj) instanceof t3b));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                zh2Var.a(xe8.Y, new f60(b2, ja3Var, objArr == true ? 1 : 0));
                return woiVar;
            case 14:
                qb0 qb0Var = (qb0) obj;
                qb0Var.getClass();
                return qb0Var.c + ":" + qb0Var.e + ":" + qb0Var.d;
            case 15:
                return (hj0) obj;
            case 16:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 17:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 18:
                ma7 ma7Var2 = (ma7) obj;
                ma7Var2.getClass();
                ma7Var2.c = true;
                ma7Var2.a = false;
                ma7Var2.b = false;
                return woiVar;
            case 19:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                hg1 hg1Var = (hg1) zh2Var2.b;
                zh2Var2.a(pp6.L, new jg1(hg1Var.b, hg1Var.a, null));
                return woiVar;
            case 20:
                zh2 zh2Var3 = (zh2) obj;
                zh2Var3.getClass();
                zh2Var3.a(pp6.t, new f60(b2, ja3Var, b3));
                zh2Var3.a(ya6.t, new p90(i, ja3Var, b2));
                return woiVar;
            case 21:
            case 22:
                return woiVar;
            case 23:
                scb scbVar3 = (scb) obj;
                l6g l6gVar2 = st.b;
                scbVar3.getClass();
                if (((Context) e9e.z(scbVar3, l6gVar2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return ro1.b;
                }
                po1.a.getClass();
                return oo1.c;
            case 24:
                Byte b4 = (Byte) obj;
                b4.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b4}, 1));
            case 25:
                return woiVar;
            case 26:
                ((n00) obj).getClass();
                return rn3.e0(y5a.c, y5a.g);
            case 27:
                ((n00) obj).getClass();
                return rn3.e0(y5a.l, y5a.n);
            case 28:
                ((n00) obj).getClass();
                return rn3.e0(y5a.m, y5a.n);
            default:
                ((n00) obj).getClass();
                return rn3.e0(y5a.d, y5a.e);
        }
    }
}
