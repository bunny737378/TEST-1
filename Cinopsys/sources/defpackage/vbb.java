package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import j$.util.Collection;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vbb {
    public static jw6 a = null;
    public static jw6 b = null;
    public static jw6 c = null;
    public static final float d = 64.0f;
    public static final float e = 60.0f;

    public static final void A(h3j h3jVar, sr9 sr9Var, boolean z, et5 et5Var, uu5 uu5Var, int i, int i2) {
        boolean z2;
        int i3;
        et5 et5Var2;
        int i4;
        boolean z3;
        et5 et5Var3;
        sr9 sr9Var2;
        h3jVar.getClass();
        uu5Var.k0(-1140971288);
        int i5 = i | (uu5Var.g(h3jVar) ? 4 : 2);
        int i6 = i5 | 48;
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 = i5 | 432;
            z2 = z;
        } else {
            z2 = z;
            i3 = i6 | (uu5Var.h(z2) ? 256 : 128);
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i4 = i3 | 3072;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i4 = i3 | (uu5Var.i(et5Var2) ? 2048 : 1024);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            if (i7 != 0) {
                z2 = true;
            }
            et5 et5Var4 = i8 != 0 ? null : et5Var2;
            String strD = x7g.d(hoe.U(h3jVar.g, uu5Var));
            String strD2 = x7g.d(hoe.U(h3jVar.d, uu5Var));
            uu5Var.i0(-1256735489);
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(new b5g(ual.d0(R.string.profile_stats_episodes, uu5Var), strD));
            if (z2) {
                uu5Var.i0(-1182870855);
                pw7VarW.add(new b5g(ual.d0(R.string.profile_stats_show_time, uu5Var), lyb.t(h3jVar.c, 2, 0, uu5Var, true)));
            } else {
                uu5Var.i0(1985837935);
            }
            uu5Var.r(false);
            pw7VarW.add(new b5g(ual.d0(R.string.profile_stats_movies, uu5Var), strD2));
            if (z2) {
                uu5Var.i0(-1182863203);
                pw7VarW.add(new b5g(ual.d0(R.string.profile_stats_movie_time, uu5Var), lyb.t(h3jVar.b, 2, 0, uu5Var, true)));
            } else {
                uu5Var.i0(1986078991);
            }
            uu5Var.r(false);
            pw7 pw7VarN = bn1.n(pw7VarW);
            uu5Var.r(false);
            float fT = (zsk.t(((w04) uu5Var.k(x13.e)).r0(), 1.0f, 2.0f) * 104.0f) + 0.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = lyb.w(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), false), 16.0f, 0.0f, 2), y67.t);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(-850134442);
            ListIterator listIterator = pw7VarN.listIterator(0);
            while (true) {
                ow7 ow7Var = (ow7) listIterator;
                if (!ow7Var.hasNext()) {
                    break;
                } else {
                    W((b5g) ow7Var.next(), et5Var4, ttf.c(ttf.t(pr9Var, fT), 1.0f), uu5Var, (i4 >> 6) & 112);
                }
            }
            uu5Var.r(false);
            uu5Var.r(true);
            z3 = z2;
            et5Var3 = et5Var4;
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            z3 = z2;
            et5Var3 = et5Var2;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yyb(h3jVar, sr9Var2, z3, et5Var3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Serializable A0(bjd bjdVar, String str, la3 la3Var) {
        tod todVar;
        jjd jjdVarF0;
        int iV;
        int iV2;
        int iV3;
        int iV4;
        int i;
        jjd jjdVar;
        Throwable th;
        if (la3Var instanceof tod) {
            todVar = (tod) la3Var;
            int i2 = todVar.D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                todVar.D = i2 - Integer.MIN_VALUE;
            } else {
                todVar = new tod(la3Var);
            }
        } else {
            todVar = new tod(la3Var);
        }
        Object obj = todVar.C;
        int i3 = todVar.D;
        if (i3 == 0) {
            d26.N(obj);
            jjdVarF0 = bjdVar.f0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                iV = ual.v(jjdVarF0, "id");
                iV2 = ual.v(jjdVarF0, "seq");
                iV3 = ual.v(jjdVarF0, "table");
                int iV5 = ual.v(jjdVarF0, "on_delete");
                iV4 = ual.v(jjdVarF0, "on_update");
                todVar.v = jjdVarF0;
                todVar.w = jjdVarF0;
                todVar.x = iV;
                todVar.y = iV2;
                todVar.z = iV3;
                todVar.A = iV5;
                todVar.B = iV4;
                todVar.D = 1;
                List listZ0 = z0(jjdVarF0);
                jc3 jc3Var = jc3.q;
                if (listZ0 == jc3Var) {
                    return jc3Var;
                }
                i = iV5;
                obj = listZ0;
                jjdVar = jjdVarF0;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iV4 = todVar.B;
            i = todVar.A;
            iV3 = todVar.z;
            iV2 = todVar.y;
            iV = todVar.x;
            jjdVarF0 = todVar.w;
            jjdVar = todVar.v;
            try {
                d26.N(obj);
            } catch (Throwable th3) {
                th = th3;
                jjdVarF0 = jjdVar;
                th = th;
                try {
                    throw th;
                } catch (Throwable th4) {
                    bv3.l(jjdVarF0, th);
                    throw th4;
                }
            }
        }
        List list = (List) obj;
        jjdVarF0.reset();
        ybe ybeVar = new ybe();
        while (jjdVarF0.Z()) {
            if (jjdVarF0.getLong(iV2) == 0) {
                int i4 = (int) jjdVarF0.getLong(iV);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (((lp5) obj2).q == i4) {
                        arrayList3.add(obj2);
                    }
                }
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList3.get(i5);
                    i5++;
                    lp5 lp5Var = (lp5) obj3;
                    arrayList.add(lp5Var.u);
                    arrayList2.add(lp5Var.v);
                }
                ybeVar.add(new nwg(jjdVarF0.L(iV3), jjdVarF0.L(i), jjdVarF0.L(iV4), arrayList, arrayList2));
            }
        }
        ybe ybeVarF = ual.f(ybeVar);
        bv3.l(jjdVar, null);
        return ybeVarF;
    }

    public static final void B(ltc ltcVar, et5 et5Var, ut5 ut5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        ltcVar.getClass();
        et5Var.getClass();
        ut5Var.getClass();
        uu5Var.k0(-1935681793);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ltcVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            qf2.a(et5Var, pr9Var, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(1569421592, new k08((Object) ltcVar, (Object) ut5Var, (byte) 21), uu5Var), uu5Var, ((i3 >> 3) & 14) | 12582912 | ((i3 >> 6) & 112), 120);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm(ltcVar, et5Var, ut5Var, sr9Var2, i);
        }
    }

    public static final pwg B0(bjd bjdVar, String str, boolean z) {
        jjd jjdVarF0 = bjdVar.f0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iV = ual.v(jjdVarF0, "seqno");
            int iV2 = ual.v(jjdVarF0, "cid");
            int iV3 = ual.v(jjdVarF0, "name");
            int iV4 = ual.v(jjdVarF0, "desc");
            if (iV == -1 || iV2 == -1 || iV3 == -1 || iV4 == -1) {
                bv3.l(jjdVarF0, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (jjdVarF0.Z()) {
                if (((int) jjdVarF0.getLong(iV2)) >= 0) {
                    int i = (int) jjdVarF0.getLong(iV);
                    String strL = jjdVarF0.L(iV3);
                    String str2 = jjdVarF0.getLong(iV4) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(new Integer(i), strL);
                    linkedHashMap2.put(new Integer(i), str2);
                }
            }
            List listN1 = ql2.n1(linkedHashMap.entrySet(), new fvc((byte) 8));
            ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
            Iterator it = listN1.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List listY1 = ql2.y1(arrayList);
            List listN2 = ql2.n1(linkedHashMap2.entrySet(), new fvc((byte) 9));
            ArrayList arrayList2 = new ArrayList(rl2.t0(listN2, 10));
            Iterator it2 = listN2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            pwg pwgVar = new pwg(str, z, listY1, ql2.y1(arrayList2));
            bv3.l(jjdVarF0, null);
            return pwgVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static final void C(final ne6 ne6Var, final boolean z, final boolean z2, final et5 et5Var, final et5 et5Var2, final ue6 ue6Var, final d5d d5dVar, sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        boolean z3;
        et5 et5Var3;
        et5 et5Var4;
        d5d d5dVar2;
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1946521418);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ne6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z2;
            i2 |= uu5Var.h(z3) ? 256 : 128;
        } else {
            z3 = z2;
        }
        if ((i & 3072) == 0) {
            et5Var3 = et5Var;
            i2 |= uu5Var.i(et5Var3) ? 2048 : 1024;
        } else {
            et5Var3 = et5Var;
        }
        if ((i & 24576) == 0) {
            et5Var4 = et5Var2;
            i2 |= uu5Var.i(et5Var4) ? 16384 : 8192;
        } else {
            et5Var4 = et5Var2;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.e(ue6Var == null ? -1 : ue6Var.ordinal()) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            d5dVar2 = d5dVar;
            i2 |= uu5Var.g(d5dVar2) ? 1048576 : 524288;
        } else {
            d5dVar2 = d5dVar;
        }
        int i3 = i2 | 12582912;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var2 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
            }
            uu5Var.s();
            if (!z || ne6Var == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5() { // from class: h5d
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i4 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                vbb.C(ne6Var, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i4 | 1);
                                vbb.C(ne6Var, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                int i4 = i3 >> 6;
                int i5 = i3 >> 12;
                int i6 = (i4 & 14) | 1572864 | (i5 & 112) | (i5 & 896) | (i3 & 7168) | (i3 & 57344);
                et5 et5Var5 = et5Var3;
                E(z3, ue6Var, d5dVar2, et5Var5, et5Var4, sr9Var2, ul8.N(1822080194, new uh(ne6Var, e77.i(ne6Var.d, "movie"), (byte) 6), uu5Var), uu5Var, (i4 & 458752) | i6);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5() { // from class: h5d
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i7 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i7 | 1);
                            vbb.C(ne6Var, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i7 | 1);
                            vbb.C(ne6Var, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008e A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:12:0x0036, B:22:0x0088, B:24:0x008e, B:26:0x009a, B:30:0x00ab, B:43:0x00ec, B:17:0x0068, B:21:0x0081), top: B:57:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e8, blocks: (B:35:0x00d6, B:39:0x00de), top: B:55:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ybe] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00cc -> B:55:0x00d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.io.Serializable C0(defpackage.bjd r17, java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbb.C0(bjd, java.lang.String, la3):java.io.Serializable");
    }

    public static final void D(final mui muiVar, final boolean z, final boolean z2, final et5 et5Var, final et5 et5Var2, final ue6 ue6Var, final d5d d5dVar, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        ut5 ut5Var;
        f0d f0dVarW;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1203114319);
        int i2 = i | (uu5Var.i(muiVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | (uu5Var.e(ue6Var.ordinal()) ? 131072 : 65536) | (uu5Var.g(d5dVar) ? 1048576 : 524288) | 12582912;
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var2 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
            }
            uu5Var.s();
            if (!z || muiVar == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(muiVar, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, i, b2) { // from class: g5d
                    public final /* synthetic */ sr9 A;
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ mui t;
                    public final /* synthetic */ boolean u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ et5 w;
                    public final /* synthetic */ et5 x;
                    public final /* synthetic */ ue6 y;
                    public final /* synthetic */ d5d z;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                vbb.D(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                vbb.D(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                int i3 = i2 >> 12;
                E(z2, ue6Var, d5dVar, et5Var, et5Var2, sr9Var2, ul8.N(-418081065, new om5(muiVar, (byte) 24), uu5Var), uu5Var, ((i2 >> 6) & 14) | 1572864 | (i3 & 112) | (i3 & 896) | (i2 & 7168) | (i2 & 57344) | 196608);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(muiVar, z, z2, et5Var, et5Var2, ue6Var, d5dVar, sr9Var2, i, b3) { // from class: g5d
                public final /* synthetic */ sr9 A;
                public final /* synthetic */ byte q;
                public final /* synthetic */ mui t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ ue6 y;
                public final /* synthetic */ d5d z;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            vbb.D(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            vbb.D(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object D0(bjd bjdVar, String str, la3 la3Var) {
        vod vodVar;
        Object objB;
        bjd bjdVar2;
        String str2;
        Map map;
        Set set;
        Serializable serializableC0;
        String str3;
        Set set2;
        bjd bjdVar3 = bjdVar;
        String str4 = str;
        if (la3Var instanceof vod) {
            vodVar = (vod) la3Var;
            int i = vodVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vodVar.z = i - Integer.MIN_VALUE;
            } else {
                vodVar = new vod(la3Var);
            }
        } else {
            vodVar = new vod(la3Var);
        }
        Object obj = vodVar.y;
        int i2 = vodVar.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            vodVar.v = bjdVar3;
            vodVar.w = str4;
            vodVar.z = 1;
            jjd jjdVarF0 = bjdVar3.f0("PRAGMA table_info(`" + str4 + "`)");
            try {
                if (jjdVarF0.Z()) {
                    int iV = ual.v(jjdVarF0, "name");
                    int iV2 = ual.v(jjdVarF0, "type");
                    int iV3 = ual.v(jjdVarF0, "notnull");
                    int iV4 = ual.v(jjdVarF0, "pk");
                    int iV5 = ual.v(jjdVarF0, "dflt_value");
                    zi8 zi8Var = new zi8();
                    do {
                        String strL = jjdVarF0.L(iV);
                        zi8Var.put(strL, new lwg(strL, jjdVarF0.L(iV2), jjdVarF0.getLong(iV3) != 0, (int) jjdVarF0.getLong(iV4), jjdVarF0.isNull(iV5) ? null : jjdVarF0.L(iV5), 2));
                    } while (jjdVarF0.Z());
                    objB = zi8Var.b();
                } else {
                    objB = np4.q;
                }
                bv3.l(jjdVarF0, null);
                obj = objB;
                if (obj != jc3Var) {
                }
                return jc3Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bv3.l(jjdVarF0, th);
                    throw th2;
                }
            }
        }
        if (i2 == 1) {
            String str5 = (String) vodVar.w;
            bjd bjdVar4 = (bjd) vodVar.v;
            d26.N(obj);
            str4 = str5;
            bjdVar3 = bjdVar4;
        } else {
            if (i2 == 2) {
                Map map2 = (Map) vodVar.x;
                String str6 = (String) vodVar.w;
                bjdVar2 = (bjd) vodVar.v;
                d26.N(obj);
                map = map2;
                str2 = str6;
                set = (Set) obj;
                vodVar.v = str2;
                vodVar.w = map;
                vodVar.x = set;
                vodVar.z = 3;
                serializableC0 = C0(bjdVar2, str2, vodVar);
                if (serializableC0 != jc3Var) {
                    str3 = str2;
                    set2 = set;
                    obj = serializableC0;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set2 = (Set) vodVar.x;
            map = (Map) vodVar.w;
            str3 = (String) vodVar.v;
            d26.N(obj);
        }
        return new rwg(str3, map, set2, (Set) obj);
        Map map3 = (Map) obj;
        vodVar.v = bjdVar3;
        vodVar.w = str4;
        vodVar.x = map3;
        vodVar.z = 2;
        Serializable serializableA0 = A0(bjdVar3, str4, vodVar);
        if (serializableA0 != jc3Var) {
            bjdVar2 = bjdVar3;
            str2 = str4;
            map = map3;
            obj = serializableA0;
            set = (Set) obj;
            vodVar.v = str2;
            vodVar.w = map;
            vodVar.x = set;
            vodVar.z = 3;
            serializableC0 = C0(bjdVar2, str2, vodVar);
            if (serializableC0 != jc3Var) {
                str3 = str2;
                set2 = set;
                obj = serializableC0;
                return new rwg(str3, map, set2, (Set) obj);
            }
        }
        return jc3Var;
    }

    public static final void E(boolean z, ue6 ue6Var, d5d d5dVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var3;
        uu5Var.k0(-433450136);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.e(ue6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(d5dVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new noc((byte) 17);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            if (!((Boolean) e4aVar.getValue()).booleanValue() || d5dVar.a != e5d.u || (et5Var3 = d5dVar.b) == null) {
                et5Var3 = et5Var;
            }
            boolean z2 = ((i3 & 14) == 4) | ((57344 & i3) == 16384);
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new k20((byte) 10, et5Var2, z);
                uu5Var.t0(objT2);
            }
            qf2.a((et5) objT2, sr9Var, null, 0L, null, null, null, ul8.N(-1991251345, new tx1(ue6Var, cz2Var, et5Var2, d5dVar, e4aVar, z, et5Var3), uu5Var), uu5Var, ((i3 >> 12) & 112) | 12582912, 124);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7a(z, ue6Var, d5dVar, et5Var, et5Var2, sr9Var, cz2Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void E0(Resources.Theme theme) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            ry.q(theme);
            return;
        }
        synchronized (ihk.i0) {
            if (ihk.k0) {
                method = ihk.j0;
                if (method != null) {
                    method.invoke(theme, null);
                }
            } else {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                    ihk.j0 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                }
                ihk.k0 = true;
                method = ihk.j0;
                if (method != null) {
                    try {
                        method.invoke(theme, null);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                        ihk.j0 = null;
                    }
                }
            }
            throw th;
        }
    }

    public static final void F(et5 et5Var, b8d b8dVar, uu5 uu5Var, int i) {
        et5 et5Var2;
        b8d b8dVar2;
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        et5Var.getClass();
        uu5Var3.k0(-2052344161);
        int i2 = (uu5Var3.i(et5Var) ? 4 : 2) | i | 16;
        byte b2 = 0;
        if (uu5Var3.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var3.d0();
            if ((i & 1) == 0 || uu5Var3.D()) {
                wzi wziVarA = zl9.a(uu5Var3);
                uu5Var2 = uu5Var3;
                b8dVar2 = (b8d) d26.R(r1d.a(b8d.class), wziVarA, null, (szi) uu5Var3.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var3.b0();
                b8dVar2 = b8dVar;
                uu5Var2 = uu5Var3;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(b8dVar2.e, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = cg5.f(uu5Var2);
            }
            cyf cyfVar = (cyf) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var2);
                uu5Var2.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            String strD0 = ual.d0(R.string.reorder_progress_tabs_keep_one, uu5Var2);
            boolean zH = uu5Var2.h(((w7d) e4aVarB.getValue()).h);
            Object objT3 = uu5Var2.T();
            if (zH || objT3 == jy1Var) {
                objT3 = ze0.M0(new kcc[]{kcc.q, kcc.t, ((w7d) e4aVarB.getValue()).h ? kcc.u : null});
                uu5Var2.t0(objT3);
            }
            List list = (List) objT3;
            kcc kccVar = ((w7d) e4aVarB.getValue()).a;
            boolean zI = uu5Var2.i(b8dVar2);
            Object objT4 = uu5Var2.T();
            if (zI || objT4 == jy1Var) {
                objT4 = new p7d(b8dVar2, b2);
                uu5Var2.t0(objT4);
            }
            qx3 qx3VarH = mbc.h(list, kccVar, (gt5) objT4, uu5Var2);
            uu5Var2.i0(-912724886);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uu5Var2.f0(1239108704, (kcc) it.next());
                do7 do7VarA = fo7.a(0, 3, uu5Var2);
                uu5Var2.r(false);
                arrayList.add(do7VarA);
            }
            uu5Var2.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            ea6 ea6VarQ = n86.q(uu5Var2);
            yqd yqdVar = (yqd) ql2.N0(((c4b) qx3VarH.e.u).h(), arrayList);
            cz2 cz2VarN = ul8.N(169806615, new czb(et5Var, (Object) list, (Object) b8dVar2, (Object) qx3VarH, e4aVarB, (byte) 7), uu5Var2);
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            cz2 cz2VarN2 = ul8.N(-787684175, new w31(qx3VarH, list, b8dVar2, e4aVarB, arrayList, hc3Var, strD0, cyfVar), uu5Var2);
            uu5Var3 = uu5Var2;
            et5Var2 = et5Var;
            m26.b(ea6VarQ, yqdVar, cz2VarN, sr9VarD, cz2VarN2, uu5Var3, 28032);
            ick.b(cyfVar, hoe.R(yn1.a.a(pr9Var, xe8.B)), uu5Var3, 6, 0);
            uu5Var3.r(true);
        } else {
            et5Var2 = et5Var;
            uu5Var3.b0();
            b8dVar2 = b8dVar;
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(et5Var2, b8dVar2, i, (byte) 19);
        }
    }

    public static final void F0(ve0 ve0Var, gt5 gt5Var) {
        ve0 ve0Var2 = new ve0(999);
        int i = ve0Var.u;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            ve0Var2.put(ve0Var.f(i2), ve0Var.j(i2));
            i2++;
            i3++;
            if (i3 == 999) {
                gt5Var.j(ve0Var2);
                ve0Var2.clear();
                i3 = 0;
            }
        }
        if (i3 > 0) {
            gt5Var.j(ve0Var2);
        }
    }

    public static final void G(et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1296352751);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            cz2 cz2Var = ihk.E;
            cz2 cz2VarN = ul8.N(1697307701, new a6(et5Var, (byte) 24), uu5Var);
            s1b s1bVar = nqh.a;
            uu5Var2 = uu5Var;
            v60.b(cz2Var, null, cz2VarN, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(sl8.a)).a.n, uu5Var, 62), uu5Var), null, uu5Var2, 390, 442);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i, (byte) 23);
        }
    }

    public static final void G0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        sncVar.getClass();
        if (sncVar.B()) {
            return;
        }
        if (sncVar.G()) {
            qncVar.B(sncVar);
            return;
        }
        if (sncVar.C()) {
            qncVar.y(sncVar);
            return;
        }
        boolean zF = sncVar.F();
        String str = sncVar.a;
        ja3 ja3Var = null;
        if (zF) {
            str.getClass();
            i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, (byte) 2), 3);
        } else {
            str.getClass();
            i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, (byte) 11), 3);
        }
    }

    public static final void H(wib wibVar, String str, l8a l8aVar, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        String strE0;
        uu5Var.k0(-359927956);
        int i3 = i | (uu5Var.i(wibVar) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.i(l8aVar) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            xg7.G(ual.e0(R.string.needs_attention_episodes_on, new Object[]{str}, uu5Var), ual.e0(R.string.needs_attention_episodes_on_sub, new Object[]{str}, uu5Var), null, null, uu5Var, 0, 12);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ = ttf.j(sr9VarF.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false)), 0.0f, 460.0f, 1);
            s1b s1bVar = new s1b(20.0f, 8.0f, 20.0f, 8.0f);
            ee0 ee0Var = new ee0(16.0f, true, new ds());
            boolean zI = uu5Var.i(wibVar) | uu5Var.i(l8aVar) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new sm4((Object) wibVar, (Object) l8aVar, (Object) str, (byte) 28);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarJ, null, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1002);
            Collection collection = wibVar.b;
            int iB = ((k0) collection).b();
            if (collection == null || !collection.isEmpty()) {
                Iterator it = collection.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (!((uv4) it.next()).c.isEmpty() && (i2 = i2 + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            } else {
                i2 = 0;
            }
            int i4 = iB - i2;
            if (collection.isEmpty()) {
                z = false;
            } else {
                if (!collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((uv4) it2.next()).f) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            }
            String strD0 = ual.d0(R.string.needs_attention_dont_save, uu5Var);
            boolean zI2 = uu5Var.i(l8aVar) | uu5Var.i(wibVar);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new sib(l8aVar, wibVar);
                uu5Var.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            if (i4 > 0) {
                uu5Var.i0(2001624274);
                strE0 = ual.V(R.plurals.needs_attention_place_more, i4, new Object[]{Integer.valueOf(i4)}, uu5Var);
                z2 = false;
                uu5Var.r(false);
            } else {
                z2 = false;
                if (z) {
                    uu5Var.i0(2001627276);
                    strE0 = ual.e0(R.string.needs_attention_remove_from, new Object[]{str}, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(2001629992);
                    strE0 = ual.e0(R.string.needs_attention_save_to, new Object[]{str}, uu5Var);
                    uu5Var.r(false);
                }
            }
            String str2 = strE0;
            boolean zI3 = uu5Var.i(l8aVar);
            Object objT3 = uu5Var.T();
            if (zI3 || objT3 == jy1Var) {
                ogb ogbVar = new ogb(0, l8aVar, l8a.class, "savePlacements", "savePlacements()V", 0, (byte) 8);
                uu5Var.t0(ogbVar);
                objT3 = ogbVar;
            }
            xg7.S(strD0, et5Var, str2, (et5) ((fu5) objT3), i4 == 0 ? true : z2, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tib(wibVar, str, l8aVar, i, (byte) 1);
        }
    }

    public static final void H0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        sncVar.getClass();
        boolean zF = sncVar.F();
        String str = sncVar.a;
        byte b2 = 3;
        ja3 ja3Var = null;
        if (zF) {
            str.getClass();
            i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, b2), 3);
        } else {
            str.getClass();
            i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, (byte) 7), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    public static final void I(fed fedVar, t8g t8gVar, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        Iterable iterable;
        za7 za7Var;
        boolean z;
        String strE0;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(571184504);
        int i2 = i | (uu5Var2.i(fedVar) ? 4 : 2) | (uu5Var2.g(t8gVar) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String str = fedVar.j;
            String str2 = fedVar.b;
            Integer num = fedVar.g;
            Integer num2 = fedVar.f;
            boolean zG = uu5Var2.g(str);
            Object objT = uu5Var2.T();
            byte b2 = 23;
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = ql2.n1(xcg.l1(fedVar.j, new char[]{'|'}, 6), v76.y(new ysc(b2), new ysc((byte) 24)));
                uu5Var2.t0(objT);
            }
            List list = (List) objT;
            boolean zG2 = uu5Var2.g(list);
            Object objT2 = uu5Var2.T();
            if (zG2 || objT2 == jy1Var) {
                ArrayList arrayListW = tb2.w(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Long lY = dbb.y((String) it.next());
                    if (lY != null) {
                        arrayListW.add(lY);
                    }
                }
                Iterator it2 = arrayListW.iterator();
                if (it2.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        arrayList.add(Long.valueOf(((Number) next2).longValue() - ((Number) next).longValue()));
                        next = next2;
                    }
                    iterable = arrayList;
                } else {
                    iterable = mp4.q;
                }
                Long l = (Long) ql2.Z0(iterable);
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue < 86400000) {
                        objT2 = Long.valueOf(jLongValue / 60000);
                    } else {
                        objT2 = null;
                    }
                } else {
                    objT2 = null;
                }
                uu5Var2.t0(objT2);
            }
            Long l2 = (Long) objT2;
            Object[] objArr = {fedVar.a, num2, num};
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new noc((byte) 20);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT3, uu5Var2, 48);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            hgd hgdVar = new hgd(0);
            boolean zG3 = uu5Var2.g(e4aVar);
            Object objT4 = uu5Var2.T();
            if (zG3 || objT4 == jy1Var) {
                objT4 = new wnc(e4aVar, (byte) 20);
                uu5Var2.t0(objT4);
            }
            sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarF, false, null, hgdVar, (et5) objT4, 11), 0.0f, 12.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            h9g.c(fedVar.e, str2 == null ? "" : str2, t8gVar, ttf.t(pr9Var, 56.0f), 0.0f, null, null, uu5Var, ((i2 << 6) & 7168) | 24960, 480);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            String str3 = str2 == null ? "" : str2;
            t5h t5hVar = akd.o(uu5Var).j;
            po5 po5Var = po5.y;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110524);
            uu5 uu5Var3 = uu5Var;
            rs6.a(((Boolean) e4aVar.getValue()).booleanValue() ? cs4.E() : gq4.R(), null, ttf.p(pr9Var, 20.0f), akd.n(uu5Var).s, uu5Var3, 432, 0);
            uu5Var3.r(true);
            if (num2 == null || num == null) {
                z = false;
                uu5Var3.i0(791399632);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(790967182);
                String strX = lt4.x(num2.intValue(), num.intValue());
                String str4 = fedVar.d;
                if (str4 == null || xcg.X0(str4)) {
                    str4 = null;
                }
                r4h.b(ql2.R0(ze0.M0(new String[]{strX, str4}), " · ", null, null, null, 62), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).k, uu5Var, 0, 24960, 110586);
                uu5Var3 = uu5Var;
                z = false;
                uu5Var3.r(false);
            }
            String strR = h9g.r(fedVar.h, uu5Var3);
            String strW0 = w0((String) ql2.K0(list), uu5Var3);
            String strW1 = w0((String) ql2.S0(list), uu5Var3);
            if (!e77.i(strW0, strW1)) {
                strW0 = cg5.m(strW0, " – ", strW1);
            }
            r4h.b(cg5.m(strR, " · ", strW0), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var, 0, 0, 131066);
            uu5 uu5Var4 = uu5Var;
            if (l2 != null) {
                uu5Var4.i0(791713662);
                if (l2.longValue() == 0) {
                    strE0 = cg5.l(uu5Var4, 791756132, R.string.stats_rewatches_duplicate_same_time, uu5Var4, z);
                    gt5Var2 = gt5Var;
                } else {
                    uu5Var4.i0(791869840);
                    gt5Var2 = gt5Var;
                    strE0 = ual.e0(R.string.stats_rewatches_duplicate, new Object[]{gt5Var2.j(l2)}, uu5Var4);
                    uu5Var4.r(z);
                }
                r4h.b(strE0, leg.G0(v76.w(leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), akd.n(uu5Var4).l, khd.a(50)), 8.0f, 2.0f), akd.n(uu5Var4).m, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var4).o, uu5Var, 0, 0, 131064);
                uu5Var4 = uu5Var;
                uu5Var4.r(z);
            } else {
                gt5Var2 = gt5Var;
                uu5Var4.i0(792421392);
                uu5Var4.r(z);
            }
            uu5 uu5Var5 = uu5Var4;
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15), qr4.m(null, 15), null, ul8.N(1874269738, new k08((Object) list, (Object) et5Var, (byte) 23), uu5Var4), uu5Var5, 1600518, 18);
            uu5Var2 = uu5Var5;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 0, i, (Object) fedVar, (Object) t8gVar, (Object) gt5Var2, (Object) et5Var);
        }
    }

    public static final void I0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        sncVar.getClass();
        Integer num = sncVar.u;
        ja3 ja3Var = null;
        if (sncVar.G()) {
            String strF = sncVar.f();
            if (num != null) {
                i53.A(e9e.r(qncVar), null, null, new mnc(qncVar, strF, num.intValue(), ja3Var, (byte) 0), 3);
                return;
            }
            return;
        }
        if (!sncVar.C()) {
            boolean zF = sncVar.F();
            String str = sncVar.a;
            if (zF) {
                str.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, (byte) 4), 3);
                return;
            } else {
                str.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str, ja3Var, (byte) 8), 3);
                return;
            }
        }
        String strF2 = sncVar.f();
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = sncVar.v;
            if (num2 != null) {
                i53.A(e9e.r(qncVar), null, null, new jnc(qncVar, strF2, iIntValue, num2.intValue(), null, (byte) 1), 3);
            }
        }
    }

    public static final void J(v2 v2Var, final l8g l8gVar, final et5 et5Var, uu5 uu5Var, int i) {
        ArrayList arrayList;
        v2Var.getClass();
        l8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(1429953099);
        int i2 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.g(l8gVar) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        int i3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            final t8g t8gVar = (t8g) uu5Var.k(w8g.a);
            final gt5 gt5VarS = h9g.s(uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tl8.B(eed.q);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            boolean zG = uu5Var.g(v2Var) | uu5Var.e(((eed) e4aVar.getValue()).ordinal());
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                int iOrdinal = ((eed) e4aVar.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        arrayList = new ArrayList();
                        for (Object obj2 : v2Var) {
                            if (((fed) obj2).c) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        arrayList = new ArrayList();
                        for (Object obj3 : v2Var) {
                            if (!((fed) obj3).c) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                    objT2 = arrayList;
                } else {
                    objT2 = v2Var;
                }
                uu5Var.t0(objT2);
            }
            final List list = (List) objT2;
            boolean zG2 = uu5Var.g(list);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i3 += ((fed) it.next()).h;
                }
                objT3 = Integer.valueOf(i3);
                uu5Var.t0(objT3);
            }
            final int iIntValue = ((Number) objT3).intValue();
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-109384732, new vt5() { // from class: ged
                @Override // defpackage.vt5
                public final Object g(Object obj4, Object obj5, Object obj6) {
                    jy1 jy1Var;
                    jy1 jy1Var2;
                    ged gedVar = this;
                    uu5 uu5Var2 = (uu5) obj5;
                    int iIntValue2 = ((Integer) obj6).intValue();
                    ((do2) obj4).getClass();
                    if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarG0 = leg.G0(pr9Var, 16.0f, 8.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var2, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF0);
                        String strD0 = ual.d0(R.string.stats_rewatches, uu5Var2);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strD0, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, 1572864, 0, 131006);
                        List list2 = list;
                        List list3 = list2;
                        r4h.b(cg5.m(ual.V(R.plurals.stats_rewatched_items, list2.size(), new Object[]{x7g.d(list2.size())}, uu5Var2), " · ", h9g.r(iIntValue, uu5Var2)), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 0, 0, 131066);
                        uu5 uu5Var3 = uu5Var2;
                        uu5Var3.r(true);
                        pr9 pr9Var2 = pr9Var;
                        sr9 sr9VarG1 = leg.G0(pr9Var2, 16.0f, 4.0f);
                        xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var3, 6);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarG1);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, xhdVarA);
                        tl8.P(e00Var2, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF1);
                        uu5Var3.i0(-1109073724);
                        Iterator it2 = eed.u.iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            jy1Var = a13.a;
                            if (!zHasNext) {
                                break;
                            }
                            eed eedVar = (eed) it2.next();
                            hc2 hc2Var = (hc2) uu5Var3.k(p6h.g);
                            e4a e4aVar2 = e4aVar;
                            boolean z2 = ((eed) e4aVar2.getValue()) == eedVar;
                            boolean zE = uu5Var3.e(eedVar.ordinal());
                            Object objT4 = uu5Var3.T();
                            if (zE || objT4 == jy1Var) {
                                objT4 = new d8c(eedVar, e4aVar2, (byte) 18);
                                uu5Var3.t0(objT4);
                            }
                            et5 et5Var2 = (et5) objT4;
                            cz2 cz2VarN = ul8.N(-111082800, new om5(eedVar, (byte) 26), uu5Var3);
                            jhd jhdVarA = khd.a(50);
                            s1b s1bVar = lc5.a;
                            long j = hc2Var.d;
                            long j2 = hc2Var.e;
                            zk4 zk4Var2 = sl8.a;
                            pr9 pr9Var3 = pr9Var2;
                            List list4 = list3;
                            ra2.e(z2, et5Var2, cz2VarN, null, false, null, jhdVarA, lc5.b(qf2.g(wl2.c(0.5f, ((pl8) uu5Var3.k(zk4Var2)).a.r), uu5Var3), ((pl8) uu5Var3.k(zk4Var2)).a.q, 0L, 0L, j, j2, uu5Var3, 3452), null, lc5.a(true, ((eed) e4aVar2.getValue()) == eedVar, qf2.f(false, uu5Var3), 0L, uu5Var3, 240), null, null, uu5Var3, 384, 14968);
                            gedVar = this;
                            pr9Var2 = pr9Var3;
                            list3 = list4;
                        }
                        List list5 = list3;
                        pr9 pr9Var4 = pr9Var2;
                        uu5Var3.r(false);
                        uu5Var3.r(true);
                        if (list5.isEmpty()) {
                            uu5Var3.i0(1202162640);
                            String strD1 = ual.d0(R.string.stats_rewatches_empty, uu5Var3);
                            zk4 zk4Var3 = sl8.a;
                            jy1Var2 = jy1Var;
                            r4h.b(strD1, leg.F0(pr9Var4, 16.0f), ((pl8) uu5Var3.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var3)).b.k, uu5Var3, 48, 0, 131064);
                            uu5Var3 = uu5Var3;
                            uu5Var3.r(false);
                        } else {
                            jy1Var2 = jy1Var;
                            uu5Var3.i0(1202432030);
                            uu5Var3.r(false);
                        }
                        sr9 sr9VarF = ttf.f(pr9Var4, 1.0f);
                        s1b s1bVarM = leg.M(16.0f, 0.0f, 16.0f, 16.0f, 2);
                        boolean zI = uu5Var3.i(list5);
                        t8g t8gVar2 = t8gVar;
                        boolean zG3 = zI | uu5Var3.g(t8gVar2);
                        gt5 gt5Var = gt5VarS;
                        boolean zG4 = zG3 | uu5Var3.g(gt5Var);
                        et5 et5Var3 = et5Var;
                        boolean zG5 = zG4 | uu5Var3.g(et5Var3);
                        l8g l8gVar2 = l8gVar;
                        boolean zG6 = zG5 | uu5Var3.g(l8gVar2);
                        a6a a6aVar2 = a6aVar;
                        boolean zI2 = zG6 | uu5Var3.i(a6aVar2);
                        Object objT5 = uu5Var3.T();
                        if (zI2 || objT5 == jy1Var2) {
                            t9 t9Var = new t9((Object) list5, (Object) t8gVar2, (Object) gt5Var, (Object) et5Var3, (Object) l8gVar2, (Object) a6aVar2, (byte) 16);
                            uu5Var3.t0(t9Var);
                            objT5 = t9Var;
                        }
                        gk7.b(sr9VarF, null, s1bVarM, null, null, null, false, null, null, (gt5) objT5, uu5Var3, 390, 0, 1018);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) v2Var, (Object) l8gVar, (Object) et5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object J0(fji fjiVar, un unVar, nq6 nq6Var, eb1 eb1Var, ut7 ut7Var, la3 la3Var) {
        lfc lfcVar;
        fji fjiVar2;
        eb1 eb1Var2;
        ut7 ut7Var2;
        bed bedVar;
        if (la3Var instanceof lfc) {
            lfcVar = (lfc) la3Var;
            int i = lfcVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                lfcVar.A = i - Integer.MIN_VALUE;
            } else {
                lfcVar = new lfc(la3Var);
            }
        } else {
            lfcVar = new lfc(la3Var);
        }
        Object objJ = lfcVar.z;
        int i2 = lfcVar.A;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objJ);
            lfcVar.v = fjiVar;
            lfcVar.w = nq6Var;
            lfcVar.x = eb1Var;
            lfcVar.y = ut7Var;
            lfcVar.A = 1;
            objJ = unVar.j(lfcVar);
            if (objJ != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            ut7Var = lfcVar.y;
            eb1Var = lfcVar.x;
            nq6Var = lfcVar.w;
            fjiVar = lfcVar.v;
            d26.N(objJ);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objJ);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ut7Var2 = lfcVar.y;
            eb1Var2 = lfcVar.x;
            fjiVar2 = lfcVar.v;
            d26.N(objJ);
        }
        bedVar = (bed) objJ;
        if (e77.i(bedVar, aed.a)) {
            ut7Var2.b();
            return woiVar;
        }
        if (e77.i(bedVar, zdd.a) && !(bedVar instanceof ydd)) {
            qp3.c();
            return null;
        }
        lfcVar.v = null;
        lfcVar.w = null;
        lfcVar.x = null;
        lfcVar.y = null;
        lfcVar.A = 3;
        if (eb1Var2.p(fjiVar2, lfcVar) != obj) {
            return obj;
        }
        return woiVar;
        if (((Boolean) objJ).booleanValue()) {
            vc7 vc7Var = ef8.b;
            return woiVar;
        }
        lfcVar.v = fjiVar;
        lfcVar.w = null;
        lfcVar.x = eb1Var;
        lfcVar.y = ut7Var;
        lfcVar.A = 2;
        objJ = nq6Var.p(fjiVar, lfcVar);
        if (objJ != obj) {
            fjiVar2 = fjiVar;
            eb1Var2 = eb1Var;
            ut7Var2 = ut7Var;
            bedVar = (bed) objJ;
            if (e77.i(bedVar, aed.a)) {
                ut7Var2.b();
                return woiVar;
            }
            if (e77.i(bedVar, zdd.a)) {
            }
            lfcVar.v = null;
            lfcVar.w = null;
            lfcVar.x = null;
            lfcVar.y = null;
            lfcVar.A = 3;
            if (eb1Var2.p(fjiVar2, lfcVar) != obj) {
                return woiVar;
            }
        }
        return obj;
    }

    public static final void K(List list, qhb qhbVar, gt5 gt5Var, ea6 ea6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(1347134876);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(qhbVar == null ? -1 : qhbVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(ea6Var) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            String strD0 = ual.d0(R.string.calendar_filters, uu5Var);
            String strD1 = ual.d0(q0(qhbVar), uu5Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            zk4 zk4Var = m26.b;
            uu5Var.i0(1764979481);
            Boolean bool = (Boolean) uu5Var.k(n86.a);
            bool.getClass();
            ea6 ea6Var2 = bool.booleanValue() ? ea6Var : null;
            uu5Var.r(false);
            ick.c(zk4Var.a(ea6Var2), ul8.N(-551912170, new pm5((Object) qhbVar, (Object) strD0, (Object) strD1, (Object) e4aVar, (byte) 17), uu5Var), uu5Var, 56);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new my9(e4aVar, (byte) 24);
                uu5Var.t0(objT2);
            }
            sr9Var2 = pr9Var;
            cz1.e(zBooleanValue, (et5) objT2, null, 0L, ul8.N(-1957289375, new vh((Object) list, (Object) qhbVar, (Object) gt5Var, e4aVar, (byte) 28), uu5Var), uu5Var, 24624);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((Object) list, (Object) qhbVar, (Object) gt5Var, (Object) ea6Var, (Object) sr9Var2, i, (byte) 26);
        }
    }

    public static final void K0(qnc qncVar, snc sncVar, String str) {
        qncVar.getClass();
        sncVar.getClass();
        Integer num = sncVar.u;
        ja3 ja3Var = null;
        if (sncVar.G()) {
            String strF = sncVar.f();
            if (num != null) {
                i53.A(e9e.r(qncVar), null, null, new ps3((Object) qncVar, (Object) strF, num.intValue(), (Object) str, (ja3) null, (byte) 7), 3);
                return;
            }
            return;
        }
        if (!sncVar.C()) {
            i53.A(e9e.r(qncVar), null, null, new sec(sncVar, qncVar, str, ja3Var, (byte) 2), 3);
            return;
        }
        String strF2 = sncVar.f();
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = sncVar.v;
            if (num2 != null) {
                i53.A(e9e.r(qncVar), null, null, new nnc(qncVar, strF2, iIntValue, num2.intValue(), str, null), 3);
            }
        }
    }

    public static final void L(vx5 vx5Var, int i, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        int i5;
        uu5Var.k0(-1208072102);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (uu5Var.g(vx5Var) ? 4 : 2) | i2;
        }
        int i7 = i4 | 48;
        int i8 = i3 & 4;
        if (i8 != 0) {
            i5 = i4 | 432;
        } else {
            i5 = (uu5Var.e(i) ? 256 : 128) | i7;
        }
        if ((i5 & 1171) == 1170 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            if (i6 != 0) {
                vx5Var = tx5.a;
            }
            if (i8 != 0) {
                i = 0;
            }
            uu5Var.j0(1849434622);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = thd.z;
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-683746039);
            uu5Var.j0(-548224868);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(new adb((byte) 22), uu5Var, vx5Var);
            tl8.P(new adb((byte) 23), uu5Var, new sm(i));
            tl8.P(new adb((byte) 24), uu5Var, new qm(0));
            cz2Var.g(zhd.a, uu5Var, 54);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        vx5 vx5Var2 = vx5Var;
        int i9 = i;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kx(vx5Var2, i9, cz2Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object L0(yqd yqdVar, float f, la3 la3Var) {
        ypd ypdVar;
        l1d l1dVar;
        if (la3Var instanceof ypd) {
            ypdVar = (ypd) la3Var;
            int i = ypdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ypdVar.x = i - Integer.MIN_VALUE;
            } else {
                ypdVar = new ypd(la3Var);
            }
        } else {
            ypdVar = new ypd(la3Var);
        }
        Object obj = ypdVar.w;
        int i2 = ypdVar.x;
        if (i2 == 0) {
            d26.N(obj);
            l1d l1dVar2 = new l1d();
            ut5 zpdVar = new zpd(l1dVar2, f, null);
            ypdVar.v = l1dVar2;
            ypdVar.x = 1;
            Object objB = yqdVar.b(k4a.q, zpdVar, ypdVar);
            Object obj2 = jc3.q;
            if (objB == obj2) {
                return obj2;
            }
            l1dVar = l1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1dVar = ypdVar.v;
            d26.N(obj);
        }
        return new Float(l1dVar.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final void M(String str, zs6 zs6Var, boolean z, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, ck5 ck5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        int i2;
        ?? r3;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1431810219);
        int i3 = (uu5Var2.g(str) ? 4 : 2) | i | (uu5Var2.e(zs6Var == null ? -1 : zs6Var.ordinal()) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var2.i(et5Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var2.g(ck5Var) ? 8388608 : 4194304;
        }
        if (uu5Var2.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                int length = str.length();
                objT = tl8.B(new c4h(4, ual.c(length, length), str));
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z2 = (i3 & 14) == 4;
            Object objT2 = uu5Var2.T();
            ja3 ja3Var = null;
            if (z2 || objT2 == jy1Var) {
                objT2 = new oc5(str, e4aVar, ja3Var, (byte) 2);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, str);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.r;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.q;
            long j3 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            e1g e1gVar = (e1g) uu5Var2.k(x13.m);
            boolean zG = ((i3 & 29360128) == 8388608) | uu5Var2.g(e1gVar);
            Object objT3 = uu5Var2.T();
            if (zG || objT3 == jy1Var) {
                objT3 = new g21(ck5Var, e1gVar, (byte) 1);
                uu5Var2.t0(objT3);
            }
            et5 et5Var4 = (et5) objT3;
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(sr9Var, 48.0f)), m26.i(j, uu5Var2), qt.e);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tb2.h(uu5Var2);
            }
            sr9 sr9VarF0 = leg.F0(ayc.p(sr9VarW, (c3a) objT4, null, false, null, null, et5Var4, 28), 4.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            boolean z4 = ((c4h) e4aVar.getValue()).a.t.length() == 0 && !z;
            pr9 pr9Var2 = pr9.q;
            boolean z5 = z4;
            if (z4) {
                uu5Var2.i0(1538916906);
                sr9 sr9VarP = ttf.p(pr9Var2, 48.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                i2 = i3;
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarP);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                r3 = 1;
                rs6.a(q7b.Q(), null, null, j3, uu5Var2, 48, 4);
                uu5Var2.r(true);
                uu5Var2.r(false);
                pr9Var = pr9Var2;
            } else {
                i2 = i3;
                r3 = 1;
                uu5Var2.i0(1539157001);
                pr9Var = pr9Var2;
                ick.g(et5Var, ttf.p(pr9Var2, 48.0f), false, null, null, null, ul8.N(63266287, new e11(j2, (byte) 8), uu5Var2), uu5Var, ((i2 >> 12) & 14) | 1572864, 60);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            c4h c4hVar = (c4h) r23.getValue();
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarD = d77.d(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, r3), ck5Var);
            int i4 = i2 & 3670016;
            ?? r13 = i4 == 1048576 ? r3 : 0;
            Object objT5 = uu5Var2.T();
            byte b2 = 12;
            if (r13 != 0 || objT5 == jy1Var) {
                objT5 = new uw(et5Var3, b2);
                uu5Var2.t0(objT5);
            }
            sr9 sr9VarK = ihk.k(sr9VarD, (gt5) objT5);
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.j, j2, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            h1g h1gVar = new h1g(j2);
            byte b3 = 3;
            xd7 xd7Var = new xd7(0, r3, 3, 115);
            ?? r8 = i4 == 1048576 ? r3 : 0;
            Object objT6 = uu5Var2.T();
            if (r8 != 0 || objT6 == r28) {
                objT6 = new i4c(et5Var3, b3);
                uu5Var2.t0(objT6);
            }
            gt5 gt5Var3 = (gt5) objT6;
            ?? r9 = i4 == 1048576 ? r3 : 0;
            Object objT7 = uu5Var2.T();
            if (r9 != 0 || objT7 == r28) {
                objT7 = new i4c(et5Var3, (byte) 4);
                uu5Var2.t0(objT7);
            }
            gt5 gt5Var4 = (gt5) objT7;
            ?? r10 = i4 == 1048576 ? r3 : 0;
            Object objT8 = uu5Var2.T();
            if (r10 != 0 || objT8 == r28) {
                objT8 = new i4c(et5Var3, (byte) 5);
                uu5Var2.t0(objT8);
            }
            gt5 gt5Var5 = (gt5) objT8;
            ?? r11 = i4 == 1048576 ? r3 : 0;
            Object objT9 = uu5Var2.T();
            if (r11 != 0 || objT9 == r28) {
                objT9 = new i4c(et5Var3, (byte) 6);
                uu5Var2.t0(objT9);
            }
            vd7 vd7Var = new vd7(gt5Var3, gt5Var4, gt5Var5, (gt5) objT9, 12);
            ?? r12 = (i2 & 7168) == 2048 ? r3 : 0;
            Object objT10 = uu5Var2.T();
            if (r12 != 0 || objT10 == r28) {
                gt5Var2 = gt5Var;
                objT10 = new fp2(gt5Var2, r23, (byte) 12);
                uu5Var2.t0(objT10);
            } else {
                gt5Var2 = gt5Var;
            }
            uu5 uu5Var3 = uu5Var2;
            dbg.h(c4hVar, (gt5) objT10, sr9VarK, false, t5hVarA, xd7Var, vd7Var, true, 0, 0, null, null, null, h1gVar, ul8.N(32244628, new v77(zs6Var, j3, (e4a) r23), uu5Var2), uu5Var3, 102236160, 196608, 15896);
            ul8.e(((c4h) r23.getValue()).a.t.length() > 0, null, qr4.f(null, 0.0f, 3), qr4.g(null, 0.0f, 3), null, ul8.N(-1470570855, new v31(et5Var2, j3, (byte) 1), uu5Var3), uu5Var3, 1600518, 18);
            uu5Var2 = uu5Var3;
            if (z5) {
                uu5Var2.i0(1542713073);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1542204704);
                boolean zG2 = uu5Var2.g(et5Var4) | (i4 == 1048576);
                Object objT11 = uu5Var2.T();
                if (zG2 || objT11 == r28) {
                    objT11 = new etd((Object) et5Var4, (Object) et5Var3, (Object) e4aVar, (byte) 0);
                    uu5Var2.t0(objT11);
                }
                ick.g((et5) objT11, ttf.p(pr9Var, 48.0f), false, null, null, null, ul8.N(548034177, new e11(j2, (byte) 7), uu5Var2), uu5Var, 1572864, 60);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new df6(str, zs6Var, z, gt5Var2, et5Var, et5Var2, et5Var3, ck5Var, sr9Var, i);
        }
    }

    public static ph5 M0(qnc qncVar, snc sncVar) {
        ja3 ja3Var;
        c83 c83VarL;
        int iIntValue;
        rg5 ba0Var;
        byte b2 = 7;
        ba0 ba0Var2 = new ba0(Boolean.valueOf(sncVar.k0), b2);
        qncVar.getClass();
        kfa kfaVar = qncVar.m;
        lxc lxcVar = qncVar.f;
        w6j w6jVar = qncVar.g;
        sncVar.getClass();
        Integer num = sncVar.v;
        String strF = sncVar.f();
        Integer num2 = sncVar.u;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        int iIntValue3 = num != null ? num.intValue() : 0;
        aea aeaVar = kfaVar.b;
        if (sncVar.G()) {
            String strF2 = sncVar.f();
            iIntValue = num2 != null ? num2.intValue() : 0;
            strF2.getClass();
            vh9 vh9Var = wh9.Companion;
            aeaVar.getClass();
            xda xdaVar = new xda(aeaVar, strF2, iIntValue, null, (byte) 2);
            ja3Var = null;
            c83VarL = jn4.D(aeaVar.a, new String[]{"notes"}, xdaVar);
        } else {
            ja3Var = null;
            if (sncVar.C()) {
                String strF3 = sncVar.f();
                int iIntValue4 = num2 != null ? num2.intValue() : 0;
                iIntValue = num != null ? num.intValue() : 0;
                strF3.getClass();
                vh9 vh9Var2 = wh9.Companion;
                aeaVar.getClass();
                c83VarL = jn4.D(aeaVar.a, new String[]{"notes"}, new wda(aeaVar, strF3, iIntValue4, iIntValue, null, (byte) 1));
            } else {
                wh9 wh9Var = sncVar.b;
                String str = sncVar.a;
                wh9Var.getClass();
                str.getClass();
                wh9 wh9Var2 = wh9.t;
                c83VarL = wh9Var == wh9Var2 ? kfaVar.b.l(wh9Var2, str) : kfaVar.v(str);
            }
        }
        p28 p28Var = new p28(c83VarL, (byte) 8);
        if (sncVar.G()) {
            strF.getClass();
            ba0Var = qncVar.k.b.n(de6.u, wh9.v, strF, iIntValue2);
        } else {
            ba0Var = new ba0(Boolean.FALSE, b2);
        }
        ph5 ph5VarP = bv3.p(p28Var, ba0Var2, ba0Var, new pmc(sncVar, ja3Var));
        if (!sncVar.G()) {
            ja3 ja3Var2 = ja3Var;
            int i = iIntValue2;
            strF.getClass();
            f42 f42VarV = w6jVar.v(i, strF);
            f42 f42VarW = w6jVar.w(i, strF);
            f42 f42VarU = lxcVar.u(i, strF);
            int i2 = iIntValue3;
            return bv3.n(ph5VarP, f42VarV, f42VarW, f42VarU, di5.b(new ba0(w6jVar.a, b2), new nwc(null, w6jVar, strF, i, i2, (byte) 1)), new omc(i2, ja3Var2));
        }
        strF.getClass();
        ja3 ja3Var3 = ja3Var;
        int i3 = iIntValue2;
        rg5 rg5VarA0 = leg.a0(di5.b(v8h.a(), new c5j((byte) 3, iIntValue2, ja3Var3, w6jVar, strF)));
        c83 c83VarY = w6jVar.y(i3, strF);
        f42 f42VarB = di5.b(new ba0(lxcVar.a, b2), new iwc((byte) 1, i3, ja3Var3, lxcVar, strF));
        wu4 wu4Var = w6jVar.e;
        wu4Var.getClass();
        return bv3.n(ph5VarP, rg5VarA0, c83VarY, f42VarB, jn4.D(wu4Var.a, new String[]{"episodes"}, new c7(strF, i3, ja3Var3, (byte) 19)), new nmc(ja3Var3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v78 */
    /* JADX WARN: Type inference failed for: r6v79, types: [int] */
    /* JADX WARN: Type inference failed for: r6v96 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v1 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void N(defpackage.dwg r69, defpackage.ut5 r70, defpackage.ut5 r71, defpackage.gt5 r72, defpackage.ut5 r73, final defpackage.gt5 r74, defpackage.ooe r75, defpackage.et5 r76, defpackage.uu5 r77, int r78) {
        /*
            Method dump skipped, instruction units count: 2687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbb.N(dwg, ut5, ut5, gt5, ut5, gt5, ooe, et5, uu5, int):void");
    }

    public static final void N0(qnc qncVar, snc sncVar, boolean z) {
        qncVar.getClass();
        sncVar.getClass();
        String str = sncVar.c;
        String str2 = sncVar.d;
        String str3 = sncVar.a;
        ja3 ja3Var = null;
        if (!z) {
            if (sncVar.F()) {
                str3.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str3, ja3Var, (byte) 0), 3);
                return;
            } else {
                str3.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str3, ja3Var, (byte) 5), 3);
                return;
            }
        }
        if (sncVar.F()) {
            if (str2 == null) {
                str2 = str;
            }
            Integer num = sncVar.e;
            Integer num2 = sncVar.q;
            String str4 = sncVar.r;
            Integer num3 = sncVar.g;
            Double d2 = sncVar.f;
            String str5 = sncVar.I;
            str3.getClass();
            str2.getClass();
            i53.A(e9e.r(qncVar), null, null, new vmc(qncVar, str3, str2, num, num2, str4, num3, d2, str5, null, (byte) 0), 3);
            return;
        }
        if (str2 == null) {
            str2 = str;
        }
        Integer num4 = sncVar.e;
        String str6 = sncVar.I;
        Integer num5 = sncVar.n;
        Integer num6 = sncVar.q;
        String str7 = sncVar.r;
        Integer num7 = sncVar.g;
        Double d3 = sncVar.f;
        str3.getClass();
        str2.getClass();
        i53.A(e9e.r(qncVar), null, null, new zmc(qncVar, str3, str2, num4, str6, num5, num6, str7, num7, d3, null, (byte) 0), 3);
    }

    public static final void O(final jtd jtdVar, final itd itdVar, final do7 do7Var, final float f, final float f2, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final gt5 gt5Var8, final et5 et5Var, final gt5 gt5Var9, final gt5 gt5Var10, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, uu5 uu5Var, final int i) {
        ut5 ut5Var;
        f0d f0dVar;
        int i2;
        gt5 gt5Var11;
        gt5 gt5Var12;
        boolean z;
        String strL;
        String strL2;
        uu5 uu5Var2 = uu5Var;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(990694237);
        int i3 = i | (uu5Var2.g(jtdVar) ? 4 : 2) | (uu5Var2.e(itdVar.ordinal()) ? 32 : 16) | (uu5Var2.g(do7Var) ? 256 : 128) | (uu5Var2.d(f) ? 2048 : 1024) | (uu5Var2.d(f2) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536) | (uu5Var2.i(gt5Var2) ? 1048576 : 524288) | (uu5Var2.i(gt5Var4) ? 67108864 : 33554432);
        int i4 = 384 | (uu5Var2.i(gt5Var6) ? 4 : 2) | (uu5Var2.i(gt5Var7) ? 32 : 16) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(gt5Var9) ? 16384 : 8192) | (uu5Var2.i(gt5Var10) ? 131072 : 65536) | (uu5Var2.i(et5Var2) ? 1048576 : 524288) | (uu5Var2.i(et5Var3) ? 8388608 : 4194304) | (uu5Var2.i(et5Var4) ? 67108864 : 33554432);
        if (uu5Var2.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (38347923 & i4) == 38347922) ? false : true)) {
            if (itdVar == itd.t) {
                uu5Var2.i0(-1242344953);
                int i5 = i3 >> 3;
                int i6 = (i3 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i4 << 9) & 57344) | 196608;
                int i7 = i4 << 6;
                m(jtdVar, do7Var, f, f2, gt5Var7, gt5Var8, gt5Var9, gt5Var10, et5Var2, uu5Var2, i6 | (i7 & 3670016) | (29360128 & i7) | (i7 & 234881024));
                uu5Var2.r(false);
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(jtdVar, itdVar, do7Var, f, f2, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, et5Var, gt5Var9, gt5Var10, et5Var2, et5Var3, et5Var4, i, b2) { // from class: btd
                    public final /* synthetic */ gt5 A;
                    public final /* synthetic */ gt5 B;
                    public final /* synthetic */ gt5 C;
                    public final /* synthetic */ gt5 D;
                    public final /* synthetic */ gt5 E;
                    public final /* synthetic */ gt5 F;
                    public final /* synthetic */ et5 G;
                    public final /* synthetic */ gt5 H;
                    public final /* synthetic */ gt5 I;
                    public final /* synthetic */ et5 J;
                    public final /* synthetic */ et5 K;
                    public final /* synthetic */ et5 L;
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ jtd t;
                    public final /* synthetic */ itd u;
                    public final /* synthetic */ do7 v;
                    public final /* synthetic */ float w;
                    public final /* synthetic */ float x;
                    public final /* synthetic */ gt5 y;
                    public final /* synthetic */ gt5 z;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(817889281);
                                vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(817889281);
                                vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(817889281);
                                vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK3);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVar = f0dVarW;
            } else {
                uu5Var2.i0(-1241854843);
                uu5Var2.r(false);
                if (itdVar == itd.A) {
                    uu5Var2.i0(-1241810823);
                    a0(jtdVar, f, gt5Var, et5Var3, uu5Var2, (i3 & 14) | ((i3 >> 6) & 112) | ((i3 >> 9) & 896) | ((i4 >> 12) & 7168));
                    uu5Var2.r(false);
                    f0d f0dVarW2 = uu5Var2.w();
                    if (f0dVarW2 == null) {
                        return;
                    }
                    final byte b3 = 1;
                    ut5Var = new ut5(jtdVar, itdVar, do7Var, f, f2, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, et5Var, gt5Var9, gt5Var10, et5Var2, et5Var3, et5Var4, i, b3) { // from class: btd
                        public final /* synthetic */ gt5 A;
                        public final /* synthetic */ gt5 B;
                        public final /* synthetic */ gt5 C;
                        public final /* synthetic */ gt5 D;
                        public final /* synthetic */ gt5 E;
                        public final /* synthetic */ gt5 F;
                        public final /* synthetic */ et5 G;
                        public final /* synthetic */ gt5 H;
                        public final /* synthetic */ gt5 I;
                        public final /* synthetic */ et5 J;
                        public final /* synthetic */ et5 K;
                        public final /* synthetic */ et5 L;
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ jtd t;
                        public final /* synthetic */ itd u;
                        public final /* synthetic */ do7 v;
                        public final /* synthetic */ float w;
                        public final /* synthetic */ float x;
                        public final /* synthetic */ gt5 y;
                        public final /* synthetic */ gt5 z;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(817889281);
                                    vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(817889281);
                                    vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(817889281);
                                    vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    f0dVar = f0dVarW2;
                } else {
                    uu5Var2.i0(-1241614779);
                    uu5Var2.r(false);
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    boolean z2 = jtdVar.f;
                    boolean z3 = jtdVar.f;
                    yd9 yd9Var = jtdVar.h;
                    k0 k0Var = jtdVar.l;
                    v2 v2Var = jtdVar.k;
                    String str = jtdVar.a;
                    boolean z4 = jtdVar.p;
                    yn1 yn1Var = yn1.a;
                    if (!z2 || jtdVar.c()) {
                        if (!z4 || jtdVar.c() || yd9Var == null || z3) {
                            if (!z4 || jtdVar.c() || z3 || xcg.X0(str) || yd9Var != null) {
                                jy1 jy1Var = a13.a;
                                if ((!z4 && !v2Var.isEmpty()) || (!z4 && xcg.X0(str) && !k0Var.isEmpty())) {
                                    uu5Var2.i0(-1256168622);
                                    List listY1 = (z4 || v2Var.isEmpty()) ? mp4.q : ql2.y1(v2Var);
                                    if (z4 || !xcg.X0(str) || k0Var.isEmpty()) {
                                        k0Var = dvf.t;
                                    }
                                    if (gt5Var3 == null) {
                                        uu5Var2.i0(-1255574755);
                                        Object objT = uu5Var2.T();
                                        if (objT == jy1Var) {
                                            objT = new pid((byte) 25);
                                            uu5Var2.t0(objT);
                                        }
                                        uu5Var2.r(false);
                                        gt5Var12 = (gt5) objT;
                                    } else {
                                        uu5Var2.i0(513686297);
                                        uu5Var2.r(false);
                                        gt5Var12 = gt5Var3;
                                    }
                                    int i8 = i4 >> 3;
                                    U(listY1, k0Var, f, gt5Var9, gt5Var10, et5Var2, gt5Var2, gt5Var12, uu5Var2, ((i3 >> 3) & 896) | (i8 & 7168) | (i8 & 57344) | (i8 & 458752) | (i3 & 3670016));
                                    uu5Var2.r(false);
                                } else if (!z4 && xcg.X0(str) && v2Var.isEmpty() && k0Var.isEmpty()) {
                                    uu5Var2.i0(-1255474842);
                                    String strD0 = ual.d0(R.string.search_initial_state, uu5Var2);
                                    zk4 zk4Var = sl8.a;
                                    r4h.b(strD0, f0(0, 1, uu5Var2, yn1Var.a(pr9Var, rg1Var)), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 131064);
                                    uu5Var2 = uu5Var;
                                    uu5Var2.r(false);
                                } else if (jtdVar.c()) {
                                    uu5Var2.i0(-1255080429);
                                    qh9 qh9Var = jtdVar.e;
                                    v2 v2Var2 = jtdVar.b;
                                    v2 v2Var3 = jtdVar.c;
                                    v2 v2Var4 = jtdVar.d;
                                    boolean z5 = jtdVar.g;
                                    boolean zB = jtdVar.b();
                                    if (gt5Var3 == null) {
                                        uu5Var2.i0(-1254673027);
                                        Object objT2 = uu5Var2.T();
                                        if (objT2 == jy1Var) {
                                            objT2 = new pid((byte) 26);
                                            uu5Var2.t0(objT2);
                                        }
                                        uu5Var2.r(false);
                                        gt5Var11 = (gt5) objT2;
                                        i2 = 6;
                                    } else {
                                        uu5Var2.i0(513715385);
                                        uu5Var2.r(false);
                                        i2 = 6;
                                        gt5Var11 = gt5Var3;
                                    }
                                    dbb.n(qh9Var, v2Var2, v2Var3, v2Var4, z5, zB, gt5Var2, gt5Var11, gt5Var4, gt5Var5, gt5Var6, et5Var, null, leg.M(0.0f, f + 8.0f + 0.0f, 0.0f, f2, 5), do7Var, jtdVar.m, uu5Var2, i3 & 2117599232, (i4 & 14) | ((i4 >> i2) & 112) | ((i3 << 6) & 57344));
                                    uu5Var2 = uu5Var2;
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2.i0(-1254214785);
                                    uu5Var2.r(false);
                                }
                            } else {
                                uu5Var2.i0(-1256748012);
                                if (jtdVar.s != null) {
                                    uu5Var2.i0(-1256701543);
                                    strL = ual.e0(R.string.search_no_id_match, new Object[]{ual.d0(R.string.search_mode_imdb, uu5Var2)}, uu5Var2);
                                    uu5Var2.r(false);
                                } else {
                                    strL = cg5.l(uu5Var2, -1256564058, R.string.no_results_found, uu5Var2, false);
                                }
                                zk4 zk4Var2 = sl8.a;
                                r4h.b(strL, f0(0, 1, uu5Var2, yn1Var.a(pr9Var, rg1Var)), ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.j, uu5Var, 0, 0, 131064);
                                uu5Var2 = uu5Var;
                                uu5Var2.r(false);
                            }
                            z = true;
                        } else {
                            uu5Var2.i0(-1257379048);
                            yd9 yd9Var2 = jtdVar.h;
                            boolean z6 = (yd9Var2 instanceof td9) && et5Var4 != null;
                            if (z6) {
                                strL2 = cg5.l(uu5Var2, 513640207, R.string.search_your_library, uu5Var2, false);
                            } else {
                                uu5Var2.i0(-1256974406);
                                uu5Var2.r(false);
                                strL2 = null;
                            }
                            dr4.c(yd9Var2, et5Var3, f0(6, 1, uu5Var2, pr9Var), et5Var4, z6, strL2, q7b.Q(), uu5Var2, ((i4 >> 18) & 112) | ((i4 >> 15) & 7168), 16);
                            uu5Var2 = uu5Var2;
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(z);
                    } else {
                        uu5Var2.i0(-1257651290);
                        r4c.a(f0(48, 0, uu5Var2, yn1Var.a(pr9Var, rg1Var)), ((pl8) uu5Var2.k(sl8.a)).a.a, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 60);
                        uu5Var2.r(false);
                    }
                    z = true;
                    uu5Var2.r(z);
                }
            }
            f0dVar.d = ut5Var;
        }
        uu5Var2.b0();
        f0d f0dVarW3 = uu5Var2.w();
        if (f0dVarW3 != null) {
            final byte b4 = 2;
            ut5Var = new ut5(jtdVar, itdVar, do7Var, f, f2, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, et5Var, gt5Var9, gt5Var10, et5Var2, et5Var3, et5Var4, i, b4) { // from class: btd
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ gt5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ gt5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ et5 L;
                public final /* synthetic */ byte q;
                public final /* synthetic */ jtd t;
                public final /* synthetic */ itd u;
                public final /* synthetic */ do7 v;
                public final /* synthetic */ float w;
                public final /* synthetic */ float x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ gt5 z;

                {
                    this.q = b4;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = this.q;
                    woi woiVar = woi.a;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(817889281);
                            vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(817889281);
                            vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(817889281);
                            vbb.O(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (uu5) obj, iK3);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVar = f0dVarW3;
            f0dVar.d = ut5Var;
        }
    }

    public static final void O0(qnc qncVar, snc sncVar, boolean z) {
        qncVar.getClass();
        sncVar.getClass();
        String str = sncVar.d;
        String str2 = sncVar.a;
        String str3 = sncVar.c;
        ja3 ja3Var = null;
        if (sncVar.G()) {
            String strF = sncVar.f();
            Integer num = sncVar.u;
            int iIntValue = num != null ? num.intValue() : 0;
            if (!z) {
                strF.getClass();
                i53.A(e9e.r(qncVar), null, null, new mnc(qncVar, strF, iIntValue, ja3Var, (byte) 1), 3);
                return;
            }
            String str4 = sncVar.y;
            if (str4 != null) {
                str3 = str4;
            }
            Integer num2 = sncVar.e;
            Integer num3 = sncVar.x;
            String str5 = sncVar.r;
            String str6 = str2.length() > 0 ? str2 : null;
            Integer num4 = sncVar.q;
            strF.getClass();
            str3.getClass();
            i53.A(e9e.r(qncVar), null, null, new enc(qncVar, strF, iIntValue, str3, num2, num3, str5, str6, num4, null), 3);
            return;
        }
        if (!z) {
            if (sncVar.F()) {
                str2.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str2, ja3Var, (byte) 9), 3);
                return;
            } else {
                str2.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str2, ja3Var, (byte) 10), 3);
                return;
            }
        }
        if (sncVar.F()) {
            if (str != null) {
                str3 = str;
            }
            Integer num5 = sncVar.e;
            Integer num6 = sncVar.q;
            String str7 = sncVar.r;
            Double d2 = sncVar.f;
            str2.getClass();
            str3.getClass();
            i53.A(e9e.r(qncVar), null, null, new dnc(qncVar, str2, str3, num5, num6, str7, d2, null, (byte) 0), 3);
            return;
        }
        if (str != null) {
            str3 = str;
        }
        Integer num7 = sncVar.e;
        Integer num8 = sncVar.q;
        String str8 = sncVar.r;
        Double d3 = sncVar.f;
        str2.getClass();
        str3.getClass();
        i53.A(e9e.r(qncVar), null, null, new dnc(qncVar, str2, str3, num7, num8, str8, d3, null, (byte) 1), 3);
    }

    public static final void P(sr9 sr9Var, float f, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5Var.k0(-731607725);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.d(f) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                f = 4.0f;
            }
            fk2.s(f, sr9Var, uu5Var, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        float f2 = f;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t65(sr9Var, f2, i, i2, (byte) 1);
        }
    }

    public static final void P0(qnc qncVar, snc sncVar, boolean z) {
        qncVar.getClass();
        sncVar.getClass();
        String str = sncVar.c;
        String str2 = sncVar.d;
        String str3 = sncVar.a;
        ja3 ja3Var = null;
        if (!z) {
            if (sncVar.F()) {
                str3.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str3, ja3Var, (byte) 1), 3);
                return;
            } else {
                str3.getClass();
                i53.A(e9e.r(qncVar), null, null, new lnc(qncVar, str3, ja3Var, (byte) 6), 3);
                return;
            }
        }
        if (sncVar.F()) {
            if (str2 == null) {
                str2 = str;
            }
            Integer num = sncVar.e;
            Integer num2 = sncVar.q;
            String str4 = sncVar.r;
            Integer num3 = sncVar.g;
            Double d2 = sncVar.f;
            String str5 = sncVar.I;
            str3.getClass();
            str2.getClass();
            i53.A(e9e.r(qncVar), null, null, new vmc(qncVar, str3, str2, num, num2, str4, num3, d2, str5, null, (byte) 1), 3);
            return;
        }
        if (str2 == null) {
            str2 = str;
        }
        Integer num4 = sncVar.e;
        String str6 = sncVar.I;
        Integer num5 = sncVar.n;
        Integer num6 = sncVar.q;
        String str7 = sncVar.r;
        Integer num7 = sncVar.g;
        Double d3 = sncVar.f;
        str3.getClass();
        str2.getClass();
        i53.A(e9e.r(qncVar), null, null, new zmc(qncVar, str3, str2, num4, str6, num5, num6, str7, num7, d3, null, (byte) 1), 3);
    }

    public static final void Q(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(47104031);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 0.0f, 4.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(ttf.h(ttf.t(sr9Var, 72.0f), 14.0f), khd.b(4.0f))));
            fk2.s(4.0f, ttf.h(new xj7(1.0f, true), 8.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.t(sr9Var, 32.0f), 14.0f), uu5Var, uu5Var, 0);
            ayc.k(uu5Var, ttf.p(sr9Var, 20.0f));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 24);
        }
    }

    public static final jw6 Q0(i1f i1fVar) {
        int iOrdinal = i1fVar.ordinal();
        if (iOrdinal == 0) {
            return aab.e0();
        }
        if (iOrdinal == 1) {
            return o7g.e0();
        }
        if (iOrdinal == 2) {
            return s6e.G();
        }
        if (iOrdinal == 3) {
            return dtk.n();
        }
        if (iOrdinal == 4) {
            return nsh.j();
        }
        qp3.c();
        return null;
    }

    public static final void R(final int i, final String str, final et5 et5Var, sr9 sr9Var, long j, uu5 uu5Var, final int i2, final int i3) {
        long j2;
        final sr9 sr9Var2;
        final long j3;
        int i4;
        sr9 sr9Var3;
        uu5Var.k0(-2121626458);
        int i5 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | 3072;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                j2 = j;
                int i6 = uu5Var.f(j2) ? 16384 : 8192;
                i5 |= i6;
            } else {
                j2 = j;
            }
            i5 |= i6;
        } else {
            j2 = j;
        }
        if (uu5Var.Y(i5 & 1, (i5 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                int i7 = i3 & 16;
                pr9 pr9Var = pr9.q;
                if (i7 != 0) {
                    j2 = ((pl8) uu5Var.k(sl8.a)).a.s;
                    i5 &= -57345;
                }
                i4 = i5;
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                if ((i3 & 16) != 0) {
                    i5 &= -57345;
                }
                i4 = i5;
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            gjg.c(et5Var, ttf.p(sr9Var3, 32.0f), false, khd.a, ((pl8) uu5Var.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, null, ul8.N(-793846799, new a9e(i, j2, str), uu5Var), uu5Var, (i4 >> 6) & 14, 996);
            sr9Var2 = sr9Var3;
            j3 = j2;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            j3 = j2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: vfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vbb.R(i, str, et5Var, sr9Var2, j3, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final String R0(i1f i1fVar, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = i1fVar.ordinal();
        if (iOrdinal == 0) {
            i = -1684564942;
            i2 = R.string.watching;
        } else if (iOrdinal == 1) {
            i = -1684562957;
            i2 = R.string.watchlist;
        } else if (iOrdinal == 2) {
            i = -1684561007;
            i2 = R.string.watched;
        } else if (iOrdinal == 3) {
            i = -1684559086;
            i2 = R.string.calendar;
        } else {
            if (iOrdinal != 4) {
                throw q8k.g(-1684566031, uu5Var, false);
            }
            i = -1684557167;
            i2 = R.string.dropped;
        }
        return cg5.l(uu5Var, i, i2, uu5Var, false);
    }

    public static final void S(teb tebVar, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-1362951117);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(tebVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        byte b2 = 15;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) uu5Var.k(st.b);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(8.0f, true, new ds());
            cz2 cz2VarN = ul8.N(913176472, new k08(tebVar, context, b2), uu5Var);
            int i4 = ((i3 >> 3) & 14) | 1573296;
            sr9Var2 = pr9.q;
            dq4.a(sr9Var2, ee0Var, ee0Var2, null, 0, 0, cz2VarN, uu5Var, i4, 56);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(tebVar, sr9Var2, i, b2);
        }
    }

    public static final boolean S0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        sncVar.getClass();
        return sncVar.F() || sncVar.C();
    }

    public static final void T(String str, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-250153662);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.v(pr9Var, 0.0f, 200.0f, 1));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarJ0 = leg.J0(ayc.q(v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e), false, null, null, et5Var, 15), 12.0f, 0.0f, 0.0f, 0.0f, 14);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            r4h.b(str, new xj7(1.0f, false), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i2 & 14, 24960, 110584);
            sr9 sr9VarQ = ayc.q(dtk.g(ttf.p(pr9Var, 36.0f), khd.a), false, null, null, et5Var2, 15);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarQ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            uu5Var2 = uu5Var;
            rs6.a(cz1.f0(), ual.d0(R.string.clear, uu5Var), ttf.p(pr9Var, 18.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var2, 0, 0);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new v08(str, et5Var, et5Var2, i, (byte) 1);
        }
    }

    public static final boolean T0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        oyc oycVar = qncVar.v;
        sncVar.getClass();
        if (sncVar.G()) {
            return ((rnc) oycVar.q.getValue()).Q;
        }
        if (sncVar.C()) {
            return ((rnc) oycVar.q.getValue()).R;
        }
        return false;
    }

    public static final void U(List list, mx6 mx6Var, float f, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, gt5 gt5Var3, gt5 gt5Var4, uu5 uu5Var, int i) {
        List list2;
        gt5 gt5Var5;
        pr9 pr9Var;
        gt5 gt5Var6 = gt5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(772789689);
        int i2 = (uu5Var2.g(list) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(mx6Var) ? 32 : 16;
        }
        int i3 = i2 | (uu5Var2.d(f) ? 256 : 128);
        if ((i & 3072) == 0) {
            i3 |= uu5Var2.i(gt5Var6) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var2.i(gt5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var2.i(gt5Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var2.i(gt5Var4) ? 8388608 : 4194304;
        }
        if (uu5Var2.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarI0 = leg.I0(16.0f, 8.0f + f + 0.0f, 16.0f, k0(uu5Var2), bf3.c0(ttf.d(pr9Var2, 1.0f), bf3.a0(uu5Var2), true));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            if (list.isEmpty()) {
                gt5Var5 = gt5Var2;
                pr9Var = pr9Var2;
                list2 = list;
                uu5Var2.i0(-1068079105);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1070510435);
                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                String strD0 = ual.d0(R.string.recent_searches, uu5Var2);
                zk4 zk4Var = sl8.a;
                pr9Var = pr9Var2;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, 0, 0, 131066);
                sr9 sr9VarG0 = leg.G0(ayc.q(b3.g(16.0f, 16.0f, 16.0f, 16.0f, pr9Var), false, null, null, et5Var, 15), 12.0f, 6.0f);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG0);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                r4h.b(ual.d0(R.string.clear_all, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(true);
                ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
                list2 = list;
                gt5Var6 = gt5Var;
                gt5Var5 = gt5Var2;
                e9e.c(ul8.N(-327478551, new gz9(list2, gt5Var5, gt5Var6, (byte) 1), uu5Var2), uu5Var2, 6);
                uu5Var2.r(false);
            }
            if (mx6Var.isEmpty()) {
                uu5Var2.i0(-1067752737);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1068033349);
                ayc.k(uu5Var2, ttf.h(pr9Var, list2.isEmpty() ? 0.0f : 24.0f));
                int i4 = i3 >> 15;
                rqh.m(mx6Var, gt5Var3, gt5Var4, null, uu5Var2, ((i3 >> 3) & 14) | (i4 & 112) | (i4 & 896));
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            list2 = list;
            gt5Var5 = gt5Var2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ul9(list2, mx6Var, f, gt5Var6, gt5Var5, et5Var, gt5Var3, gt5Var4, i);
        }
    }

    public static final boolean U0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        sncVar.getClass();
        return ((rnc) qncVar.v.q.getValue()).F.contains(sncVar.b);
    }

    public static final void V(jw6 jw6Var, String str, int i, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(188285855);
        int i3 = i2 | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.e(i) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.g(sr9Var) ? 131072 : 65536);
        if (uu5Var2.Y(i3 & 1, (i3 & 74899) != 74898)) {
            float f = z ? 1.0f : 0.45f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            float f2 = f;
            rs6.a(cz1.h0(), ual.d0(R.string.cd_drag_handle, uu5Var2), ttf.p(sr9Var, 24.0f), wl2.c(0.4f, akd.n(uu5Var2).q), uu5Var2, 0, 0);
            gjg.a(h8e.k(ttf.p(pr9Var, 36.0f), f2), khd.a, wl2.c(0.5f, akd.n(uu5Var2).c), 0L, 0.0f, 0.0f, null, ul8.N(-502231360, new ff2(jw6Var, (byte) 1), uu5Var2), uu5Var, 12582912, 120);
            t5h t5hVar = akd.o(uu5Var).j;
            r4h.b(str, h8e.k(new xj7(1.0f, true), f2), akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, ((i3 >> 3) & 14) | 1572864, 0, 131000);
            r4h.b(String.valueOf(i), null, wl2.c(0.35f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).n, uu5Var, 0, 0, 131066);
            lt4.g(z, gt5Var, null, false, uu5Var, (i3 >> 9) & 126, 12);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(jw6Var, str, i, z, gt5Var, sr9Var, i2);
        }
    }

    public static final boolean V0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        oyc oycVar = qncVar.v;
        sncVar.getClass();
        if (sncVar.F()) {
            return ((rnc) oycVar.q.getValue()).J;
        }
        if (sncVar.I()) {
            return ((rnc) oycVar.q.getValue()).K;
        }
        if (sncVar.G()) {
            return ((rnc) oycVar.q.getValue()).N;
        }
        if (sncVar.C()) {
            return ((rnc) oycVar.q.getValue()).O;
        }
        return false;
    }

    public static final void W(b5g b5gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(355000232);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(b5gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            cz2 cz2VarN = ul8.N(709790348, new om5(b5gVar, (byte) 18), uu5Var2);
            sr9 sr9VarJ = ttf.j(sr9Var, 52.0f, 0.0f, 2);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new nwb((byte) 10);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ, true, (gt5) objT);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.F;
            ll1 ll1VarC = h8e.c(1.0f, wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.B));
            if (et5Var != null) {
                uu5Var2.i0(1603726267);
                gjg.c(et5Var, sr9VarB, false, z3gVar, j, 0L, 0.0f, 0.0f, ll1VarC, null, cz2VarN, uu5Var, (i2 >> 3) & 14, 740);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1603857614);
                gjg.a(sr9VarB, z3gVar, j, 0L, 0.0f, 0.0f, ll1VarC, cz2VarN, uu5Var2, 12582912, 56);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) b5gVar, et5Var, sr9Var, i, (byte) 17);
        }
    }

    public static final boolean W0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        oyc oycVar = qncVar.v;
        sncVar.getClass();
        if (sncVar.G()) {
            return ((rnc) oycVar.q.getValue()).L;
        }
        if (sncVar.C()) {
            return ((rnc) oycVar.q.getValue()).M;
        }
        return true;
    }

    public static final void X(final jw6 jw6Var, final String str, final long j, final et5 et5Var, final float f, uu5 uu5Var, final int i) {
        uu5Var.k0(-1691520609);
        int i2 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.f(j) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            ick.g(et5Var, ttf.p(pr9.q, 48.0f), false, null, null, null, ul8.N(-141627203, new ut5() { // from class: tfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        uu5Var2.i0(873137594);
                        sr9 sr9VarK = h8e.k(tl8.G(pr9Var, 0.0f, 1.0f, 1), f);
                        long jC = wl2.c(0.4f, -72057594037927936L);
                        jw6 jw6Var2 = jw6Var;
                        rs6.a(jw6Var2, null, sr9VarK, jC, uu5Var2, 48, 0);
                        uu5Var2.r(false);
                        rs6.a(jw6Var2, str, null, j, uu5Var2, 0, 4);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i2 >> 9) & 14) | 1572864, 60);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, j, et5Var, f, i) { // from class: ufb
                public final /* synthetic */ String t;
                public final /* synthetic */ long u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ float w;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    vbb.X(this.q, this.t, this.u, this.v, this.w, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [mp4] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public static final ev1 X0(jv1 jv1Var, v30 v30Var) {
        ?? arrayList;
        jv1Var.getClass();
        String str = jv1Var.o;
        v30Var.getClass();
        String str2 = jv1Var.a;
        Integer num = jv1Var.b;
        String strR = q6e.R(v30Var, jv1Var.c, jv1Var.y);
        Integer num2 = jv1Var.d;
        String str3 = jv1Var.w;
        String str4 = jv1Var.p;
        String str5 = jv1Var.q;
        String str6 = jv1Var.s;
        int i = jv1Var.k;
        int i2 = jv1Var.l;
        String str7 = jv1Var.m;
        String str8 = jv1Var.n;
        String strA0 = cz1.a0(str);
        if (strA0 == null) {
            strA0 = str;
        }
        Double d2 = jv1Var.e;
        Integer num3 = jv1Var.f;
        vw1 vw1VarB0 = cz1.b0(str);
        Integer num4 = jv1Var.g;
        String str9 = jv1Var.t;
        String str10 = jv1Var.u;
        if (str10 != null) {
            List listM1 = xcg.m1(str10, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        Integer num5 = jv1Var.j;
        String str11 = jv1Var.v;
        String str12 = jv1Var.r;
        return new ev1(str2, num, strR, num2, str3, str4, str5, str6, i, i2, str7, str8, str, strA0, d2, num3, vw1VarB0, num4, str9, (List) arrayList, num5, str11, str12 != null ? xcg.m1(str12, new String[]{","}, 6) : null, jv1Var.x);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0239  */
    /* JADX WARN: Code duplicated, block: B:72:0x0256  */
    /* JADX WARN: Code duplicated, block: B:77:0x0271  */
    public static final void Y(uv4 uv4Var, l8a l8aVar, uu5 uu5Var, int i) {
        Object obj;
        Integer numH0;
        Integer numH1;
        String strL;
        boolean z;
        boolean zG;
        Object objT;
        Object obj2 = l8aVar;
        Object obj3 = uv4Var.a;
        uu5Var.k0(-1972749397);
        int i2 = i | (uu5Var.i(uv4Var) ? 4 : 2) | (uu5Var.i(obj2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            rm9 rm9Var = uv4Var.b;
            boolean zG2 = uu5Var.g(obj3);
            Object objT2 = uu5Var.T();
            Object obj4 = a13.a;
            if (zG2 || objT2 == obj4) {
                objT2 = tl8.B(String.valueOf(rm9Var.b));
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            boolean zG3 = uu5Var.g(obj3);
            Object objT3 = uu5Var.T();
            if (zG3 || objT3 == obj4) {
                objT3 = tl8.B("");
                uu5Var.t0(objT3);
            }
            e4a e4aVar2 = (e4a) objT3;
            String strR0 = ql2.R0(ze0.M0(new String[]{lt4.x(rm9Var.b, rm9Var.c), rm9Var.e}), " · ", null, null, null, 62);
            pr9 pr9Var = pr9.q;
            qf2.d(48, 28, null, uu5Var, leg.H0(pr9Var, 20.0f, 0.0f, 2), strR0, null, false);
            sr9 sr9VarH0 = leg.H0(pr9Var, 20.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            String str = (String) e4aVar.getValue();
            xd7 xd7Var = new xd7(0, 3, 0, 123);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean zG4 = uu5Var.g(e4aVar);
            Object objT4 = uu5Var.T();
            if (zG4 || objT4 == obj4) {
                objT4 = new ixa(e4aVar, (byte) 5);
                uu5Var.t0(objT4);
            }
            wj7.n(str, (gt5) objT4, xj7Var, false, null, f81.M, null, null, null, null, xd7Var, null, true, 0, 0, null, null, uu5Var, 1572864, 12779520, 0, 8224696);
            String str2 = (String) e4aVar2.getValue();
            xd7 xd7Var2 = new xd7(0, 3, 0, 123);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var2 = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean zG5 = uu5Var.g(e4aVar2);
            Object objT5 = uu5Var.T();
            if (zG5) {
                obj = obj4;
            } else {
                obj = obj4;
                if (objT5 == obj) {
                }
                Object obj5 = obj;
                wj7.n(str2, (gt5) objT5, xj7Var2, false, null, f81.N, null, null, null, null, xd7Var2, null, true, 0, 0, null, null, uu5Var, 1572864, 12779520, 0, 8224696);
                uu5Var.r(true);
                numH0 = edg.H0((String) e4aVar.getValue());
                numH1 = edg.H0((String) e4aVar2.getValue());
                if (numH0 != null || numH1 == null || numH0.intValue() <= 0 || numH1.intValue() <= 0) {
                    strL = cg5.l(uu5Var, -1731545763, R.string.needs_attention_match_use, uu5Var, false);
                } else {
                    uu5Var.i0(-1731548144);
                    strL = ual.e0(R.string.needs_attention_use_place, new Object[]{lt4.x(numH0.intValue(), numH1.intValue())}, uu5Var);
                    uu5Var.r(false);
                }
                String str3 = strL;
                if (numH0 != null || numH1 == null || numH0.intValue() <= 0 || numH1.intValue() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                obj2 = l8aVar;
                zG = uu5Var.g(numH0) | uu5Var.g(numH1) | uu5Var.i(obj2);
                objT = uu5Var.T();
                if (zG || objT == obj5) {
                    objT = new zi9(numH0, numH1, obj2, (byte) 11);
                    uu5Var.t0(objT);
                }
                in4.d(24960, 0, (et5) objT, uu5Var, leg.J0(leg.H0(pr9Var, 20.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 16.0f, 5), str3, z, false);
            }
            objT5 = new ixa(e4aVar2, (byte) 6);
            uu5Var.t0(objT5);
            Object obj6 = obj;
            wj7.n(str2, (gt5) objT5, xj7Var2, false, null, f81.N, null, null, null, null, xd7Var2, null, true, 0, 0, null, null, uu5Var, 1572864, 12779520, 0, 8224696);
            uu5Var.r(true);
            numH0 = edg.H0((String) e4aVar.getValue());
            numH1 = edg.H0((String) e4aVar2.getValue());
            if (numH0 != null) {
                strL = cg5.l(uu5Var, -1731545763, R.string.needs_attention_match_use, uu5Var, false);
            } else {
                strL = cg5.l(uu5Var, -1731545763, R.string.needs_attention_match_use, uu5Var, false);
            }
            String str4 = strL;
            if (numH0 != null) {
                z = false;
            } else {
                z = false;
            }
            obj2 = l8aVar;
            zG = uu5Var.g(numH0) | uu5Var.g(numH1) | uu5Var.i(obj2);
            objT = uu5Var.T();
            if (zG) {
                objT = new zi9(numH0, numH1, obj2, (byte) 11);
                uu5Var.t0(objT);
            } else {
                objT = new zi9(numH0, numH1, obj2, (byte) 11);
                uu5Var.t0(objT);
            }
            in4.d(24960, 0, (et5) objT, uu5Var, leg.J0(leg.H0(pr9Var, 20.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 16.0f, 5), str4, z, false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(uv4Var, obj2, i, (byte) 6);
        }
    }

    public static final lk4 Y0(nk4 nk4Var, v30 v30Var) {
        String str;
        ArrayList arrayList;
        nk4Var.getClass();
        v30Var.getClass();
        String str2 = nk4Var.a;
        Integer num = nk4Var.i;
        String str3 = nk4Var.j;
        if (str3 == null) {
            str = nk4Var.e;
            if (str == null) {
                str = "";
            }
        } else {
            str = str3;
        }
        String strR = q6e.R(v30Var, str, nk4Var.o);
        Integer num2 = nk4Var.f;
        String str4 = nk4Var.n;
        String str5 = nk4Var.k;
        String str6 = nk4Var.l;
        int i = nk4Var.b;
        String str7 = nk4Var.c;
        String str8 = nk4Var.m;
        if (str8 != null) {
            List listM1 = xcg.m1(str8, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        boolean z = str3 != null;
        Double d2 = nk4Var.d;
        if (d2 == null) {
            d2 = nk4Var.g;
        }
        return new lk4(str2, num, strR, num2, str4, str5, str6, i, str7, arrayList, z, d2, nk4Var.h);
    }

    public static final void Z(final String str, final jw6 jw6Var, final List list, final boolean z, pl2 pl2Var, final gt5 gt5Var, final boolean z2, final et5 et5Var, final gt5 gt5Var2, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var3, final boolean z3, boolean z4, uu5 uu5Var, final int i, final int i2) {
        boolean z5;
        int i3;
        pl2 pl2Var2;
        final boolean z6;
        boolean z7;
        str.getClass();
        list.getClass();
        pl2Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        gt5Var2.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        gt5Var3.getClass();
        uu5Var.k0(-300257563);
        int i4 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(jw6Var) ? 32 : 16) | (uu5Var.g(list) ? 256 : 128);
        if ((i & 3072) == 0) {
            i4 |= uu5Var.h(z) ? 2048 : 1024;
        }
        int i5 = i4 | (uu5Var.e(pl2Var.ordinal()) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.h(z2) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var.i(ut5Var) ? 536870912 : 268435456);
        char c2 = uu5Var.i(ut5Var2) ? (char) 4 : (char) 2;
        int i6 = 432 | c2;
        int i7 = i2 & 8192;
        if (i7 != 0) {
            i3 = c2 | 3504;
            z5 = z4;
        } else {
            z5 = z4;
            i3 = i6 | (uu5Var.h(z5) ? 2048 : 1024);
        }
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i3 & 1171) == 1170) ? false : true)) {
            boolean z8 = i7 != 0 ? false : z5;
            if (z && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z7 = false;
                        break;
                    } else if (((rvb) it.next()).m) {
                        z7 = true;
                        break;
                    }
                }
            } else {
                z7 = false;
                break;
            }
            boolean zH = uu5Var.h(z7);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zH || objT == jy1Var) {
                objT = dbb.e0(z7, false);
                uu5Var.t0(objT);
            }
            List list2 = (List) objT;
            pl2Var2 = pl2Var;
            et5 et5Var2 = null;
            pl2 pl2Var3 = list2.contains(pl2Var2) ? pl2Var2 : null;
            if (pl2Var3 == null) {
                pl2Var3 = pl2.q;
            }
            boolean zE = ((i5 & 896) == 256) | uu5Var.e(pl2Var3.ordinal()) | uu5Var.h(z7);
            Object objT2 = uu5Var.T();
            if (zE || objT2 == jy1Var) {
                objT2 = dbb.Z(list, pl2Var3, z7);
                uu5Var.t0(objT2);
            }
            List list3 = (List) objT2;
            if (z8) {
                uu5Var.i0(1444927169);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1444876143);
                boolean zE2 = ((i5 & 234881024) == 67108864) | uu5Var.e(pl2Var3.ordinal());
                Object objT3 = uu5Var.T();
                if (zE2 || objT3 == jy1Var) {
                    objT3 = new ly9((Object) gt5Var2, (Object) pl2Var3, (byte) 16);
                    uu5Var.t0(objT3);
                }
                et5Var2 = (et5) objT3;
                uu5Var.r(false);
            }
            int i8 = i5 >> 12;
            c(str, jw6Var, z2, et5Var, et5Var2, null, ul8.N(692306618, new lwb(list2, pl2Var3, gt5Var, z8, list3, ut5Var, ut5Var2, gt5Var3, z3), uu5Var), uu5Var, (i5 & 14) | 1572864 | (i5 & 112) | (i8 & 896) | (i8 & 7168), 32);
            z6 = z8;
        } else {
            pl2Var2 = pl2Var;
            uu5Var.b0();
            z6 = z5;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final pl2 pl2Var4 = pl2Var2;
            f0dVarW.d = new ut5() { // from class: mwb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    vbb.Z(str, jw6Var, list, z, pl2Var4, gt5Var, z2, et5Var, gt5Var2, ut5Var, ut5Var2, gt5Var3, z3, z6, (uu5) obj, iK, i2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.ArrayList] */
    public static final pk4 Z0(qk4 qk4Var, v30 v30Var) {
        String str;
        ?? arrayList;
        ArrayList arrayList2;
        qk4Var.getClass();
        v30Var.getClass();
        String str2 = qk4Var.a;
        Integer num = qk4Var.e;
        String str3 = qk4Var.m;
        if (str3 == null) {
            str = qk4Var.f;
            if (str == null) {
                str = "";
            }
        } else {
            str = str3;
        }
        String strR = q6e.R(v30Var, str, qk4Var.v);
        Integer num2 = qk4Var.g;
        String str4 = qk4Var.h;
        String str5 = qk4Var.n;
        String str6 = qk4Var.o;
        String str7 = qk4Var.q;
        Double d2 = qk4Var.c;
        if (d2 == null) {
            d2 = qk4Var.k;
        }
        Integer num3 = qk4Var.i;
        Integer num4 = qk4Var.j;
        if (num4 == null) {
            num4 = qk4Var.t;
        }
        String str8 = qk4Var.r;
        String str9 = qk4Var.s;
        if (str9 != null) {
            List listM1 = xcg.m1(str9, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        Integer num5 = qk4Var.l;
        String str10 = qk4Var.u;
        String str11 = qk4Var.b;
        String str12 = qk4Var.p;
        if (str12 != null) {
            List listM2 = xcg.m1(str12, new String[]{","}, 6);
            arrayList2 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        return new pk4(str2, num, strR, num2, str4, str5, str6, str7, d2, num3, num4, str8, arrayList, num5, str10, str11, arrayList2, str3 != null);
    }

    public static final void a(String str, List list, boolean z, et5 et5Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        boolean z2;
        pr9 pr9Var;
        uu5Var.k0(672419015);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            long j = ((hc2) uu5Var.k(p6h.g)).i;
            e4a e4aVarN = tl8.N(gt5Var, uu5Var);
            boolean zF = ((i2 & 14) == 4) | ((i2 & 112) == 32) | uu5Var.f(j);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zF || objT == jy1Var) {
                ixa ixaVar = new ixa(e4aVarN, (byte) 2);
                z30 z30Var = new z30();
                z30Var.d(str);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m5h m5hVar = (m5h) it.next();
                    l5h l5hVar = m5hVar.c;
                    int i3 = m5hVar.b;
                    int i4 = m5hVar.a;
                    int iOrdinal = l5hVar.ordinal();
                    if (iOrdinal == 0) {
                        z30Var.a(new f2g(0L, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65531), i4, i3);
                    } else if (iOrdinal == 1) {
                        z30Var.a(new f2g(0L, 0L, (po5) null, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65527), i4, i3);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        String str2 = m5hVar.d;
                        if (str2 != null) {
                            long j2 = j;
                            j = j2;
                            z30Var.u.add(new y30(new nv7(str2, new a5h(new f2g(j2, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65534), null, 14), new x23(ixaVar, str2)), m5hVar.a, m5hVar.b, null, 8));
                        }
                    }
                }
                z2 = true;
                objT = z30Var.j();
                uu5Var.t0(objT);
            } else {
                z2 = true;
            }
            b40 b40Var = (b40) objT;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 16.0f, 0.0f, 2);
            boolean z3 = (i2 & 7168) == 2048 ? z2 : false;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new ga(et5Var, (byte) 27);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarQ = ayc.q(sr9VarH0, false, null, null, (et5) objT2, 15);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.c(b40Var, bv3.e(pr9Var2, null, 3), ((pl8) uu5Var.k(zk4Var)).a.s, 0L, null, 0L, null, 0L, 2, false, z ? Integer.MAX_VALUE : 3, 0, null, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 384, 241656);
            uu5Var2 = uu5Var;
            if (str.length() > 150) {
                uu5Var2.i0(338383319);
                pr9Var = pr9Var2;
                r4h.b(ual.d0(z ? R.string.show_less : R.string.read_more, uu5Var2), leg.J0(pr9Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 1572912, 0, 131000);
                uu5Var2.r(false);
            } else {
                pr9Var = pr9Var2;
                uu5Var2.i0(338725745);
                uu5Var2.r(false);
            }
            uu5Var2.r(z2);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(str, list, z, et5Var, gt5Var, sr9Var2, i);
        }
    }

    public static final void a0(final jtd jtdVar, final float f, final gt5 gt5Var, final et5 et5Var, uu5 uu5Var, final int i) {
        wv0 wv0Var;
        boolean z;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(-880220328);
        int i2 = (uu5Var2.g(jtdVar) ? 4 : 2) | i | (uu5Var2.d(f) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            v2 v2Var = jtdVar.q;
            wv0 wv0Var2 = jtdVar.m;
            if (v2Var.isEmpty()) {
                int i3 = i2;
                boolean z4 = jtdVar.f;
                yn1 yn1Var = yn1.a;
                if (z4) {
                    uu5Var2.i0(-1207747061);
                    z2 = true;
                    r4c.a(f0(48, 0, uu5Var2, yn1Var.a(pr9Var, rg1Var)), ((pl8) uu5Var2.k(sl8.a)).a.a, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 60);
                    uu5Var2.r(false);
                } else if (jtdVar.h != null) {
                    uu5Var2.i0(-1207375123);
                    int i4 = ((i3 >> 6) & 112) | 196608;
                    z2 = true;
                    dr4.c(jtdVar.h, et5Var, f0(6, 1, uu5Var2, pr9Var), null, false, null, null, uu5Var2, i4, ModuleDescriptor.MODULE_VERSION);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1207064720);
                    sr9 sr9VarH0 = leg.H0(yn1Var.a(pr9Var, rg1Var), 32.0f, 0.0f, 2);
                    bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.H, uu5Var2, 54);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, bo2VarA);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    if (!jtdVar.r || xcg.X0(jtdVar.a)) {
                        wv0Var = wv0Var2;
                        uu5Var2.i0(-1658551123);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1659159157);
                        String strD0 = ual.d0(wv0Var2 == wv0.x ? R.string.search_user_not_found_wetrakr : R.string.search_user_not_found, uu5Var2);
                        zk4 zk4Var = sl8.a;
                        wv0Var = wv0Var2;
                        r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    }
                    String strD1 = ual.d0(wv0Var == wv0.x ? R.string.search_user_hint_wetrakr : R.string.search_user_hint, uu5Var2);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.k, uu5Var, 0, 0, 130042);
                    uu5Var2 = uu5Var;
                    z = true;
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                }
                z = z2;
            } else {
                uu5Var2.i0(-1208422334);
                sr9 sr9VarJ0 = leg.J0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true), 0.0f, f + 8.0f + 0.0f, 0.0f, k0(uu5Var2), 5);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarJ0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                uu5Var2.i0(2025722341);
                Iterator it = jtdVar.q.iterator();
                while (it.hasNext()) {
                    sui suiVar = (sui) it.next();
                    boolean zI = ((i2 & 896) == 256) | uu5Var2.i(suiVar);
                    Object objT = uu5Var2.T();
                    if (zI || objT == a13.a) {
                        objT = new d8c(gt5Var, suiVar, (byte) 23);
                        uu5Var2.t0(objT);
                    }
                    xuh.m(suiVar, (et5) objT, leg.H0(pr9Var, 16.0f, 0.0f, 2), null, null, null, false, null, uu5Var2, 384, 248);
                    i2 = i2;
                    it = it;
                    pr9Var = pr9Var;
                }
                z = true;
                lra.x(uu5Var2, false, true, false);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ftd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vbb.a0(jtdVar, f, gt5Var, et5Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final String a1(yhc yhcVar) {
        yhcVar.getClass();
        StringBuilder sb = new StringBuilder("productIds: ");
        sb.append(ql2.R0(yhcVar.e(), null, "[", "]", null, 57));
        sb.append(", orderId: ");
        String strOptString = yhcVar.c.optString("orderId");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = null;
        }
        sb.append(strOptString);
        sb.append(", purchaseToken: ");
        sb.append(yhcVar.c());
        return sb.toString();
    }

    public static final void b(String str, int i, int i2, boolean z, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i3) {
        sr9 sr9Var2;
        float f;
        long j;
        sr9 sr9Var3;
        sr9 sr9Var4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(840338101);
        int i4 = i3 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.e(i2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192) | 196608;
        if (uu5Var2.Y(i4 & 1, (74899 & i4) != 74898)) {
            zz zzVarB = b00.b(i2 > 0 ? i / i2 : 0.0f, ayc.o0(400, 0, null, 6), "breakdownBar", null, uu5Var2, 3120, 20);
            float f2 = z ? 1.0f : 0.4f;
            long j2 = akd.n(uu5Var2).a;
            sr9 sr9VarQ = pr9.q;
            sr9 sr9VarF = ttf.f(sr9VarQ, 1.0f);
            if (z) {
                sr9Var3 = sr9VarQ;
                j = j2;
                f = f2;
                sr9Var4 = sr9VarF;
                sr9VarQ = ayc.q(sr9Var3, false, null, null, et5Var, 15);
            } else {
                f = f2;
                j = j2;
                sr9Var3 = sr9VarQ;
                sr9Var4 = sr9VarF;
            }
            sr9 sr9VarH0 = leg.H0(sr9Var4.K(sr9VarQ), 0.0f, 4.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            float f3 = f;
            sr9 sr9Var5 = sr9Var3;
            r4h.b(str, ttf.u(sr9Var3, 72.0f, 120.0f), wl2.c(f, akd.n(uu5Var2).q), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).k, uu5Var, (i4 & 14) | 48, 24960, 110584);
            sr9 sr9VarG = dtk.g(ttf.h(new xj7(1.0f, true), 8.0f), khd.b(4.0f));
            long j3 = akd.n(uu5Var).r;
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarG, j3, dl6Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            float fFloatValue = ((Number) zzVarB.getValue()).floatValue();
            float f4 = i > 0 ? 0.02f : 0.0f;
            if (fFloatValue < f4) {
                fFloatValue = f4;
            }
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.f(sr9Var5, fFloatValue), 8.0f), khd.b(4.0f)), wl2.c(f3, j), dl6Var));
            uu5Var.r(true);
            r4h.b(String.valueOf(i), ttf.v(sr9Var5, 32.0f, 0.0f, 2), wl2.c(f3, akd.n(uu5Var).q), null, 0L, null, po5.y, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 1572912, 3072, 121784);
            uu5Var2 = uu5Var;
            if (z) {
                uu5Var2.i0(268249212);
                rs6.a(lt4.H(), null, ttf.p(sr9Var5, 20.0f), akd.n(uu5Var2).s, uu5Var2, 432, 0);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(268523314);
                ayc.k(uu5Var2, ttf.p(sr9Var5, 20.0f));
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = sr9Var5;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c50(str, i, i2, z, et5Var, sr9Var2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b0(yqd yqdVar, float f, id5 id5Var, la3 la3Var) {
        xpd xpdVar;
        l1d l1dVar;
        if (la3Var instanceof xpd) {
            xpdVar = (xpd) la3Var;
            int i = xpdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xpdVar.x = i - Integer.MIN_VALUE;
            } else {
                xpdVar = new xpd(la3Var);
            }
        } else {
            xpdVar = new xpd(la3Var);
        }
        Object obj = xpdVar.w;
        int i2 = xpdVar.x;
        if (i2 == 0) {
            d26.N(obj);
            l1d l1dVar2 = new l1d();
            ut5 b26Var = new b26(f, id5Var, l1dVar2, (ja3) null);
            xpdVar.v = l1dVar2;
            xpdVar.x = 1;
            Object objB = yqdVar.b(k4a.q, b26Var, xpdVar);
            Object obj2 = jc3.q;
            if (objB == obj2) {
                return obj2;
            }
            l1dVar = l1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1dVar = xpdVar.v;
            d26.N(obj);
        }
        return new Float(l1dVar.q);
    }

    public static final mtb b1(ntb ntbVar) {
        ntbVar.getClass();
        int i = rtb.a[ntbVar.ordinal()];
        if (i == 1) {
            return mtb.SUBS;
        }
        if (i == 2) {
            return mtb.INAPP;
        }
        if (i == 3) {
            return mtb.UNKNOWN;
        }
        qp3.c();
        return null;
    }

    public static final void c(String str, jw6 jw6Var, boolean z, et5 et5Var, et5 et5Var2, String str2, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        String str3;
        int i3;
        cz2 cz2Var2;
        String str4;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(-1710486246);
        int i4 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(jw6Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 = i4 | 196608;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (uu5Var.g(str3) ? 131072 : 65536);
        }
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            String str5 = i5 != 0 ? null : str3;
            int i6 = i3 << 3;
            int i7 = (i3 & 14) | (i6 & 896) | (57344 & i3) | (i6 & 3670016);
            int i8 = i3 << 18;
            x0e.b(str, null, jw6Var, null, et5Var2, null, str5, Boolean.valueOf(z), et5Var, 0.0f, uu5Var, i7 | (234881024 & i8) | (i8 & 1879048192), 0, 1194);
            cz2Var2 = cz2Var;
            hz1.h(z, null, ul8.N(117908265, new i20(cz2Var2, (byte) 7), uu5Var), uu5Var, ((i3 >> 6) & 14) | 384);
            str4 = str5;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            str4 = str3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kw4(str, jw6Var, z, et5Var, et5Var2, str4, cz2Var2, i, i2);
        }
    }

    public static final String c0(v30 v30Var, String str, String str2, String str3) {
        v30Var.getClass();
        str.getClass();
        if (str2 == null) {
            str2 = str;
        }
        if (str.equals(q6e.R(v30Var, str2, str3))) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [mp4] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public static final q0a c1(s0a s0aVar) {
        ?? arrayList;
        ArrayList arrayList2;
        s0aVar.getClass();
        String str = s0aVar.a;
        Integer num = s0aVar.b;
        String str2 = s0aVar.n;
        String str3 = str2 == null ? s0aVar.c : str2;
        Integer num2 = s0aVar.d;
        String str4 = str3;
        String str5 = s0aVar.e;
        String str6 = s0aVar.o;
        String str7 = s0aVar.p;
        String str8 = s0aVar.r;
        String str9 = s0aVar.l;
        if (str9 == null) {
            str9 = s0aVar.v;
        }
        String str10 = s0aVar.h;
        String str11 = str9;
        String str12 = s0aVar.i;
        Double d2 = s0aVar.k;
        Integer num3 = s0aVar.g;
        Integer num4 = s0aVar.j;
        if (num4 == null) {
            num4 = s0aVar.u;
        }
        int i = s0aVar.m;
        String str13 = s0aVar.s;
        String str14 = s0aVar.t;
        if (str14 != null) {
            List listM1 = xcg.m1(str14, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        String str15 = s0aVar.q;
        if (str15 != null) {
            List listM2 = xcg.m1(str15, new String[]{","}, 6);
            arrayList2 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        return new q0a(str, num, str4, num2, str5, str6, str7, str8, str11, str10, str12, d2, num3, num4, i, str13, arrayList, arrayList2, str2 != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    public static final void d(final yj2 yj2Var, final do7 do7Var, final ea6 ea6Var, final String str, final zs6 zs6Var, final itd itdVar, final List list, final boolean z, final qx3 qx3Var, final gt5 gt5Var, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final gt5 gt5Var2, final ck5 ck5Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        pr9 pr9Var;
        e00 e00Var;
        e00 e00Var2;
        za7 za7Var;
        ?? r11;
        uu5 uu5Var3;
        za7 za7Var2;
        boolean z2;
        uu5 uu5Var4;
        uu5 uu5Var5 = uu5Var;
        uu5Var5.k0(471417834);
        int i2 = i | (uu5Var5.g(yj2Var) ? 4 : 2) | (uu5Var5.g(do7Var) ? 32 : 16) | (uu5Var5.g(str) ? 2048 : 1024) | (uu5Var5.e(zs6Var == null ? -1 : zs6Var.ordinal()) ? 16384 : 8192) | (uu5Var5.e(itdVar.ordinal()) ? 131072 : 65536) | (uu5Var5.g(list) ? 1048576 : 524288) | (uu5Var5.h(z) ? 8388608 : 4194304) | (uu5Var5.g(qx3Var) ? 67108864 : 33554432) | (uu5Var5.i(gt5Var) ? 536870912 : 268435456);
        int i3 = 221184 | (uu5Var5.i(et5Var) ? 4 : 2) | (uu5Var5.i(et5Var2) ? 32 : 16) | (uu5Var5.i(et5Var3) ? 256 : 128) | (uu5Var5.i(gt5Var2) ? 2048 : 1024);
        if (uu5Var5.Y(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 74899) == 74898) ? false : true)) {
            w04 w04Var = (w04) uu5Var5.k(x13.e);
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var5).f, uu5Var5).d();
            float f = d;
            if (z) {
                f = f + e + 0.0f;
            }
            float f2 = ((cf4) zsk.r(new cf4(w04Var.k0(yj2Var.b.h()) + fD + f + 0.0f + 0.0f), new cf4(0.0f))).q;
            boolean z3 = (i2 & 112) == 32;
            Object objT = uu5Var5.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = gzf.a(new i52(do7Var, (byte) 11));
                uu5Var5.t0(objT);
            }
            d5g d5gVar = (d5g) objT;
            zz zzVarA = b00.a(((Boolean) d5gVar.getValue()).booleanValue() ? 24.0f : 0.0f, ayc.o0(300, 0, null, 6), "headerBlur", uu5Var5, 432, 8);
            uu5 uu5Var6 = uu5Var;
            zz zzVarB = b00.b(((Boolean) d5gVar.getValue()).booleanValue() ? 0.95f : 0.0f, ayc.o0(300, 0, null, 6), "headerBgAlpha", null, uu5Var6, 3120, 20);
            sr9 sr9VarH = dtk.h(ttf.h(sr9Var, f2));
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var6.U);
            scb scbVarM = uu5Var6.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var6, sr9VarH);
            u03.d.getClass();
            uu5Var6.m0();
            boolean z4 = uu5Var6.T;
            za7 za7Var3 = ci7.l0;
            if (z4) {
                uu5Var6.l(za7Var3);
            } else {
                uu5Var6.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var6, wa9VarC);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var6, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var6, numValueOf);
            tl8.K(uu5Var6);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var6, sr9VarF0);
            float fFloatValue = ((Number) zzVarB.getValue()).floatValue();
            pr9 pr9Var2 = pr9.q;
            if (fFloatValue > 0.0f) {
                uu5Var6.i0(-1102308189);
                if (((Boolean) uu5Var6.k(n86.a)).booleanValue()) {
                    uu5Var6.i0(-1102275050);
                    sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                    boolean zG = uu5Var6.g(zzVarB);
                    Object objT2 = uu5Var6.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new e6(zzVarB, (byte) 12);
                        uu5Var6.t0(objT2);
                    }
                    pr9Var = pr9Var2;
                    za7Var = za7Var3;
                    e00Var = e00Var3;
                    uu5 uu5Var7 = uu5Var;
                    z2 = false;
                    tn1.a(0, uu5Var7, n86.g(sr9VarD, ea6Var, null, (et5) objT2, 0L, uu5Var, 438, 56));
                    uu5Var7.r(false);
                    e00Var2 = e00Var4;
                    uu5Var4 = uu5Var7;
                } else {
                    pr9Var = pr9Var2;
                    e00Var = e00Var3;
                    e00Var2 = e00Var4;
                    za7Var = za7Var3;
                    final int i4 = 0;
                    uu5Var6.i0(-1102018277);
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    final float f3 = ((cf4) zzVarA.getValue()).q;
                    final boolean z5 = true;
                    z2 = false;
                    tn1.a(0, uu5Var6, v76.w(ick.Z(sr9VarD2, new gt5() { // from class: kk1
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            dl6 dl6Var = qt.e;
                            xcd xcdVar = (xcd) obj;
                            float fB = xcdVar.K.b() * f3;
                            float fB2 = xcdVar.K.b() * f3;
                            xcdVar.h((fB <= 0.0f || fB2 <= 0.0f) ? null : new ik1(fB, fB2, i4));
                            xcdVar.s(dl6Var);
                            xcdVar.f(z5);
                            return woi.a;
                        }
                    }), wl2.c(((Number) zzVarB.getValue()).floatValue(), ((pl8) uu5Var6.k(sl8.a)).a.n), qt.e));
                    uu5Var6.r(false);
                    uu5Var4 = uu5Var6;
                }
                uu5Var4.r(z2);
                r11 = z2;
                uu5Var3 = uu5Var4;
            } else {
                i2 = i2;
                pr9Var = pr9Var2;
                e00Var = e00Var3;
                e00Var2 = e00Var4;
                za7Var = za7Var3;
                r11 = 0;
                uu5Var6.i0(-1101740238);
                uu5Var6.r(false);
                uu5Var3 = uu5Var6;
            }
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, r11);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
            uu5Var3.m0();
            if (uu5Var3.T) {
                za7Var2 = za7Var;
                uu5Var3.l(za7Var2);
            } else {
                za7Var2 = za7Var;
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, bo2VarA);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var5, uu5Var3);
            tl8.P(e00Var6, uu5Var3, sr9VarF1);
            sr9 sr9VarH0 = leg.H0(cg5.d(pr9Var, fD, uu5Var3, pr9Var, 1.0f), 0.0f, 8.0f, 1);
            boolean z6 = (i2 & 14) == 4;
            Object objT3 = uu5Var3.T();
            if (z6 || objT3 == jy1Var) {
                objT3 = new s7c(yj2Var, (byte) 1);
                uu5Var3.t0(objT3);
            }
            sr9 sr9VarZ = ick.Z(sr9VarH0, (gt5) objT3);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarZ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC2);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var5, uu5Var3);
            tl8.P(e00Var6, uu5Var3, sr9VarF2);
            int i5 = i2 >> 9;
            int i6 = i2 >> 18;
            int i7 = i3 << 12;
            uu5 uu5Var8 = uu5Var3;
            M(str, zs6Var, z, gt5Var, et5Var, et5Var2, et5Var3, ck5Var, leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), uu5Var8, (i5 & 14) | 100663296 | (i5 & 112) | ((i2 >> 15) & 896) | (i6 & 7168) | (i7 & 57344) | (i7 & 458752) | (i7 & 3670016) | 12582912);
            uu5Var8.r(true);
            ul8.f(z, null, qr4.f(null, 0.0f, 3), qr4.g(null, 0.0f, 3), null, ul8.N(880208830, new ry9(1.0f - yj2Var.c(), yj2Var, qx3Var, list, itdVar, gt5Var2, (byte) 1), uu5Var8), uu5Var8, 1600518 | (i6 & 112), 18);
            uu5 uu5Var9 = uu5Var8;
            uu5Var9.r(true);
            uu5Var9.r(true);
            uu5Var2 = uu5Var9;
        } else {
            uu5Var5.b0();
            uu5Var2 = uu5Var5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(do7Var, ea6Var, str, zs6Var, itdVar, list, z, qx3Var, gt5Var, et5Var, et5Var2, et5Var3, gt5Var2, ck5Var, sr9Var, i) { // from class: ctd
                public final /* synthetic */ qx3 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ ck5 G;
                public final /* synthetic */ sr9 H;
                public final /* synthetic */ do7 t;
                public final /* synthetic */ ea6 u;
                public final /* synthetic */ String v;
                public final /* synthetic */ zs6 w;
                public final /* synthetic */ itd x;
                public final /* synthetic */ List y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(385);
                    vbb.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static xbb d0(String str) {
        k3b k3bVar;
        wbb wbbVar;
        double d2;
        double d3;
        double d4;
        str.getClass();
        Pattern patternCompile = Pattern.compile("^P(?!$)(\\d+(?:\\.\\d+)?Y)?(\\d+(?:\\.\\d+)?M)?(\\d+(?:\\.\\d+)?W)?(\\d+(?:\\.\\d+)?D)?$");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        ol8 ol8Var = !matcher.matches() ? null : new ol8(matcher, str);
        if (ol8Var != null) {
            wva wvaVar = new wva((byte) 11);
            String str2 = (String) ((ml8) ol8Var.a()).get(1);
            String str3 = (String) ((ml8) ol8Var.a()).get(2);
            String str4 = (String) ((ml8) ol8Var.a()).get(3);
            String str5 = (String) ((ml8) ol8Var.a()).get(4);
            int iIntValue = ((Number) wvaVar.j(str2)).intValue();
            int iIntValue2 = ((Number) wvaVar.j(str3)).intValue();
            int iIntValue3 = ((Number) wvaVar.j(str4)).intValue();
            int iIntValue4 = ((Number) wvaVar.j(str5)).intValue();
            if (iIntValue4 > 0) {
                wbbVar = wbb.DAY;
            } else if (iIntValue3 > 0) {
                wbbVar = wbb.WEEK;
            } else if (iIntValue2 > 0) {
                wbbVar = wbb.MONTH;
            } else {
                wbbVar = iIntValue > 0 ? wbb.YEAR : wbb.UNKNOWN;
            }
            int i = bcb.a[wbbVar.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    d3 = ((double) iIntValue) * 12.0d;
                    d4 = iIntValue2;
                } else if (i == 3) {
                    d2 = ((double) iIntValue3) + (((double) iIntValue2) * 4.345238095238096d) + (((double) iIntValue) * 52.142857142857146d);
                } else if (i == 4) {
                    d3 = (((double) iIntValue3) * 7.0d) + (((double) iIntValue2) * 30.0d) + (((double) iIntValue) * 365.0d);
                    d4 = iIntValue4;
                } else {
                    if (i != 5) {
                        qp3.c();
                        return null;
                    }
                    d2 = 0.0d;
                }
                d2 = d3 + d4;
            } else {
                d2 = iIntValue;
            }
            k3bVar = new k3b(Integer.valueOf(ul8.Q(d2)), wbbVar);
        } else {
            k3bVar = new k3b(0, wbb.UNKNOWN);
        }
        return new xbb(((Number) k3bVar.q).intValue(), (wbb) k3bVar.t, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [mp4] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static final m0f d1(o0f o0fVar, Map map, v30 v30Var) {
        ?? arrayList;
        ArrayList arrayList2;
        o0fVar.getClass();
        Integer num = o0fVar.n;
        String str = o0fVar.C;
        String str2 = o0fVar.c;
        map.getClass();
        v30Var.getClass();
        String str3 = o0fVar.a;
        Integer num2 = o0fVar.b;
        String str4 = o0fVar.s;
        String strR = q6e.R(v30Var, str4 == null ? str2 : str4, str);
        Integer num3 = o0fVar.d;
        String str5 = o0fVar.e;
        String str6 = o0fVar.t;
        String str7 = o0fVar.u;
        String str8 = o0fVar.w;
        String str9 = o0fVar.A;
        String str10 = o0fVar.l;
        if (str10 == null) {
            str10 = o0fVar.B;
        }
        String str11 = o0fVar.i;
        String str12 = o0fVar.k;
        String str13 = (String) map.get(o0fVar.a);
        Double d2 = o0fVar.f;
        Integer num4 = o0fVar.g;
        Integer num5 = o0fVar.h;
        if (num5 == null) {
            num5 = o0fVar.z;
        }
        Integer num6 = num5;
        int i = o0fVar.j;
        String str14 = o0fVar.x;
        String str15 = o0fVar.y;
        if (str15 != null) {
            List listM1 = xcg.m1(str15, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        Integer num7 = o0fVar.o;
        if (num7 == null) {
            num7 = num;
        }
        String str16 = o0fVar.v;
        Integer num8 = num7;
        if (str16 != null) {
            List listM2 = xcg.m1(str16, new String[]{","}, 6);
            arrayList2 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        return new m0f(str3, num2, strR, num3, str5, str6, str7, str8, str9, str10, str11, str12, str13, d2, num4, num6, i, str14, arrayList, num8, arrayList2, str4 != null, c0(v30Var, str2, str4, str), o0fVar.q, o7g.j0(num, o0fVar.r), 100663296);
    }

    public static final void e(String str, et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1963736598);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.H, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, i2 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            et5Var2 = et5Var;
            gjg.c(et5Var2, null, false, new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var2.k(zk4Var)).a.c, 0L, 0.0f, 0.0f, null, null, dok.o0, uu5Var2, (i2 >> 3) & 14, 998);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            et5Var2 = et5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var2, i, (byte) 3);
        }
    }

    public static final void e0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        oyc oycVar = qncVar.v;
        sncVar.getClass();
        Integer num = sncVar.u;
        ja3 ja3Var = null;
        if (sncVar.G()) {
            boolean z = ((rnc) oycVar.q.getValue()).a;
            String strF = sncVar.f();
            if (num != null) {
                i53.A(e9e.r(qncVar), null, null, new cnc(qncVar, strF, num.intValue(), z, null), 3);
                return;
            }
            return;
        }
        if (!sncVar.C()) {
            i53.A(e9e.r(qncVar), null, null, new lb1((Object) sncVar, (Object) qncVar, ((rnc) oycVar.q.getValue()).a, ja3Var, (byte) 8), 3);
            return;
        }
        boolean z2 = ((rnc) oycVar.q.getValue()).a;
        String strF2 = sncVar.f();
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = sncVar.v;
            if (num2 != null) {
                i53.A(e9e.r(qncVar), null, null, new bnc(qncVar, strF2, iIntValue, num2.intValue(), z2, null), 3);
            }
        }
    }

    public static final k1f e1(cze czeVar, lv4 lv4Var, Map map, LinkedHashMap linkedHashMap) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        String str6;
        map.getClass();
        linkedHashMap.getClass();
        rb9 rb9Var = (rb9) map.get(czeVar.b);
        String str7 = czeVar.b;
        Integer num2 = czeVar.c;
        if (rb9Var == null || (str = rb9Var.g) == null) {
            str = czeVar.g;
        }
        String str8 = str;
        Integer num3 = czeVar.i;
        String str9 = null;
        if (rb9Var != null) {
            str2 = rb9Var.m;
            str3 = rb9Var.n;
            str4 = rb9Var.i;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        oba obaVar = lv4Var != null ? new oba(lv4Var.c, lv4Var.d, lv4Var.l, lv4Var.i, lv4Var.h, null) : null;
        if (lv4Var == null || (str5 = lv4Var.h) == null) {
            str5 = czeVar.j;
        }
        String str10 = str5;
        Double d2 = czeVar.B;
        Integer num4 = czeVar.A;
        if (num4 != null) {
            num = num4;
        } else if (rb9Var != null) {
            num4 = rb9Var.o;
            num = num4;
        } else {
            num = null;
        }
        String str11 = rb9Var != null ? rb9Var.q : null;
        List list = (List) linkedHashMap.get(str7);
        if (list == null) {
            list = mp4.q;
        }
        List list2 = list;
        Integer num5 = czeVar.r;
        if (rb9Var != null) {
            str6 = rb9Var.j;
            str9 = rb9Var.g;
        } else {
            str6 = null;
        }
        return new k1f(str7, num2, str8, num3, str2, str3, str4, obaVar, str10, d2, num, str11, list2, num5, str6, jsh.t, str9 != null);
    }

    public static final void f(boolean z, et5 et5Var, float f, uu5 uu5Var, int i) {
        jw6 jw6VarH;
        int i2;
        uu5Var.k0(-986958986);
        int i3 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            if (z) {
                jw6VarH = gq4.S();
                i2 = R.string.favourited;
            } else {
                jw6VarH = cs4.H();
                i2 = R.string.favourite;
            }
            X(jw6VarH, ual.d0(i2, uu5Var), h1(z, uu5Var), et5Var, f, uu5Var, (i3 << 6) & 64512);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sfb(z, et5Var, f, i, (byte) 1);
        }
    }

    public static final sr9 f0(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        byte b2 = 1;
        int i3 = (i2 & 1) != 0 ? 0 : 150;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = bf3.a(0.0f);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        boolean zI = uu5Var.i(yzVar) | ((((i & 112) ^ 48) > 32 && uu5Var.e(i3)) || (i & 48) == 32);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            objT2 = new ji9(yzVar, i3, null, b2);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, woi.a);
        boolean zI2 = uu5Var.i(yzVar);
        Object objT3 = uu5Var.T();
        if (zI2 || objT3 == obj) {
            objT3 = new gb0(yzVar, (byte) 15);
            uu5Var.t0(objT3);
        }
        return ick.Z(sr9Var, (gt5) objT3);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    public static final m0f f1(p1f p1fVar, Map map, v30 v30Var, boolean z) {
        ?? arrayList;
        ArrayList arrayList2;
        p1fVar.getClass();
        int i = p1fVar.y;
        String str = p1fVar.A;
        String str2 = p1fVar.c;
        map.getClass();
        v30Var.getClass();
        String str3 = p1fVar.a;
        Integer num = p1fVar.b;
        String str4 = p1fVar.n;
        String strR = q6e.R(v30Var, str4 == null ? str2 : str4, str);
        Integer num2 = p1fVar.d;
        String str5 = p1fVar.e;
        String str6 = p1fVar.o;
        String str7 = p1fVar.p;
        String str8 = p1fVar.r;
        String str9 = p1fVar.v;
        String str10 = p1fVar.k;
        if (str10 == null) {
            str10 = p1fVar.w;
        }
        String str11 = p1fVar.i;
        String str12 = (String) map.get(p1fVar.a);
        Double d2 = p1fVar.f;
        Integer num3 = p1fVar.g;
        Integer num4 = p1fVar.h;
        if (num4 == null) {
            num4 = p1fVar.u;
        }
        Integer num5 = num4;
        int i2 = p1fVar.j;
        String str13 = p1fVar.s;
        String str14 = p1fVar.t;
        if (str14 != null) {
            List listM1 = xcg.m1(str14, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        Integer numValueOf = Integer.valueOf(i);
        String str15 = p1fVar.q;
        if (str15 != null) {
            List listM2 = xcg.m1(str15, new String[]{","}, 6);
            arrayList2 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        return new m0f(str3, num, strR, num2, str5, str6, str7, str8, str9, str10, str11, null, str12, d2, num3, num5, i2, str13, arrayList, numValueOf, arrayList2, str4 != null, c0(v30Var, str2, str4, str), p1fVar.l, o7g.j0(Integer.valueOf(i), p1fVar.m), z, p1fVar.B);
    }

    public static final void g(List list, gt5 gt5Var, gt5 gt5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(-1862104845);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object obj = (l76) uu5Var.k(x13.h);
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 12.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(1256922775);
            char c2 = 3;
            ArrayList arrayListD0 = ql2.D0(list, 3);
            int size = arrayListD0.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                List list2 = (List) arrayListD0.get(i3);
                char c3 = c2;
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                int i5 = size;
                ArrayList arrayList = arrayListD0;
                xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
                int i6 = i2;
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF1, e00Var, 1089369766, list2);
                while (itP.hasNext()) {
                    gc5 gc5Var = (gc5) itP.next();
                    uu5Var.f0(-100390299, gc5Var.a);
                    boolean zG = ((i6 & 112) == 32) | uu5Var.g(gc5Var);
                    Object objT = uu5Var.T();
                    e00 e00Var5 = e00Var;
                    Object obj2 = a13.a;
                    if (zG || objT == obj2) {
                        objT = new ly9((Object) gt5Var, (Object) gc5Var, (byte) 10);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    e00 e00Var6 = e00Var2;
                    boolean zI = uu5Var.i(obj) | ((i6 & 896) == 256) | uu5Var.g(gc5Var);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == obj2) {
                        objT2 = new zi9(obj, gt5Var2, gc5Var, (byte) 8);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var3 = (et5) objT2;
                    int i7 = i6;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    List list3 = list2;
                    h(gc5Var, et5Var2, et5Var3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), uu5Var, 0);
                    uu5Var.r(false);
                    obj = obj;
                    i6 = i7;
                    list2 = list3;
                    e00Var = e00Var5;
                    e00Var2 = e00Var6;
                }
                e00 e00Var7 = e00Var;
                e00 e00Var8 = e00Var2;
                Object obj3 = obj;
                int i8 = i6;
                uu5Var.r(false);
                uu5Var.i0(1089393292);
                int size2 = 3 - list2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    ayc.k(uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                }
                uu5Var.r(false);
                uu5Var.r(true);
                obj = obj3;
                i2 = i8;
                i3 = i4;
                c2 = c3;
                size = i5;
                arrayListD0 = arrayList;
                e00Var = e00Var7;
                e00Var2 = e00Var8;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 14, i, (Object) list, (Object) gt5Var, (Object) gt5Var2, (Object) sr9Var);
        }
    }

    public static final String g0(yhc yhcVar) {
        yhcVar.getClass();
        Object obj = yhcVar.e().get(0);
        obj.getClass();
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static final l1f g1(p1f p1fVar, lv4 lv4Var, Map map, v30 v30Var) {
        ?? arrayList;
        ArrayList arrayList2;
        String str = p1fVar.A;
        String str2 = p1fVar.c;
        map.getClass();
        v30Var.getClass();
        String str3 = p1fVar.a;
        Integer num = p1fVar.b;
        String str4 = p1fVar.n;
        String strR = q6e.R(v30Var, str4 == null ? str2 : str4, str);
        Integer num2 = p1fVar.d;
        String str5 = p1fVar.e;
        String str6 = p1fVar.o;
        String str7 = p1fVar.p;
        String str8 = p1fVar.r;
        oba obaVar = lv4Var != null ? new oba(lv4Var.c, lv4Var.d, lv4Var.l, lv4Var.i, lv4Var.h, lv4Var.r) : null;
        int i = p1fVar.x;
        int i2 = p1fVar.y;
        Double d2 = p1fVar.f;
        Integer num3 = p1fVar.g;
        Integer num4 = p1fVar.h;
        if (num4 == null) {
            num4 = p1fVar.u;
        }
        Integer num5 = num4;
        int i3 = p1fVar.j;
        String str9 = p1fVar.s;
        String str10 = p1fVar.t;
        if (str10 != null) {
            List listM1 = xcg.m1(str10, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        String str11 = p1fVar.v;
        String str12 = p1fVar.i;
        String str13 = p1fVar.k;
        if (str13 == null) {
            str13 = p1fVar.w;
        }
        String str14 = str13;
        String str15 = (String) map.get(p1fVar.a);
        String str16 = p1fVar.q;
        if (str16 != null) {
            List listM2 = xcg.m1(str16, new String[]{","}, 6);
            arrayList2 = new ArrayList();
            for (Object obj2 : listM2) {
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        boolean z = str4 != null;
        String strC0 = c0(v30Var, str2, str4, str);
        boolean z2 = p1fVar.l;
        boolean zJ0 = o7g.j0(Integer.valueOf(p1fVar.y), p1fVar.m);
        Integer num6 = p1fVar.z;
        return new l1f(str3, num, strR, num2, str5, str6, str7, str8, obaVar, i, i2, d2, num3, num5, i3, str9, arrayList, str11, str12, str14, str15, arrayList2, z, strC0, z2, zJ0, num6 != null ? num6.intValue() : 0);
    }

    public static final void h(gc5 gc5Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        gc5 gc5Var2 = gc5Var;
        uu5 uu5Var2 = uu5Var;
        String str = gc5Var2.a;
        uu5Var2.k0(-732435749);
        int i2 = i | (uu5Var2.g(gc5Var2) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) uu5Var2.k(st.b);
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            boolean z = gc5Var2.j;
            Integer num = gc5Var2.l;
            kpe kpeVarA = fpe.a(!e77.i(str, num != null ? String.valueOf(num.intValue()) : null) ? str : null, null, uu5Var2, 0, 2);
            sr9 sr9VarK = sr9Var.K(sr9Var2);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(kpeVarA) | ((i2 & 112) == 32);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new mk4(kpeVarA, et5Var, (byte) 6);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var2, (et5) objT, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK2 = d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false).K(kpeVarA.a);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var, 1.0f)), akd.n(uu5Var2).r, qt.e);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            wh9 wh9Var = z ? wh9.t : wh9.u;
            Integer num2 = gc5Var2.l;
            String str2 = gc5Var2.d;
            if (e77.i(str, num2 != null ? String.valueOf(num2.intValue()) : null)) {
                str = null;
            }
            String strR = e77.R(wh9Var, num2, str2, str, uu5Var, 0);
            uu5 uu5Var3 = uu5Var;
            if (strR == null || strR.length() == 0) {
                uu5Var3.i0(-489167099);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-489631262);
                hv6 hv6Var = new hv6(context);
                hv6Var.c = strR;
                qgl.a(hv6Var.a(), gc5Var2.b, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var, 1.0f)), s73.a, uu5Var, 1572864, 1976);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            String str3 = gc5Var2.a;
            boolean z3 = gc5Var2.j;
            rg1 rg1Var2 = xe8.w;
            yn1 yn1Var = yn1.a;
            r9g.d(str3, z3, tl8.G(leg.J0(yn1Var.a(pr9Var, rg1Var2), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var3, 0, 24);
            sr9 sr9VarW2 = v76.w(ttf.p(leg.F0(yn1Var.a(pr9Var, xe8.A), 4.0f), 18.0f), wl2.c(0.8f, akd.n(uu5Var3).p), khd.a);
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var3.U);
            scb scbVarM4 = uu5Var3.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarW2);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC3);
            tl8.P(e00Var2, uu5Var3, scbVarM4);
            tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF3);
            rs6.a(z ? wj7.G() : rqh.z(), null, ttf.p(pr9Var, 12.0f), akd.n(uu5Var3).q, uu5Var3, 432, 0);
            uu5Var3.r(true);
            uu5Var3.r(true);
            ayc.k(uu5Var3, ttf.h(pr9Var, 4.0f));
            gc5Var2 = gc5Var;
            String str4 = gc5Var2.b;
            t5h t5hVar = akd.o(uu5Var3).o;
            r4h.b(str4, ttf.f(pr9Var, 1.0f), akd.n(uu5Var3).o, null, 0L, null, po5.y, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 1572912, 24960, 109496);
            uu5Var2 = uu5Var;
            String str5 = gc5Var2.f;
            if (str5 == null) {
                uu5Var2.i0(938540992);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(938540993);
                r4h.b(str5, ttf.f(pr9Var, 1.0f), akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var2).o, uu5Var, 48, 24960, 109560);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((Object) gc5Var2, et5Var, et5Var2, (Object) sr9Var, i, (byte) 16);
        }
    }

    public static final gca h0(nmb nmbVar) {
        return rn3.P(nmbVar, 16);
    }

    public static final long h1(boolean z, uu5 uu5Var) {
        long j;
        if (z) {
            uu5Var.i0(1180961184);
            j = ((pl8) uu5Var.k(sl8.a)).a.a;
        } else {
            uu5Var.i0(1180962434);
            j = ((pl8) uu5Var.k(sl8.a)).a.q;
        }
        uu5Var.r(false);
        return j;
    }

    public static final void i(final int i, final int i2, final int i3, uu5 uu5Var, sr9 sr9Var) {
        int i4;
        final sr9 sr9Var2;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pg1 pg1Var = xe8.G;
        uu5Var.k0(-1863847389);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var3 = i5 != 0 ? pr9Var : sr9Var;
            sr9 sr9VarH0 = leg.H0(sr9Var3, 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            sr9 sr9Var4 = sr9Var3;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(-828065363);
            int i6 = 0;
            while (i6 < i) {
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                int i7 = i6;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                uu5Var.i0(-1652400645);
                int i8 = 0;
                while (i8 < 3) {
                    xj7 xj7Var = new xj7(1.0f, true);
                    int i9 = i8;
                    bo2 bo2VarA2 = zn2.a(new ee0(6.0f, true, new ds()), pg1Var, uu5Var, 6);
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, bo2VarA2);
                    tl8.P(e00Var3, uu5Var, scbVarM3);
                    tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF2);
                    P(d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false), 8.0f, uu5Var, 54, 0);
                    P(ttf.h(ttf.f(pr9Var, 0.8f), 12.0f), 0.0f, uu5Var, 6, 2);
                    uu5Var.r(true);
                    i8 = i9 + 1;
                }
                uu5Var.r(false);
                uu5Var.r(true);
                i6 = i7 + 1;
            }
            uu5Var.r(false);
            uu5Var.r(true);
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: rfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    vbb.i(i, iK, i3, (uu5) obj, sr9Var2);
                    return woi.a;
                }
            };
        }
    }

    public static final jw6 i0() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(12.0f, 12.0f));
        arrayList.add(new f7b(-3.2f, 0.0f));
        arrayList.add(new b7b(3.2f, 3.2f, 0.0f, true, true, 6.4f, 0.0f));
        arrayList.add(new b7b(3.2f, 3.2f, 0.0f, true, true, -6.4f, 0.0f));
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(9.0f, 2.0f, 7.17f, 4.0f);
        q6bVarE.h(4.0f, 4.0f);
        q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarE.o(12.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(16.0f);
        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarE.h(22.0f, 6.0f);
        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarE.g(-3.17f);
        cg5.x(q6bVarE, 15.0f, 2.0f, 9.0f, 2.0f);
        q6bVarE.j(12.0f, 17.0f);
        q6bVarE.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        q6bVarE.m(2.24f, -5.0f, 5.0f, -5.0f);
        q6bVarE.m(5.0f, 2.24f, 5.0f, 5.0f);
        q6bVarE.m(-2.24f, 5.0f, -5.0f, 5.0f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar2);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final void j(fc5 fc5Var, gt5 gt5Var, ad5 ad5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(300303566);
        int i2 = i | (uu5Var.e(fc5Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = uu5Var.k(x13.j) == eh7.t;
            ad5Var.getClass();
            boolean zBooleanValue = ((Boolean) ad5Var.e.getValue()).booleanValue();
            float fT = 0.0f;
            boolean z2 = z;
            ws4 ws4Var = fc5.v;
            if (!zBooleanValue && ad5Var.c > 0.0f) {
                fT = zsk.t(zsk.t(((-((Number) ad5Var.b.d()).floatValue()) / ad5Var.c) * (z2 ? -1.0f : 1.0f), -fc5Var.ordinal(), bn1.G(ws4Var) - fc5Var.ordinal()), -1.0f, 1.0f);
            }
            mbc.d(ws4Var, fc5Var, gt5Var, new np6((byte) 6), ttf.f(sr9Var, 1.0f), 0, fT, 0.0f, 0.0f, uu5Var, (i2 << 3) & 1008, 864);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 15, i, (Object) fc5Var, (Object) gt5Var, (Object) ad5Var, (Object) sr9Var);
        }
    }

    public static final jw6 j0() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Outlined.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(14.0f, 10.0f);
        q6bVar.f(3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(11.0f);
        q6bVar.n(10.0f);
        q6bVar.c();
        q6bVar.j(14.0f, 6.0f);
        q6bVar.f(3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(11.0f);
        q6bVar.n(6.0f);
        q6bVar.c();
        q6bVar.j(18.0f, 14.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(4.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(4.0f);
        q6bVar.o(4.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(18.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 16.0f);
        q6bVar.g(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(3.0f);
        q6bVar.n(16.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final void k(ne6 ne6Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        String str;
        uu5Var.k0(-1108057243);
        int i2 = i | (uu5Var.i(ne6Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f));
            long jG = qf2.g(wl2.c(0.5f, akd.n(uu5Var).r), uu5Var);
            dl6 dl6Var = qt.e;
            sr9 sr9VarF0 = leg.F0(v76.w(sr9VarH, jG, dl6Var), 12.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.t(pr9Var, 80.0f), false)), akd.n(uu5Var).r, dl6Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            zr4.h(ne6Var, null, yn1.a.b(pr9Var), uu5Var, (i2 & 14) | 48);
            uu5Var.r(true);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            String str2 = "";
            if (!z ? (str = ne6Var.k) != null : (str = ne6Var.g) != null) {
                str2 = str;
            }
            sr9Var2 = pr9Var;
            r4h.b(str2, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, 1572864, 24960, 110526);
            uu5 uu5Var3 = uu5Var;
            Integer num = ne6Var.m;
            Integer num2 = ne6Var.n;
            if (z || num == null || num2 == null) {
                uu5Var3.i0(1328584567);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1328352532);
                r4h.b(lt4.x(num.intValue(), num2.intValue()), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var, 0, 0, 131066);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            uu5 uu5Var4 = uu5Var3;
            r4h.b(jz1.A(ne6Var.b, ual.d0(R.string.watch_date_unknown, uu5Var3)), null, wl2.c(0.7f, akd.n(uu5Var3).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var4, 0, 0, 131066);
            uu5Var2 = uu5Var4;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) ne6Var, z, (Object) sr9Var2, i, (byte) 13);
        }
    }

    public static final float k0(uu5 uu5Var) {
        WeakHashMap weakHashMap = mak.w;
        return nal.c(e9e.j(uu5Var).e, uu5Var).a() + 80.0f + 0.0f;
    }

    public static final void l(mui muiVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Integer num;
        yyh yyhVar;
        yyh yyhVar2;
        e00 e00Var;
        String strL;
        yyh yyhVar3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1885771832);
        int i2 = i | (uu5Var2.i(muiVar) ? 4 : 2) | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f));
            long jG = qf2.g(wl2.c(0.5f, akd.n(uu5Var2).r), uu5Var2);
            dl6 dl6Var = qt.e;
            sr9 sr9VarF0 = leg.F0(v76.w(sr9VarH, jG, dl6Var), 12.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var2, xhdVarA);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var2, sr9VarF1);
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.t(pr9Var, 80.0f), false)), akd.n(uu5Var2).r, dl6Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, wa9VarC);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF2);
            boolean zG = muiVar.g();
            hai haiVar = muiVar.g;
            l1i l1iVar = muiVar.e;
            wh9 wh9Var = zG ? wh9.t : wh9.u;
            if (l1iVar == null || (yyhVar3 = l1iVar.c) == null || (num = yyhVar3.d) == null) {
                num = (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d;
            }
            String strA = muiVar.a();
            Integer numValueOf2 = ((l1iVar == null || (yyhVar2 = l1iVar.c) == null) && (haiVar == null || (yyhVar2 = haiVar.c) == null)) ? null : Integer.valueOf(yyhVar2.a);
            String strP = e77.P(wh9Var, num, strA, numValueOf2 != null ? String.valueOf(numValueOf2.intValue()) : null, uu5Var2, 0);
            if (strP == null || strP.length() == 0) {
                e00Var = e00Var5;
                uu5Var2.i0(1805063680);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1804712915);
                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                hv6Var.c = strP;
                e00Var = e00Var5;
                qgl.a(hv6Var.a(), null, yn1.a.b(pr9Var), s73.a, uu5Var2, 1572912, 1976);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var4, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF3);
            if (muiVar.g()) {
                uu5Var2.i0(1495209973);
                strL = l1iVar != null ? l1iVar.a : null;
                if (strL == null) {
                    strL = cg5.l(uu5Var2, 1433706552, R.string.unknown_title, uu5Var2, false);
                } else {
                    uu5Var2.i0(1433705901);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1495314102);
                strL = haiVar != null ? haiVar.a : null;
                if (strL == null) {
                    strL = cg5.l(uu5Var2, 1433709880, R.string.unknown_title, uu5Var2, false);
                } else {
                    uu5Var2.i0(1433709260);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            }
            r4h.b(strL, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).k, uu5Var, 1572864, 24960, 110526);
            uu5 uu5Var3 = uu5Var;
            ixh ixhVar = muiVar.f;
            if (!muiVar.f() || ixhVar == null) {
                uu5Var3.i0(1495942224);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1495707306);
                r4h.b(lt4.x(ixhVar.a, ixhVar.b), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var, 0, 0, 131066);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            r4h.b(jz1.A(muiVar.b, ual.d0(R.string.watch_date_unknown, uu5Var3)), null, wl2.c(0.7f, akd.n(uu5Var3).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(muiVar, sr9Var2, i, (byte) 15);
        }
    }

    public static cqc l0() {
        return cqc.d;
    }

    public static final void m(final jtd jtdVar, final do7 do7Var, final float f, float f2, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var, uu5 uu5Var, final int i) {
        gt5 gt5Var5;
        et5 et5Var2;
        float f3;
        uu5 uu5Var2 = uu5Var;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(587306396);
        int i2 = (uu5Var2.g(jtdVar) ? 4 : 2) | i | (uu5Var2.g(do7Var) ? 32 : 16) | (uu5Var2.d(f) ? 256 : 128) | (uu5Var2.d(f2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.i(gt5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.i(gt5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var2.i(gt5Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            gt5Var5 = gt5Var4;
            i2 |= uu5Var2.i(gt5Var5) ? 8388608 : 4194304;
        } else {
            gt5Var5 = gt5Var4;
        }
        if ((100663296 & i) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var2.i(et5Var2) ? 67108864 : 33554432;
        } else {
            et5Var2 = et5Var;
        }
        if (uu5Var2.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String str = jtdVar.a;
            v2 v2Var = jtdVar.k;
            if (!xcg.X0(str) || v2Var.isEmpty()) {
                boolean zX0 = xcg.X0(jtdVar.a);
                yn1 yn1Var = yn1.a;
                if (zX0) {
                    uu5Var2.i0(-1460587545);
                    String strD0 = ual.d0(R.string.search_initial_state, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, f0(0, 1, uu5Var2, yn1Var.a(pr9Var, rg1Var)), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else if (jtdVar.o.isEmpty()) {
                    uu5Var2.i0(-1460189970);
                    String strD1 = ual.d0(R.string.search_library_empty, uu5Var2);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, f0(0, 1, uu5Var2, leg.H0(yn1Var.a(pr9Var, rg1Var), 32.0f, 0.0f, 2)), ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.j, uu5Var, 0, 0, 130040);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1459675587);
                    f3 = f2;
                    ck7.d(jtdVar.o, gt5Var, gt5Var2, leg.M(0.0f, f + 8.0f + 0.0f, 0.0f, f3, 5), null, do7Var, uu5Var2, ((i2 >> 9) & 1008) | ((i2 << 12) & 458752));
                    uu5Var2.r(false);
                }
                f3 = f2;
            } else {
                uu5Var2.i0(-1461227478);
                List listY1 = ql2.y1(v2Var);
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new pid((byte) 27);
                    uu5Var2.t0(objT);
                }
                gt5 gt5Var6 = (gt5) objT;
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new pid((byte) 28);
                    uu5Var2.t0(objT2);
                }
                int i3 = (i2 & 896) | 14155824;
                int i4 = i2 >> 9;
                U(listY1, dvf.t, f, gt5Var3, gt5Var5, et5Var2, gt5Var6, (gt5) objT2, uu5Var, i3 | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                f3 = f2;
            }
            uu5Var2.r(true);
        } else {
            f3 = f2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final float f4 = f3;
            f0dVarW.d = new ut5() { // from class: dtd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vbb.m(jtdVar, do7Var, f, f4, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void m0(qnc qncVar, snc sncVar) {
        qncVar.getClass();
        m62 m62Var = qncVar.l;
        sncVar.getClass();
        if (!sncVar.C()) {
            m62Var.a(new q52(new t82(sncVar.g, sncVar.q, sncVar.a, sncVar.c, sncVar.k, sncVar.l)), e9e.r(qncVar));
            return;
        }
        String strF = sncVar.f();
        Integer num = sncVar.u;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = sncVar.v;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                String str = sncVar.a;
                String str2 = sncVar.y;
                m62Var.a(new q52(new s82(iIntValue, iIntValue2, sncVar.g, sncVar.x, str, strF, str2 != null ? lra.p(str2, " - ", lt4.x(iIntValue, iIntValue2)) : sncVar.c, sncVar.k, sncVar.l)), e9e.r(qncVar));
            }
        }
    }

    public static final void n(int i, uu5 uu5Var) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        qg1 qg1Var = xe8.D;
        uu5Var.k0(-1731662785);
        if (uu5Var.Y(i & 1, i != 0)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, fD + 56.0f + 0.0f, 0.0f, 0.0f, 13);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 16.0f);
            xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), qg1Var, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA);
            tl8.P(e00Var3, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            P(d26.f(0.6666667f, ttf.t(pr9Var, 120.0f), false), 12.0f, uu5Var, 54, 0);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA2);
            tl8.P(e00Var3, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF2);
            P(ttf.h(ttf.f(pr9Var, 0.7f), 26.0f), 0.0f, uu5Var, 6, 2);
            P(ttf.h(ttf.f(pr9Var, 0.5f), 16.0f), 0.0f, uu5Var, 6, 2);
            P(ttf.h(ttf.f(pr9Var, 0.6f), 14.0f), 0.0f, uu5Var, 6, 2);
            P(ttf.h(ttf.f(pr9Var, 0.4f), 14.0f), 0.0f, uu5Var, 6, 2);
            uu5Var.r(true);
            uu5Var.r(true);
            sr9 sr9VarG1 = leg.G0(pr9Var, 16.0f, 12.0f);
            bo2 bo2VarA3 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA3);
            tl8.P(e00Var3, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF3);
            uu5Var.i0(-1990287086);
            for (int i2 = 0; i2 < 3; i2++) {
                P(ttf.h(ttf.f(pr9Var, 1.0f), 12.0f), 0.0f, uu5Var, 6, 2);
            }
            uu5Var.r(false);
            P(ttf.h(ttf.f(pr9Var, 0.6f), 12.0f), 0.0f, uu5Var, 6, 2);
            uu5Var.r(true);
            sr9 sr9VarG2 = leg.G0(pr9Var, 16.0f, 16.0f);
            xhd xhdVarA2 = uhd.a(new ee0(24.0f, true, new ds()), qg1Var, uu5Var, 6);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarG2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA2);
            tl8.P(e00Var3, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF4);
            uu5Var.i0(1078724861);
            Iterator it = bn1.O(new cf4(24.0f), new cf4(52.0f), new cf4(44.0f), new cf4(120.0f)).iterator();
            while (it.hasNext()) {
                P(ttf.h(ttf.t(pr9Var, ((cf4) it.next()).q), 20.0f), 4.0f, uu5Var, 48, 0);
            }
            uu5Var.r(false);
            uu5Var.r(true);
            i(2, 6, 2, uu5Var, null);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new adb(i, (byte) 8);
        }
    }

    public static final boolean n0(v82 v82Var, snc sncVar) {
        v82Var.getClass();
        sncVar.getClass();
        if (!sncVar.C()) {
            return v82Var.c(sncVar.a);
        }
        d92 d92VarB = v82Var.b(sncVar.f());
        if (d92VarB == null) {
            return false;
        }
        int i = d92VarB.b;
        Integer num = sncVar.u;
        if (num != null && i == num.intValue()) {
            int i2 = d92VarB.c;
            Integer num2 = sncVar.v;
            if (num2 != null && i2 == num2.intValue()) {
                return true;
            }
        }
        return false;
    }

    public static final void o(boolean z, et5 et5Var, float f, uu5 uu5Var, int i) {
        jw6 jw6VarB;
        uu5Var.k0(1982322226);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (z) {
                jw6VarB = gk7.w();
            } else {
                jw6VarB = yg7.e;
                if (jw6VarB == null) {
                    iw6 iw6Var = new iw6("Filled.NotificationsNone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVarI = tb2.i(12.0f, 22.0f);
                    q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarI.g(-4.0f);
                    q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVarI.c();
                    q6bVarI.j(18.0f, 16.0f);
                    q6bVarI.o(-5.0f);
                    q6bVarI.e(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
                    q6bVarI.h(13.5f, 4.0f);
                    q6bVarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                    q6bVarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
                    q6bVarI.o(0.68f);
                    q6bVarI.d(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                    q6bVarI.o(5.0f);
                    q6bVarI.i(-2.0f, 2.0f);
                    q6bVarI.o(1.0f);
                    q6bVarI.g(16.0f);
                    q6bVarI.o(-1.0f);
                    q6bVarI.i(-2.0f, -2.0f);
                    q6bVarI.c();
                    q6bVarI.j(16.0f, 17.0f);
                    q6bVarI.h(8.0f, 17.0f);
                    q6bVarI.o(-6.0f);
                    q6bVarI.e(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
                    q6bVarI.m(4.0f, 2.02f, 4.0f, 4.5f);
                    q6bVarI.o(6.0f);
                    q6bVarI.c();
                    iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    yg7.e = jw6VarB;
                }
            }
            X(jw6VarB, ual.d0(z ? R.string.cd_person_notify_on : R.string.cd_person_notify_off, uu5Var), h1(z, uu5Var), et5Var, f, uu5Var, (i2 << 6) & 64512);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sfb(z, et5Var, f, i, (byte) 0);
        }
    }

    public static final boolean o0(String str) {
        Long lI0;
        str.getClass();
        String strF1 = xcg.f1(str, "#");
        int length = strF1.length();
        if (length != 6) {
            lI0 = length != 8 ? null : edg.I0(16, strF1);
        } else {
            lI0 = edg.I0(16, "FF".concat(strF1));
        }
        if (lI0 != null) {
            long jLongValue = lI0.longValue();
            if (zsk.t((float) ((p0(0, jLongValue) * 0.0722d) + (p0(8, jLongValue) * 0.7152d) + (p0(16, jLongValue) * 0.2126d)), 0.0f, 1.0f) <= 0.5f) {
                return true;
            }
        }
        return false;
    }

    public static final void p(bgb bgbVar, do7 do7Var, ea6 ea6Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, gt5 gt5Var5, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1538127259);
        int i3 = i | (uu5Var.g(bgbVar) ? 4 : 2) | (uu5Var.g(do7Var) ? 32 : 16) | (uu5Var.g(ea6Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var2) ? 16384 : 8192) | (uu5Var.i(gt5Var3) ? 131072 : 65536) | (uu5Var.i(gt5Var4) ? 1048576 : 524288) | (uu5Var.i(gt5Var5) ? 8388608 : 4194304);
        final byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 4793491) != 4793490)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new mzf();
                uu5Var.t0(objT);
            }
            mzf mzfVar = (mzf) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = new ad5(hc3Var);
                uu5Var.t0(objT3);
            }
            final ad5 ad5Var = (ad5) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = new gt5() { // from class: qfb
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        ad5 ad5Var2 = ad5Var;
                        switch (b3) {
                            case 0:
                                xcd xcdVar = (xcd) obj2;
                                xcdVar.getClass();
                                xcdVar.w(((Number) ad5Var2.b.d()).floatValue());
                                break;
                            default:
                                ad5Var2.c = (int) (((a57) obj2).a >> 32);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT4);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT4);
            sr9 sr9VarB = d26.B(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, 6);
            fc5 fc5Var = bgbVar.f;
            int i4 = i3 & 7168;
            boolean z = i4 == 2048;
            Object objT5 = uu5Var.T();
            if (z || objT5 == obj) {
                objT5 = new u65(gt5Var, (byte) 13);
                uu5Var.t0(objT5);
            }
            gt5 gt5Var6 = (gt5) objT5;
            boolean z2 = uu5Var.k(x13.j) == eh7.t;
            float fY0 = ((w04) uu5Var.k(x13.e)).y0(64.0f);
            e4a e4aVarN = tl8.N(fc5Var, uu5Var);
            e4a e4aVarN2 = tl8.N(gt5Var6, uu5Var);
            Object objT6 = uu5Var.T();
            if (objT6 == obj) {
                final byte b3 = 1;
                objT6 = new gt5() { // from class: qfb
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        ad5 ad5Var2 = ad5Var;
                        switch (b4) {
                            case 0:
                                xcd xcdVar = (xcd) obj2;
                                xcdVar.getClass();
                                xcdVar.w(((Number) ad5Var2.b.d()).floatValue());
                                break;
                            default:
                                ad5Var2.c = (int) (((a57) obj2).a >> 32);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT6);
            }
            sr9 sr9VarK = d77.k(sr9VarB, (gt5) objT6);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Float fValueOf = Float.valueOf(fY0);
            boolean zG = uu5Var.g(e4aVarN) | uu5Var.h(z2) | uu5Var.d(fY0) | uu5Var.g(e4aVarN2);
            Object objT7 = uu5Var.T();
            if (zG || objT7 == obj) {
                objT7 = new agb(ad5Var, z2, fY0, e4aVarN, e4aVarN2);
                uu5Var.t0(objT7);
            }
            sr9 sr9VarC = rjg.c(sr9VarK, boolValueOf, fValueOf, (PointerInputEventHandler) objT7);
            s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 32.0f, 7);
            boolean zD = ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | uu5Var.d(fD) | (i4 == 2048) | ((29360128 & i3) == 8388608) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072);
            Object objT8 = uu5Var.T();
            if (zD || objT8 == obj) {
                i2 = i3;
                Object sn2Var = new sn2(bgbVar, fD, gt5Var4, gt5Var, gt5Var5, ad5Var, ea6Var, sr9VarZ, mzfVar, gt5Var2, gt5Var3);
                uu5Var.t0(sn2Var);
                objT8 = sn2Var;
            } else {
                i2 = i3;
            }
            gk7.b(sr9VarC, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT8, uu5Var, (i2 & 112) | 384, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(bgbVar, do7Var, ea6Var, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, i, (byte) 7);
        }
    }

    public static final double p0(int i, long j) {
        double d2 = ((j >> i) & 255) / 255.0f;
        return d2 >= 0.04045d ? Math.pow((d2 * 0.9478672985781991d) + 0.05213270142180095d, 2.4d) : d2 * 0.07739938080495357d;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:175:0x060d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0630  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25, types: [int] */
    /* JADX WARN: Type inference failed for: r14v26 */
    public static final void q(et5 et5Var, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, gt5 gt5Var2, igb igbVar, qnc qncVar, fj3 fj3Var, uu5 uu5Var, int i) {
        qnc qncVar2;
        fj3 fj3Var2;
        int i2;
        fj3 fj3Var3;
        qnc qncVar3;
        hc3 hc3Var;
        int i3;
        e4a e4aVar;
        uu5 uu5Var2;
        ea6 ea6Var;
        String str;
        et5 et5Var2;
        et5 et5Var3;
        et5 et5Var4;
        Boolean boolValueOf;
        igb igbVar2;
        jy1 jy1Var;
        boolean z;
        qnc qncVar4;
        fj3 fj3Var4;
        ?? r14;
        et5 et5Var5;
        uu5 uu5Var3 = uu5Var;
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var3.k0(423317025);
        int i4 = i | (uu5Var3.i(et5Var) ? 4 : 2) | (uu5Var3.i(ut5Var) ? 32 : 16) | (uu5Var3.i(ut5Var2) ? 256 : 128) | (uu5Var3.i(gt5Var) ? 2048 : 1024) | (uu5Var3.i(gt5Var2) ? 16384 : 8192) | (uu5Var3.i(igbVar) ? 131072 : 65536) | 4718592;
        if (uu5Var3.Y(i4 & 1, (4793491 & i4) != 4793490)) {
            uu5Var3.d0();
            if ((i & 1) == 0 || uu5Var3.D()) {
                wzi wziVarA = zl9.a(uu5Var3);
                zk4 zk4Var = zl9.a;
                qnc qncVar5 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA), uu5Var3);
                wzi wziVarA2 = zl9.a(uu5Var3);
                i2 = i4 & (-33030145);
                fj3Var3 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA2), uu5Var3);
                qncVar3 = qncVar5;
            } else {
                uu5Var3.b0();
                i2 = i4 & (-33030145);
                qncVar3 = qncVar;
                fj3Var3 = fj3Var;
            }
            uu5Var3.s();
            e4a e4aVarB = zsk.B(igbVar.n, uu5Var3);
            Context context = (Context) uu5Var3.k(st.b);
            l6g l6gVar = x13.e;
            w04 w04Var = (w04) uu5Var3.k(l6gVar);
            Object objT = uu5Var3.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = jn4.B(uu5Var3);
                uu5Var3.t0(objT);
            }
            hc3 hc3Var2 = (hc3) objT;
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var3).f, uu5Var3).d();
            a6a a6aVar = (a6a) uu5Var3.k(rh9.a);
            Object objT2 = uu5Var3.T();
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            int i5 = i2 & 112;
            int i6 = i2 & 896;
            int i7 = i2;
            boolean zI = uu5Var3.i(hc3Var2) | uu5Var3.i(igbVar) | uu5Var3.i(context) | uu5Var3.i(a6aVar) | (i5 == 32) | (i6 == 256);
            Object objT3 = uu5Var3.T();
            if (zI || objT3 == jy1Var2) {
                hc3Var = hc3Var2;
                i3 = i5;
                e4aVar = e4aVar2;
                objT3 = new ru0(hc3Var, e4aVar, igbVar, context, a6aVar, ut5Var, ut5Var2, (byte) 3);
                context = context;
                uu5Var3.t0(objT3);
            } else {
                e4aVar = e4aVar2;
                hc3Var = hc3Var2;
                i3 = i5;
            }
            gt5 gt5Var3 = (gt5) objT3;
            boolean zI2 = uu5Var3.i(hc3Var) | uu5Var3.i(igbVar) | (i3 == 32) | (i6 == 256) | ((i7 & 7168) == 2048) | uu5Var3.i(context);
            Object objT4 = uu5Var3.T();
            if (zI2 || objT4 == jy1Var2) {
                ru0 ru0Var = new ru0(hc3Var, e4aVar, igbVar, ut5Var, ut5Var2, gt5Var, context, (byte) 4);
                uu5Var3.t0(ru0Var);
                objT4 = ru0Var;
            }
            gt5 gt5Var4 = (gt5) objT4;
            byte b2 = 3;
            do7 do7VarA = fo7.a(0, 3, uu5Var3);
            ea6 ea6VarQ = n86.q(uu5Var3);
            float fY0 = w04Var.y0(220.0f);
            Object objT5 = uu5Var3.T();
            if (objT5 == jy1Var2) {
                objT5 = gzf.a(new kd9(do7VarA, fY0, (byte) 4));
                uu5Var3.t0(objT5);
            }
            d5g d5gVar = (d5g) objT5;
            Object objT6 = uu5Var3.T();
            if (objT6 == jy1Var2) {
                objT6 = gzf.a(new qa(fY0, d5gVar, b2));
                uu5Var3.t0(objT6);
            }
            d5g d5gVar2 = (d5g) objT6;
            float fY1 = w04Var.y0(48.0f);
            float fY2 = w04Var.y0(24.0f);
            boolean zD = uu5Var3.d(fY1) | uu5Var3.d(fY2);
            Object objT7 = uu5Var3.T();
            if (zD || objT7 == jy1Var2) {
                objT7 = new pa1(fY1, fY2, d5gVar);
                uu5Var3.t0(objT7);
            }
            et5 et5Var6 = (et5) objT7;
            boolean zG = uu5Var3.g(do7VarA);
            Object objT8 = uu5Var3.T();
            if (zG || objT8 == jy1Var2) {
                objT8 = gzf.a(new i52(do7VarA, (byte) 10));
                uu5Var3.t0(objT8);
            }
            d5g d5gVar3 = (d5g) objT8;
            zk4 zk4Var2 = sl8.a;
            long j = ((pl8) uu5Var3.k(zk4Var2)).a.a;
            boolean zG2 = uu5Var3.g(((bgb) e4aVarB.getValue()).c()) | uu5Var3.e(((Number) d5gVar3.getValue()).intValue()) | uu5Var3.f(j);
            Object objT9 = uu5Var3.T();
            if (zG2 || objT9 == jy1Var2) {
                objT9 = ((bgb) e4aVarB.getValue()).c().isEmpty() ? new k3b(new wl2(-64710459772633088L), new wl2(-65828594378604544L)) : nn2.a(((Number) d5gVar3.getValue()).intValue(), j);
                uu5Var3.t0(objT9);
            }
            k3b k3bVar = (k3b) objT9;
            long j2 = ((wl2) k3bVar.q).a;
            long j3 = ((wl2) k3bVar.t).a;
            zz zzVarA = lsf.a(j2, ayc.o0(500, 0, null, 6), "hazeColor", uu5Var, 432, 8);
            zz zzVarA2 = lsf.a(j3, ayc.o0(500, 0, null, 6), "gradientBottom", uu5Var, 432, 8);
            Object objT10 = uu5Var.T();
            Object obj = objT10;
            if (objT10 == jy1Var2) {
                f4b f4bVarB = tl8.B(null);
                uu5Var.t0(f4bVarB);
                obj = f4bVarB;
            }
            e4a e4aVar3 = (e4a) obj;
            boolean zI3 = uu5Var.i(hc3Var) | uu5Var.i(r3);
            Object objT11 = uu5Var.T();
            Object obj2 = objT11;
            if (zI3 || objT11 == jy1Var2) {
                sm4 sm4Var = new sm4((Object) hc3Var, r3, (Object) e4aVar3, (byte) 26);
                uu5Var.t0(sm4Var);
                obj2 = sm4Var;
            }
            gt5 gt5Var5 = (gt5) obj2;
            boolean zG3 = uu5Var.g(e4aVarB) | uu5Var.i(context);
            Object objT12 = uu5Var.T();
            Object obj3 = objT12;
            if (zG3 || objT12 == jy1Var2) {
                b08 b08Var = new b08((byte) 2, e4aVarB, context);
                uu5Var.t0(b08Var);
                obj3 = b08Var;
            }
            et5 et5Var7 = (et5) obj3;
            boolean zG4 = uu5Var.g(e4aVarB) | uu5Var.i(fj3Var3);
            Object objT13 = uu5Var.T();
            Object obj4 = objT13;
            if (zG4 || objT13 == jy1Var2) {
                l08 l08Var = new l08(e4aVarB, fj3Var3, (byte) 2);
                uu5Var.t0(l08Var);
                obj4 = l08Var;
            }
            et5 et5Var8 = (et5) obj4;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            hc3 hc3Var3 = hc3Var;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, v76.v(n86.l(yn1.a.b(pr9Var), ea6VarQ, -2.0f, uu5Var), eze.a(((pl8) uu5Var.k(zk4Var2)).a.n, new lfb(zzVarA, zzVarA2, (byte) 0), uu5Var, 0), null, 6));
            k3b k3bVar2 = new k3b(Boolean.valueOf(((bgb) e4aVarB.getValue()).a), ((bgb) e4aVarB.getValue()).b);
            Object objT14 = uu5Var.T();
            Object obj5 = objT14;
            if (objT14 == jy1Var2) {
                wva wvaVar = new wva((byte) 13);
                uu5Var.t0(wvaVar);
                obj5 = wvaVar;
            }
            fj3 fj3Var5 = fj3Var3;
            rn3.b(k3bVar2, null, (gt5) obj5, null, "content", null, ul8.N(-2132461240, new w31((Object) igbVar, (Object) do7VarA, (Object) ea6VarQ, (qt5) gt5Var3, (qt5) gt5Var5, gt5Var2, gt5Var4, e4aVarB, (byte) 4), uu5Var), uu5Var, 1597824, 42);
            byte b3 = 5;
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                uu5Var.i0(-324169230);
                float fY3 = ((w04) uu5Var.k(l6gVar)).y0(48.0f);
                long j4 = ((pl8) uu5Var.k(zk4Var2)).a.n;
                boolean zG5 = uu5Var.g(do7VarA) | uu5Var.d(fY3);
                Object objT15 = uu5Var.T();
                Object obj6 = objT15;
                if (zG5 || objT15 == jy1Var2) {
                    kd9 kd9Var = new kd9(do7VarA, fY3, b3);
                    uu5Var.t0(kd9Var);
                    obj6 = kd9Var;
                }
                n86.e(j4, (et5) obj6, null, ea6VarQ, 56.0f, uu5Var, 24576, 4);
                ea6Var = ea6VarQ;
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                ea6Var = ea6VarQ;
                uu5Var2.i0(-323749273);
                uu5Var2.r(false);
            }
            teb tebVar = ((bgb) e4aVarB.getValue()).c;
            if (tebVar == null || (str = tebVar.b) == null) {
                str = "";
            }
            teb tebVar2 = ((bgb) e4aVarB.getValue()).c;
            String str2 = tebVar2 != null ? tebVar2.k : null;
            float fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
            long j5 = ((wl2) zzVarA.getValue()).a;
            boolean z2 = ((bgb) e4aVarB.getValue()).m;
            teb tebVar3 = ((bgb) e4aVarB.getValue()).c;
            if ((tebVar3 != null ? dbb.O(tebVar3) : null) != null) {
                uu5Var2.i0(-323142448);
                boolean zI4 = uu5Var2.i(igbVar);
                Object objT16 = uu5Var2.T();
                if (zI4 || objT16 == jy1Var2) {
                    objT16 = new kfb(igbVar, (byte) 4);
                    uu5Var2.t0(objT16);
                }
                et5Var2 = (et5) objT16;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-323051773);
                uu5Var2.r(false);
                et5Var2 = null;
            }
            boolean z3 = ((bgb) e4aVarB.getValue()).q;
            bgb bgbVar = (bgb) e4aVarB.getValue();
            if (bgbVar.p) {
                teb tebVar4 = bgbVar.c;
                if ((tebVar4 != null ? dbb.C(tebVar4) : null) != null) {
                    uu5Var2.i0(-322912211);
                    boolean zI5 = uu5Var2.i(igbVar);
                    Object objT17 = uu5Var2.T();
                    if (zI5 || objT17 == jy1Var2) {
                        objT17 = new kfb(igbVar, (byte) 5);
                        uu5Var2.t0(objT17);
                    }
                    et5Var3 = (et5) objT17;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-322818653);
                    uu5Var2.r(false);
                    et5Var3 = null;
                }
            } else {
                uu5Var2.i0(-322818653);
                uu5Var2.r(false);
                et5Var3 = null;
            }
            boolean z4 = ((bgb) e4aVarB.getValue()).k != null;
            String str3 = str;
            bgb bgbVar2 = (bgb) e4aVarB.getValue();
            String str4 = str2;
            if (bgbVar2.o) {
                teb tebVar5 = bgbVar2.c;
                if ((tebVar5 != null ? dbb.C(tebVar5) : null) != null) {
                    uu5Var2.i0(-322692049);
                    boolean zI6 = uu5Var2.i(igbVar);
                    Object objT18 = uu5Var2.T();
                    if (zI6 || objT18 == jy1Var2) {
                        objT18 = new kfb(igbVar, (byte) 6);
                        uu5Var2.t0(objT18);
                    }
                    uu5Var2.r(false);
                    et5Var4 = (et5) objT18;
                } else {
                    uu5Var2.i0(-322600413);
                    uu5Var2.r(false);
                    et5Var4 = null;
                }
            } else {
                uu5Var2.i0(-322600413);
                uu5Var2.r(false);
                et5Var4 = null;
            }
            bgb bgbVar3 = (bgb) e4aVarB.getValue();
            if (bgbVar3.n) {
                teb tebVar6 = bgbVar3.c;
                if ((tebVar6 != null ? dbb.C(tebVar6) : null) == null) {
                    et5Var8 = null;
                }
            } else {
                et5Var8 = null;
            }
            teb tebVar7 = ((bgb) e4aVarB.getValue()).c;
            Integer numC = tebVar7 != null ? dbb.C(tebVar7) : null;
            if (numC == null) {
                uu5Var2.i0(-322357219);
                uu5Var2.r(false);
                boolValueOf = null;
            } else {
                uu5Var2.i0(-322357218);
                reb rebVar = (reb) ((of9) uu5Var2.k(pf9.a)).o.get(String.valueOf(numC.intValue()));
                boolValueOf = rebVar != null ? Boolean.valueOf(rebVar.b) : null;
                uu5Var2.r(false);
            }
            boolean zI7 = e77.i(boolValueOf, Boolean.TRUE);
            sr9 sr9VarO0 = bn1.o0(ttf.f(pr9Var, 1.0f), 10.0f);
            boolean zI8 = uu5Var2.i(hc3Var3) | uu5Var2.g(do7VarA);
            Object objT19 = uu5Var2.T();
            if (zI8 || objT19 == jy1Var2) {
                objT19 = new qr3(hc3Var3, do7VarA, (byte) 3);
                uu5Var2.t0(objT19);
            }
            uu5 uu5Var4 = uu5Var2;
            r(str3, str4, et5Var6, fFloatValue, ea6Var, j5, fD, et5Var, et5Var7, z2, et5Var2, z3, et5Var3, z4, et5Var4, et5Var8, zI7, (et5) objT19, sr9VarO0, uu5Var4, (i7 << 21) & 29360128);
            uu5Var3 = uu5Var4;
            if (((bgb) e4aVarB.getValue()).l) {
                uu5Var3.i0(-10389167);
                teb tebVar8 = ((bgb) e4aVarB.getValue()).c;
                if (tebVar8 == null) {
                    uu5Var3.i0(-322064176);
                    z = false;
                    uu5Var3.r(false);
                    igbVar2 = igbVar;
                    jy1Var = jy1Var2;
                } else {
                    z = false;
                    boolean z5 = false;
                    uu5Var3.i0(-322064175);
                    String strD0 = ual.d0(R.string.cd_person_note, uu5Var3);
                    String str5 = tebVar8.b;
                    String str6 = ((bgb) e4aVarB.getValue()).k;
                    igbVar2 = igbVar;
                    boolean zI9 = uu5Var3.i(igbVar2);
                    Object objT20 = uu5Var3.T();
                    jy1Var = jy1Var2;
                    if (zI9 || objT20 == jy1Var) {
                        objT20 = new kfb(igbVar2, (byte) 7);
                        uu5Var3.t0(objT20);
                    }
                    et5 et5Var9 = (et5) objT20;
                    boolean zI10 = uu5Var3.i(igbVar2);
                    Object objT21 = uu5Var3.T();
                    if (zI10 || objT21 == jy1Var) {
                        objT21 = new o69((Object) igbVar2, (byte) 14);
                        uu5Var3.t0(objT21);
                    }
                    gt5 gt5Var6 = (gt5) objT21;
                    if (((bgb) e4aVarB.getValue()).k == null) {
                        uu5Var3.i0(619219762);
                        uu5Var3.r(false);
                        et5Var5 = null;
                    } else {
                        uu5Var3.i0(619219763);
                        boolean zI11 = uu5Var3.i(igbVar2);
                        Object objT22 = uu5Var3.T();
                        if (zI11 || objT22 == jy1Var) {
                            objT22 = new kfb(igbVar2, z5 ? 1 : 0);
                            uu5Var3.t0(objT22);
                        }
                        uu5Var3.r(false);
                        et5Var5 = (et5) objT22;
                    }
                    yg7.k(strD0, str5, str6, false, false, 0, et5Var9, gt5Var6, et5Var5, uu5Var3, 0, 56);
                    uu5Var3.r(false);
                }
                uu5Var3.r(z);
            } else {
                igbVar2 = igbVar;
                jy1Var = jy1Var2;
                z = false;
                uu5Var3.i0(-321541081);
                uu5Var3.r(false);
            }
            if (((bgb) e4aVarB.getValue()).r) {
                uu5Var3.i0(-321472757);
                wv0 wv0Var = ((bgb) e4aVarB.getValue()).s;
                boolean zI12 = uu5Var3.i(igbVar2);
                Object objT23 = uu5Var3.T();
                if (zI12 || objT23 == jy1Var) {
                    objT23 = new kfb(igbVar2, (byte) 1);
                    uu5Var3.t0(objT23);
                }
                et5 et5Var10 = (et5) objT23;
                boolean zI13 = uu5Var3.i(igbVar2);
                Object objT24 = uu5Var3.T();
                if (zI13 || objT24 == jy1Var) {
                    objT24 = new kfb(igbVar2, (byte) 2);
                    uu5Var3.t0(objT24);
                }
                f5d.b(et5Var10, (et5) objT24, wv0Var, null, null, null, false, null, null, uu5Var3, 0, 504);
                uu5Var3.r(z);
            } else {
                uu5Var3.i0(-321189913);
                uu5Var3.r(z);
            }
            snc sncVar = (snc) e4aVar3.getValue();
            if (sncVar == null) {
                uu5Var3.i0(-321148963);
                uu5Var3.r(z);
                r14 = z;
                qncVar4 = qncVar3;
                fj3Var4 = fj3Var5;
            } else {
                uu5Var3.i0(-321148962);
                Object objT25 = uu5Var3.T();
                if (objT25 == jy1Var) {
                    objT25 = new my9(e4aVar3, (byte) 23);
                    uu5Var3.t0(objT25);
                }
                et5 et5Var11 = (et5) objT25;
                qncVar4 = qncVar3;
                fj3Var4 = fj3Var5;
                roc.a(sncVar, qncVar4, et5Var11, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                uu5Var3 = uu5Var;
                r14 = 0;
                uu5Var3.r(false);
            }
            tl8.b(fj3Var4, uu5Var3, r14);
            uu5Var3.r(true);
            qncVar2 = qncVar4;
            fj3Var2 = fj3Var4;
        } else {
            uu5Var3.b0();
            qncVar2 = qncVar;
            fj3Var2 = fj3Var;
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(et5Var, ut5Var, ut5Var2, gt5Var, gt5Var2, igbVar, qncVar2, fj3Var2, i, (byte) 6);
        }
    }

    public static final int q0(qhb qhbVar) {
        int i = qhbVar == null ? -1 : yfb.a[qhbVar.ordinal()];
        if (i == -1) {
            return R.string.person_role_all;
        }
        if (i == 1) {
            return R.string.person_department_acting;
        }
        if (i == 2) {
            return R.string.person_department_directing;
        }
        if (i == 3) {
            return R.string.person_department_writing;
        }
        if (i == 4) {
            return R.string.person_department_production;
        }
        qp3.c();
        return 0;
    }

    public static final void r(final String str, final String str2, final et5 et5Var, final float f, final ea6 ea6Var, final long j, final float f2, final et5 et5Var2, final et5 et5Var3, final boolean z, final et5 et5Var4, final boolean z2, final et5 et5Var5, final boolean z3, final et5 et5Var6, final et5 et5Var7, final boolean z4, final et5 et5Var8, final sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        float f3;
        long j2;
        uu5 uu5Var2;
        pr9 pr9Var;
        za7 za7Var;
        boolean z5;
        boolean z6;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-944039874);
        if ((i & 6) == 0) {
            i2 = (uu5Var3.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var3.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var3.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f3 = f;
            i2 |= uu5Var3.d(f3) ? 2048 : 1024;
        } else {
            f3 = f;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var3.g(ea6Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var3.f(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var3.d(f2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var3.i(et5Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var3.i(et5Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var3.h(z) ? 536870912 : 268435456;
        }
        int i3 = i2;
        int i4 = 100663296 | (uu5Var3.i(et5Var4) ? 4 : 2) | (uu5Var3.h(z2) ? 32 : 16) | (uu5Var3.i(et5Var5) ? 256 : 128) | (uu5Var3.h(z3) ? 2048 : 1024) | (uu5Var3.i(et5Var6) ? 16384 : 8192) | (uu5Var3.i(et5Var7) ? 131072 : 65536) | (uu5Var3.h(z4) ? 1048576 : 524288) | (uu5Var3.i(et5Var8) ? 8388608 : 4194304);
        if (uu5Var3.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 38347923) == 38347922) ? false : true)) {
            zk4 zk4Var = n86.a;
            if (((Boolean) uu5Var3.k(zk4Var)).booleanValue()) {
                f3 = 0.0f;
            }
            zz zzVarB = b00.b(f3, ayc.o0(300, 0, null, 6), "toolbarBgAlpha", null, uu5Var3, 3072, 20);
            float fB = ee6.b(f3, 0.4f, 0.4f, 0.0f, 1.0f);
            float fT = zsk.t(1.0f - f3, 0.0f, 1.0f);
            if (((Boolean) uu5Var3.k(eze.a)).booleanValue()) {
                uu5Var3.i0(-984177465);
                uu5Var3.r(false);
                j2 = j;
            } else {
                uu5Var3.i0(-984176152);
                j2 = ((pl8) uu5Var3.k(sl8.a)).a.n;
                uu5Var3.r(false);
            }
            long jQ = ez1.Q(j2, uu5Var3);
            sr9 sr9VarH = ttf.h(sr9Var, 56.0f + f2 + 0.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z7 = uu5Var3.T;
            za7 za7Var2 = ci7.l0;
            if (z7) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            float fFloatValue = ((Number) zzVarB.getValue()).floatValue();
            pr9 pr9Var2 = pr9.q;
            if (fFloatValue > 0.05f) {
                uu5Var3.i0(-1726563716);
                sr9 sr9VarB = yn1.a.b(pr9Var2);
                boolean z8 = g86.a;
                mp7 mp7VarA = a86.a(new e86(((hc2) uu5Var3.k(p6h.g)).m, jQ, ((Number) zzVarB.getValue()).floatValue()));
                boolean zG = uu5Var3.g(zzVarB);
                Object objT = uu5Var3.T();
                if (zG || objT == a13.a) {
                    objT = new e6(zzVarB, (byte) 9);
                    uu5Var3.t0(objT);
                }
                za7Var = za7Var2;
                z5 = false;
                z6 = true;
                pr9Var = pr9Var2;
                uu5Var2 = uu5Var3;
                tn1.a(0, uu5Var2, n86.g(sr9VarB, ea6Var, mp7VarA, (et5) objT, 0L, uu5Var3, (i3 >> 9) & 112, 56));
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var3;
                pr9Var = pr9Var2;
                za7Var = za7Var2;
                z5 = false;
                z6 = true;
                uu5Var2.i0(-1725873718);
                uu5Var2.r(false);
            }
            boolean z9 = z5;
            sr9 sr9VarH0 = leg.H0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13), 8.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            boolean z10 = (!((Boolean) uu5Var2.k(zk4Var)).booleanValue() || fT <= 0.01f) ? z9 : z6;
            int i5 = i3 >> 12;
            int i6 = i5 & 14;
            v(ea6Var, fT, z10, et5Var2, uu5Var2, i5 & 7182);
            int i7 = i3 << 3;
            w(str, str2, et5Var, fB, et5Var8, uu5Var, 6 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i4 >> 6) & 458752));
            int i8 = i4 << 12;
            uu5Var3 = uu5Var;
            boolean z11 = z6;
            u(ea6Var, fT, z10, z, et5Var4, z2, et5Var5, z3, et5Var6, et5Var7, z4, et5Var3, uu5Var3, i6 | ((i3 >> 18) & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (i8 & 1879048192), ((i4 >> 18) & 14) | ((i3 >> 21) & 112));
            uu5Var3.r(z11);
            uu5Var3.r(z11);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: mfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    vbb.r(str, str2, et5Var, f, ea6Var, j, f2, et5Var2, et5Var3, z, et5Var4, z2, et5Var5, z3, et5Var6, et5Var7, z4, et5Var8, sr9Var, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final int r0(ol2 ol2Var, c1e c1eVar) {
        ol2Var.getClass();
        c1eVar.getClass();
        if (ol2Var == ol2.t && dbb.S(c1eVar)) {
            return R.string.sort_last_watched;
        }
        switch (ol2Var.ordinal()) {
            case 0:
                return R.string.list_detail_sort_date_added;
            case 1:
                return R.string.sort_title;
            case 2:
                return R.string.list_detail_sort_year;
            case 3:
                return R.string.list_detail_sort_rating;
            case 4:
                return R.string.stats_most_watched_sort_plays;
            case 5:
                return R.string.sort_updated_at;
            case 6:
                return R.string.sort_item_count;
            case 7:
                return R.string.sort_watch_progress;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final void s(teb tebVar, String str, String str2, String str3, String str4, Integer num, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Context context;
        e00 e00Var;
        sr9 sr9VarQ;
        yn1 yn1Var;
        e00 e00Var2;
        za7 za7Var;
        boolean z;
        String strE0;
        za7 za7Var2;
        uu5Var.k0(-778178039);
        int i2 = i | (uu5Var.g(tebVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(str3) ? 2048 : 1024) | (uu5Var.g(str4) ? 16384 : 8192) | (uu5Var.g(num) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.g(sr9Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            Context context2 = (Context) uu5Var.k(st.b);
            String strD0 = ual.d0(R.string.person_view_images, uu5Var);
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 16.0f);
            xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var3 = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var, xhdVarA);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = d26.f(0.6666667f, ttf.t(pr9Var, 120.0f), false);
            if (et5Var != null) {
                e00Var = e00Var5;
                context = context2;
                sr9VarQ = ayc.q(pr9Var, false, strD0, null, et5Var, 13);
            } else {
                context = context2;
                e00Var = e00Var5;
                sr9VarQ = pr9Var;
            }
            sr9 sr9VarK = sr9VarF.K(sr9VarQ);
            wa9 wa9VarC = tn1.c(xe8.u, r5);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var3, uu5Var, wa9VarC);
            tl8.P(e00Var4, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var, uu5Var);
            tl8.P(e00Var6, uu5Var, sr9VarF1);
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.d(pr9Var, 1.0f));
            long j = akd.n(uu5Var).r;
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarH, j, dl6Var);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            Context context3 = context;
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var3, uu5Var, wa9VarC2);
            tl8.P(e00Var4, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var, uu5Var);
            tl8.P(e00Var6, uu5Var, sr9VarF2);
            e00 e00Var7 = e00Var;
            r4h.b(c17.a(tebVar.b), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).d, uu5Var, 0, 0, 131066);
            uu5 uu5Var3 = uu5Var;
            if (str == null || str.length() == 0) {
                uu5Var3.i0(-1289032439);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-1289492758);
                hv6 hv6Var = new hv6(context3);
                hv6Var.c = str;
                qgl.a(hv6Var.a(), tebVar.b, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.d(pr9Var, 1.0f)), s73.a, uu5Var, 1572864, 1976);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            yn1 yn1Var2 = yn1.a;
            if (et5Var != null) {
                uu5Var3.i0(-376933877);
                sr9 sr9VarP = ttf.p(leg.F0(yn1Var2.a(pr9Var, xe8.C), 6.0f), 24.0f);
                jhd jhdVar = khd.a;
                sr9 sr9VarD = ual.d(v76.w(dtk.g(sr9VarP, jhdVar), wl2.c(0.6f, -72057594037927936L), dl6Var), 1.0f, wl2.c(0.35f, -4294967296L), jhdVar);
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode4 = Long.hashCode(uu5Var3.U);
                scb scbVarM4 = uu5Var3.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarD);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    za7Var2 = za7Var3;
                    uu5Var3.l(za7Var2);
                } else {
                    za7Var2 = za7Var3;
                    uu5Var3.w0();
                }
                tl8.P(e00Var3, uu5Var3, wa9VarC3);
                tl8.P(e00Var4, uu5Var3, scbVarM4);
                tb2.x(iHashCode4, uu5Var3, e00Var7, uu5Var3);
                e00Var2 = e00Var6;
                tl8.P(e00Var2, uu5Var3, sr9VarF3);
                yn1Var = yn1Var2;
                za7Var = za7Var2;
                rs6.a(cs4.I(), strD0, ttf.p(pr9Var, 14.0f), -4294967296L, uu5Var, 3456, 0);
                uu5Var3 = uu5Var;
                uu5Var3.r(true);
                uu5Var3.r(false);
            } else {
                yn1Var = yn1Var2;
                e00Var2 = e00Var6;
                za7Var = za7Var3;
                uu5Var3.i0(-376111261);
                uu5Var3.r(false);
            }
            Integer numC = dbb.C(tebVar);
            r9g.b(tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), numC != null ? String.valueOf(numC.intValue()) : null, dbb.O(tebVar), uu5Var3, 0, 0);
            uu5Var3.r(true);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var3, 6);
            int iHashCode5 = Long.hashCode(uu5Var3.U);
            scb scbVarM5 = uu5Var3.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var3, xj7Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var3, uu5Var3, bo2VarA);
            tl8.P(e00Var4, uu5Var3, scbVarM5);
            tb2.x(iHashCode5, uu5Var3, e00Var7, uu5Var3);
            tl8.P(e00Var2, uu5Var3, sr9VarF4);
            String str5 = tebVar.b;
            t5h t5hVar = akd.o(uu5Var3).f;
            uu5 uu5Var4 = uu5Var3;
            r4h.b(str5, ry1.q(6, uu5Var3, pr9Var, tebVar.b), akd.n(uu5Var3).o, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var4, 1572864, 0, 131000);
            uu5Var2 = uu5Var4;
            String strR0 = ql2.R0(ze0.M0(new String[]{str2, str3}), " • ", null, null, null, 62);
            if (strR0.length() > 0) {
                uu5Var2.i0(1209598255);
                r4h.b(strR0, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 0, 131066);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1209800499);
                uu5Var2.r(false);
            }
            if (str4 != null) {
                uu5Var2.i0(1209855493);
                if (num == null) {
                    uu5Var2.i0(1210142429);
                    strE0 = ual.e0(R.string.person_born, new Object[]{str4}, uu5Var2);
                    uu5Var2.r(false);
                } else if (tebVar.f == null) {
                    uu5Var2.i0(1209916687);
                    strE0 = ual.e0(R.string.person_born_with_age, new Object[]{str4, num}, uu5Var2);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1210038672);
                    strE0 = ual.e0(R.string.person_born_died_at, new Object[]{str4, num}, uu5Var2);
                    uu5Var2.r(false);
                }
                uu5 uu5Var5 = uu5Var2;
                r4h.b(strE0, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var5, 0, 0, 131066);
                uu5Var2 = uu5Var5;
                z = false;
                uu5Var2.r(false);
            } else {
                z = false;
                uu5Var2.i0(1210453235);
                uu5Var2.r(false);
            }
            String str6 = tebVar.g;
            if (str6 == null) {
                uu5Var2.i0(1210496355);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(1210496356);
                r4h.b(str6, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
            S(tebVar, null, uu5Var2, i2 & 14);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(tebVar, str, str2, str3, str4, num, et5Var, sr9Var, i, (byte) 8);
        }
    }

    public static final snc s0(rnc rncVar, snc sncVar, String str) {
        d3j d3jVar;
        boolean zContains;
        Integer num;
        Double d2;
        tdb tdbVar;
        boolean zContains2;
        boolean zContains3;
        deb debVar;
        deb debVar2;
        deb debVar3;
        rncVar.getClass();
        tdb tdbVar2 = rncVar.q;
        sncVar.getClass();
        String str2 = sncVar.a;
        boolean zF = sncVar.F();
        jsh jshVar = (jsh) (zF ? rncVar.d : rncVar.e).get(str2);
        if (jshVar == null) {
            jshVar = jsh.q;
        }
        jsh jshVar2 = jshVar;
        int iOrdinal = jshVar2.ordinal();
        if (iOrdinal != 1) {
            d3jVar = iOrdinal != 3 ? d3j.q : d3j.u;
        } else {
            d3jVar = d3j.t;
        }
        d3j d3jVar2 = d3jVar;
        if (zF) {
            zContains = rncVar.p.contains(str2);
        } else {
            deb debVar4 = (deb) tdbVar2.get(de6.t);
            zContains = debVar4 != null && debVar4.contains(str2);
        }
        boolean z = (zF || (debVar3 = (deb) tdbVar2.get(de6.u)) == null || !debVar3.contains(str2)) ? false : true;
        boolean z2 = sncVar.I() && ((!zF && (debVar2 = (deb) tdbVar2.get(de6.v)) != null && debVar2.contains(str2)) || zContains);
        if (zF) {
            num = (Integer) rncVar.f.get(str2);
            d2 = (Double) rncVar.h.get(str2);
            tdbVar = rncVar.j;
        } else {
            num = (Integer) rncVar.g.get(str2);
            d2 = (Double) rncVar.i.get(str2);
            tdbVar = rncVar.k;
        }
        Integer num2 = (Integer) tdbVar.get(str2);
        Integer num3 = num;
        Double d3 = d2;
        int iIntValue = num2 != null ? num2.intValue() : 0;
        String str3 = (String) (zF ? rncVar.l : rncVar.m).get(str2);
        boolean zI = e77.i(rncVar.n, str2);
        boolean z3 = sncVar.I() && z && !z2;
        if (zF) {
            zContains2 = rncVar.s.contains(str2);
            zContains3 = rncVar.u.contains(str2);
            debVar = rncVar.w;
        } else {
            zContains2 = rncVar.t.contains(str2);
            zContains3 = rncVar.v.contains(str2);
            debVar = rncVar.x;
        }
        return snc.a(sncVar, null, null, null, null, null, null, null, null, null, null, 0, 0, false, jshVar2, num3, d3, d3jVar2, iIntValue, str3, null, zI, false, false, false, z3, z2, zContains, null, false, false, false, false, false, false, null, null, null, null, false, zContains2, zContains3, str, false, debVar.contains(str2), false, false, false, 0, 0, 536870911, 2030039528, 63);
    }

    public static final void t(String str, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-992490026);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 8.0f);
            boolean z = (i2 & 112) == 32;
            Object objT = uu5Var2.T();
            if (z || objT == a13.a) {
                objT = new ga(et5Var, (byte) 28);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(sr9VarG0, false, null, null, (et5) objT, 15);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            rs6.a(ez1.A(), null, ttf.p(pr9Var, 18.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 432, 0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i2 & 14, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) str, (Object) et5Var, (Object) sr9Var2, i, (byte) 16);
        }
    }

    public static final boolean t0(qnc qncVar, snc sncVar, boolean z) {
        qncVar.getClass();
        sncVar.getClass();
        ws3 ws3Var = ((rnc) qncVar.v.q.getValue()).c;
        mn mnVar = new mn(qncVar, sncVar, ws3Var, z);
        if (z) {
            int iOrdinal = ws3Var.ordinal();
            if (iOrdinal == 0) {
                gu3 gu3Var = gu3.a;
                mnVar.j(gu3.B());
                return false;
            }
            if (iOrdinal == 1) {
                gu3 gu3Var2 = gu3.a;
                mnVar.j(gu3.B());
                return false;
            }
            if (iOrdinal != 2) {
                qp3.c();
                return false;
            }
        } else {
            String strB = sncVar.I;
            int iOrdinal2 = ws3Var.ordinal();
            if (iOrdinal2 == 0) {
                gu3 gu3Var3 = gu3.a;
                mnVar.j(gu3.B());
                return false;
            }
            if (iOrdinal2 == 1) {
                if (strB == null) {
                    gu3 gu3Var4 = gu3.a;
                    strB = gu3.B();
                }
                mnVar.j(strB);
                return false;
            }
            if (iOrdinal2 != 2) {
                qp3.c();
                return false;
            }
        }
        return true;
    }

    public static final void u(final ea6 ea6Var, final float f, final boolean z, final boolean z2, final et5 et5Var, final boolean z3, final et5 et5Var2, final boolean z4, final et5 et5Var3, final et5 et5Var4, final boolean z5, final et5 et5Var5, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        final float f2;
        uu5Var.k0(-1030455422);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(ea6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.h(z3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.h(z4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var.i(et5Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.i(et5Var4) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.h(z5) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(et5Var5) ? 32 : 16;
        }
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            sr9 sr9VarI = pr9.q;
            if (zBooleanValue) {
                uu5Var.i0(2129452601);
                sr9VarI = n86.i(qgl.N(sr9VarI, z, uu5Var), ea6Var, f, ((pl8) uu5Var.k(sl8.a)).a.p, null, false, uu5Var, (i5 << 3) & 1008, 24);
                uu5Var.r(false);
                f2 = 1.0f - f;
            } else {
                uu5Var.i0(2129619784);
                uu5Var.r(false);
                f2 = 1.0f;
            }
            final sr9 sr9Var = sr9VarI;
            n86.a(((i5 >> 6) & 14) | 48, ul8.N(1405503964, new ut5() { // from class: nfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, xhdVarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        et5 et5Var6 = et5Var;
                        float f3 = f2;
                        if (et5Var6 == null) {
                            uu5Var2.i0(-676742464);
                        } else {
                            uu5Var2.i0(-676742463);
                            vbb.o(z2, et5Var6, f3, uu5Var2, 0);
                        }
                        uu5Var2.r(false);
                        et5 et5Var7 = et5Var2;
                        if (et5Var7 == null) {
                            uu5Var2.i0(-676647201);
                        } else {
                            uu5Var2.i0(-676647200);
                            vbb.f(z3, et5Var7, f3, uu5Var2, 0);
                        }
                        uu5Var2.r(false);
                        et5 et5Var8 = et5Var4;
                        if (et5Var8 == null) {
                            uu5Var2.i0(-676541243);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-676541242);
                            vbb.X(vbb.j0(), ual.d0(R.string.cd_person_add_to_list, uu5Var2), vbb.h1(z5, uu5Var2), et5Var8, f3, uu5Var2, 0);
                            uu5Var2.r(false);
                        }
                        et5 et5Var9 = et5Var3;
                        if (et5Var9 == null) {
                            uu5Var2.i0(-676139359);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-676139358);
                            vbb.X(ez1.A(), ual.d0(R.string.cd_person_note, uu5Var2), vbb.h1(z4, uu5Var2), et5Var9, f3, uu5Var2, 0);
                            uu5Var2.r(false);
                        }
                        vbb.X(z6e.V(), ual.d0(R.string.cd_share, uu5Var2), ((pl8) uu5Var2.k(sl8.a)).a.q, et5Var5, f3, uu5Var2, 0);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ofb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    vbb.u(ea6Var, f, z, z2, et5Var, z3, et5Var2, z4, et5Var3, et5Var4, z5, et5Var5, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void u0(qnc qncVar, snc sncVar, String str, boolean z, boolean z2) {
        snc sncVar2;
        qnc qncVar2;
        qncVar.getClass();
        bpc bpcVar = qncVar.b;
        LinkedHashSet linkedHashSet = qncVar.w;
        sncVar.getClass();
        Integer num = sncVar.u;
        String str2 = sncVar.c;
        String str3 = sncVar.d;
        String str4 = sncVar.a;
        if (sncVar.B()) {
            return;
        }
        ja3 ja3Var = null;
        if (sncVar.G()) {
            if (!z2) {
                String strF = sncVar.f();
                if (num != null) {
                    int iIntValue = num.intValue();
                    bpcVar.a(new njc(sncVar, (byte) 4));
                    i53.A(e9e.r(qncVar), null, null, new hz8(qncVar, strF, iIntValue, str, z, sncVar, null), 3);
                    return;
                }
                return;
            }
            String strF2 = sncVar.f();
            if (num != null) {
                int iIntValue2 = num.intValue();
                if (linkedHashSet.add(strF2 + ":" + iIntValue2)) {
                    i53.A(e9e.r(qncVar), null, null, new bm1(qncVar, strF2, iIntValue2, str, null, (byte) 5), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (sncVar.C()) {
            if (z2) {
                qncVar.e(sncVar, str, true);
                return;
            } else {
                qncVar.e(sncVar, str, false);
                return;
            }
        }
        if (z2 && sncVar.I()) {
            str4.getClass();
            if (linkedHashSet.add(str4)) {
                i53.A(e9e.r(qncVar), null, null, new sec(qncVar, str4, str, (ja3) null), 3);
                return;
            }
            return;
        }
        if (sncVar.F()) {
            if (str3 != null) {
                str2 = str3;
            }
            Integer num2 = sncVar.e;
            Integer num3 = sncVar.q;
            String str5 = sncVar.r;
            Integer num4 = sncVar.g;
            Double d2 = sncVar.f;
            String str6 = sncVar.I;
            String str7 = sncVar.k;
            str4.getClass();
            str2.getClass();
            i53.A(e9e.r(qncVar), null, null, new wmc(qncVar, str4, str, str2, num2, num3, str5, num4, d2, str6, z2, str7, null), 3);
            qncVar2 = qncVar;
            sncVar2 = sncVar;
        } else {
            if (str3 == null) {
                str3 = str2;
            }
            sncVar2 = sncVar;
            Integer num5 = sncVar2.e;
            Double d3 = sncVar2.f;
            String str8 = sncVar2.k;
            str4.getClass();
            str3.getClass();
            bpcVar.a(new bj9(str4, (byte) 15));
            qncVar2 = qncVar;
            i53.A(e9e.r(qncVar), null, null, new inc(qncVar2, str4, str, z, str3, num5, d3, str8, null), 3);
        }
        i53.A(e9e.r(qncVar2), null, null, new lbc((byte) 5, ja3Var, (Object) sncVar2, (Object) qncVar2), 3);
    }

    public static final void v(ea6 ea6Var, float f, final boolean z, et5 et5Var, uu5 uu5Var, final int i) {
        int i2;
        float f2;
        et5 et5Var2;
        final ea6 ea6Var2;
        uu5Var.k0(1474631286);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ea6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            f2 = f;
            et5Var2 = et5Var;
            ea6Var2 = ea6Var;
            n86.a(((i2 >> 6) & 14) | 48, ul8.N(606006236, new x17(qgl.b0(c3aVar, z ? 1.1f : 1.0f, uu5Var, 6, 0), ea6Var, f2, et5Var2, c3aVar), uu5Var), uu5Var, z);
        } else {
            f2 = f;
            et5Var2 = et5Var;
            ea6Var2 = ea6Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final float f3 = f2;
            final et5 et5Var3 = et5Var2;
            f0dVarW.d = new ut5() { // from class: pfb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vbb.v(ea6Var2, f3, z, et5Var3, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static cmd v0(pb7 pb7Var, ha7 ha7Var, String str) {
        wa7 wa7Var = (wa7) pb7Var.get("episode");
        if (wa7Var != null) {
            wa7 wa7Var2 = (wa7) pb7Var.get("show");
            if (wa7Var2 != null) {
                ixh ixhVar = (ixh) ha7Var.a(ixh.Companion.serializer(), wa7Var);
                hai haiVar = (hai) ha7Var.a(hai.Companion.serializer(), wa7Var2);
                wa7 wa7Var3 = (wa7) pb7Var.get("first_aired");
                return new zld(haiVar, ixhVar, wa7Var3 != null ? xa7.e(xa7.h(wa7Var3)) : null);
            }
        } else {
            wa7 wa7Var4 = (wa7) pb7Var.get("movie");
            if (wa7Var4 != null) {
                return new amd((l1i) ha7Var.a(l1i.Companion.serializer(), wa7Var4));
            }
            wa7 wa7Var5 = (wa7) pb7Var.get("show");
            if (wa7Var5 != null) {
                return new bmd((hai) ha7Var.a(hai.Companion.serializer(), wa7Var5));
            }
            if (pb7Var.containsKey("ids")) {
                if (e77.i(str, "movies")) {
                    return new amd((l1i) ha7Var.a(l1i.Companion.serializer(), pb7Var));
                }
                if (e77.i(str, "shows")) {
                    return new bmd((hai) ha7Var.a(hai.Companion.serializer(), pb7Var));
                }
            }
        }
        return null;
    }

    public static final void w(String str, String str2, et5 et5Var, float f, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        String str3;
        String str4;
        et5 et5Var3;
        et5 et5Var4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2006816480);
        int i3 = i & 6;
        aid aidVar = aid.a;
        if (i3 == 0) {
            i2 = (uu5Var2.g(aidVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str3 = str;
            i2 |= uu5Var2.g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i & 384) == 0) {
            str4 = str2;
            i2 |= uu5Var2.g(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i & 3072) == 0) {
            et5Var3 = et5Var;
            i2 |= uu5Var2.i(et5Var3) ? 2048 : 1024;
        } else {
            et5Var3 = et5Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.d(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            et5Var4 = et5Var2;
            i2 |= uu5Var2.i(et5Var4) ? 131072 : 65536;
        } else {
            et5Var4 = et5Var2;
        }
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            if (zBooleanValue) {
                uu5Var2.i0(875217767);
                sy1.q(str3, str4, et5Var3, et5Var4, leg.H0(aidVar.b(1.0f, pr9Var, true), 6.0f, 0.0f, 2), uu5Var2, ((i2 >> 3) & 1022) | ((i2 >> 6) & 7168));
                uu5Var2.r(false);
            } else if (f > 0.0f) {
                uu5Var2.i0(875535455);
                zk4 zk4Var = sl8.a;
                t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.h, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16769023);
                r4h.b(str, leg.H0(aidVar.b(1.0f, pr9Var, true), 12.0f, 0.0f, 2), wl2.c(f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVarA, uu5Var, ((i2 >> 3) & 14) | 1572864, 24960, 110520);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(876068748);
                ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12(str, str2, et5Var, f, et5Var2, i);
        }
    }

    public static final String w0(String str, uu5 uu5Var) {
        uu5Var.i0(-106963993);
        gu3 gu3Var = gu3.a;
        if (gu3.s(str)) {
            str = cg5.l(uu5Var, 301497097, R.string.watch_date_unknown, uu5Var, false);
        } else {
            uu5Var.i0(301545147);
            uu5Var.r(false);
            o37 o37VarE = gu3.E(str);
            if (o37VarE != null) {
                str = gu3.h(rn3.b0(o37VarE, gu3.J()).a(), gu3.v());
            }
        }
        uu5Var.r(false);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04be  */
    /* JADX WARN: Code duplicated, block: B:54:0x0274  */
    /* JADX WARN: Code duplicated, block: B:58:0x0284  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x032a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0330  */
    /* JADX WARN: Code duplicated, block: B:74:0x037c  */
    /* JADX WARN: Code duplicated, block: B:77:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:82:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x041f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0440  */
    /* JADX WARN: Code duplicated, block: B:92:0x044d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0456  */
    /* JADX WARN: Code duplicated, block: B:96:0x0466  */
    /* JADX WARN: Code duplicated, block: B:98:0x0490  */
    public static final void x(wib wibVar, uv4 uv4Var, String str, l8a l8aVar, uu5 uu5Var, int i) {
        qg1 qg1Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        jy1 jy1Var;
        za7 za7Var;
        jy1 jy1Var2;
        jy1 jy1Var3;
        boolean zI;
        Object objT;
        uu5 uu5Var2;
        boolean zI2;
        Object objT2;
        Collection collection;
        boolean zI3;
        Object objT3;
        Object obj;
        k0 k0Var;
        String strV;
        Object objT4;
        boolean zI4;
        Object objT5;
        rm9 rm9Var = uv4Var.b;
        uu5Var.k0(-602976994);
        int i2 = i | (uu5Var.i(wibVar) ? 32 : 16) | (uu5Var.i(uv4Var) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.i(l8aVar) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 8.0f, 0.0f, 2);
            qg1 qg1Var2 = xe8.E;
            xhd xhdVarA = uhd.a(jn4.a, qg1Var2, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var, xhdVarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var, sr9VarF0);
            boolean zI5 = uu5Var.i(l8aVar);
            Object objT6 = uu5Var.T();
            jy1 jy1Var4 = a13.a;
            if (zI5 || objT6 == jy1Var4) {
                qg1Var = qg1Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var8;
                e00Var3 = e00Var7;
                e00Var4 = e00Var5;
                ogb ogbVar = new ogb(0, l8aVar, l8a.class, "cancelPlacementEdit", "cancelPlacementEdit()V", 0, (byte) 4);
                uu5Var.t0(ogbVar);
                objT6 = ogbVar;
            } else {
                e00Var = e00Var6;
                e00Var2 = e00Var8;
                e00Var3 = e00Var7;
                e00Var4 = e00Var5;
                qg1Var = qg1Var2;
            }
            ick.g((et5) ((fu5) objT6), null, false, null, null, null, f81.K, uu5Var, 1572864, 62);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var9 = e00Var4;
            tl8.P(e00Var9, uu5Var, bo2VarA);
            e00 e00Var10 = e00Var;
            tl8.P(e00Var10, uu5Var, scbVarM2);
            e00 e00Var11 = e00Var3;
            tb2.x(iHashCode2, uu5Var, e00Var11, uu5Var);
            e00 e00Var12 = e00Var2;
            tl8.P(e00Var12, uu5Var, sr9VarF1);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var9, uu5Var, xhdVarA2);
            tl8.P(e00Var10, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var11, uu5Var);
            tl8.P(e00Var12, uu5Var, sr9VarF2);
            xg7.a(0, uu5Var, lt4.x(rm9Var.b, rm9Var.c));
            String str2 = rm9Var.e;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            zk4 zk4Var = sl8.a;
            r4h.b(str3, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 1572864, 24960, 110526);
            uu5Var.r(true);
            r4h.b(ual.e0(R.string.needs_attention_where_on, new Object[]{str}, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            mx6 mx6Var = wibVar.f;
            Integer num = wibVar.g;
            boolean zI6 = uu5Var.i(l8aVar);
            Object objT7 = uu5Var.T();
            if (zI6) {
                jy1Var = jy1Var4;
            } else {
                jy1Var = jy1Var4;
                if (objT7 == jy1Var) {
                }
                xg7.R(mx6Var, num, (gt5) objT7, uu5Var, 0);
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                sr9 sr9VarK = sr9VarF.K(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false));
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarK);
                uu5Var.m0();
                if (uu5Var.T) {
                    za7Var = za7Var2;
                    uu5Var.l(za7Var);
                } else {
                    za7Var = za7Var2;
                    uu5Var.w0();
                }
                tl8.P(e00Var9, uu5Var, wa9VarC);
                tl8.P(e00Var10, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var11, uu5Var);
                tl8.P(e00Var12, uu5Var, sr9VarF3);
                if (wibVar.i) {
                    uu5Var.i0(2133762004);
                    sr9 sr9VarF4 = leg.F0(ttf.f(pr9Var, 1.0f), 32.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode5 = Long.hashCode(uu5Var.U);
                    scb scbVarM5 = uu5Var.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarF4);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var9, uu5Var, wa9VarC2);
                    tl8.P(e00Var10, uu5Var, scbVarM5);
                    tb2.x(iHashCode5, uu5Var, e00Var11, uu5Var);
                    tl8.P(e00Var12, uu5Var, sr9VarF5);
                    uu5Var2 = uu5Var;
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 63);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                    jy1Var3 = jy1Var;
                } else {
                    jy1Var2 = jy1Var;
                    if (wibVar.j) {
                        uu5Var.i0(1722261207);
                        String strD0 = ual.d0(R.string.search_failed, uu5Var);
                        long j = ((pl8) uu5Var.k(zk4Var)).a.s;
                        jy1Var3 = jy1Var2;
                        r4h.b(strD0, leg.F0(pr9Var, 20.0f), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 48, 0, 262136);
                        uu5Var.r(false);
                        uu5Var2 = uu5Var;
                    } else {
                        jy1Var3 = jy1Var2;
                        uu5Var.i0(2133773703);
                        sr9 sr9VarJ = ttf.j(pr9Var, 0.0f, 420.0f, 1);
                        zI = uu5Var.i(wibVar) | uu5Var.i(l8aVar) | uu5Var.i(uv4Var);
                        objT = uu5Var.T();
                        if (zI || objT == jy1Var3) {
                            objT = new sm4((Object) wibVar, (Object) l8aVar, (Object) uv4Var, (byte) 27);
                            uu5Var.t0(objT);
                        }
                        gk7.b(sr9VarJ, null, null, null, null, null, false, null, null, (gt5) objT, uu5Var, 6, 0, 1022);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    }
                }
                uu5Var2.r(true);
                zI2 = uu5Var2.i(l8aVar);
                objT2 = uu5Var2.T();
                if (zI2 || objT2 == jy1Var3) {
                    ogb ogbVar2 = new ogb(0, l8aVar, l8a.class, "showPlacementTyping", "showPlacementTyping()V", 0, (byte) 5);
                    uu5Var2.t0(ogbVar2);
                    objT2 = ogbVar2;
                }
                rpe.y((et5) ((fu5) objT2), leg.H0(pr9Var, 12.0f, 0.0f, 2), false, null, null, null, f81.L, uu5Var, 805306416, 508);
                collection = wibVar.k;
                String strD1 = ual.d0(R.string.back, uu5Var);
                zI3 = uu5Var.i(l8aVar);
                objT3 = uu5Var.T();
                if (!zI3 || objT3 == jy1Var3) {
                    obj = l8aVar;
                    ogb ogbVar3 = new ogb(0, obj, l8a.class, "cancelPlacementEdit", "cancelPlacementEdit()V", 0, (byte) 6);
                    uu5Var.t0(ogbVar3);
                    objT3 = ogbVar3;
                } else {
                    obj = l8aVar;
                }
                et5 et5Var = (et5) ((fu5) objT3);
                if (((k0) collection).isEmpty()) {
                    strV = cg5.l(uu5Var, 359823024, R.string.needs_attention_match_use, uu5Var, false);
                } else {
                    k0Var = (k0) collection;
                    if (k0Var.b() <= 2) {
                        uu5Var.i0(359829166);
                        List listM1 = ql2.m1(collection);
                        objT4 = uu5Var.T();
                        if (objT4 == jy1Var3) {
                            objT4 = new wva((byte) 19);
                            uu5Var.t0(objT4);
                        }
                        strV = ual.e0(R.string.needs_attention_use_place, new Object[]{ql2.R0(listM1, " + ", null, null, (gt5) objT4, 30)}, uu5Var);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(359833397);
                        strV = ual.V(R.plurals.needs_attention_use_count, k0Var.b(), new Object[]{Integer.valueOf(k0Var.b())}, uu5Var);
                        uu5Var.r(false);
                    }
                }
                String str4 = strV;
                zI4 = uu5Var.i(obj);
                objT5 = uu5Var.T();
                if (zI4 || objT5 == jy1Var3) {
                    ogb ogbVar4 = new ogb(0, obj, l8a.class, "usePlacementSelection", "usePlacementSelection()V", 0, (byte) 7);
                    uu5Var.t0(ogbVar4);
                    objT5 = ogbVar4;
                }
                xg7.S(strD1, et5Var, str4, (et5) ((fu5) objT5), !collection.isEmpty(), uu5Var, 0);
            }
            objT7 = new o69((Object) l8aVar, (byte) 18);
            uu5Var.t0(objT7);
            xg7.R(mx6Var, num, (gt5) objT7, uu5Var, 0);
            sr9 sr9VarF6 = ttf.f(pr9Var, 1.0f);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarK2 = sr9VarF6.K(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false));
            wa9 wa9VarC3 = tn1.c(xe8.u, false);
            int iHashCode6 = Long.hashCode(uu5Var.U);
            scb scbVarM6 = uu5Var.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarK2);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var9, uu5Var, wa9VarC3);
            tl8.P(e00Var10, uu5Var, scbVarM6);
            tb2.x(iHashCode6, uu5Var, e00Var11, uu5Var);
            tl8.P(e00Var12, uu5Var, sr9VarF7);
            if (wibVar.i) {
                uu5Var.i0(2133762004);
                sr9 sr9VarF8 = leg.F0(ttf.f(pr9Var, 1.0f), 32.0f);
                wa9 wa9VarC4 = tn1.c(xe8.y, false);
                int iHashCode7 = Long.hashCode(uu5Var.U);
                scb scbVarM7 = uu5Var.m();
                sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarF8);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var9, uu5Var, wa9VarC4);
                tl8.P(e00Var10, uu5Var, scbVarM7);
                tb2.x(iHashCode7, uu5Var, e00Var11, uu5Var);
                tl8.P(e00Var12, uu5Var, sr9VarF9);
                uu5Var2 = uu5Var;
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 63);
                uu5Var2.r(true);
                uu5Var2.r(false);
                jy1Var3 = jy1Var;
            } else {
                jy1Var2 = jy1Var;
                if (wibVar.j) {
                    uu5Var.i0(1722261207);
                    String strD2 = ual.d0(R.string.search_failed, uu5Var);
                    long j2 = ((pl8) uu5Var.k(zk4Var)).a.s;
                    jy1Var3 = jy1Var2;
                    r4h.b(strD2, leg.F0(pr9Var, 20.0f), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 48, 0, 262136);
                    uu5Var.r(false);
                    uu5Var2 = uu5Var;
                } else {
                    jy1Var3 = jy1Var2;
                    uu5Var.i0(2133773703);
                    sr9 sr9VarJ2 = ttf.j(pr9Var, 0.0f, 420.0f, 1);
                    zI = uu5Var.i(wibVar) | uu5Var.i(l8aVar) | uu5Var.i(uv4Var);
                    objT = uu5Var.T();
                    if (zI) {
                        objT = new sm4((Object) wibVar, (Object) l8aVar, (Object) uv4Var, (byte) 27);
                        uu5Var.t0(objT);
                    } else {
                        objT = new sm4((Object) wibVar, (Object) l8aVar, (Object) uv4Var, (byte) 27);
                        uu5Var.t0(objT);
                    }
                    gk7.b(sr9VarJ2, null, null, null, null, null, false, null, null, (gt5) objT, uu5Var, 6, 0, 1022);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
            }
            uu5Var2.r(true);
            zI2 = uu5Var2.i(l8aVar);
            objT2 = uu5Var2.T();
            if (zI2) {
                ogb ogbVar5 = new ogb(0, l8aVar, l8a.class, "showPlacementTyping", "showPlacementTyping()V", 0, (byte) 5);
                uu5Var2.t0(ogbVar5);
                objT2 = ogbVar5;
            } else {
                ogb ogbVar6 = new ogb(0, l8aVar, l8a.class, "showPlacementTyping", "showPlacementTyping()V", 0, (byte) 5);
                uu5Var2.t0(ogbVar6);
                objT2 = ogbVar6;
            }
            rpe.y((et5) ((fu5) objT2), leg.H0(pr9Var, 12.0f, 0.0f, 2), false, null, null, null, f81.L, uu5Var, 805306416, 508);
            collection = wibVar.k;
            String strD3 = ual.d0(R.string.back, uu5Var);
            zI3 = uu5Var.i(l8aVar);
            objT3 = uu5Var.T();
            if (zI3) {
                obj = l8aVar;
                ogb ogbVar7 = new ogb(0, obj, l8a.class, "cancelPlacementEdit", "cancelPlacementEdit()V", 0, (byte) 6);
                uu5Var.t0(ogbVar7);
                objT3 = ogbVar7;
            } else {
                obj = l8aVar;
                ogb ogbVar8 = new ogb(0, obj, l8a.class, "cancelPlacementEdit", "cancelPlacementEdit()V", 0, (byte) 6);
                uu5Var.t0(ogbVar8);
                objT3 = ogbVar8;
            }
            et5 et5Var2 = (et5) ((fu5) objT3);
            if (((k0) collection).isEmpty()) {
                strV = cg5.l(uu5Var, 359823024, R.string.needs_attention_match_use, uu5Var, false);
            } else {
                k0Var = (k0) collection;
                if (k0Var.b() <= 2) {
                    uu5Var.i0(359829166);
                    List listM2 = ql2.m1(collection);
                    objT4 = uu5Var.T();
                    if (objT4 == jy1Var3) {
                        objT4 = new wva((byte) 19);
                        uu5Var.t0(objT4);
                    }
                    strV = ual.e0(R.string.needs_attention_use_place, new Object[]{ql2.R0(listM2, " + ", null, null, (gt5) objT4, 30)}, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(359833397);
                    strV = ual.V(R.plurals.needs_attention_use_count, k0Var.b(), new Object[]{Integer.valueOf(k0Var.b())}, uu5Var);
                    uu5Var.r(false);
                }
            }
            String str5 = strV;
            zI4 = uu5Var.i(obj);
            objT5 = uu5Var.T();
            if (zI4) {
                ogb ogbVar9 = new ogb(0, obj, l8a.class, "usePlacementSelection", "usePlacementSelection()V", 0, (byte) 7);
                uu5Var.t0(ogbVar9);
                objT5 = ogbVar9;
            } else {
                ogb ogbVar10 = new ogb(0, obj, l8a.class, "usePlacementSelection", "usePlacementSelection()V", 0, (byte) 7);
                uu5Var.t0(ogbVar10);
                objT5 = ogbVar10;
            }
            xg7.S(strD3, et5Var2, str5, (et5) ((fu5) objT5), !collection.isEmpty(), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 20, i, wibVar, uv4Var, str, l8aVar, false);
        }
    }

    public static final LinkedHashSet x0(ola olaVar) {
        olaVar.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ila ilaVar = olaVar.a;
        if (ilaVar != null) {
            linkedHashSet.add(ilaVar.a);
        }
        mla mlaVar = olaVar.c;
        if (mlaVar != null) {
            java.util.Collection collectionValues = new TreeMap(mlaVar.b).values();
            collectionValues.getClass();
            for (Object obj : collectionValues) {
                if (obj != null) {
                    linkedHashSet.add(obj);
                }
            }
            String str = mlaVar.a;
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x027a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0284  */
    /* JADX WARN: Code duplicated, block: B:78:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:0: B:60:0x027e->B:80:?, LOOP_END, SYNTHETIC] */
    public static final void y(uv4 uv4Var, wv0 wv0Var, String str, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        boolean z;
        Iterator it;
        uu5Var.k0(-1135612607);
        int i3 = i | (uu5Var.i(uv4Var) ? 4 : 2) | (uu5Var.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            rm9 rm9Var = uv4Var.b;
            Collection collection = uv4Var.c;
            xg7.a(0, uu5Var, lt4.x(rm9Var.b, rm9Var.c));
            String str2 = uv4Var.b.e;
            if (str2 == null) {
                str2 = "";
            }
            zk4 zk4Var = sl8.a;
            r4h.b(str2, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 24960, 110588);
            uu5 uu5Var3 = uu5Var;
            if (uv4Var.f) {
                uu5Var3.i0(-1859048727);
                r4h.b(ual.d0(R.string.needs_attention_did_unwatched, uu5Var3), null, ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.n, uu5Var, 0, 0, 131066);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-1858883001);
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            uu5 uu5Var4 = uu5Var3;
            gjg.c(et5Var, ttf.f(pr9Var, 1.0f), false, new z3g(8.0f, 8.0f, 8.0f, 8.0f), wl2.c(0.5f, ((pl8) uu5Var3.k(zk4Var)).a.r), 0L, 0.0f, 0.0f, h8e.c(0.1f, wl2.c(0.25f, ((pl8) uu5Var3.k(zk4Var)).a.s)), null, ul8.N(1292820482, new nd9((Object) e77.o(wv0Var), (Object) str, (Object) uv4Var, (byte) 18), uu5Var3), uu5Var4, ((i3 >> 9) & 14) | 48, 740);
            uu5Var2 = uu5Var4;
            k0 k0Var = (k0) collection;
            if (k0Var.isEmpty()) {
                uu5Var2.i0(163472202);
                xg7.g(ual.d0(R.string.needs_attention_not_sure, uu5Var2), false, uu5Var2, 48);
                uu5Var2.r(false);
                z = true;
            } else {
                uu5Var2.i0(163589289);
                if (collection != null && collection.isEmpty()) {
                    if (collection != null) {
                        it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = R.string.needs_attention_ev_your_pick;
                                break;
                            } else if (r7a.d(uv4Var, (dyg) it.next())) {
                                i2 = R.string.needs_attention_ev_same_day;
                                break;
                            }
                        }
                    } else {
                        it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = R.string.needs_attention_ev_your_pick;
                                break;
                            } else if (r7a.d(uv4Var, (dyg) it.next())) {
                                i2 = R.string.needs_attention_ev_same_day;
                                break;
                            }
                        }
                    }
                } else {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (collection != null && collection.isEmpty()) {
                                i2 = R.string.needs_attention_ev_your_pick;
                                break;
                            }
                            it = collection.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    i2 = R.string.needs_attention_ev_your_pick;
                                    break;
                                } else if (r7a.d(uv4Var, (dyg) it.next())) {
                                    i2 = R.string.needs_attention_ev_same_day;
                                    break;
                                }
                            }
                        } else if (r7a.e(uv4Var, (dyg) it2.next())) {
                            i2 = ((k0) collection).b() > 1 ? R.string.needs_attention_ev_same_names : R.string.needs_attention_ev_same_name;
                        }
                    }
                }
                String strD0 = ual.d0(i2, uu5Var2);
                if (k0Var.b() > 1) {
                    uu5Var2.i0(-825992103);
                    strD0 = ual.e0(R.string.needs_attention_ev_split, new Object[]{strD0, str}, uu5Var2);
                } else {
                    uu5Var2.i0(-825989862);
                }
                uu5Var2.r(false);
                z = true;
                xg7.g(strD0, true, uu5Var2, 48);
                uu5Var2.r(false);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5(uv4Var, wv0Var, str, et5Var, i);
        }
    }

    public static final void y0(qnc qncVar, snc sncVar, double d2) {
        qncVar.getClass();
        sncVar.getClass();
        Integer num = sncVar.u;
        String str = sncVar.c;
        String str2 = sncVar.d;
        if (sncVar.G()) {
            String strF = sncVar.f();
            if (num != null) {
                i53.A(e9e.r(qncVar), null, null, new xmc(qncVar, strF, num.intValue(), d2, sncVar, null), 3);
                return;
            }
            return;
        }
        if (sncVar.C()) {
            String strF2 = sncVar.f();
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = sncVar.v;
                if (num2 != null) {
                    i53.A(e9e.r(qncVar), null, null, new smc(qncVar, strF2, iIntValue, num2.intValue(), d2, sncVar, null), 3);
                    return;
                }
                return;
            }
            return;
        }
        boolean zF = sncVar.F();
        String str3 = sncVar.a;
        if (!zF) {
            String str4 = str2 == null ? str : str2;
            Integer num3 = sncVar.e;
            Integer num4 = sncVar.q;
            String str5 = sncVar.r;
            str3.getClass();
            str4.getClass();
            i53.A(e9e.r(qncVar), null, null, new ymc(qncVar, str3, d2, str4, num3, num4, str5, null), 3);
            return;
        }
        String str6 = str2 == null ? str : str2;
        Integer num5 = sncVar.e;
        String str7 = sncVar.I;
        Integer num6 = sncVar.q;
        String str8 = sncVar.r;
        str3.getClass();
        str6.getClass();
        i53.A(e9e.r(qncVar), null, null, new umc(qncVar, str3, d2, str6, num5, str7, num6, str8, null), 3);
    }

    public static final void z(wib wibVar, String str, l8a l8aVar, uu5 uu5Var, int i) {
        wibVar.getClass();
        str.getClass();
        l8aVar.getClass();
        uu5Var.k0(1118906632);
        int i2 = i | (uu5Var.i(wibVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(l8aVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zI = uu5Var.i(wibVar) | uu5Var.i(l8aVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new sib(wibVar, l8aVar);
                uu5Var.t0(objT);
            }
            qf2.a((et5) objT, null, null, 0L, null, null, null, ul8.N(-1749675615, new qa0((Object) wibVar, (Object) l8aVar, (Object) str, (byte) 21), uu5Var), uu5Var, 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tib(wibVar, str, l8aVar, i, (byte) 0);
        }
    }

    public static final List z0(jjd jjdVar) {
        int iV = ual.v(jjdVar, "id");
        int iV2 = ual.v(jjdVar, "seq");
        int iV3 = ual.v(jjdVar, "from");
        int iV4 = ual.v(jjdVar, "to");
        pw7 pw7VarW = bn1.w();
        while (jjdVar.Z()) {
            pw7VarW.add(new lp5((int) jjdVar.getLong(iV), (int) jjdVar.getLong(iV2), jjdVar.L(iV3), jjdVar.L(iV4)));
        }
        return ql2.m1(bn1.n(pw7VarW));
    }
}
