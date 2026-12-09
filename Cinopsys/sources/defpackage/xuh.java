package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xuh implements h0j {
    public static jw6 a = null;
    public static jw6 b = null;
    public static jw6 c = null;
    public static boolean d = false;
    public static long e = 3000;
    public static long f = 30000;
    public static int g = 3;
    public static volatile boolean h = true;

    public static final s5h A(ym2 ym2Var, int i, boolean z) {
        return new s5h(ym2Var, new e6h(qt.D(i)), z ? new no5(500) : null, 120);
    }

    public static final String B(hhi hhiVar, String str) {
        hhiVar.getClass();
        str.getClass();
        if (hhiVar.i() || xcg.X0(str)) {
            return null;
        }
        return str;
    }

    public static final c1a C(vjh vjhVar) {
        String str = vjhVar.c;
        String str2 = vjhVar.e;
        String str3 = vjhVar.m;
        List listE = vjhVar.e();
        if (listE.isEmpty()) {
            listE = null;
        }
        return new c1a(str, str2, str3, listE);
    }

    public static final j1f D(cnh cnhVar) {
        String str = cnhVar.b;
        String str2 = cnhVar.e;
        String str3 = cnhVar.n;
        List listE = cnhVar.e();
        if (listE.isEmpty()) {
            listE = null;
        }
        return new j1f(str, str2, str3, listE);
    }

    public static final mfi E(lfi lfiVar) {
        lfiVar.getClass();
        return new mfi(lfiVar.w.getTime(), lfiVar.q, lfiVar.u);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public static final zwh F(zwh zwhVar, qx4 qx4Var) {
        String str;
        zwhVar.getClass();
        String str2 = qx4Var.a;
        if (str2 == null) {
            str2 = zwhVar.d;
        } else {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = zwhVar.d;
            }
        }
        String str3 = str2;
        String str4 = qx4Var.b;
        if (str4 == null) {
            str = zwhVar.g;
        } else {
            str = xcg.X0(str4) ? null : str4;
            if (str == null) {
                str = zwhVar.g;
            }
        }
        return zwh.a(zwhVar, str3, str, null, null, 262071);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:30:0x004a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    public static final l1i G(l1i l1iVar, c1a c1aVar) {
        List list;
        l1iVar.getClass();
        String str = l1iVar.a;
        String str2 = c1aVar.a;
        if (str2 == null || xcg.X0(str2)) {
            str2 = null;
        }
        String str3 = (str2 == null || str2.equals(str)) ? l1iVar.A : str;
        String str4 = str2 == null ? str : str2;
        String str5 = c1aVar.b;
        if (str5 == null) {
            str5 = l1iVar.e;
        } else {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = l1iVar.e;
            }
        }
        String str6 = str5;
        String str7 = c1aVar.c;
        if (str7 == null) {
            str7 = l1iVar.d;
        } else {
            if (xcg.X0(str7)) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = l1iVar.d;
            }
        }
        String str8 = str7;
        List list2 = c1aVar.d;
        if (list2 == null) {
            list = l1iVar.r;
        } else {
            list = list2.isEmpty() ? null : list2;
            if (list == null) {
                list = l1iVar.r;
            }
        }
        List list3 = list;
        Integer num = l1iVar.b;
        yyh yyhVar = l1iVar.c;
        Integer num2 = l1iVar.f;
        String str9 = l1iVar.g;
        String str10 = l1iVar.h;
        String str11 = l1iVar.i;
        String str12 = l1iVar.j;
        Double d2 = l1iVar.k;
        Integer num3 = l1iVar.l;
        Integer num4 = l1iVar.m;
        String str13 = l1iVar.n;
        String str14 = l1iVar.o;
        List list4 = l1iVar.p;
        List list5 = l1iVar.q;
        List list6 = l1iVar.s;
        String str15 = l1iVar.t;
        bzh bzhVar = l1iVar.u;
        vth vthVar = l1iVar.v;
        String str16 = l1iVar.w;
        Boolean bool = l1iVar.x;
        Boolean bool2 = l1iVar.y;
        String str17 = l1iVar.z;
        str4.getClass();
        yyhVar.getClass();
        return new l1i(str4, num, yyhVar, str8, str6, num2, str9, str10, str11, str12, d2, num3, num4, str13, str14, list4, list5, list3, list6, str15, bzhVar, vthVar, str16, bool, bool2, str17, str3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public static final h3i H(h3i h3iVar, thb thbVar) {
        String str;
        h3iVar.getClass();
        String str2 = thbVar.a;
        if (str2 == null) {
            str2 = h3iVar.a;
        } else {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = h3iVar.a;
            }
        }
        String str3 = str2;
        String str4 = thbVar.b;
        if (str4 == null) {
            str = h3iVar.c;
        } else {
            str = xcg.X0(str4) ? null : str4;
            if (str == null) {
                str = h3iVar.c;
            }
        }
        String str5 = str;
        yyh yyhVar = h3iVar.b;
        String str6 = h3iVar.d;
        String str7 = h3iVar.e;
        String str8 = h3iVar.f;
        String str9 = h3iVar.g;
        String str10 = h3iVar.h;
        String str11 = h3iVar.i;
        String str12 = h3iVar.j;
        cci cciVar = h3iVar.k;
        k3i k3iVar = h3iVar.l;
        str3.getClass();
        yyhVar.getClass();
        return new h3i(str3, yyhVar, str5, str6, str7, str8, str9, str10, str11, str12, cciVar, k3iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public static final p8i I(p8i p8iVar, f0e f0eVar) {
        String str;
        p8iVar.getClass();
        String str2 = f0eVar.a;
        if (str2 == null) {
            str2 = p8iVar.g;
        } else {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = p8iVar.g;
            }
        }
        String str3 = f0eVar.b;
        if (str3 == null) {
            str = p8iVar.h;
        } else {
            str = xcg.X0(str3) ? null : str3;
            if (str == null) {
                str = p8iVar.h;
            }
        }
        return p8i.a(p8iVar, str2, str, 16191);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:30:0x004a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    public static final hai J(hai haiVar, j1f j1fVar) {
        List list;
        haiVar.getClass();
        String str = haiVar.a;
        String str2 = j1fVar.a;
        if (str2 == null || xcg.X0(str2)) {
            str2 = null;
        }
        String str3 = (str2 == null || str2.equals(str)) ? haiVar.B : str;
        String str4 = str2 == null ? str : str2;
        String str5 = j1fVar.b;
        if (str5 == null) {
            str5 = haiVar.e;
        } else {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = haiVar.e;
            }
        }
        String str6 = str5;
        String str7 = j1fVar.c;
        if (str7 == null) {
            str7 = haiVar.d;
        } else {
            if (xcg.X0(str7)) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = haiVar.d;
            }
        }
        String str8 = str7;
        List list2 = j1fVar.d;
        if (list2 == null) {
            list = haiVar.r;
        } else {
            list = list2.isEmpty() ? null : list2;
            if (list == null) {
                list = haiVar.r;
            }
        }
        List list3 = list;
        Integer num = haiVar.b;
        yyh yyhVar = haiVar.c;
        Integer num2 = haiVar.f;
        String str9 = haiVar.g;
        String str10 = haiVar.h;
        String str11 = haiVar.i;
        String str12 = haiVar.j;
        Double d2 = haiVar.k;
        Integer num3 = haiVar.l;
        Integer num4 = haiVar.m;
        String str13 = haiVar.n;
        String str14 = haiVar.o;
        List list4 = haiVar.p;
        List list5 = haiVar.q;
        List list6 = haiVar.s;
        String str15 = haiVar.t;
        bzh bzhVar = haiVar.u;
        vth vthVar = haiVar.v;
        String str16 = haiVar.w;
        Integer num5 = haiVar.x;
        String str17 = haiVar.y;
        cth cthVar = haiVar.z;
        String str18 = haiVar.A;
        str4.getClass();
        yyhVar.getClass();
        return new hai(str4, num, yyhVar, str8, str6, num2, str9, str10, str11, str12, d2, num3, num4, str13, str14, list4, list5, list3, list6, str15, bzhVar, vthVar, str16, num5, str17, cthVar, str18, str3);
    }

    public static int K() {
        return g;
    }

    public static final int L(String str, byte[] bArr, int i, int i2) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length - i > i2) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i, length);
        return i + length;
    }

    public static String M(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length << 4));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(P(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(P(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String N(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String P(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strT = bjb.t(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strT), (Throwable) e2);
            String name2 = e2.getClass().getName();
            StringBuilder sb = new StringBuilder(strT.length() + 8 + name2.length() + 1);
            tb2.A(sb, "<", strT, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public static long R() {
        return e;
    }

    public static boolean X() {
        return h;
    }

    public static final void d(z7k z7kVar, l7k l7kVar, boolean z, uu5 uu5Var, int i) {
        z7k z7kVar2;
        l7k l7kVar2;
        boolean z2;
        uu5Var.k0(-720302182);
        int i2 = (uu5Var.i(z7kVar) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            z7kVar2 = z7kVar;
            l7kVar2 = l7kVar;
            z2 = z;
            i(z7kVar.c, z7kVar.g, ul8.N(-1835913774, new m8k(z7kVar2, l7kVar.b, z2, l7kVar2, (byte) 2), uu5Var), uu5Var, 384);
        } else {
            z7kVar2 = z7kVar;
            l7kVar2 = l7kVar;
            z2 = z;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o8k(z7kVar2, l7kVar2, z2, i);
        }
    }

    public static final void e(l7k l7kVar, mid midVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1827088894);
        int i2 = (uu5Var.i(l7kVar) ? 4 : 2) | i | (uu5Var.g(midVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2 = uu5Var;
            lt4.i(new cx(R.drawable.ic_check_circle_outline), l7kVar.a.getString(R.string.widget_mark_as_watched), k2g.w(wj7.Z(a7e.d1(tx5.a, 42.0f, 36.0f), 9.0f, 6.0f), midVar), 0, new cm2(new vmb((Object) l7kVar.b.d(-72057594037927936L, -4294967296L), (byte) 9)), uu5Var2, 32768, 8);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(l7kVar, midVar, i, (byte) 12);
        }
    }

    public static final void f(qv4 qv4Var, l7k l7kVar, boolean z, vx5 vx5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-1458695910);
        int i3 = (uu5Var.g(qv4Var) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.g(vx5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            k8k k8kVar = l7kVar.b;
            int iOrdinal = k8kVar.ordinal();
            if (iOrdinal == 0) {
                i2 = R.drawable.bg_episode_box_light;
            } else if (iOrdinal == 1) {
                i2 = R.drawable.bg_episode_box_dark;
            } else if (iOrdinal == 2) {
                i2 = R.drawable.bg_episode_box_amoled;
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
                i2 = R.drawable.bg_episode_box_system;
            }
            vbb.L(k2g.w(wj7.Z(k2g.t(vx5Var, new cx(i2)), 8.0f, 5.0f), y((Context) uu5Var.k(v13.b), (String) qv4Var.v)), 1, ul8.N(-35058122, new w52((Object) qv4Var, (Object) l7kVar, z, (Object) k8kVar, (byte) 10), uu5Var), uu5Var, 3072, 2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new thg(qv4Var, l7kVar, z, vx5Var, i, (byte) 1);
        }
    }

    public static final void g(a58 a58Var, uu5 uu5Var, int i) {
        a58 a58Var2;
        a58Var.getClass();
        uu5Var.k0(-36309561);
        int i2 = (uu5Var.g(a58Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            l7k l7kVar = a58Var.a;
            k8k k8kVar = l7kVar.b;
            Context context = (Context) uu5Var.k(v13.b);
            a58Var2 = a58Var;
            cz1.g(cz1.T(k2g.t(a7e.K0(tx5.a), new cx(l7kVar.c)), 16.0f), ul8.N(-451478639, new wg2((Object) a58Var2, (Object) l7kVar, a58Var.g, (Object) context, (Object) k8kVar, (byte) 9), uu5Var), uu5Var, 3072);
        } else {
            a58Var2 = a58Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(a58Var2, i, (byte) 15);
        }
    }

    public static final void h(b8k b8kVar, l7k l7kVar, boolean z, uu5 uu5Var, int i) {
        uu5Var.k0(-1949639430);
        int i2 = (uu5Var.i(b8kVar) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            i(b8kVar.c, b8kVar.h, ul8.N(1278166834, new n8k(b8kVar, l7kVar.b, z, l7kVar, (byte) 1), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) b8kVar, (Object) l7kVar, z, i, (byte) 27);
        }
    }

    public static final void i(Bitmap bitmap, String str, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1070205838);
        int i2 = (uu5Var.i(bitmap) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var2 = uu5Var;
            vbb.L(k2g.w(wj7.Z(a7e.L0(tx5.a), 12.0f, 6.0f), y((Context) uu5Var.k(v13.b), str)), 0, ul8.N(-1740451158, new ixe((Object) bitmap, (Object) cz2Var, (byte) 10), uu5Var), uu5Var2, 3072, 6);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) bitmap, (Object) str, (Object) cz2Var, i, (byte) 23);
        }
    }

    public static final void j(c8k c8kVar, l7k l7kVar, boolean z, uu5 uu5Var, int i) {
        uu5Var.k0(-1272735740);
        int i2 = (uu5Var.i(c8kVar) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            i(c8kVar.c, c8kVar.l, ul8.N(-2140309444, new l8k(c8kVar, l7kVar, l7kVar.b, z, (byte) 0), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) c8kVar, (Object) l7kVar, z, i, (byte) 26);
        }
    }

    public static final void k(final String str, final l7k l7kVar, uu5 uu5Var, final int i) {
        final int i2;
        int i3;
        uu5Var.k0(-567574776);
        int i4 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16);
        final byte b2 = 0;
        final byte b3 = 1;
        if (!uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            i2 = i;
            uu5Var.b0();
        } else {
            if (str.length() == 0) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(str, l7kVar, i, b2) { // from class: p8k
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ String t;
                        public final /* synthetic */ l7k u;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            l7k l7kVar2 = this.u;
                            String str2 = this.t;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    xuh.k(str2, l7kVar2, uu5Var2, nal.K(65));
                                    break;
                                default:
                                    xuh.k(str2, l7kVar2, uu5Var2, nal.K(65));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            wv0 wv0Var = l7kVar.d;
            wv0Var.getClass();
            int iOrdinal = wv0Var.ordinal();
            if (iOrdinal == 0) {
                i3 = R.drawable.ic_trakt_icon_red;
            } else if (iOrdinal == 1) {
                i3 = R.drawable.ic_simkl_icon;
            } else if (iOrdinal == 2) {
                i3 = R.drawable.ic_mdblist_icon;
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
                i3 = R.drawable.ic_wetrakr_icon;
            }
            cx cxVar = new cx(i3);
            vx5 vx5VarD1 = a7e.d1(wj7.Z(tx5.a, 4.0f, 0.0f), 20.0f, 12.0f);
            wv0Var.getClass();
            cm2 cm2Var = new cm2(new vmb((Object) new mf5(((long) ((int) xw0.a(wv0Var).e)) << 32), (byte) 9));
            int iOrdinal2 = wv0Var.ordinal();
            if (iOrdinal2 == 0) {
                cm2Var = null;
            } else if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    qp3.c();
                    return;
                }
                cm2Var = null;
            }
            lt4.i(cxVar, null, vx5VarD1, 0, cm2Var, uu5Var, 32816, 8);
            i2 = i;
            b3 = 1;
            a7e.p0(str, null, A(l7kVar.b.b(), 11, false), 1, uu5Var, (i4 & 14) | 3072, 2);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(str, l7kVar, i2, b3) { // from class: p8k
                public final /* synthetic */ byte q;
                public final /* synthetic */ String t;
                public final /* synthetic */ l7k u;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    l7k l7kVar2 = this.u;
                    String str2 = this.t;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            xuh.k(str2, l7kVar2, uu5Var2, nal.K(65));
                            break;
                        default:
                            xuh.k(str2, l7kVar2, uu5Var2, nal.K(65));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void l(a8k a8kVar, l7k l7kVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(-46149915);
        int i2 = (uu5Var.g(a8kVar) ? 4 : 2) | i | (uu5Var.i(l7kVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String str = a8kVar.a;
            Locale locale = l7kVar.a.getResources().getConfiguration().getLocales().get(0);
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            uu5Var2 = uu5Var;
            a7e.p0(upperCase, a7e.L0(tx5.a).d(new o1b(wj7.k0(12.0f), wj7.k0(8.0f), wj7.k0(12.0f), wj7.k0(2.0f))), A(l7kVar.e, 11, true), 1, uu5Var2, 3072, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(a8kVar, l7kVar, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0279  */
    /* JADX WARN: Code duplicated, block: B:106:0x027d  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x0339  */
    /* JADX WARN: Code duplicated, block: B:119:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x03de  */
    /* JADX WARN: Code duplicated, block: B:126:0x0405  */
    /* JADX WARN: Code duplicated, block: B:128:0x040d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0429  */
    /* JADX WARN: Code duplicated, block: B:134:0x0458  */
    /* JADX WARN: Code duplicated, block: B:136:0x0496  */
    /* JADX WARN: Code duplicated, block: B:138:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    public static final void m(final sui suiVar, final et5 et5Var, sr9 sr9Var, rl5 rl5Var, et5 et5Var2, et5 et5Var3, boolean z, et5 et5Var4, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        rl5 rl5Var2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        et5 et5Var5;
        int i10;
        int i11;
        int i12;
        boolean z2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        final sr9 sr9Var3;
        final rl5 rl5Var3;
        final et5 et5Var6;
        final boolean z4;
        final et5 et5Var7;
        final et5 et5Var8;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        rl5 rl5Var4;
        et5 et5Var9;
        et5 et5Var10;
        boolean z5;
        et5 et5Var11;
        et5 et5Var12;
        boolean z6;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        rg1 rg1Var;
        za7 za7Var2;
        String str;
        za7 za7Var3;
        uu5 uu5Var2;
        uu5 uu5Var3;
        rl5 rl5Var5;
        et5 et5Var13;
        et5 et5Var14;
        boolean z7;
        Object objT;
        jy1 jy1Var;
        e4a e4aVar;
        Object objT2;
        Object objT3;
        suiVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-1822287887);
        int i19 = (uu5Var.i(suiVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        int i20 = i2 & 4;
        if (i20 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i19 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                i5 = i19 | 3072;
                rl5Var2 = rl5Var;
            } else {
                rl5Var2 = rl5Var;
                if (uu5Var.g(rl5Var2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 = i19 | i4;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                i8 = i5 | 24576;
            } else {
                if (uu5Var.i(et5Var2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i8 = i5 | i7;
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                i11 = i8 | 196608;
                et5Var5 = et5Var3;
            } else {
                et5Var5 = et5Var3;
                if (uu5Var.i(et5Var5)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i11 = i8 | i10;
            }
            i12 = i2 & 64;
            if (i12 != 0) {
                i14 = i11 | 1572864;
                z2 = z;
            } else {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i14 = i11 | i13;
            }
            i15 = i2 & 128;
            if (i15 != 0) {
                i17 = i14 | 12582912;
            } else {
                if (uu5Var.i(et5Var4)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i17 = i14 | i16;
            }
            i18 = i17;
            if ((i18 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i18 & 1, z3)) {
                pr9Var = pr9.q;
                if (i20 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i3 != 0) {
                    rl5Var4 = null;
                } else {
                    rl5Var4 = rl5Var2;
                }
                if (i6 != 0) {
                    et5Var9 = null;
                } else {
                    et5Var9 = et5Var2;
                }
                if (i9 != 0) {
                    et5Var10 = null;
                } else {
                    et5Var10 = et5Var5;
                }
                if (i12 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i15 != 0) {
                    et5Var11 = null;
                } else {
                    et5Var11 = et5Var4;
                }
                Context context = (Context) uu5Var.k(st.b);
                long jC = wl2.c(0.3f, akd.n(uu5Var).A);
                sr9 sr9VarG0 = leg.G0(ayc.q(ttf.f(sr9Var4, 1.0f), false, null, null, et5Var, 15), 16.0f, 12.0f);
                qg1 qg1Var = xe8.E;
                ce0 ce0Var = jn4.a;
                xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
                et5Var12 = et5Var11;
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                u03.d.getClass();
                uu5Var.m0();
                z6 = uu5Var.T;
                za7Var = ci7.l0;
                if (z6) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, xhdVarA);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF0);
                sr9 sr9VarP = ttf.p(pr9Var, 48.0f);
                sr9 sr9Var5 = sr9Var4;
                jhd jhdVar = khd.a;
                sr9 sr9VarF1 = leg.F0(ual.d(sr9VarP, 1.0f, jC, jhdVar), 2.0f);
                rg1Var = xe8.u;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF1);
                uu5Var.m0();
                if (uu5Var.T) {
                    za7Var2 = za7Var;
                    uu5Var.l(za7Var2);
                } else {
                    za7Var2 = za7Var;
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                hv6 hv6Var = new hv6(context);
                str = suiVar.c;
                if (str == null) {
                    str = "https://i2.wp.com/walter-r2.trakt.tv/hotlink-ok/placeholders/medium/zoidberg.png";
                }
                hv6Var.c = str;
                za7Var3 = za7Var2;
                qgl.a(hv6Var.a(), ual.d0(R.string.profile_picture, uu5Var), v76.w(dtk.g(ttf.p(pr9Var, 44.0f), jhdVar), akd.n(uu5Var).r, qt.e), s73.a, uu5Var, 1572864, 1976);
                uu5Var.r(true);
                ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
                xj7 xj7Var = new xj7(1.0f, true);
                bo2 bo2VarA = zn2.a(jn4.e, xe8.G, uu5Var, 6);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var3);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, bo2VarA);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF3);
                xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var3);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA2);
                tl8.P(e00Var2, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF4);
                r4h.b(suiVar.b, ttf.v(pr9Var, 0.0f, 150.0f, 1), akd.n(uu5Var).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).j, uu5Var, 1572912, 24960, 110520);
                uu5Var2 = uu5Var;
                if (suiVar.f) {
                    b3.r(6.0f, 373517513, uu5Var2, uu5Var2, pr9Var);
                    r4h.b(ual.d0(R.string.vip, uu5Var2), null, fcb.Z(uu5Var2), null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(373861551);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                r4h.b(bjb.p("@", suiVar.a), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).k, uu5Var, 0, 24960, 110586);
                uu5Var3 = uu5Var;
                uu5Var3.r(true);
                if (z5 || rl5Var4 == null || et5Var9 == null || et5Var10 == null) {
                    rl5Var5 = rl5Var4;
                    et5Var13 = et5Var9;
                    et5Var14 = et5Var10;
                    z7 = false;
                    uu5Var3.i0(-779755307);
                    uu5Var3.r(false);
                } else {
                    b3.r(8.0f, -779990752, uu5Var3, uu5Var3, pr9Var);
                    rl5 rl5Var6 = rl5Var4;
                    et5 et5Var15 = et5Var9;
                    et5 et5Var16 = et5Var10;
                    as4.h(rl5Var6, et5Var15, et5Var16, null, false, uu5Var, (i18 >> 9) & 1022, 24);
                    rl5Var5 = rl5Var6;
                    et5Var13 = et5Var15;
                    et5Var14 = et5Var16;
                    uu5Var3 = uu5Var;
                    z7 = false;
                    uu5Var3.r(false);
                }
                if (et5Var12 != null) {
                    uu5Var3.i0(-779695291);
                    objT = uu5Var3.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tl8.B(Boolean.FALSE);
                        uu5Var3.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    wa9 wa9VarC2 = tn1.c(rg1Var, z7);
                    int iHashCode5 = Long.hashCode(uu5Var3.U);
                    scb scbVarM5 = uu5Var3.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var3, pr9Var);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var3);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var, uu5Var3, wa9VarC2);
                    tl8.P(e00Var2, uu5Var3, scbVarM5);
                    tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                    tl8.P(e00Var4, uu5Var3, sr9VarF5);
                    objT2 = uu5Var3.T();
                    if (objT2 == jy1Var) {
                        objT2 = new t7g(e4aVar, (byte) 11);
                        uu5Var3.t0(objT2);
                    }
                    ick.g((et5) objT2, null, false, null, null, null, d77.p0, uu5Var, 1572870, 62);
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new t7g(e4aVar, (byte) 12);
                        uu5Var.t0(objT3);
                    }
                    o7g.n(zBooleanValue, (et5) objT3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, ul8.N(-173321552, new ixe((Object) et5Var12, (Object) e4aVar, (byte) 8), uu5Var), uu5Var, 48, 48, 2044);
                    uu5Var3 = uu5Var;
                    uu5Var3.r(true);
                    uu5Var3.r(z7);
                } else {
                    uu5Var3.i0(-778972619);
                    uu5Var3.r(z7);
                }
                uu5Var3.r(true);
                rl5Var3 = rl5Var5;
                et5Var7 = et5Var13;
                et5Var6 = et5Var14;
                z4 = z5;
                sr9Var3 = sr9Var5;
                et5Var8 = et5Var12;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                rl5Var3 = rl5Var2;
                et5Var6 = et5Var5;
                z4 = z2;
                et5Var7 = et5Var2;
                et5Var8 = et5Var4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: oui
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        xuh.m(suiVar, et5Var, sr9Var3, rl5Var3, et5Var7, et5Var6, z4, et5Var8, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i19 |= 384;
        sr9Var2 = sr9Var;
        i3 = i2 & 8;
        if (i3 != 0) {
            i5 = i19 | 3072;
            rl5Var2 = rl5Var;
        } else {
            rl5Var2 = rl5Var;
            if (uu5Var.g(rl5Var2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i5 = i19 | i4;
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            i8 = i5 | 24576;
        } else {
            if (uu5Var.i(et5Var2)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i8 = i5 | i7;
        }
        i9 = i2 & 32;
        if (i9 != 0) {
            i11 = i8 | 196608;
            et5Var5 = et5Var3;
        } else {
            et5Var5 = et5Var3;
            if (uu5Var.i(et5Var5)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i11 = i8 | i10;
        }
        i12 = i2 & 64;
        if (i12 != 0) {
            i14 = i11 | 1572864;
            z2 = z;
        } else {
            z2 = z;
            if (uu5Var.h(z2)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i14 = i11 | i13;
        }
        i15 = i2 & 128;
        if (i15 != 0) {
            i17 = i14 | 12582912;
        } else {
            if (uu5Var.i(et5Var4)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i17 = i14 | i16;
        }
        i18 = i17;
        if ((i18 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i18 & 1, z3)) {
            pr9Var = pr9.q;
            if (i20 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i3 != 0) {
                rl5Var4 = null;
            } else {
                rl5Var4 = rl5Var2;
            }
            if (i6 != 0) {
                et5Var9 = null;
            } else {
                et5Var9 = et5Var2;
            }
            if (i9 != 0) {
                et5Var10 = null;
            } else {
                et5Var10 = et5Var5;
            }
            if (i12 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i15 != 0) {
                et5Var11 = null;
            } else {
                et5Var11 = et5Var4;
            }
            Context context2 = (Context) uu5Var.k(st.b);
            long jC2 = wl2.c(0.3f, akd.n(uu5Var).A);
            sr9 sr9VarG1 = leg.G0(ayc.q(ttf.f(sr9Var4, 1.0f), false, null, null, et5Var, 15), 16.0f, 12.0f);
            qg1 qg1Var2 = xe8.E;
            ce0 ce0Var2 = jn4.a;
            xhd xhdVarA3 = uhd.a(ce0Var2, qg1Var2, uu5Var, 48);
            et5Var12 = et5Var11;
            int iHashCode6 = Long.hashCode(uu5Var.U);
            scb scbVarM6 = uu5Var.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarG1);
            u03.d.getClass();
            uu5Var.m0();
            z6 = uu5Var.T;
            za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA3);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM6);
            Integer numValueOf2 = Integer.valueOf(iHashCode6);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF6);
            sr9 sr9VarP2 = ttf.p(pr9Var, 48.0f);
            sr9 sr9Var6 = sr9Var4;
            jhd jhdVar2 = khd.a;
            sr9 sr9VarF7 = leg.F0(ual.d(sr9VarP2, 1.0f, jC2, jhdVar2), 2.0f);
            rg1Var = xe8.u;
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode7 = Long.hashCode(uu5Var.U);
            scb scbVarM7 = uu5Var.m();
            sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarF7);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var2 = za7Var;
                uu5Var.l(za7Var2);
            } else {
                za7Var2 = za7Var;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC3);
            tl8.P(e00Var2, uu5Var, scbVarM7);
            tb2.x(iHashCode7, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF8);
            hv6 hv6Var2 = new hv6(context2);
            str = suiVar.c;
            if (str == null) {
                str = "https://i2.wp.com/walter-r2.trakt.tv/hotlink-ok/placeholders/medium/zoidberg.png";
            }
            hv6Var2.c = str;
            za7Var3 = za7Var2;
            qgl.a(hv6Var2.a(), ual.d0(R.string.profile_picture, uu5Var), v76.w(dtk.g(ttf.p(pr9Var, 44.0f), jhdVar2), akd.n(uu5Var).r, qt.e), s73.a, uu5Var, 1572864, 1976);
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            xj7 xj7Var2 = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(jn4.e, xe8.G, uu5Var, 6);
            int iHashCode8 = Long.hashCode(uu5Var.U);
            scb scbVarM8 = uu5Var.m();
            sr9 sr9VarF9 = v7h.f0(uu5Var, xj7Var2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM8);
            tb2.x(iHashCode8, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF9);
            xhd xhdVarA4 = uhd.a(ce0Var2, qg1Var2, uu5Var, 48);
            int iHashCode9 = Long.hashCode(uu5Var.U);
            scb scbVarM9 = uu5Var.m();
            sr9 sr9VarF10 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA4);
            tl8.P(e00Var2, uu5Var, scbVarM9);
            tb2.x(iHashCode9, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF10);
            r4h.b(suiVar.b, ttf.v(pr9Var, 0.0f, 150.0f, 1), akd.n(uu5Var).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).j, uu5Var, 1572912, 24960, 110520);
            uu5Var2 = uu5Var;
            if (suiVar.f) {
                b3.r(6.0f, 373517513, uu5Var2, uu5Var2, pr9Var);
                r4h.b(ual.d0(R.string.vip, uu5Var2), null, fcb.Z(uu5Var2), null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(373861551);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            r4h.b(bjb.p("@", suiVar.a), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).k, uu5Var, 0, 24960, 110586);
            uu5Var3 = uu5Var;
            uu5Var3.r(true);
            if (z5) {
                rl5Var5 = rl5Var4;
                et5Var13 = et5Var9;
                et5Var14 = et5Var10;
                z7 = false;
                uu5Var3.i0(-779755307);
                uu5Var3.r(false);
            } else {
                rl5Var5 = rl5Var4;
                et5Var13 = et5Var9;
                et5Var14 = et5Var10;
                z7 = false;
                uu5Var3.i0(-779755307);
                uu5Var3.r(false);
            }
            if (et5Var12 != null) {
                uu5Var3.i0(-779695291);
                objT = uu5Var3.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var3.t0(objT);
                }
                e4aVar = (e4a) objT;
                wa9 wa9VarC4 = tn1.c(rg1Var, z7);
                int iHashCode10 = Long.hashCode(uu5Var3.U);
                scb scbVarM10 = uu5Var3.m();
                sr9 sr9VarF11 = v7h.f0(uu5Var3, pr9Var);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var3);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC4);
                tl8.P(e00Var2, uu5Var3, scbVarM10);
                tb2.x(iHashCode10, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF11);
                objT2 = uu5Var3.T();
                if (objT2 == jy1Var) {
                    objT2 = new t7g(e4aVar, (byte) 11);
                    uu5Var3.t0(objT2);
                }
                ick.g((et5) objT2, null, false, null, null, null, d77.p0, uu5Var, 1572870, 62);
                boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = new t7g(e4aVar, (byte) 12);
                    uu5Var.t0(objT3);
                }
                o7g.n(zBooleanValue2, (et5) objT3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, ul8.N(-173321552, new ixe((Object) et5Var12, (Object) e4aVar, (byte) 8), uu5Var), uu5Var, 48, 48, 2044);
                uu5Var3 = uu5Var;
                uu5Var3.r(true);
                uu5Var3.r(z7);
            } else {
                uu5Var3.i0(-778972619);
                uu5Var3.r(z7);
            }
            uu5Var3.r(true);
            rl5Var3 = rl5Var5;
            et5Var7 = et5Var13;
            et5Var6 = et5Var14;
            z4 = z5;
            sr9Var3 = sr9Var6;
            et5Var8 = et5Var12;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            rl5Var3 = rl5Var2;
            et5Var6 = et5Var5;
            z4 = z2;
            et5Var7 = et5Var2;
            et5Var8 = et5Var4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: oui
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xuh.m(suiVar, et5Var, sr9Var3, rl5Var3, et5Var7, et5Var6, z4, et5Var8, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void n(m7j m7jVar, cyf cyfVar, uu5 uu5Var, int i) {
        m7jVar.getClass();
        cyfVar.getClass();
        uu5Var.k0(-1250871589);
        int i2 = (uu5Var.i(m7jVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            wzi wziVarA = zl9.a(uu5Var);
            fj3 fj3Var = (fj3) d26.R(r1d.a(fj3.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            e4a e4aVarB = zsk.B(m7jVar.b, uu5Var);
            Resources resources = (Resources) uu5Var.k(st.c);
            k7j k7jVar = (k7j) e4aVarB.getValue();
            boolean zG = uu5Var.g(e4aVarB) | uu5Var.i(resources) | uu5Var.i(m7jVar) | uu5Var.i(fj3Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                Object y53Var = new y53(cyfVar, resources, m7jVar, fj3Var, e4aVarB, (ja3) null);
                uu5Var.t0(y53Var);
                objT = y53Var;
            }
            jn4.h((ut5) objT, uu5Var, k7jVar);
            tl8.b(fj3Var, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(m7jVar, cyfVar, i, (byte) 10);
        }
    }

    public static final pb7 o(euh euhVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zb7 zb7VarB = xa7.b(euhVar.a);
        zb7VarB.getClass();
        Integer num = euhVar.b;
        if (num != null) {
        }
        Integer num2 = euhVar.c;
        if (num2 != null) {
        }
        return new pb7(linkedHashMap);
    }

    public static final void p(txi txiVar, jmb jmbVar, long j) {
        x85 x85Var = txiVar.a;
        sxi sxiVar = (sxi) x85Var.c;
        sxi sxiVar2 = (sxi) x85Var.b;
        boolean zC = q7b.C(jmbVar);
        long j2 = jmbVar.b;
        if (zC) {
            ao3[] ao3VarArr = sxiVar2.d;
            ze0.H0(0, ao3VarArr.length, null, ao3VarArr);
            sxiVar2.e = 0;
            ao3[] ao3VarArr2 = sxiVar.d;
            ze0.H0(0, ao3VarArr2.length, null, ao3VarArr2);
            sxiVar.e = 0;
            x85Var.a = 0L;
        }
        if (!q7b.E(jmbVar)) {
            List listC = jmbVar.c();
            int i = 0;
            for (int size = listC.size(); i < size; size = size) {
                fe6 fe6Var = (fe6) listC.get(i);
                x85Var.b(fe6Var.a, rma.i(fe6Var.e, j));
                i++;
            }
            x85Var.b(j2, rma.i(jmbVar.n, j));
        }
        if (q7b.E(jmbVar) && j2 - x85Var.a > 40) {
            ao3[] ao3VarArr3 = sxiVar2.d;
            ze0.H0(0, ao3VarArr3.length, null, ao3VarArr3);
            sxiVar2.e = 0;
            ao3[] ao3VarArr4 = sxiVar.d;
            ze0.H0(0, ao3VarArr4.length, null, ao3VarArr4);
            sxiVar.e = 0;
            x85Var.a = 0L;
        }
        x85Var.a = j2;
    }

    public static void q(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str);
    }

    public static final float r(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f2 = 0.0f;
        for (int i = 0; i < length; i++) {
            f2 += fArr[i] * fArr2[i];
        }
        return f2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:8:0x003f  */
    public static final qv4 s(l7k l7kVar, int i, String str, int i2, int i3, String str2, String str3, String str4) {
        boolean z;
        k3b k3bVar;
        k3b k3bVar2;
        String str5;
        String str6;
        l7kVar.getClass();
        Context context = l7kVar.a;
        str.getClass();
        f8k f8kVar = l7kVar.f;
        f8kVar.getClass();
        ConcurrentHashMap concurrentHashMap = y7k.a;
        String str7 = str + "|" + i2 + "|" + i3;
        if (f8kVar.a) {
            Set set = (Set) y7k.a.get(Integer.valueOf(i));
            z = true;
            if (set != null && set.contains(str7)) {
                z = false;
            }
        } else {
            z = false;
        }
        String strX = lt4.x(i2, i3);
        if (str3 != null) {
            switch (str3) {
                case "season_premiere":
                    k3bVar = new k3b(Integer.valueOf(R.string.widget_episode_type_season_premiere), Integer.valueOf(R.drawable.bg_episode_tag_season_premiere));
                    break;
                case "season_finale":
                    k3bVar = new k3b(Integer.valueOf(R.string.widget_episode_type_season_finale), Integer.valueOf(R.drawable.bg_episode_tag_season_finale));
                    break;
                case "series_premiere":
                    k3bVar = new k3b(Integer.valueOf(R.string.widget_episode_type_series_premiere), Integer.valueOf(R.drawable.bg_episode_tag_series_premiere));
                    break;
                case "series_finale":
                    k3bVar = new k3b(Integer.valueOf(R.string.widget_episode_type_series_finale), Integer.valueOf(R.drawable.bg_episode_tag_series_finale));
                    break;
                default:
                    k3bVar = null;
                    break;
            }
        } else {
            k3bVar = null;
        }
        if (k3bVar != null) {
            k3bVar2 = new k3b(context.getString(((Number) k3bVar.q).intValue()), Integer.valueOf(((Number) k3bVar.t).intValue()));
        } else {
            k3bVar2 = null;
        }
        if (!z) {
            if (str2 == null || xcg.X0(str2)) {
                str5 = null;
            }
            if (z || !f8kVar.b) {
                str6 = null;
            } else {
                str6 = str7;
            }
            return new qv4(strX, k3bVar2, str5, str6, str4);
        }
        str2 = context.getString(R.string.widget_episode_title_hidden);
        str5 = str2;
        if (z) {
            str6 = null;
        } else {
            str6 = null;
        }
        return new qv4(strX, k3bVar2, str5, str6, str4);
    }

    public static final boolean t(int i, int i2) {
        return i == i2;
    }

    public static boolean u(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final Integer v(juj jujVar, String str) {
        Object next;
        List list = jujVar.b;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((euj) next).a, str));
            euj eujVar = (euj) next;
            if (eujVar != null) {
                return eujVar.d;
            }
        }
        return null;
    }

    public static final s4g y(Context context, String str) {
        context.getClass();
        str.getClass();
        Uri uri = Uri.parse(str);
        uri.getClass();
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).setPackage(context.getPackageName()).addFlags(335544320);
        intentAddFlags.getClass();
        return new s4g(intentAddFlags, dbg.h0((oe[]) Arrays.copyOf(new oe[0], 0)));
    }

    public static final void z(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            j17.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fR = r(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fR);
                }
            }
            float fSqrt = (float) Math.sqrt(r(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f2 = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f2;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : r(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fR2 = r(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fR2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fR2 / fArr11[i14];
        }
    }

    public vvk O(jxk jxkVar) {
        return (vvk) wvk.l.getAndSet(jxkVar, vvk.d);
    }

    public zvk Q(jxk jxkVar) {
        return (zvk) wvk.k.getAndSet(jxkVar, zvk.c);
    }

    public void S(zvk zvkVar, zvk zvkVar2) {
        wvk.j.lazySet(zvkVar, zvkVar2);
    }

    public void T(zvk zvkVar, Thread thread) {
        wvk.i.lazySet(zvkVar, thread);
    }

    public boolean U(jxk jxkVar, vvk vvkVar, vvk vvkVar2) {
        return c2i.G(wvk.l, jxkVar, vvkVar, vvkVar2);
    }

    public boolean V(awk awkVar, Object obj, Object obj2) {
        return c2i.G(wvk.m, awkVar, obj, obj2);
    }

    public boolean W(awk awkVar, zvk zvkVar, zvk zvkVar2) {
        return c2i.G(wvk.k, awkVar, zvkVar, zvkVar2);
    }

    public abstract void w(bh8 bh8Var, IOException iOException);

    public abstract void x(bh8 bh8Var, ArrayList arrayList);

    @Override // defpackage.h0j
    public void a() {
    }

    @Override // defpackage.h0j
    public void b() {
    }
}
