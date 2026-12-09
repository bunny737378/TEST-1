package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import com.cinopsys.movieshows.R;
import j$.time.temporal.WeekFields;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cz1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;

    public static final void A(boolean z, long j, cz2 cz2Var, uu5 uu5Var, int i) {
        cz2 cz2Var2;
        uu5 uu5Var2;
        uu5Var.k0(-1839831357);
        byte b2 = 4;
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object[] objArr = {Long.valueOf(j)};
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new fd2((byte) 12);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            if (!z || ((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var2 = uu5Var;
                cz2Var2 = cz2Var;
                bvc.r(uu5Var2, 1957187814, 6, cz2Var2, uu5Var2);
                uu5Var2.r(false);
            } else {
                uu5Var.i0(1956886835);
                String strD0 = ual.d0(R.string.comment_hidden_tap, uu5Var);
                zk4 zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.n;
                long jC = wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q);
                boolean zG = uu5Var.g(e4aVar);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new kt2(e4aVar, b2);
                    uu5Var.t0(objT2);
                }
                r4h.b(strD0, leg.H0(ayc.q(pr9.q, false, null, null, (et5) objT2, 15), 0.0f, 4.0f, 1), jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                cz2Var2 = cz2Var;
            }
        } else {
            cz2Var2 = cz2Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new au2(z, j, cz2Var2, i);
        }
    }

    public static final Exception A0(String str, FileNotFoundException fileNotFoundException) {
        int i;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            gq4.G(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new v74(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    public static final void B(cv2 cv2Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        cv2Var.getClass();
        uu5Var.k0(-1777050341);
        int i2 = (uu5Var.i(cv2Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            nu2 nu2Var = (nu2) zsk.B(cv2Var.q, uu5Var).getValue();
            boolean zI = uu5Var.i(cv2Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                un unVar = new un(1, cv2Var, cv2.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/comments/CommentsAction;)V", 0, (byte) 12);
                uu5Var.t0(unVar);
                objT = unVar;
            }
            r(nu2Var, et5Var, gt5Var, (gt5) ((fu5) objT), uu5Var, i2 & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jt2(cv2Var, et5Var, gt5Var, i, (byte) 3);
        }
    }

    public static final void C(final String str, final boolean z, final sr9 sr9Var, final boolean z2, uu5 uu5Var, final int i) {
        sr9 sr9Var2;
        Object obj;
        int length;
        uu5Var.k0(294645799);
        int i2 = i | (uu5Var.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        int i3 = i2 | (uu5Var.h(z2) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            String strA = op2.a(i3 & 14, uu5Var, str);
            egc egcVar = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(egcVar)).b.l, wl2.c(0.8f, ((pl8) uu5Var.k(egcVar)).a.q), 0L, null, null, 0L, null, qt.D(18), null, null, 0, 16646142);
            long jC = wl2.c(0.8f, ((pl8) uu5Var.k(egcVar)).a.q);
            long j = ((hc2) uu5Var.k(p6h.g)).i;
            boolean zF = uu5Var.f(j);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (zF || objT == obj2) {
                obj = obj2;
                int i4 = 127;
                objT = new gfd(new ffd(new a5h(new f2g(j, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14), i4), i4);
                uu5Var.t0(objT);
            } else {
                obj = obj2;
            }
            gfd gfdVar = (gfd) objT;
            if (z2) {
                uu5Var.i0(-1119074632);
                boolean zG = uu5Var.g(strA) | ((i3 & 112) == 32);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj) {
                    objT2 = z ? strA : w0(280, strA);
                    uu5Var.t0(objT2);
                }
                byte b2 = 0;
                fcb.s(new bu2(t5hVarA, b2), new mu2(jC, b2), ul8.N(-1157467580, new aj((Object) sr9Var, (Object) strA, (Object) gfdVar, objT2, (byte) 17), uu5Var), uu5Var, 24576);
                uu5Var.r(false);
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b3 = 0;
                    f0dVarW.d = new ut5() { // from class: cu2
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int iK = nal.K(s | 1);
                                    cz1.C(str, z, sr9Var, z2, (uu5) obj3, iK);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int iK2 = nal.K(s | 1);
                                    cz1.C(str, z, sr9Var, z2, (uu5) obj3, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z3 = false;
            uu5Var.i0(-1118425957);
            uu5Var.r(false);
            boolean zG2 = uu5Var.g(strA);
            Object objT3 = uu5Var.T();
            Object obj3 = objT3;
            if (zG2 || objT3 == obj) {
                ArrayList arrayList = new ArrayList();
                q02 q02Var = new q02(z1d.b(new z1d("\\[spoiler\\](.*?)\\[/spoiler\\]", a2d.u), strA));
                int i5 = 0;
                while (q02Var.hasNext()) {
                    ol8 ol8Var = (ol8) q02Var.next();
                    if (ol8Var.b().q > i5) {
                        String strSubstring = strA.substring(i5, ol8Var.b().q);
                        if (strSubstring.length() > 0) {
                            arrayList.add(new uq2(strSubstring));
                        }
                    }
                    arrayList.add(new tq2((String) ((ml8) ol8Var.a()).get(1)));
                    i5 = ol8Var.b().t + 1;
                }
                if (i5 < strA.length()) {
                    String strSubstring2 = strA.substring(i5);
                    if (strSubstring2.length() > 0) {
                        arrayList.add(new uq2(strSubstring2));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new uq2(strA));
                }
                uu5Var.t0(arrayList);
                obj3 = arrayList;
            }
            List<vq2> list = (List) obj3;
            boolean zG3 = uu5Var.g(list) | ((i3 & 112) == 32);
            Object objT4 = uu5Var.T();
            if (zG3 || objT4 == obj) {
                if (!z) {
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 280;
                    for (vq2 vq2Var : list) {
                        if (i6 <= 0) {
                            break;
                        }
                        if (vq2Var instanceof uq2) {
                            String str2 = ((uq2) vq2Var).a;
                            if (str2.length() <= i6) {
                                arrayList2.add(vq2Var);
                                length = str2.length();
                            } else {
                                arrayList2.add(new uq2(w0(i6, str2)));
                                i6 = 0;
                            }
                        } else if (!(vq2Var instanceof tq2)) {
                            qp3.c();
                            return;
                        } else {
                            arrayList2.add(vq2Var);
                            length = ((tq2) vq2Var).a.length();
                        }
                        i6 -= length;
                    }
                    list = arrayList2;
                }
                uu5Var.t0(list);
                objT4 = list;
            }
            List list2 = (List) objT4;
            boolean zG4 = uu5Var.g(list2);
            Object objT5 = uu5Var.T();
            if (zG4 || objT5 == obj) {
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((vq2) it.next()) instanceof tq2) {
                            z3 = true;
                            break;
                        }
                    }
                }
                objT5 = Boolean.valueOf(z3);
                uu5Var.t0(objT5);
            }
            boolean zBooleanValue = ((Boolean) objT5).booleanValue();
            byte b4 = 1;
            bu2 bu2Var = new bu2(t5hVarA, b4);
            mu2 mu2Var = new mu2(jC, b4);
            sr9Var2 = sr9Var;
            fcb.s(bu2Var, mu2Var, ul8.N(-1918040151, new s9(zBooleanValue, list2, sr9Var2, gfdVar), uu5Var), uu5Var, 24576);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b5 = 1;
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW2.d = new ut5() { // from class: cu2
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    byte b6 = b5;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b6) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iK = nal.K(s | 1);
                            cz1.C(str, z, sr9Var3, z2, (uu5) obj4, iK);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iK2 = nal.K(s | 1);
                            cz1.C(str, z, sr9Var3, z2, (uu5) obj4, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void D(ah3 ah3Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        boolean z;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(10221828);
        int i2 = i | (uu5Var2.g(ah3Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            pg1 pg1Var = xe8.H;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f));
            boolean zI = uu5Var2.i(l76Var) | ((i2 & 896) == 256);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new vg0(l76Var, et5Var2, (byte) 1);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarS = ayc.s(sr9VarH, false, null, null, null, (et5) objT, et5Var, 239);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarS);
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
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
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
            gjg.a(ttf.p(pr9Var, 72.0f), khd.a, akd.n(uu5Var2).r, 0L, 0.0f, 0.0f, null, ul8.N(2043845901, new f6(ah3Var, (byte) 9), uu5Var2), uu5Var2, 12582918, 120);
            r9g.b(yn1.a.a(pr9Var, xe8.w), null, Integer.valueOf(ah3Var.a), uu5Var, 0, 2);
            b3.t(uu5Var, true, pr9Var, 8.0f, uu5Var);
            r4h.b(ah3Var.b, null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var).n, uu5Var, 0, 24960, 109562);
            uu5Var2 = uu5Var;
            String str = ah3Var.c;
            if (str == null) {
                uu5Var2.i0(-1939537963);
                uu5Var2.r(false);
                z = false;
            } else {
                uu5Var2.i0(-1939537962);
                z = false;
                r4h.b(str, null, wl2.c(0.6f, akd.n(uu5Var2).q), null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 24960, 109562);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            Integer num = ah3Var.e;
            if (num == null) {
                uu5Var2.i0(-1939160693);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(-1939160692);
                int iIntValue = num.intValue();
                r4h.b(ual.V(R.plurals.streak_episode_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 24576, 113658);
                uu5Var2 = uu5Var;
                uu5Var2.r(z);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(ah3Var, et5Var, et5Var2, false, i, (byte) 20);
        }
    }

    public static final void E(ah3 ah3Var, t5h t5hVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1940710779);
        int i2 = i | (uu5Var2.g(ah3Var) ? 4 : 2) | (uu5Var2.g(t5hVar) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            String str = ah3Var.d;
            if (str == null || str.length() == 0) {
                uu5Var2.i0(1160502179);
                wa9 wa9VarC = tn1.c(xe8.y, false);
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
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                r4h.b(c17.a(ah3Var.b), null, wl2.c(0.6f, ((pl8) uu5Var2.k(sl8.a)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, (i2 << 18) & 29360128, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1160207524);
                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                hv6Var.c = ah3Var.d;
                qgl.a(hv6Var.a(), ah3Var.b, sr9Var, s73.a, uu5Var2, 1573248, 1976);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(ah3Var, t5hVar, sr9Var, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:260:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:263:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:265:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:268:0x080a  */
    /* JADX WARN: Code duplicated, block: B:269:0x080c  */
    /* JADX WARN: Code duplicated, block: B:273:0x081a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0869  */
    /* JADX WARN: Code duplicated, block: B:277:0x086d  */
    /* JADX WARN: Code duplicated, block: B:280:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:283:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:284:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:288:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:291:0x0932  */
    /* JADX WARN: Code duplicated, block: B:292:0x0936  */
    /* JADX WARN: Code duplicated, block: B:294:0x0973  */
    /* JADX WARN: Code duplicated, block: B:297:0x0982 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x0984  */
    /* JADX WARN: Code duplicated, block: B:300:0x0996  */
    /* JADX WARN: Code duplicated, block: B:301:0x099b  */
    /* JADX WARN: Code duplicated, block: B:304:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:307:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:311:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:312:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:321:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:323:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:325:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:327:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:328:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:335:0x0bfa A[ADDED_TO_REGION] */
    public static final void F(final yth ythVar, final int i, final boolean z, final String str, final iyc iycVar, final boolean z2, final v2 v2Var, final boolean z3, final tdb tdbVar, final tdb tdbVar2, final Long l, final deb debVar, final tdb tdbVar3, final deb debVar2, final gt5 gt5Var, final gt5 gt5Var2, final ut5 ut5Var, final et5 et5Var, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, uu5 uu5Var, final int i2) {
        boolean z4;
        sr9 sr9VarR;
        tdb tdbVar4;
        boolean z5;
        int i3;
        boolean z6;
        uu5 uu5Var2;
        float f2;
        uu5 uu5Var3;
        Object objT;
        boolean z7;
        boolean z8;
        boolean zI;
        Object gv1Var;
        e00 e00Var;
        uu5 uu5Var4;
        float f3;
        Object objT2;
        boolean z9;
        boolean zI2;
        Object objT3;
        Object objT4;
        boolean z10;
        boolean zI3;
        Object objT5;
        rei reiVar;
        uu5 uu5Var5 = uu5Var;
        String str2 = ythVar.b;
        String str3 = ythVar.f;
        oei oeiVar = ythVar.m;
        int i4 = ythVar.h;
        uu5Var5.k0(1057199468);
        int i5 = i2 | (uu5Var5.i(ythVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= uu5Var5.e(i) ? 32 : 16;
        }
        int i6 = i5 | (uu5Var5.h(z) ? 256 : 128) | (uu5Var5.g(str) ? 2048 : 1024) | (uu5Var5.e(iycVar == null ? -1 : iycVar.ordinal()) ? 16384 : 8192) | (uu5Var5.h(z2) ? 131072 : 65536) | (uu5Var5.i(v2Var) ? 1048576 : 524288) | (uu5Var5.h(z3) ? 8388608 : 4194304) | (uu5Var5.g(tdbVar) ? 67108864 : 33554432) | (uu5Var5.i(tdbVar2) ? 536870912 : 268435456);
        int i7 = (uu5Var5.g(l) ? 4 : 2) | (uu5Var5.g(debVar) ? 32 : 16) | (uu5Var5.i(tdbVar3) ? 256 : 128) | (uu5Var5.g(debVar2) ? 2048 : 1024) | (uu5Var5.i(gt5Var) ? 16384 : 8192) | (uu5Var5.i(gt5Var2) ? 131072 : 65536) | (uu5Var5.i(ut5Var) ? 1048576 : 524288) | (uu5Var5.i(et5Var) ? 8388608 : 4194304) | (uu5Var5.i(gt5Var3) ? 67108864 : 33554432) | (uu5Var5.i(gt5Var4) ? 536870912 : 268435456);
        int i8 = (uu5Var5.i(gt5Var5) ? (char) 4 : (char) 2) | (uu5Var5.i(gt5Var6) ? ' ' : (char) 16) | (uu5Var5.i(gt5Var7) ? (char) 256 : (char) 128);
        if (uu5Var5.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true)) {
            if (str == null) {
                z4 = false;
            } else {
                if (e77.i((oeiVar == null || (reiVar = oeiVar.h) == null) ? null : reiVar.a, str)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            long j = ythVar.a;
            boolean z11 = oeiVar != null && (oeiVar.e || oeiVar.f);
            boolean zG = uu5Var5.g(str3);
            boolean z12 = z11;
            Object objT6 = uu5Var5.T();
            jy1 jy1Var = a13.a;
            if (zG || objT6 == jy1Var) {
                objT6 = str3 != null ? v0(str3) : null;
                uu5Var5.t0(objT6);
            }
            String str4 = (String) objT6;
            Object objT7 = uu5Var5.T();
            if (objT7 == jy1Var) {
                objT7 = tl8.B(Boolean.FALSE);
                uu5Var5.t0(objT7);
            }
            e4a e4aVar = (e4a) objT7;
            pr9 pr9Var = pr9.q;
            boolean z13 = z4;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 8.0f, 0.0f, 0.0f, 0.0f, 14);
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, xe8.D, uu5Var5, 0);
            int iHashCode = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB = uu5Var5.B();
            sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarJ0);
            u03.d.getClass();
            uu5Var5.m0();
            boolean zF = uu5Var5.F();
            za7 za7Var = ci7.l0;
            if (zF) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var5, xhdVarA);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var5, u13VarB);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var5, numValueOf);
            tl8.K(uu5Var5);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var5, sr9VarF0);
            tn1.a(0, uu5Var5, v76.w(ttf.h(ttf.t(pr9Var, 2.0f), 40.0f), wl2.c(0.3f, akd.n(uu5Var5).a), khd.b(1.0f)));
            ayc.k(uu5Var5, ttf.t(pr9Var, 12.0f));
            aid aidVar = aid.a;
            sr9 sr9VarB = aidVar.b(1.0f, pr9Var, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
            int iHashCode2 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB2 = uu5Var5.B();
            sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9VarB);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, bo2VarA);
            tl8.P(e00Var3, uu5Var5, u13VarB2);
            tb2.x(iHashCode2, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF1);
            qg1 qg1Var = xe8.E;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var5, 48);
            int iHashCode3 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB3 = uu5Var5.B();
            sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarF);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, xhdVarA2);
            tl8.P(e00Var3, uu5Var5, u13VarB3);
            tb2.x(iHashCode3, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF2);
            sr9 sr9VarG = dtk.g(aidVar.b(1.0f, pr9Var, true), khd.b(4.0f));
            boolean z14 = (oeiVar == null || gt5Var7 == null) ? false : true;
            boolean zI4 = uu5Var5.i(oeiVar) | ((i8 & 896) == 256);
            Object objT8 = uu5Var5.T();
            if (zI4 || objT8 == jy1Var) {
                objT8 = new tt2(oeiVar, gt5Var7, (byte) 1);
                uu5Var5.t0(objT8);
            }
            sr9 sr9VarQ = ayc.q(sr9VarG, z14, null, null, (et5) objT8, 14);
            xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var5, 48);
            int iHashCode4 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB4 = uu5Var5.B();
            sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarQ);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, xhdVarA3);
            tl8.P(e00Var3, uu5Var5, u13VarB4);
            tb2.x(iHashCode4, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF3);
            sr9 sr9VarP = ttf.p(pr9Var, 28.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode5 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB5 = uu5Var5.B();
            sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarP);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, wa9VarC);
            tl8.P(e00Var3, uu5Var5, u13VarB5);
            tb2.x(iHashCode5, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF4);
            gjg.a(ttf.d(pr9Var, 1.0f), khd.a, wl2.c(0.2f, akd.n(uu5Var5).a), 0L, 0.0f, 0.0f, null, ul8.N(-1910138487, new vt2(oeiVar, (byte) 0), uu5Var5), uu5Var5, 12582918, 120);
            uu5Var5.u();
            ayc.k(uu5Var5, ttf.t(pr9Var, 8.0f));
            String strB = oeiVar != null ? oeiVar.b() : null;
            if (strB == null) {
                uu5Var5.i0(-1583422196);
                strB = ual.d0(R.string.anonymous, uu5Var5);
            } else {
                uu5Var5.i0(-1583422847);
            }
            uu5Var5.v();
            r4h.b(strB, aidVar.b(1.0f, pr9Var, false), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var5).o, uu5Var5, 1572864, 24960, 110524);
            if (z12) {
                uu5Var5.i0(-1583410028);
                M(0, uu5Var5);
            } else {
                uu5Var5.i0(-1841061000);
            }
            uu5Var5.v();
            if (str4 != null) {
                uu5Var5.i0(-1840984957);
                r4h.b(" - ".concat(str4), null, wl2.c(0.5f, akd.n(uu5Var5).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).o, uu5Var5, 0, 0, 131066);
                uu5Var5.v();
            } else {
                uu5Var5.i0(-1840727688);
                uu5Var5.v();
            }
            zq2.a(12.0f, 432, 0, uu5Var5, leg.J0(pr9Var, 6.0f, 0.0f, 0.0f, 0.0f, 14), ythVar.p);
            uu5Var5.u();
            if (z13) {
                uu5Var5.i0(-971345164);
            } else {
                uu5Var5.i0(1077043268);
                sq2.a(ythVar, 14.0f, uu5Var5, i6 & 14, 0);
            }
            uu5Var5.v();
            uu5Var5.u();
            ayc.k(uu5Var5, ttf.h(pr9Var, 4.0f));
            boolean z15 = ythVar.c;
            boolean zG2 = uu5Var5.g(str2);
            Object objT9 = uu5Var5.T();
            if (zG2 || objT9 == jy1Var) {
                objT9 = Boolean.valueOf(xcg.K0(str2, "[spoiler]", true));
                uu5Var5.t0(objT9);
            }
            A(ythVar.o, ythVar.a, ul8.N(1487217375, new wt2(ythVar, z15, ((Boolean) objT9).booleanValue()), uu5Var5), uu5Var5, 384);
            ayc.k(uu5Var5, ttf.h(pr9Var, 6.0f));
            xhd xhdVarA4 = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var5, 54);
            int iHashCode6 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB6 = uu5Var5.B();
            sr9 sr9VarF5 = v7h.f0(uu5Var5, pr9Var);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, xhdVarA4);
            tl8.P(e00Var3, uu5Var5, u13VarB6);
            tb2.x(iHashCode6, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF5);
            Long lValueOf = Long.valueOf(j);
            Integer numValueOf2 = Integer.valueOf(ythVar.i);
            boolean zI5 = uu5Var5.i(ythVar) | ((i7 & 234881024) == 67108864);
            Object objT10 = uu5Var5.T();
            if (zI5 || objT10 == jy1Var) {
                objT10 = new fu2(ythVar, gt5Var3, null, (byte) 1);
                uu5Var5.t0(objT10);
            }
            jn4.i(lValueOf, numValueOf2, (ut5) objT10, uu5Var5);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode7 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB7 = uu5Var5.B();
            sr9 sr9VarF6 = v7h.f0(uu5Var5, pr9Var);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, wa9VarC2);
            tl8.P(e00Var3, uu5Var5, u13VarB7);
            tb2.x(iHashCode7, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF6);
            sr9 sr9VarG2 = dtk.g(pr9Var, new z3g(16.0f));
            if (z) {
                uu5Var5.i0(60892239);
                Object objT11 = uu5Var5.T();
                if (objT11 == jy1Var) {
                    objT11 = v76.j();
                    uu5Var5.t0(objT11);
                }
                c3a c3aVar = (c3a) objT11;
                fgd fgdVarA = sfd.a(true, 20.0f, 0L, null, 252);
                boolean z16 = !z2;
                boolean zI6 = ((i7 & 458752) == 131072) | uu5Var5.i(ythVar);
                Object objT12 = uu5Var5.T();
                if (zI6 || objT12 == jy1Var) {
                    objT12 = new xt2(gt5Var2, ythVar, (byte) 0);
                    uu5Var5.t0(objT12);
                }
                et5 et5Var2 = (et5) objT12;
                boolean zI7 = ((i7 & 57344) == 16384) | uu5Var5.i(ythVar);
                Object objT13 = uu5Var5.T();
                if (zI7 || objT13 == jy1Var) {
                    objT13 = new xt2(gt5Var, ythVar, (byte) 1);
                    uu5Var5.t0(objT13);
                }
                sr9VarR = ayc.r(pr9Var, c3aVar, fgdVarA, z16, null, null, et5Var2, (et5) objT13, 440);
                uu5Var5.v();
            } else {
                uu5Var5.i0(61397601);
                uu5Var5.v();
                sr9VarR = pr9Var;
            }
            sr9 sr9VarG0 = leg.G0(sr9VarG2.K(sr9VarR), 6.0f, 2.0f);
            xhd xhdVarA5 = uhd.a(ce0Var, qg1Var, uu5Var5, 48);
            int iHashCode8 = Long.hashCode(ayc.D(uu5Var5));
            u13 u13VarB8 = uu5Var5.B();
            sr9 sr9VarF7 = v7h.f0(uu5Var5, sr9VarG0);
            uu5Var5.m0();
            if (uu5Var5.F()) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var2, uu5Var5, xhdVarA5);
            tl8.P(e00Var3, uu5Var5, u13VarB8);
            tb2.x(iHashCode8, uu5Var5, e00Var4, uu5Var5);
            tl8.P(e00Var5, uu5Var5, sr9VarF7);
            if (z2) {
                uu5Var5.i0(-1097688071);
                r4c.a(ttf.p(pr9Var, 12.0f), ((hc2) uu5Var5.k(p6h.g)).i, 1.5f, 0L, 0, 0.0f, uu5Var, 390, 56);
                uu5Var5 = uu5Var;
                uu5Var5.v();
            } else {
                if (ythVar.i > 0 || z) {
                    uu5Var5.i0(-1097370445);
                    tdbVar4 = tdbVar2;
                    hyc.e((p7i) tdbVar4.get(Long.valueOf(j)), iycVar, ythVar.i, null, uu5Var5, (i6 >> 9) & 112);
                    uu5Var5.v();
                } else {
                    uu5Var5.i0(-1097091755);
                    uu5Var5.v();
                }
                uu5Var5.u();
                if (l == null && l.longValue() == j) {
                    uu5Var5.i0(62431792);
                    p7i p7iVar = (p7i) tdbVar4.get(Long.valueOf(j));
                    boolean zI8 = ((i7 & 3670016) == 1048576) | uu5Var5.i(ythVar);
                    Object objT14 = uu5Var5.T();
                    if (zI8 || objT14 == jy1Var) {
                        objT14 = new yt2(ut5Var, ythVar, (byte) 0);
                        uu5Var5.t0(objT14);
                    }
                    hyc.b(iycVar, p7iVar, (gt5) objT14, et5Var, null, uu5Var5, ((i6 >> 12) & 14) | ((i7 >> 12) & 7168));
                    uu5Var5.v();
                } else {
                    uu5Var5.i0(62771025);
                    uu5Var5.v();
                }
                uu5Var5.u();
                nsh.b(ythVar.k, ythVar.b, null, Long.valueOf(j), 14.0f, 0.5f, uu5Var5, 196608, 4);
                if (z13) {
                    uu5Var5.i0(-1715507286);
                    sr9 sr9VarG3 = dtk.g(pr9Var, new z3g(16.0f));
                    objT2 = uu5Var5.T();
                    if (objT2 == jy1Var) {
                        objT2 = v76.j();
                        uu5Var5.t0(objT2);
                    }
                    c3a c3aVar2 = (c3a) objT2;
                    fgd fgdVarA2 = sfd.a(true, 20.0f, 0L, null, 252);
                    if ((i8 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zI2 = z9 | uu5Var5.i(ythVar);
                    objT3 = uu5Var5.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new xt2(gt5Var5, ythVar, (byte) 2);
                        uu5Var5.t0(objT3);
                    }
                    sr9 sr9VarG1 = leg.G0(ayc.p(sr9VarG3, c3aVar2, fgdVarA2, false, null, null, (et5) objT3, 28), 6.0f, 2.0f);
                    xhd xhdVarA6 = uhd.a(new ee0(3.0f, true, new ds()), qg1Var, uu5Var5, 54);
                    int iHashCode9 = Long.hashCode(ayc.D(uu5Var5));
                    u13 u13VarB9 = uu5Var5.B();
                    sr9 sr9VarF8 = v7h.f0(uu5Var5, sr9VarG1);
                    uu5Var5.m0();
                    if (uu5Var5.F()) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var2, uu5Var5, xhdVarA6);
                    tl8.P(e00Var3, uu5Var5, u13VarB9);
                    tb2.x(iHashCode9, uu5Var5, e00Var4, uu5Var5);
                    tl8.P(e00Var5, uu5Var5, sr9VarF8);
                    rs6.a(sy1.S(), ual.d0(R.string.edit, uu5Var5), ttf.p(pr9Var, 14.0f), wl2.c(0.5f, akd.n(uu5Var5).q), uu5Var5, 0, 0);
                    uu5Var5.u();
                    sr9 sr9VarG4 = dtk.g(pr9Var, new z3g(16.0f));
                    objT4 = uu5Var5.T();
                    if (objT4 == jy1Var) {
                        objT4 = v76.j();
                        uu5Var5.t0(objT4);
                    }
                    c3a c3aVar3 = (c3a) objT4;
                    fgd fgdVarA3 = sfd.a(true, 20.0f, 0L, null, 252);
                    if ((i8 & 112) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI3 = z10 | uu5Var5.i(ythVar);
                    objT5 = uu5Var5.T();
                    if (zI3 || objT5 == jy1Var) {
                        objT5 = new xt2(gt5Var6, ythVar, (byte) 3);
                        uu5Var5.t0(objT5);
                    }
                    sr9 sr9VarG5 = leg.G0(ayc.p(sr9VarG4, c3aVar3, fgdVarA3, false, null, null, (et5) objT5, 28), 6.0f, 2.0f);
                    z5 = true;
                    xhd xhdVarA7 = uhd.a(new ee0(3.0f, true, new ds()), qg1Var, uu5Var5, 54);
                    int iHashCode10 = Long.hashCode(ayc.D(uu5Var5));
                    u13 u13VarB10 = uu5Var5.B();
                    sr9 sr9VarF9 = v7h.f0(uu5Var5, sr9VarG5);
                    uu5Var5.m0();
                    if (uu5Var5.F()) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var2, uu5Var5, xhdVarA7);
                    tl8.P(e00Var3, uu5Var5, u13VarB10);
                    tb2.x(iHashCode10, uu5Var5, e00Var4, uu5Var5);
                    tl8.P(e00Var5, uu5Var5, sr9VarF9);
                    rs6.a(ez1.x(), ual.d0(R.string.delete, uu5Var5), ttf.p(pr9Var, 14.0f), wl2.c(0.6f, akd.n(uu5Var5).w), uu5Var5, 0, 0);
                    uu5Var5.u();
                    uu5Var5.v();
                } else {
                    z5 = true;
                    uu5Var5.i0(-1713415189);
                    uu5Var5.v();
                }
                i3 = 2;
                if (i4 > 0) {
                    if (i < 2) {
                        uu5Var5.i0(-1713270636);
                        if (((Boolean) e4aVar.getValue()).booleanValue()) {
                            f2 = 180.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        uu5Var3 = uu5Var5;
                        zz zzVarB = b00.b(f2, null, "nested_arrow_rotation", null, uu5Var3, 3072, 22);
                        sr9 sr9VarG6 = dtk.g(pr9Var, new z3g(16.0f));
                        objT = uu5Var3.T();
                        if (objT == jy1Var) {
                            objT = v76.j();
                            uu5Var3.t0(objT);
                        }
                        c3a c3aVar4 = (c3a) objT;
                        fgd fgdVarA4 = sfd.a(true, 20.0f, 0L, null, 252);
                        boolean zI9 = uu5Var3.i(v2Var);
                        if ((i6 & 29360128) == 8388608) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z17 = zI9 | z7;
                        if ((i7 & 1879048192) == 536870912) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zI = z17 | z8 | uu5Var3.i(ythVar);
                        Object objT15 = uu5Var3.T();
                        if (!zI || objT15 == jy1Var) {
                            e00Var = e00Var3;
                            uu5Var4 = uu5Var3;
                            z5 = true;
                            f3 = 3.0f;
                            z6 = false;
                            gv1Var = new gv1(v2Var, z3, gt5Var4, ythVar, e4aVar);
                            uu5Var4.t0(gv1Var);
                        } else {
                            e00Var = e00Var3;
                            uu5Var4 = uu5Var3;
                            gv1Var = objT15;
                            z5 = true;
                            f3 = 3.0f;
                            z6 = false;
                        }
                        sr9 sr9VarG7 = leg.G0(ayc.p(sr9VarG6, c3aVar4, fgdVarA4, false, null, null, (et5) gv1Var, 28), 6.0f, 2.0f);
                        xhd xhdVarA8 = uhd.a(new ee0(f3, z5, new ds()), qg1Var, uu5Var4, 54);
                        int iHashCode11 = Long.hashCode(ayc.D(uu5Var4));
                        u13 u13VarB11 = uu5Var4.B();
                        sr9 sr9VarF10 = v7h.f0(uu5Var4, sr9VarG7);
                        uu5Var4.m0();
                        if (uu5Var4.F()) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(e00Var2, uu5Var4, xhdVarA8);
                        tl8.P(e00Var, uu5Var4, u13VarB11);
                        tb2.x(iHashCode11, uu5Var4, e00Var4, uu5Var4);
                        tl8.P(e00Var5, uu5Var4, sr9VarF10);
                        rs6.a(aab.f0(), ual.d0(R.string.replies, uu5Var4), ttf.p(pr9Var, 14.0f), wl2.c(0.5f, akd.n(uu5Var4).q), uu5Var4, 0, 0);
                        r4h.b(String.valueOf(i4), null, wl2.c(0.5f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
                        rs6.a(qt.A(), null, aab.n0(ttf.p(pr9Var, 12.0f), ((Number) zzVarB.getValue()).floatValue()), wl2.c(0.5f, akd.n(uu5Var).q), uu5Var, 48, 0);
                        uu5Var.u();
                        uu5Var.v();
                        uu5Var2 = uu5Var;
                        i3 = 2;
                    } else {
                        z6 = false;
                        if (i >= 2) {
                            uu5Var5.i0(-1710772935);
                            sr9 sr9VarG8 = leg.G0(pr9Var, 6.0f, 2.0f);
                            xhd xhdVarA9 = uhd.a(new ee0(3.0f, z5, new ds()), qg1Var, uu5Var5, 54);
                            int iHashCode12 = Long.hashCode(ayc.D(uu5Var5));
                            u13 u13VarB12 = uu5Var5.B();
                            sr9 sr9VarF11 = v7h.f0(uu5Var5, sr9VarG8);
                            uu5Var5.m0();
                            if (uu5Var5.F()) {
                                uu5Var5.l(za7Var);
                            } else {
                                uu5Var5.w0();
                            }
                            tl8.P(e00Var2, uu5Var5, xhdVarA9);
                            tl8.P(e00Var3, uu5Var5, u13VarB12);
                            tb2.x(iHashCode12, uu5Var5, e00Var4, uu5Var5);
                            tl8.P(e00Var5, uu5Var5, sr9VarF11);
                            rs6.a(aab.f0(), null, ttf.p(pr9Var, 14.0f), wl2.c(0.4f, akd.n(uu5Var5).q), uu5Var5, 48, 0);
                            uu5 uu5Var6 = uu5Var5;
                            r4h.b(ual.e0(R.string.more_replies, new Object[]{Integer.valueOf(i4)}, uu5Var5), null, wl2.c(0.4f, akd.n(uu5Var5).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).o, uu5Var6, 0, 0, 131066);
                            uu5Var2 = uu5Var6;
                            uu5Var2.u();
                            uu5Var2.v();
                        }
                    }
                    uu5Var2.u();
                    if (((Boolean) e4aVar.getValue()).booleanValue() && i < i3) {
                        z6 = z5;
                    }
                    ul8.f(z6, null, qr4.d(null, 15).a(qr4.f(null, 0.0f, 3)), qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-860054150, new vt5() { // from class: zt2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            boolean z18;
                            uu5 uu5Var7;
                            zt2 zt2Var = this;
                            uu5 uu5Var8 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((u20) obj).getClass();
                            boolean z19 = false;
                            int i9 = 1;
                            if (uu5Var8.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                pr9 pr9Var2 = pr9.q;
                                sr9 sr9VarJ1 = leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                be0 be0Var = jn4.c;
                                pg1 pg1Var = xe8.G;
                                bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var8, 0);
                                int iHashCode13 = Long.hashCode(uu5Var8.U);
                                scb scbVarM = uu5Var8.m();
                                sr9 sr9VarF12 = v7h.f0(uu5Var8, sr9VarJ1);
                                u03.d.getClass();
                                uu5Var8.m0();
                                boolean z20 = uu5Var8.T;
                                et5 et5Var3 = ci7.l0;
                                if (z20) {
                                    uu5Var8.l(et5Var3);
                                } else {
                                    uu5Var8.w0();
                                }
                                e00 e00Var6 = akd.y;
                                tl8.P(e00Var6, uu5Var8, bo2VarA2);
                                e00 e00Var7 = akd.x;
                                tl8.P(e00Var7, uu5Var8, scbVarM);
                                Integer numValueOf3 = Integer.valueOf(iHashCode13);
                                e00 e00Var8 = akd.z;
                                tl8.P(e00Var8, uu5Var8, numValueOf3);
                                tl8.K(uu5Var8);
                                e00 e00Var9 = akd.w;
                                tl8.P(e00Var9, uu5Var8, sr9VarF12);
                                if (z3) {
                                    uu5Var8.i0(-521258356);
                                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 6.0f, 1);
                                    wa9 wa9VarC3 = tn1.c(xe8.y, false);
                                    int iHashCode14 = Long.hashCode(uu5Var8.U);
                                    scb scbVarM2 = uu5Var8.m();
                                    sr9 sr9VarF13 = v7h.f0(uu5Var8, sr9VarH0);
                                    uu5Var8.m0();
                                    if (uu5Var8.T) {
                                        uu5Var8.l(et5Var3);
                                    } else {
                                        uu5Var8.w0();
                                    }
                                    tl8.P(e00Var6, uu5Var8, wa9VarC3);
                                    tl8.P(e00Var7, uu5Var8, scbVarM2);
                                    tb2.x(iHashCode14, uu5Var8, e00Var8, uu5Var8);
                                    tl8.P(e00Var9, uu5Var8, sr9VarF13);
                                    r4c.a(ttf.p(pr9Var2, 16.0f), 0L, 1.5f, 0L, 0, 0.0f, uu5Var8, 390, 58);
                                    uu5Var8.r(true);
                                    uu5Var8.r(false);
                                    z18 = true;
                                    uu5Var7 = uu5Var8;
                                } else {
                                    v2 v2Var2 = v2Var;
                                    if (v2Var2.isEmpty()) {
                                        z18 = true;
                                        uu5Var8.i0(-518836450);
                                        uu5Var8.r(false);
                                        uu5Var7 = uu5Var8;
                                    } else {
                                        uu5Var8.i0(-520742113);
                                        bo2 bo2VarA3 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var8, 6);
                                        int iHashCode15 = Long.hashCode(uu5Var8.U);
                                        scb scbVarM3 = uu5Var8.m();
                                        sr9 sr9VarF14 = v7h.f0(uu5Var8, pr9Var2);
                                        uu5Var8.m0();
                                        if (uu5Var8.T) {
                                            uu5Var8.l(et5Var3);
                                        } else {
                                            uu5Var8.w0();
                                        }
                                        tl8.P(e00Var6, uu5Var8, bo2VarA3);
                                        tl8.P(e00Var7, uu5Var8, scbVarM3);
                                        tb2.x(iHashCode15, uu5Var8, e00Var8, uu5Var8);
                                        tl8.P(e00Var9, uu5Var8, sr9VarF14);
                                        uu5Var8.i0(1469772058);
                                        uu5 uu5Var9 = uu5Var8;
                                        for (Iterator it = v2Var2.iterator(); it.hasNext(); it = it) {
                                            yth ythVar2 = (yth) it.next();
                                            int i10 = i + i9;
                                            long j2 = ythVar2.a;
                                            Long lValueOf2 = Long.valueOf(j2);
                                            uu5 uu5Var10 = uu5Var9;
                                            tdb tdbVar5 = tdbVar;
                                            iyc iycVar2 = (iyc) tdbVar5.get(lValueOf2);
                                            Long lValueOf3 = Long.valueOf(j2);
                                            boolean z21 = z19;
                                            deb debVar3 = debVar;
                                            boolean zContains = debVar3.contains(lValueOf3);
                                            Long lValueOf4 = Long.valueOf(j2);
                                            int i11 = i9;
                                            tdb tdbVar6 = tdbVar3;
                                            v2 v2Var3 = (v2) tdbVar6.get(lValueOf4);
                                            if (v2Var3 == null) {
                                                v2Var3 = dvf.t;
                                            }
                                            Long lValueOf5 = Long.valueOf(j2);
                                            deb debVar4 = debVar2;
                                            cz1.F(ythVar2, i10, z, str, iycVar2, zContains, v2Var3, debVar4.contains(lValueOf5), tdbVar5, tdbVar2, l, debVar3, tdbVar6, debVar4, gt5Var, gt5Var2, ut5Var, et5Var, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, uu5Var10, 0);
                                            i9 = i11;
                                            z19 = z21;
                                            uu5Var9 = uu5Var10;
                                            zt2Var = this;
                                        }
                                        boolean z22 = z19;
                                        boolean z23 = i9;
                                        lra.x(uu5Var9, z22, z23, z22);
                                        z18 = z23;
                                        uu5Var7 = uu5Var9;
                                    }
                                }
                                uu5Var7.r(z18);
                            } else {
                                uu5Var8.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 1600518, 18);
                    uu5Var.u();
                    uu5Var.u();
                } else {
                    z6 = false;
                }
                uu5Var2 = uu5Var5;
                uu5Var2.i0(-1709845973);
                uu5Var2.v();
                uu5Var2.u();
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    z6 = z5;
                }
                ul8.f(z6, null, qr4.d(null, 15).a(qr4.f(null, 0.0f, 3)), qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-860054150, new vt5() { // from class: zt2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        boolean z18;
                        uu5 uu5Var7;
                        zt2 zt2Var = this;
                        uu5 uu5Var8 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((u20) obj).getClass();
                        boolean z19 = false;
                        int i9 = 1;
                        if (uu5Var8.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarJ1 = leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            be0 be0Var = jn4.c;
                            pg1 pg1Var = xe8.G;
                            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var8, 0);
                            int iHashCode13 = Long.hashCode(uu5Var8.U);
                            scb scbVarM = uu5Var8.m();
                            sr9 sr9VarF12 = v7h.f0(uu5Var8, sr9VarJ1);
                            u03.d.getClass();
                            uu5Var8.m0();
                            boolean z20 = uu5Var8.T;
                            et5 et5Var3 = ci7.l0;
                            if (z20) {
                                uu5Var8.l(et5Var3);
                            } else {
                                uu5Var8.w0();
                            }
                            e00 e00Var6 = akd.y;
                            tl8.P(e00Var6, uu5Var8, bo2VarA2);
                            e00 e00Var7 = akd.x;
                            tl8.P(e00Var7, uu5Var8, scbVarM);
                            Integer numValueOf3 = Integer.valueOf(iHashCode13);
                            e00 e00Var8 = akd.z;
                            tl8.P(e00Var8, uu5Var8, numValueOf3);
                            tl8.K(uu5Var8);
                            e00 e00Var9 = akd.w;
                            tl8.P(e00Var9, uu5Var8, sr9VarF12);
                            if (z3) {
                                uu5Var8.i0(-521258356);
                                sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 6.0f, 1);
                                wa9 wa9VarC3 = tn1.c(xe8.y, false);
                                int iHashCode14 = Long.hashCode(uu5Var8.U);
                                scb scbVarM2 = uu5Var8.m();
                                sr9 sr9VarF13 = v7h.f0(uu5Var8, sr9VarH0);
                                uu5Var8.m0();
                                if (uu5Var8.T) {
                                    uu5Var8.l(et5Var3);
                                } else {
                                    uu5Var8.w0();
                                }
                                tl8.P(e00Var6, uu5Var8, wa9VarC3);
                                tl8.P(e00Var7, uu5Var8, scbVarM2);
                                tb2.x(iHashCode14, uu5Var8, e00Var8, uu5Var8);
                                tl8.P(e00Var9, uu5Var8, sr9VarF13);
                                r4c.a(ttf.p(pr9Var2, 16.0f), 0L, 1.5f, 0L, 0, 0.0f, uu5Var8, 390, 58);
                                uu5Var8.r(true);
                                uu5Var8.r(false);
                                z18 = true;
                                uu5Var7 = uu5Var8;
                            } else {
                                v2 v2Var2 = v2Var;
                                if (v2Var2.isEmpty()) {
                                    z18 = true;
                                    uu5Var8.i0(-518836450);
                                    uu5Var8.r(false);
                                    uu5Var7 = uu5Var8;
                                } else {
                                    uu5Var8.i0(-520742113);
                                    bo2 bo2VarA3 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var8, 6);
                                    int iHashCode15 = Long.hashCode(uu5Var8.U);
                                    scb scbVarM3 = uu5Var8.m();
                                    sr9 sr9VarF14 = v7h.f0(uu5Var8, pr9Var2);
                                    uu5Var8.m0();
                                    if (uu5Var8.T) {
                                        uu5Var8.l(et5Var3);
                                    } else {
                                        uu5Var8.w0();
                                    }
                                    tl8.P(e00Var6, uu5Var8, bo2VarA3);
                                    tl8.P(e00Var7, uu5Var8, scbVarM3);
                                    tb2.x(iHashCode15, uu5Var8, e00Var8, uu5Var8);
                                    tl8.P(e00Var9, uu5Var8, sr9VarF14);
                                    uu5Var8.i0(1469772058);
                                    uu5 uu5Var9 = uu5Var8;
                                    for (Iterator it = v2Var2.iterator(); it.hasNext(); it = it) {
                                        yth ythVar2 = (yth) it.next();
                                        int i10 = i + i9;
                                        long j2 = ythVar2.a;
                                        Long lValueOf2 = Long.valueOf(j2);
                                        uu5 uu5Var10 = uu5Var9;
                                        tdb tdbVar5 = tdbVar;
                                        iyc iycVar2 = (iyc) tdbVar5.get(lValueOf2);
                                        Long lValueOf3 = Long.valueOf(j2);
                                        boolean z21 = z19;
                                        deb debVar3 = debVar;
                                        boolean zContains = debVar3.contains(lValueOf3);
                                        Long lValueOf4 = Long.valueOf(j2);
                                        int i11 = i9;
                                        tdb tdbVar6 = tdbVar3;
                                        v2 v2Var3 = (v2) tdbVar6.get(lValueOf4);
                                        if (v2Var3 == null) {
                                            v2Var3 = dvf.t;
                                        }
                                        Long lValueOf5 = Long.valueOf(j2);
                                        deb debVar4 = debVar2;
                                        cz1.F(ythVar2, i10, z, str, iycVar2, zContains, v2Var3, debVar4.contains(lValueOf5), tdbVar5, tdbVar2, l, debVar3, tdbVar6, debVar4, gt5Var, gt5Var2, ut5Var, et5Var, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, uu5Var10, 0);
                                        i9 = i11;
                                        z19 = z21;
                                        uu5Var9 = uu5Var10;
                                        zt2Var = this;
                                    }
                                    boolean z22 = z19;
                                    boolean z23 = i9;
                                    lra.x(uu5Var9, z22, z23, z22);
                                    z18 = z23;
                                    uu5Var7 = uu5Var9;
                                }
                            }
                            uu5Var7.r(z18);
                        } else {
                            uu5Var8.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 1600518, 18);
                uu5Var.u();
                uu5Var.u();
            }
            tdbVar4 = tdbVar2;
            uu5Var5.u();
            if (l == null) {
                uu5Var5.i0(62771025);
                uu5Var5.v();
            } else {
                uu5Var5.i0(62771025);
                uu5Var5.v();
            }
            uu5Var5.u();
            nsh.b(ythVar.k, ythVar.b, null, Long.valueOf(j), 14.0f, 0.5f, uu5Var5, 196608, 4);
            if (z13) {
                uu5Var5.i0(-1715507286);
                sr9 sr9VarG9 = dtk.g(pr9Var, new z3g(16.0f));
                objT2 = uu5Var5.T();
                if (objT2 == jy1Var) {
                    objT2 = v76.j();
                    uu5Var5.t0(objT2);
                }
                c3a c3aVar5 = (c3a) objT2;
                fgd fgdVarA5 = sfd.a(true, 20.0f, 0L, null, 252);
                if ((i8 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zI2 = z9 | uu5Var5.i(ythVar);
                objT3 = uu5Var5.T();
                if (zI2) {
                    objT3 = new xt2(gt5Var5, ythVar, (byte) 2);
                    uu5Var5.t0(objT3);
                } else {
                    objT3 = new xt2(gt5Var5, ythVar, (byte) 2);
                    uu5Var5.t0(objT3);
                }
                sr9 sr9VarG10 = leg.G0(ayc.p(sr9VarG9, c3aVar5, fgdVarA5, false, null, null, (et5) objT3, 28), 6.0f, 2.0f);
                xhd xhdVarA10 = uhd.a(new ee0(3.0f, true, new ds()), qg1Var, uu5Var5, 54);
                int iHashCode13 = Long.hashCode(ayc.D(uu5Var5));
                u13 u13VarB13 = uu5Var5.B();
                sr9 sr9VarF12 = v7h.f0(uu5Var5, sr9VarG10);
                uu5Var5.m0();
                if (uu5Var5.F()) {
                    uu5Var5.l(za7Var);
                } else {
                    uu5Var5.w0();
                }
                tl8.P(e00Var2, uu5Var5, xhdVarA10);
                tl8.P(e00Var3, uu5Var5, u13VarB13);
                tb2.x(iHashCode13, uu5Var5, e00Var4, uu5Var5);
                tl8.P(e00Var5, uu5Var5, sr9VarF12);
                rs6.a(sy1.S(), ual.d0(R.string.edit, uu5Var5), ttf.p(pr9Var, 14.0f), wl2.c(0.5f, akd.n(uu5Var5).q), uu5Var5, 0, 0);
                uu5Var5.u();
                sr9 sr9VarG11 = dtk.g(pr9Var, new z3g(16.0f));
                objT4 = uu5Var5.T();
                if (objT4 == jy1Var) {
                    objT4 = v76.j();
                    uu5Var5.t0(objT4);
                }
                c3a c3aVar6 = (c3a) objT4;
                fgd fgdVarA6 = sfd.a(true, 20.0f, 0L, null, 252);
                if ((i8 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI3 = z10 | uu5Var5.i(ythVar);
                objT5 = uu5Var5.T();
                if (zI3) {
                    objT5 = new xt2(gt5Var6, ythVar, (byte) 3);
                    uu5Var5.t0(objT5);
                } else {
                    objT5 = new xt2(gt5Var6, ythVar, (byte) 3);
                    uu5Var5.t0(objT5);
                }
                sr9 sr9VarG12 = leg.G0(ayc.p(sr9VarG11, c3aVar6, fgdVarA6, false, null, null, (et5) objT5, 28), 6.0f, 2.0f);
                z5 = true;
                xhd xhdVarA11 = uhd.a(new ee0(3.0f, true, new ds()), qg1Var, uu5Var5, 54);
                int iHashCode14 = Long.hashCode(ayc.D(uu5Var5));
                u13 u13VarB14 = uu5Var5.B();
                sr9 sr9VarF13 = v7h.f0(uu5Var5, sr9VarG12);
                uu5Var5.m0();
                if (uu5Var5.F()) {
                    uu5Var5.l(za7Var);
                } else {
                    uu5Var5.w0();
                }
                tl8.P(e00Var2, uu5Var5, xhdVarA11);
                tl8.P(e00Var3, uu5Var5, u13VarB14);
                tb2.x(iHashCode14, uu5Var5, e00Var4, uu5Var5);
                tl8.P(e00Var5, uu5Var5, sr9VarF13);
                rs6.a(ez1.x(), ual.d0(R.string.delete, uu5Var5), ttf.p(pr9Var, 14.0f), wl2.c(0.6f, akd.n(uu5Var5).w), uu5Var5, 0, 0);
                uu5Var5.u();
                uu5Var5.v();
            } else {
                z5 = true;
                uu5Var5.i0(-1713415189);
                uu5Var5.v();
            }
            i3 = 2;
            if (i4 > 0) {
                if (i < 2) {
                    uu5Var5.i0(-1713270636);
                    if (((Boolean) e4aVar.getValue()).booleanValue()) {
                        f2 = 180.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    uu5Var3 = uu5Var5;
                    zz zzVarB2 = b00.b(f2, null, "nested_arrow_rotation", null, uu5Var3, 3072, 22);
                    sr9 sr9VarG13 = dtk.g(pr9Var, new z3g(16.0f));
                    objT = uu5Var3.T();
                    if (objT == jy1Var) {
                        objT = v76.j();
                        uu5Var3.t0(objT);
                    }
                    c3a c3aVar7 = (c3a) objT;
                    fgd fgdVarA7 = sfd.a(true, 20.0f, 0L, null, 252);
                    boolean zI10 = uu5Var3.i(v2Var);
                    if ((i6 & 29360128) == 8388608) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z18 = zI10 | z7;
                    if ((i7 & 1879048192) == 536870912) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zI = z18 | z8 | uu5Var3.i(ythVar);
                    Object objT16 = uu5Var3.T();
                    if (zI) {
                        e00Var = e00Var3;
                        uu5Var4 = uu5Var3;
                        z5 = true;
                        f3 = 3.0f;
                        z6 = false;
                        gv1Var = new gv1(v2Var, z3, gt5Var4, ythVar, e4aVar);
                        uu5Var4.t0(gv1Var);
                    } else {
                        e00Var = e00Var3;
                        uu5Var4 = uu5Var3;
                        z5 = true;
                        f3 = 3.0f;
                        z6 = false;
                        gv1Var = new gv1(v2Var, z3, gt5Var4, ythVar, e4aVar);
                        uu5Var4.t0(gv1Var);
                    }
                    sr9 sr9VarG14 = leg.G0(ayc.p(sr9VarG13, c3aVar7, fgdVarA7, false, null, null, (et5) gv1Var, 28), 6.0f, 2.0f);
                    xhd xhdVarA12 = uhd.a(new ee0(f3, z5, new ds()), qg1Var, uu5Var4, 54);
                    int iHashCode15 = Long.hashCode(ayc.D(uu5Var4));
                    u13 u13VarB15 = uu5Var4.B();
                    sr9 sr9VarF14 = v7h.f0(uu5Var4, sr9VarG14);
                    uu5Var4.m0();
                    if (uu5Var4.F()) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var2, uu5Var4, xhdVarA12);
                    tl8.P(e00Var, uu5Var4, u13VarB15);
                    tb2.x(iHashCode15, uu5Var4, e00Var4, uu5Var4);
                    tl8.P(e00Var5, uu5Var4, sr9VarF14);
                    rs6.a(aab.f0(), ual.d0(R.string.replies, uu5Var4), ttf.p(pr9Var, 14.0f), wl2.c(0.5f, akd.n(uu5Var4).q), uu5Var4, 0, 0);
                    r4h.b(String.valueOf(i4), null, wl2.c(0.5f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
                    rs6.a(qt.A(), null, aab.n0(ttf.p(pr9Var, 12.0f), ((Number) zzVarB2.getValue()).floatValue()), wl2.c(0.5f, akd.n(uu5Var).q), uu5Var, 48, 0);
                    uu5Var.u();
                    uu5Var.v();
                    uu5Var2 = uu5Var;
                    i3 = 2;
                } else {
                    z6 = false;
                    if (i >= 2) {
                        uu5Var5.i0(-1710772935);
                        sr9 sr9VarG15 = leg.G0(pr9Var, 6.0f, 2.0f);
                        xhd xhdVarA13 = uhd.a(new ee0(3.0f, z5, new ds()), qg1Var, uu5Var5, 54);
                        int iHashCode16 = Long.hashCode(ayc.D(uu5Var5));
                        u13 u13VarB16 = uu5Var5.B();
                        sr9 sr9VarF15 = v7h.f0(uu5Var5, sr9VarG15);
                        uu5Var5.m0();
                        if (uu5Var5.F()) {
                            uu5Var5.l(za7Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var2, uu5Var5, xhdVarA13);
                        tl8.P(e00Var3, uu5Var5, u13VarB16);
                        tb2.x(iHashCode16, uu5Var5, e00Var4, uu5Var5);
                        tl8.P(e00Var5, uu5Var5, sr9VarF15);
                        rs6.a(aab.f0(), null, ttf.p(pr9Var, 14.0f), wl2.c(0.4f, akd.n(uu5Var5).q), uu5Var5, 48, 0);
                        uu5 uu5Var7 = uu5Var5;
                        r4h.b(ual.e0(R.string.more_replies, new Object[]{Integer.valueOf(i4)}, uu5Var5), null, wl2.c(0.4f, akd.n(uu5Var5).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).o, uu5Var7, 0, 0, 131066);
                        uu5Var2 = uu5Var7;
                        uu5Var2.u();
                        uu5Var2.v();
                    }
                }
                uu5Var2.u();
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    z6 = z5;
                }
                ul8.f(z6, null, qr4.d(null, 15).a(qr4.f(null, 0.0f, 3)), qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-860054150, new vt5() { // from class: zt2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        boolean z19;
                        uu5 uu5Var8;
                        zt2 zt2Var = this;
                        uu5 uu5Var9 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((u20) obj).getClass();
                        boolean z110 = false;
                        int i9 = 1;
                        if (uu5Var9.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarJ1 = leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            be0 be0Var = jn4.c;
                            pg1 pg1Var = xe8.G;
                            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var9, 0);
                            int iHashCode17 = Long.hashCode(uu5Var9.U);
                            scb scbVarM = uu5Var9.m();
                            sr9 sr9VarF16 = v7h.f0(uu5Var9, sr9VarJ1);
                            u03.d.getClass();
                            uu5Var9.m0();
                            boolean z20 = uu5Var9.T;
                            et5 et5Var3 = ci7.l0;
                            if (z20) {
                                uu5Var9.l(et5Var3);
                            } else {
                                uu5Var9.w0();
                            }
                            e00 e00Var6 = akd.y;
                            tl8.P(e00Var6, uu5Var9, bo2VarA2);
                            e00 e00Var7 = akd.x;
                            tl8.P(e00Var7, uu5Var9, scbVarM);
                            Integer numValueOf3 = Integer.valueOf(iHashCode17);
                            e00 e00Var8 = akd.z;
                            tl8.P(e00Var8, uu5Var9, numValueOf3);
                            tl8.K(uu5Var9);
                            e00 e00Var9 = akd.w;
                            tl8.P(e00Var9, uu5Var9, sr9VarF16);
                            if (z3) {
                                uu5Var9.i0(-521258356);
                                sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 6.0f, 1);
                                wa9 wa9VarC3 = tn1.c(xe8.y, false);
                                int iHashCode18 = Long.hashCode(uu5Var9.U);
                                scb scbVarM2 = uu5Var9.m();
                                sr9 sr9VarF17 = v7h.f0(uu5Var9, sr9VarH0);
                                uu5Var9.m0();
                                if (uu5Var9.T) {
                                    uu5Var9.l(et5Var3);
                                } else {
                                    uu5Var9.w0();
                                }
                                tl8.P(e00Var6, uu5Var9, wa9VarC3);
                                tl8.P(e00Var7, uu5Var9, scbVarM2);
                                tb2.x(iHashCode18, uu5Var9, e00Var8, uu5Var9);
                                tl8.P(e00Var9, uu5Var9, sr9VarF17);
                                r4c.a(ttf.p(pr9Var2, 16.0f), 0L, 1.5f, 0L, 0, 0.0f, uu5Var9, 390, 58);
                                uu5Var9.r(true);
                                uu5Var9.r(false);
                                z19 = true;
                                uu5Var8 = uu5Var9;
                            } else {
                                v2 v2Var2 = v2Var;
                                if (v2Var2.isEmpty()) {
                                    z19 = true;
                                    uu5Var9.i0(-518836450);
                                    uu5Var9.r(false);
                                    uu5Var8 = uu5Var9;
                                } else {
                                    uu5Var9.i0(-520742113);
                                    bo2 bo2VarA3 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var9, 6);
                                    int iHashCode19 = Long.hashCode(uu5Var9.U);
                                    scb scbVarM3 = uu5Var9.m();
                                    sr9 sr9VarF18 = v7h.f0(uu5Var9, pr9Var2);
                                    uu5Var9.m0();
                                    if (uu5Var9.T) {
                                        uu5Var9.l(et5Var3);
                                    } else {
                                        uu5Var9.w0();
                                    }
                                    tl8.P(e00Var6, uu5Var9, bo2VarA3);
                                    tl8.P(e00Var7, uu5Var9, scbVarM3);
                                    tb2.x(iHashCode19, uu5Var9, e00Var8, uu5Var9);
                                    tl8.P(e00Var9, uu5Var9, sr9VarF18);
                                    uu5Var9.i0(1469772058);
                                    uu5 uu5Var10 = uu5Var9;
                                    for (Iterator it = v2Var2.iterator(); it.hasNext(); it = it) {
                                        yth ythVar2 = (yth) it.next();
                                        int i10 = i + i9;
                                        long j2 = ythVar2.a;
                                        Long lValueOf2 = Long.valueOf(j2);
                                        uu5 uu5Var11 = uu5Var10;
                                        tdb tdbVar5 = tdbVar;
                                        iyc iycVar2 = (iyc) tdbVar5.get(lValueOf2);
                                        Long lValueOf3 = Long.valueOf(j2);
                                        boolean z21 = z110;
                                        deb debVar3 = debVar;
                                        boolean zContains = debVar3.contains(lValueOf3);
                                        Long lValueOf4 = Long.valueOf(j2);
                                        int i11 = i9;
                                        tdb tdbVar6 = tdbVar3;
                                        v2 v2Var3 = (v2) tdbVar6.get(lValueOf4);
                                        if (v2Var3 == null) {
                                            v2Var3 = dvf.t;
                                        }
                                        Long lValueOf5 = Long.valueOf(j2);
                                        deb debVar4 = debVar2;
                                        cz1.F(ythVar2, i10, z, str, iycVar2, zContains, v2Var3, debVar4.contains(lValueOf5), tdbVar5, tdbVar2, l, debVar3, tdbVar6, debVar4, gt5Var, gt5Var2, ut5Var, et5Var, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, uu5Var11, 0);
                                        i9 = i11;
                                        z110 = z21;
                                        uu5Var10 = uu5Var11;
                                        zt2Var = this;
                                    }
                                    boolean z22 = z110;
                                    boolean z23 = i9;
                                    lra.x(uu5Var10, z22, z23, z22);
                                    z19 = z23;
                                    uu5Var8 = uu5Var10;
                                }
                            }
                            uu5Var8.r(z19);
                        } else {
                            uu5Var9.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 1600518, 18);
                uu5Var.u();
                uu5Var.u();
            } else {
                z6 = false;
            }
            uu5Var2 = uu5Var5;
            uu5Var2.i0(-1709845973);
            uu5Var2.v();
            uu5Var2.u();
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                z6 = z5;
            }
            ul8.f(z6, null, qr4.d(null, 15).a(qr4.f(null, 0.0f, 3)), qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-860054150, new vt5() { // from class: zt2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z19;
                    uu5 uu5Var8;
                    zt2 zt2Var = this;
                    uu5 uu5Var9 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((u20) obj).getClass();
                    boolean z110 = false;
                    int i9 = 1;
                    if (uu5Var9.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarJ1 = leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var9, 0);
                        int iHashCode17 = Long.hashCode(uu5Var9.U);
                        scb scbVarM = uu5Var9.m();
                        sr9 sr9VarF16 = v7h.f0(uu5Var9, sr9VarJ1);
                        u03.d.getClass();
                        uu5Var9.m0();
                        boolean z20 = uu5Var9.T;
                        et5 et5Var3 = ci7.l0;
                        if (z20) {
                            uu5Var9.l(et5Var3);
                        } else {
                            uu5Var9.w0();
                        }
                        e00 e00Var6 = akd.y;
                        tl8.P(e00Var6, uu5Var9, bo2VarA2);
                        e00 e00Var7 = akd.x;
                        tl8.P(e00Var7, uu5Var9, scbVarM);
                        Integer numValueOf3 = Integer.valueOf(iHashCode17);
                        e00 e00Var8 = akd.z;
                        tl8.P(e00Var8, uu5Var9, numValueOf3);
                        tl8.K(uu5Var9);
                        e00 e00Var9 = akd.w;
                        tl8.P(e00Var9, uu5Var9, sr9VarF16);
                        if (z3) {
                            uu5Var9.i0(-521258356);
                            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 6.0f, 1);
                            wa9 wa9VarC3 = tn1.c(xe8.y, false);
                            int iHashCode18 = Long.hashCode(uu5Var9.U);
                            scb scbVarM2 = uu5Var9.m();
                            sr9 sr9VarF17 = v7h.f0(uu5Var9, sr9VarH0);
                            uu5Var9.m0();
                            if (uu5Var9.T) {
                                uu5Var9.l(et5Var3);
                            } else {
                                uu5Var9.w0();
                            }
                            tl8.P(e00Var6, uu5Var9, wa9VarC3);
                            tl8.P(e00Var7, uu5Var9, scbVarM2);
                            tb2.x(iHashCode18, uu5Var9, e00Var8, uu5Var9);
                            tl8.P(e00Var9, uu5Var9, sr9VarF17);
                            r4c.a(ttf.p(pr9Var2, 16.0f), 0L, 1.5f, 0L, 0, 0.0f, uu5Var9, 390, 58);
                            uu5Var9.r(true);
                            uu5Var9.r(false);
                            z19 = true;
                            uu5Var8 = uu5Var9;
                        } else {
                            v2 v2Var2 = v2Var;
                            if (v2Var2.isEmpty()) {
                                z19 = true;
                                uu5Var9.i0(-518836450);
                                uu5Var9.r(false);
                                uu5Var8 = uu5Var9;
                            } else {
                                uu5Var9.i0(-520742113);
                                bo2 bo2VarA3 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var9, 6);
                                int iHashCode19 = Long.hashCode(uu5Var9.U);
                                scb scbVarM3 = uu5Var9.m();
                                sr9 sr9VarF18 = v7h.f0(uu5Var9, pr9Var2);
                                uu5Var9.m0();
                                if (uu5Var9.T) {
                                    uu5Var9.l(et5Var3);
                                } else {
                                    uu5Var9.w0();
                                }
                                tl8.P(e00Var6, uu5Var9, bo2VarA3);
                                tl8.P(e00Var7, uu5Var9, scbVarM3);
                                tb2.x(iHashCode19, uu5Var9, e00Var8, uu5Var9);
                                tl8.P(e00Var9, uu5Var9, sr9VarF18);
                                uu5Var9.i0(1469772058);
                                uu5 uu5Var10 = uu5Var9;
                                for (Iterator it = v2Var2.iterator(); it.hasNext(); it = it) {
                                    yth ythVar2 = (yth) it.next();
                                    int i10 = i + i9;
                                    long j2 = ythVar2.a;
                                    Long lValueOf2 = Long.valueOf(j2);
                                    uu5 uu5Var11 = uu5Var10;
                                    tdb tdbVar5 = tdbVar;
                                    iyc iycVar2 = (iyc) tdbVar5.get(lValueOf2);
                                    Long lValueOf3 = Long.valueOf(j2);
                                    boolean z21 = z110;
                                    deb debVar3 = debVar;
                                    boolean zContains = debVar3.contains(lValueOf3);
                                    Long lValueOf4 = Long.valueOf(j2);
                                    int i11 = i9;
                                    tdb tdbVar6 = tdbVar3;
                                    v2 v2Var3 = (v2) tdbVar6.get(lValueOf4);
                                    if (v2Var3 == null) {
                                        v2Var3 = dvf.t;
                                    }
                                    Long lValueOf5 = Long.valueOf(j2);
                                    deb debVar4 = debVar2;
                                    cz1.F(ythVar2, i10, z, str, iycVar2, zContains, v2Var3, debVar4.contains(lValueOf5), tdbVar5, tdbVar2, l, debVar3, tdbVar6, debVar4, gt5Var, gt5Var2, ut5Var, et5Var, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, uu5Var11, 0);
                                    i9 = i11;
                                    z110 = z21;
                                    uu5Var10 = uu5Var11;
                                    zt2Var = this;
                                }
                                boolean z22 = z110;
                                boolean z23 = i9;
                                lra.x(uu5Var10, z22, z23, z22);
                                z19 = z23;
                                uu5Var8 = uu5Var10;
                            }
                        }
                        uu5Var8.r(z19);
                    } else {
                        uu5Var9.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 1600518, 18);
            uu5Var.u();
            uu5Var.u();
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.g(new ut5() { // from class: ut2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    cz1.F(ythVar, i, z, str, iycVar, z2, v2Var, z3, tdbVar, tdbVar2, l, debVar, tdbVar3, debVar2, gt5Var, gt5Var2, ut5Var, et5Var, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, (uu5) obj, iK);
                    return woi.a;
                }
            });
        }
    }

    public static final void G(String str, String str2, h3j h3jVar, et5 et5Var, sr9 sr9Var, String str3, boolean z, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j;
        long jC;
        sr9 sr9VarW;
        e00 e00Var;
        h3j h3jVar2 = h3jVar;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(302868831);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(h3jVar2) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | 24576 | (uu5Var2.g(str3) ? 131072 : 65536) | (uu5Var2.h(z) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            boolean z2 = (str3 == null || z) ? false : true;
            if (z2) {
                uu5Var2.i0(-1000817916);
                uu5Var2.r(false);
                uu5Var2.i0(-1000814671);
                uu5Var2.r(false);
                j = -4294967296L;
                jC = wl2.c(0.8f, -4294967296L);
            } else {
                uu5Var2.i0(-1000816728);
                zk4 zk4Var = sl8.a;
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
                uu5Var2.i0(-1000813073);
                long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
                uu5Var2.r(false);
                jC = j2;
            }
            long j3 = j;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2));
            if (z2) {
                uu5Var2.i0(-960111789);
                uu5Var2.r(false);
                sr9VarW = pr9Var;
            } else {
                uu5Var2.i0(-960216290);
                sr9VarW = v76.w(pr9Var, ((pl8) uu5Var2.k(sl8.a)).a.r, qt.e);
                uu5Var2.r(false);
            }
            sr9 sr9VarQ = ayc.q(sr9VarH.K(sr9VarW), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var2, wa9VarC);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var2, sr9VarF0);
            if (z2) {
                uu5Var2.i0(1744727231);
                yn1 yn1Var = yn1.a;
                e00Var = e00Var4;
                qgl.a(str3, null, yn1Var.b(pr9Var), s73.a, uu5Var2, ((i2 >> 15) & 14) | 1572912, 1976);
                tn1.a(0, uu5Var2, v76.v(yn1Var.b(pr9Var), new fv7(bn1.O(new wl2(wl2.c(0.5f, -72057594037927936L)), new wl2(wl2.c(0.7f, -72057594037927936L))), null, 0L, 2139095040L), null, 6));
                uu5Var2.r(false);
            } else {
                e00Var = e00Var4;
                uu5Var2.i0(1745371101);
                uu5Var2.r(false);
            }
            sr9 sr9VarG0 = leg.G0(pr9Var, 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF1);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, xhdVarA);
            tl8.P(e00Var3, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF2);
            zk4 zk4Var2 = sl8.a;
            e00 e00Var6 = e00Var;
            r4h.b(str, null, j3, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.i, uu5Var, (i2 & 14) | 1572864, 0, 131002);
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var2, uu5Var, xhdVarA2);
            tl8.P(e00Var3, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var6, uu5Var);
            tl8.P(e00Var5, uu5Var, sr9VarF3);
            long j4 = jC;
            r4h.b(str2, null, j4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.n, uu5Var, (i2 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            if (z) {
                uu5Var2.i0(-374630305);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-374944552);
                rs6.a(dbg.R(), null, ttf.p(pr9Var, 16.0f), j4, uu5Var2, 432, 0);
                j4 = j4;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            if (z) {
                uu5Var2.i0(1091476251);
                r4h.b(ual.d0(R.string.stats_syncing_review, uu5Var2), null, j4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                h3jVar2 = h3jVar;
            } else if (h3jVar != null) {
                uu5Var2.i0(1091742324);
                h3jVar2 = h3jVar;
                StringBuilder sb = new StringBuilder(x7g.d(h3jVar2.a / 60));
                sb.append("h · ");
                int i3 = h3jVar2.g;
                sb.append(ual.V(R.plurals.streak_episode_count, i3, new Object[]{Integer.valueOf(i3)}, uu5Var2));
                sb.append(" · ");
                int i4 = h3jVar2.d;
                sb.append(ual.V(R.plurals.streak_movie_count, i4, new Object[]{Integer.valueOf(i4)}, uu5Var2));
                r4h.b(sb.toString(), null, j4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                h3jVar2 = h3jVar;
                uu5Var2.i0(1092560135);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(str, str2, h3jVar2, et5Var, sr9Var2, str3, z, i);
        }
    }

    public static final void H(cv2 cv2Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        cv2Var.getClass();
        uu5Var.k0(897684448);
        int i2 = (uu5Var.i(cv2Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            nu2 nu2Var = (nu2) zsk.B(cv2Var.q, uu5Var).getValue();
            boolean zI = uu5Var.i(cv2Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                un unVar = new un(1, cv2Var, cv2.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/comments/CommentsAction;)V", 0, (byte) 13);
                uu5Var.t0(unVar);
                objT = unVar;
            }
            r(nu2Var, et5Var, gt5Var, (gt5) ((fu5) objT), uu5Var, i2 & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jt2(cv2Var, et5Var, gt5Var, i, (byte) 4);
        }
    }

    public static final void I(int i, uu5 uu5Var, String str) {
        uu5Var.k0(195687178);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.h;
            r4h.b(str, leg.J0(pr9.q, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i2 & 14) | 1572912, 0, 131000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 3);
        }
    }

    public static final void J(List list, int i, gt5 gt5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(750569182);
        int i3 = (uu5Var.g(list) ? 4 : 2) | i2 | (uu5Var.e(i) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            mbc.d(ql2.y1(bn1.E(list)), Integer.valueOf(i), gt5Var, new sd(list, b2), leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 0.0f, 0.0f, 4.0f, 7), 0, 0.0f, 0.0f, 0.0f, uu5Var, (i3 & 112) | 24576 | (i3 & 896), 992);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(list, i, gt5Var, i2);
        }
    }

    public static final void K(cv2 cv2Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        cv2Var.getClass();
        uu5Var.k0(1028822906);
        int i2 = (uu5Var.i(cv2Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            nu2 nu2Var = (nu2) zsk.B(cv2Var.q, uu5Var).getValue();
            boolean zI = uu5Var.i(cv2Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                un unVar = new un(1, cv2Var, cv2.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/comments/CommentsAction;)V", 0, (byte) 14);
                uu5Var.t0(unVar);
                objT = unVar;
            }
            r(nu2Var, et5Var, gt5Var, (gt5) ((fu5) objT), uu5Var, i2 & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jt2(cv2Var, et5Var, gt5Var, i, (byte) 1);
        }
    }

    public static final void L(int i, cz2 cz2Var, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        boolean z2;
        int i2;
        uu5Var.k0(-2034780919);
        if ((i & 6) == 0) {
            z2 = z;
            i2 = (uu5Var.h(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.f(1082130432L) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            o7g.n(z2, et5Var, sr9Var, 1082130432L, null, null, new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var.k(sl8.a)).a.G, 2.0f, 6.0f, cz2Var, uu5Var, (i2 & 14) | 905969664 | (i2 & 112) | (i2 & 896) | (i2 & 7168), (i2 >> 9) & 112, 1072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pc2(z, et5Var, sr9Var, cz2Var, i);
        }
    }

    public static final void M(int i, uu5 uu5Var) {
        uu5Var.k0(-619060559);
        if (uu5Var.Y(i & 1, i != 0)) {
            String strD0 = ual.d0(R.string.vip, uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.o;
            r4h.b(strD0, leg.J0(pr9.q, 6.0f, 0.0f, 0.0f, 0.0f, 14), fcb.Z(uu5Var), null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572912, 0, 131000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oo2(i, (byte) 3);
        }
    }

    public static final k3b N(long j, long j2, String str, String str2) {
        if (str2 == null) {
            return new k3b(str, Long.valueOf(j));
        }
        if (str == null) {
            return new k3b(str2, Long.valueOf(j2));
        }
        if (str.equals(str2)) {
            return new k3b(str, Long.valueOf(j));
        }
        return j2 > j ? new k3b(str2, Long.valueOf(j2)) : new k3b(str, Long.valueOf(j));
    }

    public static final void O(float f2, float f3, float f4, float f5, int i, hod hodVar) {
        float[] fArr = new float[28];
        for (int i2 = 0; i2 < 14; i2++) {
            float f6 = i2;
            double d2 = ((((360.0f * f6) / 14.0f) - 90.0f) * 3.1415927f) / 180.0f;
            float fSin = 0.5f - (((float) Math.sin(d2)) * 0.5f);
            if (fSin < 0.0f) {
                fSin = 0.0f;
            }
            float fU = (k2g.U(f3, f6 * 0.17f, 3) * 2.2f) + 40.0f + (i2 % 2 == 0 ? lra.D(fSin, 0.55f, 0.45f, f4) : 0.0f);
            int i3 = i2 << 1;
            fArr[i3] = b3.b((float) Math.cos(d2), fU, f5, 50.0f);
            fArr[i3 + 1] = (((float) Math.sin(d2)) * fU) + f2;
        }
        float fD = b3.d(f3, 0.15f, 0.8f, 3, 4);
        ht0 ht0VarL = hodVar.l(50.0f, f2 + 4.0f, 40.0f + f4, Float.valueOf(0.0f), Integer.valueOf(dbg.B(i, 0.2f)), Float.valueOf(0.7f), Integer.valueOf(dbg.B(i, 0.6f)), Float.valueOf(1.0f), Integer.valueOf(dbg.B(i, 0.3f)));
        god godVar = new god(hodVar);
        god.j(godVar, fArr, 0.9f, 2);
        hodVar.b.add(new du0(godVar.c(), i, 0.0f, fD, ht0VarL));
        hod.x(hodVar, dbg.f0(0.55f, i, -1), 1.2f, b3.c(f3, 0.5f, 0.2f, 0.55f, 3), null, new y02(fArr, (byte) 19), 8);
    }

    public static final void P(god godVar, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f4 - f2;
        float f8 = f5 - f3;
        float fSqrt = (float) Math.sqrt((f8 * f8) + (f7 * f7));
        float f9 = (((-f8) / fSqrt) * f6) / 2.0f;
        float f10 = ((f7 / fSqrt) * f6) / 2.0f;
        godVar.e(f2 + f9, f3 + f10);
        godVar.d(f4 + f9, f5 + f10);
        godVar.d(f4 - f9, f5 - f10);
        godVar.d(f2 - f9, f3 - f10);
        godVar.m();
    }

    public static final String Q(kb0 kb0Var) {
        String country;
        String language;
        hu huVar = hu.a;
        Locale locale = hu.d;
        String str = null;
        if (locale != null) {
            language = locale.getLanguage();
            country = locale.getCountry();
        } else {
            country = null;
            language = null;
        }
        String str2 = kb0Var.t;
        if (country != null && country.length() > 0 && !xcg.L0(str2, '-') && e77.i(language, str2)) {
            str = country;
        }
        return str == null ? str2.concat("-u-ca-gregory-nu-latn") : cg5.n(str2, "-", str, "-u-ca-gregory-nu-latn");
    }

    public static final void R(hod hodVar, int i, final float f2, final float f3, final float[][] fArr, final float f4, int i2) {
        final byte b2 = 0;
        hod.g(hodVar, i2, 0.0f, null, new gt5() { // from class: u22
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                woi woiVar = woi.a;
                int i3 = 0;
                float f5 = f4;
                float[][] fArr2 = fArr;
                god godVar = (god) obj;
                switch (b3) {
                    case 0:
                        godVar.getClass();
                        int length = fArr2.length;
                        while (i3 < length) {
                            cz1.o0(godVar, fArr2[i3], f5);
                            i3++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length2 = fArr2.length;
                        while (i3 < length2) {
                            cz1.o0(godVar, fArr2[i3], f5);
                            i3++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hod.g(hodVar, i, 0.0f, null, new gt5() { // from class: v22
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                float f5;
                float f6;
                god godVar = (god) obj;
                godVar.getClass();
                for (float[] fArr2 : fArr) {
                    int length = fArr2.length;
                    float[] fArr3 = new float[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        int i4 = i3 % 2;
                        float f7 = f3;
                        if (i4 == 0) {
                            f5 = ((fArr2[i3] - 50.0f) * f7) + 50.0f;
                            f6 = 0.8f;
                        } else {
                            float f8 = fArr2[i3];
                            float f9 = f2;
                            f5 = ((f8 - f9) * f7) + f9;
                            f6 = 1.2f;
                        }
                        fArr3[i3] = f5 - f6;
                    }
                    cz1.o0(godVar, fArr3, f4);
                }
                return woi.a;
            }
        }, 6);
        final byte b3 = 1;
        hod.x(hodVar, dbg.d0(i), 1.6f, 0.0f, null, new gt5() { // from class: u22
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b4 = b3;
                woi woiVar = woi.a;
                int i3 = 0;
                float f5 = f4;
                float[][] fArr2 = fArr;
                god godVar = (god) obj;
                switch (b4) {
                    case 0:
                        godVar.getClass();
                        int length = fArr2.length;
                        while (i3 < length) {
                            cz1.o0(godVar, fArr2[i3], f5);
                            i3++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length2 = fArr2.length;
                        while (i3 < length2) {
                            cz1.o0(godVar, fArr2[i3], f5);
                            i3++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 12);
    }

    public static /* synthetic */ void S(hod hodVar, int i, float f2, float f3, float[][] fArr, int i2) {
        R(hodVar, i, f2, f3, fArr, (i2 & 32) != 0 ? 1.2f : 3.2f, dbg.I(i));
    }

    public static final vx5 T(vx5 vx5Var, float f2) {
        return vx5Var.d(new nb3(new d74(f2)));
    }

    public static mp3 U(q9e q9eVar, vgl vglVar, da3 da3Var, et5 et5Var) {
        fb5 fb5Var = new fb5(q9eVar, new qz4((byte) 5), et5Var);
        yb3 yb3VarH = zsk.H(da3Var);
        yb3VarH.getClass();
        mp4 mp4Var = mp4.q;
        return new mp3(fb5Var, bn1.N(new vt(ql2.f1(mp4Var, mp4Var), null, (byte) 4)), vglVar, yb3VarH);
    }

    public static final String V(String str, boolean z, boolean z2) {
        ea8 ea8VarA;
        if (str == null) {
            return null;
        }
        if (z2) {
            gu3 gu3Var = gu3.a;
            ea8VarA = gu3.F(str);
            if (ea8VarA == null) {
                return null;
            }
        } else {
            gu3 gu3Var2 = gu3.a;
            o37 o37VarE = gu3.E(str);
            if (o37VarE == null) {
                return null;
            }
            ea8VarA = rn3.b0(o37VarE, gu3.J()).a();
        }
        ea8 ea8VarN = gu3.N();
        long jA = ia8.a(ea8VarA, ea8VarN);
        if (z) {
            if (jA == 1) {
                return "YESTERDAY";
            }
            if (2 <= jA && jA < 8) {
                return "LAST_7_DAYS";
            }
            if (8 <= jA && jA < 31) {
                return "LAST_30_DAYS";
            }
            if (31 > jA || jA >= 91) {
                return jA > 90 ? "OLDER" : "YESTERDAY";
            }
            return "LAST_90_DAYS";
        }
        long jA2 = ia8.a(ea8VarN, ea8VarA);
        egk egkVar = new egk(ea8VarA.q.getYear(), gk7.x(ea8VarA.c()));
        egk egkVar2 = new egk(ea8VarN.q.getYear(), gk7.x(ea8VarN.c()));
        egk egkVarA = egkVar2.a(1);
        if (jA2 <= 0) {
            return "TODAY";
        }
        if (jA2 == 1) {
            return "TOMORROW";
        }
        if (z0(ea8VarA).equals(z0(ea8VarN))) {
            return "THIS_WEEK";
        }
        int i = 0;
        if (z0(ea8VarA).equals(ia8.c(z0(ea8VarN), new zq3(i, i, 7, 3)))) {
            return "NEXT_WEEK";
        }
        if (egkVar.equals(egkVar2)) {
            return "THIS_MONTH";
        }
        if (egkVar.equals(egkVarA)) {
            return "NEXT_MONTH";
        }
        return jA2 <= 90 ? "NEXT_90_DAYS" : "LATER";
    }

    public static final void X(float f2, int i, hod hodVar) {
        char c2;
        char c3;
        char c4;
        int i2;
        int i3;
        float f3;
        mt0 mt0Var = hodVar.a;
        int iJ0 = j0(mt0Var);
        O(50.0f, f2, 20.0f, 0.95f, iJ0, hodVar);
        r0(f2, 6.5f, iJ0, 4, hodVar, new float[]{12.0f, 30.0f, 70.0f, 30.0f, 8.0f, 20.0f, 70.0f, 10.0f, -20.0f, 88.0f, 34.0f, -70.0f});
        hodVar.r();
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 1) * 0.6f);
        hodVar.s(0.86f, 0.86f, 50.0f, 100.0f);
        dbg.C(52.0f, -14009188, hodVar);
        hod.i(hodVar, -723976, dbg.d0(-4670248), 1.5f, null, new q22((byte) 19), 24);
        char c5 = 20;
        float f4 = 52.0f;
        int i4 = 12;
        char c6 = 1;
        hod.g(hodVar, dbg.I(-2696726), 0.0f, null, new q22((byte) 20), 6);
        int[] iArr = {-1, 1};
        int i5 = 0;
        while (true) {
            byte b2 = 18;
            if (i5 >= 2) {
                break;
            }
            int i6 = iArr[i5];
            float fY = Y(i6, 13.0f);
            float fY2 = Y(i6, 22.0f);
            float fY3 = Y(i6, 31.0f);
            char c7 = c6;
            float fY4 = Y(i6, 35.0f);
            float fY5 = Y(i6, 29.0f);
            float fY6 = Y(i6, 19.0f);
            float[] fArr = new float[i4];
            fArr[0] = fY;
            fArr[c7] = 80.5f;
            fArr[2] = fY2;
            fArr[3] = 79.5f;
            fArr[4] = fY3;
            fArr[5] = 84.0f;
            fArr[6] = fY4;
            fArr[7] = 92.0f;
            fArr[8] = fY5;
            fArr[9] = 94.0f;
            fArr[10] = fY6;
            fArr[11] = 88.0f;
            hod.i(hodVar, i6 < 0 ? -15814 : dbg.I(-15814), dbg.d0(-15814), 1.4f, null, new y02(fArr, b2), 24);
            i5++;
            f4 = 52.0f;
            i4 = i4;
            c5 = 20;
            c6 = c7;
        }
        float f5 = f4;
        int i7 = i4;
        char c8 = c5;
        char c9 = c6;
        hod.i(hodVar, dbg.I(-14009188), dbg.d0(-14009188), 1.4f, null, new q22((byte) 21), 24);
        hod.i(hodVar, -723976, dbg.d0(-4670248), 1.3f, null, new q22((byte) 22), 24);
        hod.i(hodVar, -14009188, dbg.d0(-14009188), 1.4f, null, new q22((byte) 23), 24);
        hod.i(hodVar, -723976, dbg.d0(-4670248), 1.3f, null, new q22((byte) 24), 24);
        hod.x(hodVar, dbg.d0(-4670248), 0.8f, 0.9f, null, new q22((byte) 25), 8);
        dbg.H(hodVar, f5);
        if (i == 3 || i == 4 || i == 7) {
            c2 = 21;
            c3 = 18;
            c4 = 7;
            i2 = 4;
            dbg.F(hodVar, f5, i, f2, -12897466, -13751230, false, false, null, 480);
            i3 = i;
            f3 = f2;
        } else {
            float fH = k2g.H(f2);
            c3 = 18;
            c4 = 7;
            c2 = 21;
            dbg.E(56.0f, f2, fH, i, -12897466, hodVar);
            hod.g(hodVar, -13751230, 0.0f, null, new q22((byte) 27), 6);
            float f6 = fH * 0.5f;
            hodVar.k(f6 + 52.0f, 62.8f, f6 + 51.0f, 64.0f, 0.9f, 0.8f, dbg.X(mt0Var));
            u6e.d0((fH * 0.6f) + 50.0f, 68.5f, 3.2f, f2, i, dbg.X(mt0Var), hodVar);
            f3 = f2;
            i3 = i;
            i2 = 4;
        }
        float fV = k2g.V(f3, 2, i2) * 1.3f;
        float fU = k2g.U(f3, 0.4f, 2) * 1.3f;
        float[] fArr2 = new float[48];
        fArr2[0] = 24.0f;
        fArr2[c9] = 53.0f;
        fArr2[2] = 18.0f;
        fArr2[3] = 40.0f;
        fArr2[i2] = 15.0f;
        fArr2[5] = 23.0f + fV;
        fArr2[6] = 22.0f;
        fArr2[c4] = 24.0f;
        fArr2[8] = 14.0f;
        fArr2[9] = 6.0f + fU;
        fArr2[10] = 28.0f;
        fArr2[11] = 14.0f;
        fArr2[i7] = 26.0f;
        fArr2[13] = (-5.0f) + fV;
        fArr2[14] = 38.0f;
        fArr2[15] = 8.0f;
        fArr2[16] = 43.0f;
        fArr2[17] = (-12.0f) + fU;
        fArr2[c3] = 50.0f;
        fArr2[19] = 6.0f;
        fArr2[c8] = 58.0f;
        fArr2[c2] = (-10.0f) + fV;
        fArr2[22] = 61.0f;
        fArr2[23] = 9.0f;
        fArr2[24] = 74.0f;
        fArr2[25] = (-3.0f) + fU;
        fArr2[26] = 72.0f;
        fArr2[27] = 16.0f;
        fArr2[28] = 87.0f;
        fArr2[29] = 8.0f + fV;
        fArr2[30] = 79.0f;
        fArr2[31] = 25.0f;
        fArr2[32] = 85.0f;
        fArr2[33] = 24.0f + fU;
        fArr2[34] = 82.0f;
        fArr2[35] = 40.0f;
        fArr2[36] = 76.0f;
        fArr2[37] = 53.0f;
        fArr2[38] = 72.0f;
        fArr2[39] = 37.0f;
        fArr2[40] = 61.0f;
        fArr2[41] = 33.0f;
        fArr2[42] = 50.0f;
        fArr2[43] = 42.0f;
        fArr2[44] = 39.0f;
        fArr2[45] = 33.0f;
        fArr2[46] = 28.0f;
        fArr2[47] = 37.0f;
        R(hodVar, -13751230, 22.0f, 0.9f, new float[][]{fArr2}, 1.0f, -15659238);
        dbg.Z(50.0f, 38.0f, 25.0f, 222.0f, 318.0f, 0.9f, -10852714, 6, hodVar);
        hodVar.m();
        u6e.c0(hodVar, 50.0f, 26.0f, i3, f3);
    }

    public static final float Y(int i, float f2) {
        return (i * f2) + 50.0f;
    }

    public static final String Z(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        ea8 ea8VarF = gu3.F(str);
        if (ea8VarF == null) {
            return null;
        }
        return gu3.h(ea8VarF, gu3.b("yMMMEEEEd", "EEEE, MMM d, yyyy"));
    }

    public static final void a(List list, ml7 ml7Var, gt5 gt5Var, gt5 gt5Var2, float f2, uu5 uu5Var, int i) {
        int i2;
        ml7 ml7Var2;
        uu5Var.k0(501385214);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            ml7Var2 = ml7Var;
            i2 |= uu5Var.g(ml7Var2) ? 32 : 16;
        } else {
            ml7Var2 = ml7Var;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.d(f2) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            float fC = v8k.c(uu5Var);
            boolean zD = uu5Var.d(fC);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zD || objT == jy1Var) {
                objT = Integer.valueOf(v8k.b(fC, 88.0f, 4));
                uu5Var.t0(objT);
            }
            v56 v56Var = new v56(((Number) objT).intValue());
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            s1b s1bVar = new s1b(16.0f, f2, 16.0f, 16.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(16.0f, true, new ds());
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(list))) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new k12(list, gt5Var, gt5Var2, (byte) 0);
                uu5Var.t0(objT2);
            }
            jn4.n(v56Var, sr9VarD, ml7Var2, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT2, uu5Var, ((i2 << 3) & 896) | 1769520, 1936);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12((Object) list, (Object) ml7Var, (Object) gt5Var, (Object) gt5Var2, f2, i, (byte) 0);
        }
    }

    public static final String a0(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE == null) {
            return null;
        }
        return gu3.j(o37VarE, gu3.f("yMMMEEEEd", "EEEE, MMM d, yyyy"));
    }

    public static final void b(String str, boolean z, String str2, et5 et5Var, et5 et5Var2, gt5 gt5Var, uu5 uu5Var, int i) {
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1716368599);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536);
        byte b2 = 0;
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var2);
            }
            ck5 ck5Var = (ck5) objT;
            e1g e1gVar = (e1g) uu5Var2.k(x13.m);
            boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z3 = (i2 & 112) == 32;
            Object objT2 = uu5Var2.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new o12(z, ck5Var, null, b2);
                uu5Var2.t0(objT2);
            }
            int i3 = (i2 >> 3) & 14;
            jn4.h((ut5) objT2, uu5Var2, boolValueOf);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(ttf.j(pr9Var, 56.0f, 0.0f, 2), 1.0f), 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            m26.g((i2 >> 9) & 14, 6, et5Var, uu5Var2, null, null);
            if (zBooleanValue) {
                b3.r(8.0f, 771772322, uu5Var2, uu5Var2, pr9Var);
            } else {
                uu5Var2.i0(-1844824313);
            }
            uu5Var2.r(false);
            xj7 xj7Var = new xj7(1.0f, true);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new a12((byte) 26);
                uu5Var2.t0(objT3);
            }
            rn3.b(boolValueOf2, xj7Var, (gt5) objT3, null, "castCrewSearchTransition", null, ul8.N(194275646, new j12(str2, gt5Var, e1gVar, et5Var2, ck5Var, str), uu5Var2), uu5Var2, i3 | 1597824, 40);
            uu5Var2 = uu5Var2;
            if (z) {
                z2 = true;
                uu5Var2.i0(-1843374009);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1843744955);
                z2 = true;
                m26.f(leg.J0(pr9Var, 0.0f, 0.0f, zBooleanValue ? m26.e : 0.0f, 0.0f, 11), ul8.N(2119491327, new k21(et5Var2, 1 == true ? 1 : 0), uu5Var2), uu5Var2, 48, 0);
                uu5Var2.r(false);
            }
            uu5Var2.r(z2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(str, z, str2, et5Var, et5Var2, gt5Var, i);
        }
    }

    public static final vw1 b0(String str) {
        if (str == null) {
            return null;
        }
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE == null) {
            return null;
        }
        long jA = ia8.a(gu3.N(), rn3.b0(o37VarE, gu3.J()).a());
        if (jA == 0) {
            return new vw1(uw1.q, 0, false);
        }
        if (jA == 1) {
            return new vw1(uw1.t, 0, false);
        }
        if (jA == -1) {
            return new vw1(uw1.u, 0, false);
        }
        if (2 > jA || jA >= 31) {
            return null;
        }
        return new vw1(uw1.v, (int) jA, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v36, types: [ja3] */
    public static final void c(et5 et5Var, gt5 gt5Var, gt5 gt5Var2, v12 v12Var, uu5 uu5Var, int i) {
        Object bh3Var;
        String str;
        ArrayList arrayList;
        List listN;
        fj3 fj3Var;
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(995436003);
        int i3 = i | (uu5Var2.i(et5Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | (uu5Var2.i(v12Var) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var2.d0();
            if ((i & 1) != 0 && !uu5Var2.D()) {
                uu5Var2.b0();
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(v12Var.f, uu5Var2);
            wzi wziVarA = zl9.a(uu5Var2);
            ArrayList arrayList2 = null;
            fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean zG = uu5Var.g(((q12) e4aVarB.getValue()).b) | uu5Var.g(((q12) e4aVarB.getValue()).c);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                q12 q12Var = (q12) e4aVarB.getValue();
                String str2 = q12Var.c;
                boolean zX0 = xcg.X0(str2);
                v2 v2Var = q12Var.b;
                if (zX0) {
                    objT2 = v2Var;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = v2Var.iterator();
                    while (it.hasNext()) {
                        bh3 bh3Var2 = (bh3) it.next();
                        ArrayList arrayList4 = arrayList2;
                        v2 v2Var2 = bh3Var2.b;
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : v2Var2) {
                            ah3 ah3Var = (ah3) obj;
                            ah3Var.getClass();
                            Iterator it2 = it;
                            if (xcg.K0(ah3Var.b, str2, true) || ((str = ah3Var.c) != null && xcg.K0(str, str2, true))) {
                                arrayList5.add(obj);
                            }
                            it = it2;
                        }
                        Iterator it3 = it;
                        if (arrayList5.isEmpty()) {
                            arrayList5 = arrayList4;
                        }
                        if (arrayList5 != null) {
                            v2 v2VarK0 = ayc.k0(arrayList5);
                            ch3 ch3Var = bh3Var2.a;
                            String str3 = bh3Var2.c;
                            v2VarK0.getClass();
                            bh3Var = new bh3(ch3Var, v2VarK0, str3);
                        } else {
                            bh3Var = arrayList4;
                        }
                        if (bh3Var != null) {
                            arrayList3.add(bh3Var);
                        }
                        arrayList2 = arrayList4;
                        it = it3;
                    }
                    objT2 = arrayList3;
                }
                arrayList = arrayList2;
                uu5Var.t0(objT2);
            } else {
                arrayList = null;
            }
            List list = (List) objT2;
            ml7 ml7VarA = pl7.a(0, 3, uu5Var);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = jn4.B(uu5Var);
                uu5Var.t0(objT3);
            }
            hc3 hc3Var = (hc3) objT3;
            boolean zG2 = uu5Var.g(list);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == jy1Var) {
                Integer numValueOf = 0;
                int iT0 = rl2.t0(list, 9);
                if (iT0 == 0) {
                    listN = bn1.N(numValueOf);
                } else {
                    ArrayList arrayList6 = new ArrayList(iT0 + 1);
                    arrayList6.add(numValueOf);
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        numValueOf = Integer.valueOf(((bh3) it4.next()).b.b() + numValueOf.intValue() + 1);
                        arrayList6.add(numValueOf);
                    }
                    listN = arrayList6;
                }
                objT4 = ql2.H0(listN);
                uu5Var.t0(objT4);
            }
            List list2 = (List) objT4;
            boolean zG3 = uu5Var.g(list2);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == jy1Var) {
                objT5 = gzf.a(new e5(ml7VarA, list2, (byte) 29));
                uu5Var.t0(objT5);
            }
            d5g d5gVar = (d5g) objT5;
            boolean zG4 = uu5Var.g(list);
            Object objT6 = uu5Var.T();
            if (zG4 || objT6 == jy1Var) {
                objT6 = tl8.B(arrayList);
                uu5Var.t0(objT6);
            }
            e4a e4aVar2 = (e4a) objT6;
            e4a e4aVarO = ez1.o(ml7VarA.e, uu5Var);
            Boolean bool = (Boolean) e4aVarO.getValue();
            bool.getClass();
            boolean zG5 = uu5Var.g(e4aVarO) | uu5Var.g(e4aVar2);
            Object objT7 = uu5Var.T();
            if (zG5 || objT7 == jy1Var) {
                objT7 = new p6((byte) 9, arrayList, e4aVarO, e4aVar2);
                uu5Var.t0(objT7);
            }
            jn4.h((ut5) objT7, uu5Var, bool);
            boolean zG6 = uu5Var.g(e4aVarB) | uu5Var.g(ml7VarA);
            Object objT8 = uu5Var.T();
            if (zG6 || objT8 == jy1Var) {
                objT8 = new a0((byte) 17, (ja3) null, (Object) e4aVarB, (Object) ml7VarA);
                uu5Var.t0(objT8);
            }
            jn4.h((ut5) objT8, uu5Var, ml7VarA);
            ea6 ea6VarQ = n86.q(uu5Var);
            cz2 cz2VarN = ul8.N(1395588074, new gd0(et5Var, v12Var, list, e4aVar2, hc3Var, ml7VarA, list2, e4aVarB, d5gVar), uu5Var);
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            cz2 cz2VarN2 = ul8.N(896260975, new rj1((byte) 2, e4aVarB, (Object) list, (Object) ml7VarA, (Object) gt5Var, (Object) e4aVar), uu5Var);
            uu5Var2 = uu5Var;
            m26.b(ea6VarQ, ml7VarA, cz2VarN, sr9VarD, cz2VarN2, uu5Var2, 28032);
            pgb pgbVar = (pgb) e4aVar.getValue();
            if (pgbVar == null) {
                uu5Var2.i0(-1710245973);
                i2 = 0;
                uu5Var2.r(false);
                fj3Var = fj3Var2;
            } else {
                uu5Var2.i0(-1710245972);
                Object objT9 = uu5Var2.T();
                if (objT9 == jy1Var) {
                    objT9 = new rd(e4aVar, (byte) 21);
                    uu5Var2.t0(objT9);
                }
                fj3Var = fj3Var2;
                q7b.f(pgbVar, (et5) objT9, fj3Var, gt5Var2, null, uu5Var2, ((i3 << 3) & 7168) | 48);
                i2 = 0;
                uu5Var2.r(false);
            }
            tl8.b(fj3Var, uu5Var2, i2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj(et5Var, gt5Var, (Object) gt5Var2, (pzi) v12Var, i, (byte) 12);
        }
    }

    public static final String c0(String str) {
        if (str == null) {
            return null;
        }
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE == null) {
            return null;
        }
        return gu3.j(o37VarE, gu3.c ? "HH:mm" : "h:mm a");
    }

    public static final void d(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        uu5Var.k0(511012523);
        byte b2 = 4;
        byte b3 = 2;
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2 = uu5Var;
            sr9Var2 = sr9Var;
            m26.c(sr9Var2, null, ul8.N(1702743213, new yk(str, b2), uu5Var), uu5Var2, 390, 2);
        } else {
            uu5Var2 = uu5Var;
            sr9Var2 = sr9Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str, sr9Var2, i, b3);
        }
    }

    public static final String d0(long j) {
        gu3 gu3Var = gu3.a;
        long jA = j - gu3.A();
        if (jA <= 0) {
            return "0 min";
        }
        int i = (int) (jA / 60000);
        if (i < 60) {
            return bjb.j(i, " min");
        }
        int i2 = i / 60;
        int i3 = i % 60;
        if (i3 <= 0) {
            return bjb.j(i2, "h");
        }
        return i2 + "h " + i3 + "m";
    }

    public static final void e(boolean z, et5 et5Var, sr9 sr9Var, long j, cz2 cz2Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j2;
        f0d f0dVarW;
        ut5 pc2Var;
        zk4 zk4Var;
        et5Var.getClass();
        uu5Var.k0(400654324);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | 3456;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            if (((Boolean) uu5Var.k(qf2.b)).booleanValue()) {
                uu5Var.i0(-1518239045);
                zk4Var = qf2.c;
            } else {
                uu5Var.i0(-1518238021);
                zk4Var = n86.f;
            }
            ea6 ea6Var = (ea6) uu5Var.k(zk4Var);
            uu5Var.r(false);
            pr9 pr9Var = pr9.q;
            if (ea6Var == null) {
                uu5Var.i0(179298311);
                L(i2 & 65534, cz2Var, et5Var, uu5Var, pr9Var, z);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    pc2Var = new oc2(z, et5Var, pr9Var, cz2Var, i);
                }
            } else {
                uu5Var.i0(179397294);
                uu5Var.r(false);
                sl8.a(null, pz5.a, null, null, ul8.N(128757415, new ob(z, et5Var, pr9Var, ea6Var, cz2Var), uu5Var), uu5Var, 24624, 13);
                j2 = 1082130432;
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = pc2Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        j2 = j;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            pc2Var = new pc2(z, et5Var, sr9Var2, j2, cz2Var, i);
            f0dVarW.d = pc2Var;
        }
    }

    public static final void e0(float f2, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iJ0 = j0(mt0Var);
        int iF0 = dbg.f0(0.65f, iJ0, -1);
        hodVar.r();
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 1) * 0.6f);
        hodVar.s(0.9f, 0.9f, 50.0f, 100.0f);
        hod.i(hodVar, -13676632, dbg.d0(-13676632), 1.3f, null, new r22(k2g.V(f2, 2, 4) * 2.4f, k2g.U(f2, 0.3f, 2) * 2.4f, (byte) 1), 24);
        dbg.C(50.0f, -30177, hodVar);
        hod.i(hodVar, -14014408, dbg.d0(-14014408), 1.4f, null, new t22((byte) 10), 24);
        hod.i(hodVar, -30177, dbg.d0(-30177), 1.3f, null, new t22((byte) 11), 24);
        hod.x(hodVar, dbg.d0(-30177), 1.2f, 0.0f, null, new t22((byte) 12), 12);
        dbg.G(hodVar, new float[]{50.0f, 19.0f, 77.0f, 28.0f, 82.0f, 52.0f, 76.0f, 64.0f, 24.0f, 64.0f, 18.0f, 52.0f, 23.0f, 28.0f}, dbg.I(-11206), 0.0f, 12);
        dbg.H(hodVar, 50.0f);
        dbg.F(hodVar, 50.0f, i, f2, -12808705, -4691438, false, false, null, 480);
        hod.x(hodVar, dbg.X(mt0Var), 0.9f, 0.9f, null, new t22((byte) 13), 8);
        float fV = k2g.V(f2, 2, 4) * 1.2f;
        float fU = k2g.U(f2, 0.35f, 2) * 1.2f;
        S(hodVar, -11206, 24.0f, 0.88f, new float[][]{new float[]{22.0f, 49.0f, 11.0f, 43.0f + fV, 19.0f, 35.0f, 7.0f, 24.0f + fU, 22.0f, 23.0f, 15.0f, 8.0f + fV, 31.0f, 15.0f, 33.0f, 0.0f + fU, 43.0f, 12.0f, 52.0f, (-2.0f) + fV, 57.0f, 12.0f, 70.0f, 2.0f + fU, 69.0f, 17.0f, 86.0f, 11.0f + fV, 79.0f, 25.0f, 93.0f, 26.0f + fU, 81.0f, 35.0f, 90.0f, 44.0f + fV, 78.0f, 49.0f, 76.0f, 37.0f, 50.0f, 33.0f, 24.0f, 37.0f}}, 96);
        dbg.Z(50.0f, 40.0f, 25.0f, 205.0f, 330.0f, 0.95f, -2878, 6, hodVar);
        hod.i(hodVar, -13676632, dbg.d0(-13676632), 1.3f, null, new t22((byte) 14), 24);
        hod.i(hodVar, -2893594, dbg.d0(-2893594), 1.2f, null, new q22((byte) 8), 24);
        hod.g(hodVar, dbg.I(-2893594), 0.0f, null, new q22((byte) 9), 6);
        hod.x(hodVar, dbg.d0(-2893594), 0.9f, 0.0f, null, new q22((byte) 10), 12);
        S(hodVar, -11206, 36.0f, 0.9f, new float[][]{new float[]{24.0f, 36.0f, 38.0f, 34.0f, 35.0f, 45.0f, 31.0f, 39.0f, 27.0f, 48.0f, 25.0f, 42.0f, 21.0f, 59.0f, 19.0f, 46.0f}, new float[]{76.0f, 36.0f, 62.0f, 34.0f, 65.0f, 45.0f, 69.0f, 39.0f, 73.0f, 48.0f, 75.0f, 42.0f, 79.0f, 59.0f, 81.0f, 46.0f}}, 96);
        float fCos = (((float) Math.cos(k2g.L(f2, 3, 4))) * 0.5f) + 0.5f;
        hod.b(hodVar, 80.0f, 74.0f, 19.0f, iJ0, 0.0f, hodVar.h(80.0f, 74.0f, 19.0f, (fCos * 0.25f) + 0.5f, iJ0), 16);
        hod.i(hodVar, -30177, dbg.d0(-30177), 1.4f, null, new q22((byte) 11), 24);
        hod.i(hodVar, mt0Var.b, dbg.X(mt0Var), 1.3f, null, new q22((byte) 16), 24);
        hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new q22((byte) 26), 6);
        float f3 = (fCos * 0.8f) + 8.4f;
        hod.b(hodVar, 80.0f, 74.0f, f3, iJ0, 0.0f, hodVar.l(78.4f, 72.0f, f3, Float.valueOf(0.0f), -1, Float.valueOf(0.3f), Integer.valueOf(iF0), Float.valueOf(0.78f), Integer.valueOf(iJ0), Float.valueOf(1.0f), Integer.valueOf(dbg.f0(0.25f, iJ0, -14018744))), 16);
        float f4 = (f2 / 6.0f) * 720.0f;
        hodVar.r();
        hodVar.n(f4, 80.0f, 74.0f);
        hod.x(hodVar, -1, 1.1f, 0.9f, null, new t22((byte) 7), 8);
        hodVar.m();
        hodVar.r();
        hodVar.n((-f4) * 0.5f, 80.0f, 74.0f);
        hodVar.s(1.0f, 0.45f, 80.0f, 74.0f);
        hod.x(hodVar, iF0, 1.3f, 0.8f, null, new l22(f3, (byte) 28), 8);
        hodVar.m();
        hodVar.m();
        u6e.c0(hodVar, 52.0f, 24.0f, i, f2);
    }

    public static final void f(ued uedVar, boolean z, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(407108909);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            if (z) {
                uu5Var.i0(-805894951);
                cz2Var.n(uedVar, pr9Var, uu5Var, Integer.valueOf((i2 & 14) | 48 | (i2 & 896)));
                uu5Var.r(false);
            } else {
                uu5Var.i0(-805999793);
                cz2Var.n(uedVar, bf3.c0(pr9Var, bf3.a0(uu5Var), false), uu5Var, Integer.valueOf(i2 & 910));
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(uedVar, z, cz2Var, i);
        }
    }

    public static final jw6 f0() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(19.0f, 6.41f, 17.59f, 5.0f);
        q6bVarE.h(12.0f, 10.59f);
        q6bVarE.h(6.41f, 5.0f);
        q6bVarE.h(5.0f, 6.41f);
        q6bVarE.h(10.59f, 12.0f);
        q6bVarE.h(5.0f, 17.59f);
        q6bVarE.h(6.41f, 19.0f);
        q6bVarE.h(12.0f, 13.41f);
        q6bVarE.h(17.59f, 19.0f);
        cg5.x(q6bVarE, 19.0f, 17.59f, 13.41f, 12.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final void g(vx5 vx5Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-474572032);
        if ((((uu5Var.g(vx5Var) ? 4 : 2) | i | 432) & 1171) == 1170 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.j0(1849434622);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = yn2.z;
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
            tl8.P(new nz((byte) 26), uu5Var, vx5Var);
            tl8.P(new nz((byte) 27), uu5Var, new qm(0));
            tl8.P(new nz((byte) 28), uu5Var, new sm(0));
            cz2Var.g(co2.a, uu5Var, 54);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(vx5Var, cz2Var, i, (byte) 16);
        }
    }

    public static final jw6 g0() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.DonutLarge", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(11.0f, 5.08f);
        q6bVar.n(2.0f);
        q6bVar.d(6.0f, 2.5f, 2.0f, 6.81f, 2.0f, 12.0f);
        q6bVar.m(4.0f, 9.5f, 9.0f, 10.0f);
        q6bVar.o(-3.08f);
        q6bVar.e(-3.0f, -0.48f, -6.0f, -3.4f, -6.0f, -6.92f);
        q6bVar.l(8.0f, 5.56f, 11.0f, 5.08f);
        q6bVar.c();
        q6bVar.j(18.97f, 11.0f);
        q6bVar.f(22.0f);
        q6bVar.e(-0.47f, -5.0f, -4.0f, -8.53f, -9.0f, -9.0f);
        q6bVar.o(3.08f);
        q6bVar.d(16.0f, 5.51f, 18.54f, 8.0f, 18.97f, 11.0f);
        q6bVar.c();
        q6bVar.j(13.0f, 18.92f);
        q6bVar.n(22.0f);
        q6bVar.e(5.0f, -0.47f, 8.53f, -4.0f, 9.0f, -9.0f);
        q6bVar.g(-3.03f);
        q6bVar.d(18.54f, 16.0f, 16.0f, 18.49f, 13.0f, 18.92f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(yth ythVar, final boolean z, final boolean z2, final iyc iycVar, final Long l, final tdb tdbVar, final boolean z3, boolean z4, final et5 et5Var, final gt5 gt5Var, final ut5 ut5Var, final et5 et5Var2, final gt5 gt5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, et5 et5Var6, uu5 uu5Var, final int i) {
        final boolean z5;
        boolean z6;
        float f2;
        boolean z7;
        yth ythVar2 = ythVar;
        et5 et5Var7 = et5Var3;
        uu5 uu5Var2 = uu5Var;
        int i2 = ythVar2.h;
        int i3 = ythVar2.i;
        long j = ythVar2.a;
        uu5Var2.k0(-895300883);
        int i4 = i | (uu5Var2.i(ythVar2) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.e(iycVar == null ? -1 : iycVar.ordinal()) ? 2048 : 1024) | (uu5Var2.g(l) ? 16384 : 8192) | (uu5Var2.i(tdbVar) ? 131072 : 65536) | (uu5Var2.h(z3) ? 1048576 : 524288) | (uu5Var2.h(z4) ? 8388608 : 4194304) | (uu5Var2.i(et5Var) ? 67108864 : 33554432) | (uu5Var2.i(gt5Var) ? 536870912 : 268435456);
        int i5 = (uu5Var2.i(ut5Var) ? 4 : 2) | (uu5Var2.i(et5Var2) ? 32 : 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | (uu5Var2.i(et5Var7) ? 2048 : 1024) | (uu5Var2.i(et5Var4) ? 16384 : 8192) | (uu5Var2.i(et5Var5) ? 131072 : 65536) | (uu5Var2.i(et5Var6) ? 1048576 : 524288);
        if (uu5Var2.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (599187 & i5) == 599186) ? false : true)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            Long lValueOf = Long.valueOf(j);
            Integer numValueOf = Integer.valueOf(i3);
            boolean zI = uu5Var2.i(ythVar2) | ((i5 & 896) == 256);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                z6 = false;
                objT = new fu2(ythVar2, gt5Var2, null, 0 == true ? 1 : 0);
                uu5Var2.t0(objT);
            } else {
                z6 = false;
            }
            jn4.i(lValueOf, numValueOf, (ut5) objT, uu5Var2);
            if (z || i3 > 0) {
                uu5Var2.i0(2074743487);
                int i6 = i4 >> 3;
                int i7 = (i4 & 126) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (i6 & 458752);
                int i8 = i4 >> 6;
                int i9 = i7 | (3670016 & i8) | (i8 & 29360128);
                int i10 = i5 << 24;
                f2 = 1.0f;
                n(ythVar2, z, iycVar, l, tdbVar, z3, et5Var, gt5Var, ut5Var, et5Var2, uu5Var2, i9 | (234881024 & i10) | (i10 & 1879048192));
                uu5Var2 = uu5Var2;
                z7 = false;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2075260505);
                uu5Var2.r(z6);
                z7 = z6;
                f2 = 1.0f;
            }
            if (z) {
                uu5Var2.i0(2075288188);
                q(et5Var4, uu5Var2, (i5 >> 12) & 14);
                uu5Var2.r(z7);
            } else {
                uu5Var2.i0(2075346809);
                uu5Var2.r(z7);
            }
            nsh.b(ythVar2.k, ythVar2.b, null, Long.valueOf(j), 0.0f, 0.0f, uu5Var2, 0, 52);
            if (z2) {
                uu5Var2.i0(2075485224);
                o(et5Var5, et5Var6, uu5Var2, (i5 >> 15) & 126);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2075563065);
                uu5Var2.r(false);
            }
            ayc.k(uu5Var2, new xj7(f2, true));
            if (i2 > 0) {
                uu5Var2.i0(2075651973);
                int i11 = ((i4 >> 18) & 112) | ((i5 >> 3) & 896);
                z5 = z4;
                et5Var7 = et5Var3;
                p(i2, i11, et5Var7, uu5Var2, z5);
                uu5Var2.r(false);
            } else {
                z5 = z4;
                et5Var7 = et5Var3;
                uu5Var2.i0(2075855705);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            et5Var4 = et5Var4;
            ythVar2 = ythVar2;
            et5Var5 = et5Var5;
            z5 = z4;
            et5Var6 = et5Var6;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final yth ythVar3 = ythVar2;
            final et5 et5Var8 = et5Var6;
            final et5 et5Var9 = et5Var5;
            final et5 et5Var10 = et5Var7;
            final et5 et5Var11 = et5Var4;
            f0dVarW.d = new ut5(z, z2, iycVar, l, tdbVar, z3, z5, et5Var, gt5Var, ut5Var, et5Var2, gt5Var2, et5Var10, et5Var11, et5Var9, et5Var8, i) { // from class: st2
                public final /* synthetic */ et5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ ut5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ et5 H;
                public final /* synthetic */ et5 I;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ iyc v;
                public final /* synthetic */ Long w;
                public final /* synthetic */ tdb x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    cz1.h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final jw6 h0() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.DragHandle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(20.0f, 9.0f);
        q6bVar.f(4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(16.0f);
        q6bVar.n(9.0f);
        q6bVar.c();
        q6bVar.j(4.0f, 15.0f);
        q6bVar.g(16.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(4.0f);
        q6bVar.n(15.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final void i(oei oeiVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1966054521);
        int i2 = (uu5Var.i(oeiVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 40.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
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
            gjg.a(ttf.d(pr9Var, 1.0f), khd.a, wl2.c(0.2f, ((pl8) uu5Var.k(sl8.a)).a.a), 0L, 0.0f, 0.0f, null, ul8.N(-893856600, new vt2(oeiVar, b2), uu5Var), uu5Var, 12582918, 120);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vt2(oeiVar, i);
        }
    }

    public static final jw6 i0() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 17.25f);
        q6bVar.n(21.0f);
        q6bVar.g(3.75f);
        q6bVar.h(17.81f, 9.94f);
        bvc.t(q6bVar, -3.75f, -3.75f, 3.0f, 17.25f);
        q6bVar.j(20.71f, 7.04f);
        q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        q6bVar.i(-2.34f, -2.34f);
        q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        q6bVar.i(-1.83f, 1.83f);
        tb2.B(q6bVar, 3.75f, 3.75f, 1.83f, -1.83f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final void j(yth ythVar, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1575501250);
        int i2 = (uu5Var.i(ythVar) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = ythVar.c;
            String str = ythVar.b;
            boolean zG = uu5Var.g(str);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = Boolean.valueOf(xcg.K0(str, "[spoiler]", true));
                uu5Var.t0(objT);
            }
            boolean zBooleanValue = ((Boolean) objT).booleanValue();
            boolean zG2 = uu5Var.g(str);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = Boolean.valueOf(edg.B0(edg.B0(str, "[spoiler]", "", true), "[/spoiler]", "", true).length() > 280);
                uu5Var.t0(objT2);
            }
            A(ythVar.o, ythVar.a, ul8.N(-1720788725, new og3(ythVar, z2, zBooleanValue, z, ((Boolean) objT2).booleanValue(), et5Var), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) ythVar, z, (Object) et5Var, i, (byte) 2);
        }
    }

    public static final int j0(mt0 mt0Var) {
        int i = mt0Var.a;
        return dbg.e0(i) < 0.25f ? dbg.f0(0.6f, i, -7362305) : i;
    }

    public static final void k(yth ythVar, boolean z, String str, w2j w2jVar, gt5 gt5Var, boolean z2, uu5 uu5Var, int i) {
        yth ythVar2;
        uu5 uu5Var2;
        zk4 zk4Var;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(1060729835);
        int i2 = i | (uu5Var3.i(ythVar) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.g(str) ? 256 : 128) | (uu5Var3.g(w2jVar) ? 2048 : 1024) | (uu5Var3.i(gt5Var) ? 16384 : 8192) | (uu5Var3.h(z2) ? 131072 : 65536);
        if (uu5Var3.Y(i2 & 1, (i2 & 74899) != 74898)) {
            oei oeiVar = ythVar.m;
            Integer num = ythVar.j;
            qg1 qg1Var = xe8.E;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z3 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarG = dtk.g(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), new z3g(8.0f, 8.0f, 8.0f, 8.0f));
            boolean z4 = (oeiVar == null || gt5Var == null) ? false : true;
            boolean zI = uu5Var3.i(oeiVar) | ((i2 & 57344) == 16384);
            Object objT = uu5Var3.T();
            if (zI || objT == a13.a) {
                objT = new tt2(oeiVar, gt5Var, (byte) 0);
                uu5Var3.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(sr9VarG, z4, null, null, (et5) objT, 14);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarQ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA2);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            i(oeiVar, uu5Var3, 0);
            ayc.k(uu5Var3, ttf.t(pr9Var, 10.0f));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, bo2VarA);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
            int iHashCode4 = Long.hashCode(uu5Var3.U);
            scb scbVarM4 = uu5Var3.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA3);
            tl8.P(e00Var2, uu5Var3, scbVarM4);
            tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF3);
            String strB = oeiVar != null ? oeiVar.b() : null;
            if (strB == null) {
                strB = cg5.l(uu5Var3, -1155846801, R.string.anonymous, uu5Var3, false);
            } else {
                uu5Var3.i0(-1155847452);
                uu5Var3.r(false);
            }
            String str2 = strB;
            zk4 zk4Var2 = sl8.a;
            t5h t5hVar = ((pl8) uu5Var3.k(zk4Var2)).b.n;
            po5 po5Var = po5.z;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110524);
            if (z) {
                uu5Var.i0(-1155834601);
                M(0, uu5Var);
            } else {
                uu5Var.i0(-1471124651);
            }
            uu5Var.r(false);
            uu5Var.r(true);
            xhd xhdVarA4 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA4);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            if (str != null) {
                uu5Var.i0(-550507121);
                zk4Var = zk4Var2;
                r4h.b(str, null, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, (i2 >> 6) & 14, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                zk4Var = zk4Var2;
                uu5Var2.i0(-550255618);
                uu5Var2.r(false);
            }
            ythVar2 = ythVar;
            zq2.a(0.0f, 0, 4, uu5Var2, leg.J0(r7, str != null ? 6.0f : 0.0f, 0.0f, 0.0f, 0.0f, 14), ythVar2.p);
            lra.x(uu5Var2, true, true, true);
            if (w2jVar == null) {
                uu5Var2.i0(-466475783);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-466475782);
                rqh.o(w2jVar, leg.J0(pr9Var, 0.0f, 0.0f, num != null ? 6.0f : 0.0f, 0.0f, 11), uu5Var2, 0);
                uu5Var2.r(false);
            }
            if (num == null) {
                uu5Var2.i0(-466312227);
                uu5Var2.r(false);
                uu5Var3 = uu5Var2;
            } else {
                uu5Var2.i0(-466312226);
                uu5Var3 = uu5Var;
                gjg.a(null, khd.b(4.0f), wl2.c(0.15f, ((pl8) uu5Var2.k(zk4Var)).a.a), 0L, 0.0f, 0.0f, null, ul8.N(-850656533, new tk(num.intValue(), (byte) 1), uu5Var2), uu5Var3, 12582912, 121);
                uu5Var3.r(false);
            }
            if (z2) {
                uu5Var3.i0(-465714701);
            } else {
                uu5Var3.i0(2063186121);
                sq2.a(ythVar2, 0.0f, uu5Var3, i2 & 14, 2);
            }
            uu5Var3.r(false);
            uu5Var3.r(true);
        } else {
            ythVar2 = ythVar;
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(ythVar2, z, str, w2jVar, gt5Var, z2, i);
        }
    }

    public static pl4 k0(xt1 xt1Var, String str) {
        String strB = jhk.b(str);
        if (strB == null || jhk.a.e(strB) || pl4.c.e(strB)) {
            return null;
        }
        return new pl4(xt1Var, str);
    }

    public static final void l(final yth ythVar, final boolean z, final boolean z2, final boolean z3, final w2j w2jVar, final iyc iycVar, final Long l, final tdb tdbVar, final boolean z4, final v2 v2Var, final boolean z5, final boolean z6, final String str, final tdb tdbVar2, final deb debVar, final tdb tdbVar3, final deb debVar2, final et5 et5Var, final et5 et5Var2, final gt5 gt5Var, final ut5 ut5Var, final et5 et5Var3, final gt5 gt5Var2, final et5 et5Var4, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, uu5 uu5Var, final int i) {
        uu5 uu5Var2 = uu5Var;
        String str2 = ythVar.f;
        uu5Var2.k0(-272312728);
        int i2 = i | (uu5Var2.i(ythVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.h(z3) ? 2048 : 1024) | (uu5Var2.g(w2jVar) ? 16384 : 8192) | (uu5Var2.e(iycVar == null ? -1 : iycVar.ordinal()) ? 131072 : 65536) | (uu5Var2.g(l) ? 1048576 : 524288) | (uu5Var2.i(tdbVar) ? 8388608 : 4194304) | (uu5Var2.h(z4) ? 67108864 : 33554432) | (uu5Var2.i(v2Var) ? 536870912 : 268435456);
        int i3 = (uu5Var2.h(z5) ? 4 : 2) | (uu5Var2.h(z6) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128) | (uu5Var2.g(tdbVar2) ? 2048 : 1024) | (uu5Var2.g(debVar) ? 16384 : 8192) | (uu5Var2.i(tdbVar3) ? 131072 : 65536) | (uu5Var2.g(debVar2) ? 1048576 : 524288) | (uu5Var2.i(et5Var) ? 8388608 : 4194304) | (uu5Var2.i(et5Var2) ? 67108864 : 33554432) | (uu5Var2.i(gt5Var) ? 536870912 : 268435456);
        int i4 = (uu5Var2.i(ut5Var) ? (char) 4 : (char) 2) | (uu5Var2.i(et5Var3) ? ' ' : (char) 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | (uu5Var2.i(et5Var4) ? (char) 2048 : (char) 1024) | (uu5Var2.i(gt5Var3) ? (char) 16384 : (char) 8192) | (uu5Var2.i(gt5Var4) ? (char) 0 : (char) 0) | (uu5Var2.i(et5Var5) ? (char) 0 : (char) 0) | (uu5Var2.i(et5Var6) ? (char) 0 : (char) 0) | (uu5Var2.i(et5Var7) ? (char) 0 : (char) 0) | (uu5Var2.i(gt5Var5) ? (char) 0 : (char) 0);
        int i5 = (uu5Var2.i(gt5Var6) ? 4 : 2) | (uu5Var2.i(gt5Var7) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            oei oeiVar = ythVar.m;
            boolean z7 = oeiVar != null && (oeiVar.e || oeiVar.f);
            boolean zG = uu5Var2.g(str2);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = str2 != null ? v0(str2) : null;
                uu5Var2.t0(objT);
            }
            String str3 = (String) objT;
            pr9 pr9Var = pr9.q;
            boolean z8 = z7;
            sr9 sr9VarF0 = leg.F0(v76.w(ttf.f(pr9Var, 1.0f), wl2.c(0.3f, ((pl8) uu5Var2.k(sl8.a)).a.r), new z3g(12.0f, 12.0f, 12.0f, 12.0f)), 14.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            int i6 = i2 & 14;
            int i7 = i2 >> 3;
            k(ythVar, z8, str3, w2jVar, gt5Var7, z3, uu5Var2, (i7 & 7168) | i6 | ((i5 << 9) & 57344) | ((i2 << 6) & 458752));
            ayc.k(uu5Var2, ttf.h(pr9Var, 10.0f));
            j(ythVar, z, et5Var, uu5Var2, (i2 & 126) | ((i3 >> 15) & 896));
            ayc.k(uu5Var2, ttf.h(pr9Var, 10.0f));
            int i8 = i2 >> 6;
            h(ythVar, z2, z3, iycVar, l, tdbVar, z4, z6, et5Var2, gt5Var, ut5Var, et5Var3, gt5Var2, et5Var4, et5Var5, et5Var6, et5Var7, uu5Var2, i6 | (i7 & 112) | (i7 & 896) | (i8 & 7168) | (i8 & 57344) | (i8 & 458752) | (i8 & 3670016) | ((i3 << 18) & 29360128) | (i3 & 234881024) | (i3 & 1879048192));
            uu5Var2 = uu5Var;
            ul8.f(z6 && (z5 || !v2Var.isEmpty()), null, qr4.d(null, 15).a(qr4.f(null, 0.0f, 3)), qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-557317670, new vt5() { // from class: qt2
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z9;
                    qt2 qt2Var = this;
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((u20) obj).getClass();
                    boolean z10 = false;
                    boolean z11 = true;
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(pr9Var2, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z12 = uu5Var3.T;
                        za7 za7Var = ci7.l0;
                        if (z12) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var3, bo2VarA2);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var3, scbVarM2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var3, numValueOf);
                        tl8.K(uu5Var3);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var3, sr9VarF2);
                        jz1.l(leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 12.0f, 7), 0.0f, wl2.c(0.2f, ((pl8) uu5Var3.k(sl8.a)).a.A), uu5Var3, 6, 2);
                        if (z5) {
                            uu5Var3.i0(-2101563962);
                            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 8.0f, 1);
                            wa9 wa9VarC = tn1.c(xe8.y, false);
                            int iHashCode3 = Long.hashCode(uu5Var3.U);
                            scb scbVarM3 = uu5Var3.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarH0);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, wa9VarC);
                            tl8.P(e00Var2, uu5Var3, scbVarM3);
                            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF3);
                            r4c.a(ttf.p(pr9Var2, 20.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var3, 384, 58);
                            uu5Var3 = uu5Var3;
                            uu5Var3.r(true);
                            uu5Var3.r(false);
                            z9 = true;
                        } else {
                            v2 v2Var2 = v2Var;
                            if (v2Var2.isEmpty()) {
                                z9 = true;
                                uu5Var3.i0(-2099330722);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-2101083586);
                                bo2 bo2VarA3 = zn2.a(new ee0(10.0f, true, new ds()), pg1Var, uu5Var3, 6);
                                int iHashCode4 = Long.hashCode(uu5Var3.U);
                                scb scbVarM4 = uu5Var3.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var3, pr9Var2);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, bo2VarA3);
                                tl8.P(e00Var2, uu5Var3, scbVarM4);
                                tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF4);
                                uu5Var3.i0(-1512687696);
                                for (Iterator it = v2Var2.iterator(); it.hasNext(); it = it) {
                                    yth ythVar2 = (yth) it.next();
                                    long j = ythVar2.a;
                                    Long lValueOf = Long.valueOf(j);
                                    tdb tdbVar4 = tdbVar2;
                                    iyc iycVar2 = (iyc) tdbVar4.get(lValueOf);
                                    Long lValueOf2 = Long.valueOf(j);
                                    boolean z13 = z10;
                                    deb debVar3 = debVar;
                                    boolean zContains = debVar3.contains(lValueOf2);
                                    Long lValueOf3 = Long.valueOf(j);
                                    boolean z14 = z11;
                                    tdb tdbVar5 = tdbVar3;
                                    v2 v2Var3 = (v2) tdbVar5.get(lValueOf3);
                                    if (v2Var3 == null) {
                                        v2Var3 = dvf.t;
                                    }
                                    Long lValueOf4 = Long.valueOf(j);
                                    deb debVar4 = debVar2;
                                    uu5 uu5Var4 = uu5Var3;
                                    cz1.F(ythVar2, 1, z2, str, iycVar2, zContains, v2Var3, debVar4.contains(lValueOf4), tdbVar4, tdbVar, l, debVar3, tdbVar5, debVar4, gt5Var3, gt5Var, ut5Var, et5Var3, gt5Var2, gt5Var4, gt5Var5, gt5Var6, gt5Var7, uu5Var4, 48);
                                    z11 = z14;
                                    z10 = z13;
                                    uu5Var3 = uu5Var4;
                                    qt2Var = this;
                                }
                                boolean z15 = z10;
                                z9 = z11;
                                lra.x(uu5Var3, z15, z9, z15);
                            }
                        }
                        uu5Var3.r(z9);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 1600518, 18);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, z3, w2jVar, iycVar, l, tdbVar, z4, v2Var, z5, z6, str, tdbVar2, debVar, tdbVar3, debVar2, et5Var, et5Var2, gt5Var, ut5Var, et5Var3, gt5Var2, et5Var4, gt5Var3, gt5Var4, et5Var5, et5Var6, et5Var7, gt5Var5, gt5Var6, gt5Var7, i) { // from class: rt2
                public final /* synthetic */ boolean A;
                public final /* synthetic */ v2 B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ String E;
                public final /* synthetic */ tdb F;
                public final /* synthetic */ deb G;
                public final /* synthetic */ tdb H;
                public final /* synthetic */ deb I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ ut5 M;
                public final /* synthetic */ et5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ et5 P;
                public final /* synthetic */ gt5 Q;
                public final /* synthetic */ gt5 R;
                public final /* synthetic */ et5 S;
                public final /* synthetic */ et5 T;
                public final /* synthetic */ et5 U;
                public final /* synthetic */ gt5 V;
                public final /* synthetic */ gt5 W;
                public final /* synthetic */ gt5 X;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ w2j w;
                public final /* synthetic */ iyc x;
                public final /* synthetic */ Long y;
                public final /* synthetic */ tdb z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    cz1.l(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void l0(float f2, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iJ0 = j0(mt0Var);
        hod.b(hodVar, 50.0f, 56.0f, 46.0f, iJ0, 0.0f, hodVar.h(50.0f, 56.0f, 46.0f, b3.d(f2, 0.12f, 0.4f, 3, 4), iJ0), 16);
        r0(f2, 6.0f, iJ0, 5, hodVar, new float[]{14.0f, 32.0f, 60.0f, 22.0f, 84.0f, -30.0f, 30.0f, 10.0f, 10.0f, 12.0f, 60.0f, 100.0f});
        hodVar.r();
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 1) * 0.6f);
        hodVar.s(0.9f, 0.9f, 50.0f, 100.0f);
        dbg.C(50.0f, -13727128, hodVar);
        hod.x(hodVar, dbg.d0(-13727128), 1.1f, 0.8f, null, new q22((byte) 28), 8);
        hod.i(hodVar, -2301976, dbg.d0(-5722432), 1.4f, null, new t22((byte) 0), 24);
        hod.g(hodVar, dbg.I(-2301976), 0.0f, null, new t22((byte) 1), 6);
        hod.x(hodVar, dbg.d0(-5722432), 0.9f, 0.9f, null, new t22((byte) 2), 8);
        dbg.G(hodVar, new float[]{50.0f, 18.0f, 79.0f, 28.0f, 85.0f, 52.0f, 78.0f, 65.0f, 22.0f, 65.0f, 15.0f, 52.0f, 21.0f, 28.0f}, dbg.I(-14000572), 3.0f, 8);
        dbg.H(hodVar, 50.0f);
        dbg.F(hodVar, 50.0f, i, f2, -13653914, -15189462, false, false, null, 480);
        hod.g(hodVar, dbg.f0(0.45f, dbg.W(mt0Var), dbg.X(mt0Var)), 0.0f, null, new t22((byte) 3), 6);
        float fV = k2g.V(f2, 2, 4) * 1.0f;
        float fU = k2g.U(f2, 0.4f, 2) * 1.0f;
        S(hodVar, -14000572, 30.0f, 0.88f, new float[][]{new float[]{23.0f, 60.0f, 12.0f, 55.0f + fV, 18.0f, 46.0f, 7.0f, 38.0f + fU, 18.0f, 32.0f, 11.0f, 19.0f + fV, 25.0f, 20.0f, 24.0f, 7.0f + fU, 36.0f, 14.0f, 42.0f, 2.0f + fV, 51.0f, 13.0f, 61.0f, 3.0f + fU, 64.0f, 15.0f, 77.0f, 9.0f + fV, 76.0f, 22.0f, 90.0f, 22.0f + fU, 82.0f, 33.0f, 93.0f, 40.0f + fV, 82.0f, 45.0f, 89.0f, 56.0f + fU, 77.0f, 60.0f, 76.0f, 46.0f, 71.0f, 38.0f, 68.0f, 47.0f, 63.0f, 37.0f, 58.0f, 45.0f, 53.0f, 35.0f, 47.0f, 46.0f, 42.0f, 36.0f, 37.0f, 45.0f, 32.0f, 37.0f, 27.0f, 51.0f}}, 64);
        hod.x(hodVar, dbg.d0(-14000572), 1.0f, 0.85f, null, new t22((byte) 4), 8);
        dbg.Z(50.0f, 41.0f, 26.0f, 210.0f, 320.0f, 0.9f, -8599654, 6, hodVar);
        hod.i(hodVar, -13727128, dbg.d0(-13727128), 1.4f, null, new t22((byte) 5), 24);
        hodVar.r();
        hodVar.s(1.35f, 1.35f, 81.0f, 56.0f);
        hod.i(hodVar, -1950917, dbg.d0(-1950917), 1.3f, null, new t22((byte) 6), 24);
        hod.i(hodVar, -2301976, dbg.d0(-5722432), 1.4f, null, new t22((byte) 8), 24);
        hod.g(hodVar, dbg.I(-2301976), 0.0f, null, new t22((byte) 9), 6);
        hod.x(hodVar, dbg.d0(-5722432), 0.9f, 0.0f, null, new q22((byte) 29), 12);
        hodVar.m();
        r0(f2, 5.0f, iJ0, 5, hodVar, new float[]{72.0f, 51.0f, 60.0f, 91.0f, 60.0f, -60.0f, 83.0f, 74.0f, 20.0f, 73.0f, 65.0f, 110.0f});
        hodVar.m();
        u6e.c0(hodVar, 50.0f, 26.0f, i, f2);
    }

    public static final void m(String str, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-749645256);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(293178641, new kp2(b2, gt5Var, str), uu5Var), uu5Var, 12582918, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lp2(str, gt5Var, et5Var, i);
        }
    }

    public static final String m0(bh3 bh3Var, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = bh3Var.a.ordinal();
        if (iOrdinal == 0) {
            i = 172280677;
            i2 = R.string.cast;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw q8k.g(172279463, uu5Var, false);
                }
                uu5Var.i0(1045867055);
                String strL = bh3Var.c;
                if (strL == null) {
                    strL = cg5.l(uu5Var, 172285413, R.string.crew, uu5Var, false);
                } else {
                    uu5Var.i0(172284979);
                    uu5Var.r(false);
                }
                uu5Var.r(false);
                return strL;
            }
            i = 172282828;
            i2 = R.string.guest_stars;
        }
        return cg5.l(uu5Var, i, i2, uu5Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r14v3, types: [uu5] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public static final void n(final yth ythVar, final boolean z, final iyc iycVar, final Long l, final tdb tdbVar, final boolean z2, final et5 et5Var, final gt5 gt5Var, final ut5 ut5Var, final et5 et5Var2, uu5 uu5Var, final int i) {
        ?? r14;
        pr9 pr9Var;
        sr9 sr9Var;
        long j;
        ?? r0;
        int i2;
        boolean z3;
        ?? r15;
        ?? r16;
        uu5 uu5Var2 = uu5Var;
        long j2 = ythVar.a;
        uu5Var2.k0(1505561265);
        int i3 = i | (uu5Var2.i(ythVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.e(iycVar == null ? -1 : iycVar.ordinal()) ? 256 : 128) | (uu5Var2.g(l) ? 2048 : 1024) | (uu5Var2.i(tdbVar) ? 16384 : 8192) | (uu5Var2.h(z2) ? 131072 : 65536) | (uu5Var2.i(et5Var) ? 1048576 : 524288) | (uu5Var2.i(gt5Var) ? 8388608 : 4194304) | (uu5Var2.i(ut5Var) ? 67108864 : 33554432) | (uu5Var2.i(et5Var2) ? 536870912 : 268435456);
        if (uu5Var2.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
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
            sr9 sr9VarG = b3.g(24.0f, 24.0f, 24.0f, 24.0f, pr9Var2);
            jy1 jy1Var = a13.a;
            if (z) {
                uu5Var2.i0(1424006471);
                Object objT = uu5Var2.T();
                Object objH = objT;
                if (objT == jy1Var) {
                    objH = tb2.h(uu5Var2);
                }
                c3a c3aVar = (c3a) objH;
                fgd fgdVarA = sfd.a(true, 24.0f, 0L, null, 252);
                vm1 vm1VarP0 = qgl.p0(l76Var, iycVar != null, et5Var);
                boolean z5 = !z2;
                boolean zI = ((i3 & 29360128) == 8388608) | uu5Var2.i(ythVar);
                Object objT2 = uu5Var2.T();
                Object obj = objT2;
                if (zI || objT2 == jy1Var) {
                    xt2 xt2Var = new xt2(gt5Var, ythVar, (byte) 4);
                    uu5Var2.t0(xt2Var);
                    obj = xt2Var;
                }
                sr9 sr9VarR = ayc.r(pr9Var2, c3aVar, fgdVarA, z5, null, null, (et5) obj, vm1VarP0, 440);
                pr9Var = pr9Var2;
                uu5Var2.r(false);
                sr9Var = sr9VarR;
            } else {
                pr9Var = pr9Var2;
                uu5Var2.i0(1424470355);
                uu5Var2.r(false);
                sr9Var = pr9Var;
            }
            sr9 sr9VarG0 = leg.G0(sr9VarG.K(sr9Var), 8.0f, 4.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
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
            if (z2) {
                uu5Var2.i0(2119063869);
                r0 = 1;
                j = j2;
                i2 = 67108864;
                z3 = false;
                r4c.a(ttf.p(pr9Var, 16.0f), ((hc2) uu5Var2.k(p6h.g)).i, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                uu5 uu5Var3 = uu5Var;
                uu5Var3.r(false);
                r15 = uu5Var3;
            } else {
                j = j2;
                r0 = 1;
                i2 = 67108864;
                z3 = false;
                uu5Var2.i0(2119284713);
                hyc.e((p7i) tdbVar.get(Long.valueOf(j)), iycVar, ythVar.i, null, uu5Var2, (i3 >> 3) & 112);
                uu5Var2.r(false);
                r15 = uu5Var2;
            }
            r15.r(r0);
            if (l == null || l.longValue() != j) {
                r15.i0(1425484427);
                r15.r(z3);
                r16 = r15;
            } else {
                r15.i0(1425222074);
                p7i p7iVar = (p7i) tdbVar.get(Long.valueOf(j));
                int i4 = ((i3 & 234881024) == i2 ? r0 : z3) | (r15.i(ythVar) ? 1 : 0);
                Object objT3 = r15.T();
                Object obj2 = objT3;
                if (i4 != 0 || objT3 == jy1Var) {
                    yt2 yt2Var = new yt2(ut5Var, ythVar, r0);
                    r15.t0(yt2Var);
                    obj2 = yt2Var;
                }
                hyc.b(iycVar, p7iVar, (gt5) obj2, et5Var2, null, uu5Var, ((i3 >> 6) & 14) | ((i3 >> 18) & 7168));
                uu5 uu5Var4 = uu5Var;
                uu5Var4.r(z3);
                r16 = uu5Var4;
            }
            r16.r(r0);
            r14 = r16;
        } else {
            uu5Var2.b0();
            r14 = uu5Var2;
        }
        f0d f0dVarW = r14.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, iycVar, l, tdbVar, z2, et5Var, gt5Var, ut5Var, et5Var2, i) { // from class: eu2
                public final /* synthetic */ ut5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ iyc u;
                public final /* synthetic */ Long v;
                public final /* synthetic */ tdb w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ gt5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1);
                    cz1.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final String n0(String str) {
        String string = str != null ? xcg.y1(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            if (edg.E0(string, "https://", true)) {
                return string;
            }
            if (edg.E0(string, "http://", true)) {
                return "https://".concat(string.substring(7));
            }
            if (edg.E0(string, "//", false)) {
                return "https:".concat(string);
            }
            if (!xcg.K0(string, "://", false)) {
                return "https://".concat(string);
            }
        }
        return null;
    }

    public static final void o(et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        et5 et5Var3;
        uu5 uu5Var2;
        uu5Var.k0(2043720677);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(et5Var2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            jhd jhdVar = khd.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(pr9Var, jhdVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            sr9 sr9VarF0 = leg.F0(ayc.p(sr9VarG, (c3a) objT, sfd.a(true, 20.0f, 0L, null, 252), false, null, null, et5Var, 28), 6.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            jw6 jw6VarS = sy1.S();
            String strD0 = ual.d0(R.string.edit, uu5Var);
            sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarS, strD0, sr9VarP, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), uu5Var, 0, 0);
            uu5Var.r(true);
            sr9 sr9VarG2 = dtk.g(pr9Var, jhdVar);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tb2.h(uu5Var);
            }
            et5Var3 = et5Var2;
            sr9 sr9VarF2 = leg.F0(ayc.p(sr9VarG2, (c3a) objT2, sfd.a(true, 20.0f, 0L, null, 252), false, null, null, et5Var2, 28), 6.0f);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarF2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            uu5Var2 = uu5Var;
            rs6.a(ez1.x(), ual.d0(R.string.delete, uu5Var), ttf.p(pr9Var, 18.0f), wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var)).a.w), uu5Var2, 0, 0);
            uu5Var2.r(true);
        } else {
            et5Var3 = et5Var2;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra0((byte) 3, i, et5Var, et5Var3);
        }
    }

    public static final void o0(god godVar, float[] fArr, float f2) {
        int length = fArr.length / 2;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i << 1;
            float f3 = fArr[i3];
            float f4 = fArr[i3 + 1];
            int i4 = (((i + length) - 1) % length) << 1;
            float f5 = f3 - fArr[i4];
            float f6 = f4 - fArr[i4 + 1];
            int i5 = (i2 % length) << 1;
            float f7 = fArr[i5] - f3;
            float f8 = fArr[i5 + 1] - f4;
            float fSqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
            if (fSqrt < 0.001f) {
                fSqrt = 0.001f;
            }
            float fSqrt2 = (float) Math.sqrt((f8 * f8) + (f7 * f7));
            float f9 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
            float fMin = Math.min(f2, fSqrt / 2.0f);
            float fMin2 = Math.min(f2, f9 / 2.0f);
            if (i == 0) {
                godVar.e(b3.B(f5, fSqrt, fMin, f3), b3.B(f6, fSqrt, fMin, f4));
            } else {
                godVar.d(b3.B(f5, fSqrt, fMin, f3), b3.B(f6, fSqrt, fMin, f4));
            }
            godVar.h(f3, f4, ((f7 / f9) * fMin2) + f3, ((f8 / f9) * fMin2) + f4);
            i = i2;
        }
        godVar.m();
    }

    public static final void p(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1817656200);
        int i3 = i2 | (uu5Var2.e(i) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            zz zzVarB = b00.b(z ? 180.0f : 0.0f, null, "arrow_rotation", null, uu5Var2, 3072, 22);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = b3.g(24.0f, 24.0f, 24.0f, 24.0f, pr9Var);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var2);
            }
            sr9 sr9VarG0 = leg.G0(ayc.p(sr9VarG, (c3a) objT, sfd.a(true, 24.0f, 0L, null, 252), false, null, null, et5Var, 28), 8.0f, 4.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            String strV = ual.V(R.plurals.reply_count, i, new Object[]{x7g.d(i)}, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strV, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
            rs6.a(qt.A(), null, aab.n0(ttf.p(pr9Var, 16.0f), ((Number) zzVarB.getValue()).floatValue()), wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), uu5Var, 48, 0);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new du2(i, z, et5Var, i2, (byte) 0);
        }
    }

    public static final String p0(m1g m1gVar) {
        m1gVar.getClass();
        m1gVar.request(Long.MAX_VALUE);
        return sqh.g(m1gVar.b(), m1gVar.b().u);
    }

    public static final void q(et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1707685833);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2);
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = b3.g(24.0f, 24.0f, 24.0f, 24.0f, pr9Var);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            sr9 sr9VarG0 = leg.G0(ayc.p(sr9VarG, (c3a) objT, sfd.a(true, 24.0f, 0L, null, 252), false, null, null, et5Var, 28), 8.0f, 4.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            jw6 jw6VarF0 = aab.f0();
            String strD0 = ual.d0(R.string.reply, uu5Var);
            sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarF0, strD0, sr9VarP, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), uu5Var, 0, 0);
            r4h.b(ual.d0(R.string.reply, uu5Var), null, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i, (byte) 7);
        }
    }

    public static boolean q0(long j, hi4 hi4Var, long j2, i41 i41Var) {
        long j3;
        hi4Var.getClass();
        i41Var.getClass();
        if (j > 0) {
            double d2 = j2 - j;
            int iOrdinal = i41Var.ordinal();
            if (iOrdinal == 0) {
                j3 = 1;
            } else if (iOrdinal == 1) {
                j3 = 7;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return false;
                }
                j3 = 30;
            }
            if (d2 > j3 * 86400000 * 1.5d && (hi4Var.c <= 0 || !e77.i(hi4Var.b, "NEEDS_CONSENT"))) {
                long j4 = hi4Var.a;
                long j5 = j2 - j4;
                if (j4 == 0 || j5 >= 21600000) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void r(defpackage.nu2 r56, defpackage.et5 r57, defpackage.gt5 r58, defpackage.gt5 r59, defpackage.uu5 r60, int r61) {
        /*
            Method dump skipped, instruction units count: 2516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz1.r(nu2, et5, gt5, gt5, uu5, int):void");
    }

    public static final void r0(final float f2, final float f3, int i, int i2, hod hodVar, final float[] fArr) {
        float f4;
        int i3;
        int iF0 = dbg.e0(i) > 0.75f ? dbg.f0(0.55f, i, -9470784) : i;
        for (final int i4 = 0; i4 < 2; i4++) {
            float fSin = (((float) Math.sin((i4 * 3.1415927f) + k2g.L(f2, i2, 4) + 0.6f)) * 0.5f) + 0.5f;
            for (int i5 = 0; i5 < 2; i5++) {
                float f5 = 0.8f;
                if (i5 == 0) {
                    i3 = iF0;
                    f4 = 2.2f;
                } else {
                    f4 = 0.8f;
                    i3 = -1;
                }
                float f6 = fSin * fSin;
                if (i5 != 0) {
                    f5 = 1.0f;
                }
                hod.x(hodVar, i3, f4, f6 * f5, null, new gt5() { // from class: w22
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        god godVar = (god) obj;
                        godVar.getClass();
                        for (int i6 = 0; i6 < 2; i6++) {
                            int i7 = i4 + (i6 << 1);
                            int i8 = i7 * 3;
                            float[] fArr2 = fArr;
                            float f7 = fArr2[i8 + 2];
                            float f8 = i7;
                            float f9 = f2;
                            float fU = (((k2g.U(f9, 0.31f * f8, 2) * 14.0f) + f7) * 3.1415927f) / 180.0f;
                            float fU2 = (k2g.U(f9, f8 * 0.2f, 3) * 1.2f) + fArr2[i8];
                            float f10 = fArr2[i8 + 1];
                            double d2 = fU;
                            float fCos = (float) Math.cos(d2);
                            float fSin2 = (float) Math.sin(d2);
                            float f11 = f3;
                            float f12 = (-fSin2) * f11 * 0.35f;
                            float f13 = fCos * f11;
                            float f14 = 0.35f * f13;
                            float f15 = fSin2 * f11;
                            godVar.e(fU2 - f13, f10 - f15);
                            float f16 = f13 * 0.2f;
                            float f17 = 0.2f * f15;
                            godVar.d((fU2 - f16) + f12, (f10 - f17) + f14);
                            godVar.d((f16 + fU2) - f12, (f17 + f10) - f14);
                            godVar.d(fU2 + f13, f10 + f15);
                        }
                        return woi.a;
                    }
                }, 8);
            }
        }
    }

    public static final void s(final v2 v2Var, final boolean z, final boolean z2, final boolean z3, final String str, final Integer num, final tdb tdbVar, final Long l, final tdb tdbVar2, final deb debVar, final tdb tdbVar3, final deb debVar2, final Long l2, final Long l3, final et5 et5Var, final gt5 gt5Var, final gt5 gt5Var2, final ut5 ut5Var, final et5 et5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final gt5 gt5Var8, final et5 et5Var3, final sr9 sr9Var, final float f2, uu5 uu5Var, final int i) {
        uu5Var.k0(-583483571);
        int i2 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | (uu5Var.g(num) ? 131072 : 65536) | (uu5Var.g(tdbVar) ? 1048576 : 524288) | (uu5Var.g(l) ? 8388608 : 4194304) | (uu5Var.i(tdbVar2) ? 67108864 : 33554432) | (uu5Var.g(debVar) ? 536870912 : 268435456);
        int i3 = (uu5Var.i(tdbVar3) ? 4 : 2) | (uu5Var.g(debVar2) ? 32 : 16) | (uu5Var.g(l2) ? 256 : 128) | (uu5Var.g(l3) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(gt5Var2) ? 1048576 : 524288) | (uu5Var.i(ut5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | (uu5Var.i(gt5Var3) ? 536870912 : 268435456);
        int i4 = (uu5Var.i(gt5Var4) ? 4 : 2) | (uu5Var.i(gt5Var5) ? 32 : 16) | (uu5Var.i(gt5Var6) ? 256 : 128) | (uu5Var.i(gt5Var7) ? 2048 : 1024) | (uu5Var.i(gt5Var8) ? 16384 : 8192) | (uu5Var.i(et5Var3) ? 131072 : 65536) | (uu5Var.g(sr9Var) ? 1048576 : 524288) | (uu5Var.d(f2) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 306783379) == 306783378 && (4793491 & i4) == 4793490) ? false : true)) {
            Object objT = uu5Var.T();
            tp4 tp4Var = tp4.q;
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(tp4Var);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(tp4Var);
                uu5Var.t0(objT2);
            }
            final e4a e4aVar2 = (e4a) objT2;
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new d6(e4aVar2, (byte) 16);
                uu5Var.t0(objT3);
            }
            int i5 = i3 << 6;
            t(do7VarA, v2Var, z2, z, l2, l3, et5Var, et5Var3, (gt5) objT3, uu5Var, ((i2 << 3) & 112) | 100663296 | (i2 & 896) | ((i2 << 6) & 7168) | (i5 & 57344) | (i5 & 458752) | (i5 & 3670016) | ((i4 << 6) & 29360128));
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            s1b s1bVar = new s1b(16.0f, 12.0f, 16.0f, 12.0f + f2 + 0.0f);
            boolean zI = uu5Var.i(v2Var) | ((i2 & 3670016) == 1048576) | ((i2 & 1879048192) == 536870912) | uu5Var.i(tdbVar3) | ((i3 & 112) == 32) | ((i2 & 57344) == 16384) | ((i2 & 7168) == 2048) | ((i2 & 458752) == 131072) | ((i2 & 29360128) == 8388608) | uu5Var.i(tdbVar2) | ((i3 & 458752) == 131072) | ((i3 & 3670016) == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 234881024) == 67108864) | ((i3 & 1879048192) == 536870912) | ((i4 & 14) == 4) | ((i4 & 112) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((i4 & 57344) == 16384) | ((i2 & 112) == 32);
            Object objT4 = uu5Var.T();
            if (zI || objT4 == jy1Var) {
                gt5 gt5Var9 = new gt5() { // from class: nt2
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        mn7 mn7Var = (mn7) obj;
                        mn7Var.getClass();
                        v52 v52Var = new v52((byte) 12);
                        v2 v2Var2 = v2Var;
                        mn7Var.u0(v2Var2.b(), new g6(v52Var, v2Var2, (byte) 14), new h6(v2Var2, (byte) 12), new cz2(802480018, true, new lu2(v2Var2, tdbVar, debVar, tdbVar3, debVar2, str, e4aVar2, z3, num, l, tdbVar2, gt5Var, gt5Var2, ut5Var, et5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, e4aVar)));
                        if (z) {
                            mn7.t0(mn7Var, "loading_more", f81.z, 2);
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(gt5Var9);
                objT4 = gt5Var9;
            }
            gk7.b(sr9VarF, do7VarA, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT4, uu5Var, 24576, 0, 1000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, z3, str, num, tdbVar, l, tdbVar2, debVar, tdbVar3, debVar2, l2, l3, et5Var, gt5Var, gt5Var2, ut5Var, et5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, et5Var3, sr9Var, f2, i) { // from class: ot2
                public final /* synthetic */ tdb A;
                public final /* synthetic */ deb B;
                public final /* synthetic */ tdb C;
                public final /* synthetic */ deb D;
                public final /* synthetic */ Long E;
                public final /* synthetic */ Long F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ gt5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ ut5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ gt5 M;
                public final /* synthetic */ gt5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ gt5 P;
                public final /* synthetic */ gt5 Q;
                public final /* synthetic */ et5 R;
                public final /* synthetic */ sr9 S;
                public final /* synthetic */ float T;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ String w;
                public final /* synthetic */ Integer x;
                public final /* synthetic */ tdb y;
                public final /* synthetic */ Long z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    cz1.s(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void s0(float f2, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iJ0 = j0(mt0Var);
        int iF0 = dbg.f0(0.6f, iJ0, -1);
        O(56.0f, f2, 13.0f, 1.05f, iJ0, hodVar);
        hodVar.r();
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 1) * 0.7f);
        hodVar.s(0.9f, 0.9f, 50.0f, 100.0f);
        dbg.C(48.0f, -31712, hodVar);
        hod.i(hodVar, -13873744, dbg.d0(-13873744), 1.3f, null, new q22((byte) 12), 24);
        hod.i(hodVar, -31712, dbg.d0(-31712), 1.3f, null, new q22((byte) 13), 24);
        dbg.H(hodVar, 48.0f);
        dbg.F(hodVar, 48.0f, i, f2, -12897466, -13751230, false, false, null, 480);
        float fV = k2g.V(f2, 2, 4) * 1.4f;
        float fU = k2g.U(f2, 0.35f, 2) * 1.4f;
        R(hodVar, -13751230, 26.0f, 0.9f, new float[][]{new float[]{23.0f, 57.0f, 5.0f, 49.0f + fV, 20.0f, 39.0f, -1.0f, 23.0f + fU, 21.0f, 23.0f, 9.0f, 3.0f + fV, 32.0f, 14.0f, 34.0f, (-4.0f) + fU, 46.0f, 11.0f, 61.0f, (-6.0f) + fV, 63.0f, 12.0f, 83.0f, 2.0f + fU, 76.0f, 21.0f, 100.0f, 22.0f + fV, 80.0f, 36.0f, 97.0f, 51.0f + fU, 78.0f, 56.0f, 76.0f, 42.0f, 71.0f, 35.0f, 68.0f, 47.0f, 63.0f, 34.0f, 58.0f, 44.0f, 54.0f, 33.0f, 48.0f, 53.0f, 43.0f, 34.0f, 37.0f, 44.0f, 32.0f, 35.0f, 26.0f, 49.0f}}, 1.0f, -15659238);
        dbg.Z(50.0f, 40.0f, 27.0f, 208.0f, 322.0f, 0.9f, -10852714, 6, hodVar);
        float fCos = (((float) Math.cos(k2g.L(f2, 3, 4))) * 0.5f) + 0.5f;
        float f3 = (1.3f * fCos) + 8.0f;
        hod.b(hodVar, 50.0f, 85.0f, 19.0f, iJ0, 0.0f, hodVar.h(50.0f, 85.0f, 19.0f, (fCos * 0.25f) + 0.55f, iJ0), 16);
        hod.g(hodVar, iF0, 0.0f, null, new l22(f2, (byte) 27), 6);
        hod.b(hodVar, 50.0f, 85.0f, f3, iJ0, 0.0f, hodVar.l(48.5f, 83.2f, f3, Float.valueOf(0.0f), -1, Float.valueOf(0.4f), Integer.valueOf(iF0), Float.valueOf(0.82f), Integer.valueOf(iJ0), Float.valueOf(1.0f), Integer.valueOf(dbg.f0(0.3f, iJ0, -14018744))), 16);
        hod.x(hodVar, -1, 0.9f, b3.d(f2, 0.45f, 0.55f, 6, 4), null, new r22(f2, f3, (byte) 2), 8);
        hod.i(hodVar, mt0Var.b, dbg.X(mt0Var), 1.3f, null, new q22((byte) 14), 24);
        hod.i(hodVar, -13873744, dbg.d0(-13873744), 1.3f, null, new q22((byte) 15), 24);
        hod.i(hodVar, mt0Var.b, dbg.X(mt0Var), 1.3f, null, new q22((byte) 17), 24);
        hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new q22((byte) 18), 6);
        hodVar.m();
        u6e.c0(hodVar, 48.0f, 26.0f, i, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v3 */
    public static final void t(do7 do7Var, v2 v2Var, boolean z, boolean z2, Long l, Long l2, et5 et5Var, et5 et5Var2, gt5 gt5Var, uu5 uu5Var, int i) {
        Object obj;
        int i2;
        Long l3;
        Long l4;
        int i3;
        uu5Var.k0(-1368200301);
        int i4 = i | (uu5Var.g(do7Var) ? 4 : 2) | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.g(l) ? 16384 : 8192) | (uu5Var.g(l2) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if ((i & 12582912) == 0) {
            obj = et5Var2;
            i4 |= uu5Var.i(obj) ? 8388608 : 4194304;
        } else {
            obj = et5Var2;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 38347923) != 38347922)) {
            int i5 = i4 & 14;
            int i6 = i4 & 29360128;
            boolean zI = ((i4 & 57344) == 16384) | uu5Var.i(v2Var) | (i5 == 4) | (i6 == 8388608);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                i2 = i4;
                Object obj2 = obj;
                l3 = l;
                kd kdVar = new kd((Object) l3, (Object) v2Var, (Object) do7Var, obj2, (ja3) null, (byte) 8);
                uu5Var.t0(kdVar);
                objT = kdVar;
            } else {
                i2 = i4;
                l3 = l;
            }
            jn4.h((ut5) objT, uu5Var, l3);
            boolean zI2 = ((458752 & i2) == 131072) | uu5Var.i(v2Var) | (i5 == 4) | (i6 == 8388608);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == jy1Var) {
                l4 = l2;
                i3 = 0;
                ha haVar = new ha(l4, v2Var, do7Var, gt5Var, et5Var2, null, (byte) 6);
                uu5Var.t0(haVar);
                objT2 = haVar;
            } else {
                l4 = l2;
                i3 = 0;
            }
            jn4.h((ut5) objT2, uu5Var, l4);
            Object[] objArr = new Object[i3];
            int i7 = ((i2 & 896) == 256 ? 1 : i3) | ((i2 & 7168) != 2048 ? i3 : 1);
            Object objT3 = uu5Var.T();
            if (i7 != 0 || objT3 == jy1Var) {
                objT3 = new pt2(z, z2, i3);
                uu5Var.t0(objT3);
            }
            v76.g(do7Var, 12, objArr, (et5) objT3, et5Var, uu5Var, i5 | 48 | ((i2 >> 6) & 57344), 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ld(do7Var, v2Var, z, z2, l, l2, et5Var, et5Var2, gt5Var, i);
        }
    }

    public static final int t0(float f2, float f3, float f4) {
        int i = (int) (((f2 + f4) + 0.0f) / ((f3 + f4) + 0.0f));
        if (i < 1) {
            return 1;
        }
        return i;
    }

    public static final void u(cv2 cv2Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        cv2Var.getClass();
        uu5Var.k0(-283504803);
        int i2 = (uu5Var.i(cv2Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            nu2 nu2Var = (nu2) zsk.B(cv2Var.q, uu5Var).getValue();
            boolean zI = uu5Var.i(cv2Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                un unVar = new un(1, cv2Var, cv2.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/comments/CommentsAction;)V", 0, (byte) 10);
                uu5Var.t0(unVar);
                objT = unVar;
            }
            r(nu2Var, et5Var, gt5Var, (gt5) ((fu5) objT), uu5Var, i2 & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jt2(cv2Var, et5Var, gt5Var, i, (byte) 2);
        }
    }

    public static final String u0(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        if (gu3.s(str)) {
            return null;
        }
        return gu3.m(str);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x0173  */
    /* JADX WARN: Code duplicated, block: B:105:0x018a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    public static final void v(final boolean z, final boolean z2, final String str, final String str2, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, String str3, uu5 uu5Var, final int i, final int i2) {
        int i3;
        String str4;
        sr9 sr9Var2;
        int i4;
        int i5;
        String str5;
        int i6;
        int i7;
        boolean z3;
        final sr9 sr9Var3;
        final String str6;
        f0d f0dVarW;
        ut5 ut5Var;
        final sr9 sr9Var4;
        final String str7;
        boolean z4;
        boolean z5;
        Object objT;
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1313780646);
        if ((i & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str4 = str;
            i3 |= uu5Var.g(str4) ? 256 : 128;
        } else {
            str4 = str;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 131072 : 65536;
        }
        int i8 = i2 & 64;
        if (i8 == 0) {
            if ((1572864 & i) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            i5 = 12582912;
            if (i4 != 0) {
                i6 = i3 | 12582912;
                i5 = 12582912;
                str5 = str3;
            } else {
                if ((i & 12582912) == 0) {
                    str5 = str3;
                    if (uu5Var.g(str5)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                } else {
                    str5 = str3;
                }
                i6 = i3;
            }
            if ((i6 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                if (i8 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (z) {
                    if ((i6 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | ((i6 & 458752) == 131072);
                    objT = uu5Var.T();
                    if (z5 || objT == a13.a) {
                        objT = new k20((byte) 3, et5Var2, z2);
                        uu5Var.t0(objT);
                    }
                    String str8 = str7;
                    str5 = str8;
                    sr9 sr9Var5 = sr9Var4;
                    qf2.a((et5) objT, sr9Var5, null, 0L, null, null, null, ul8.N(-163787725, new c62(str, str2, z2, et5Var2, et5Var, str8), uu5Var), uu5Var, ((i6 >> 15) & 112) | i5, 124);
                    sr9Var3 = sr9Var5;
                } else {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b2 = 0;
                    final String str9 = str4;
                    ut5Var = new ut5() { // from class: j43
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            int i9 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i9 | 1);
                                    cz1.v(z, z2, str9, str2, et5Var, et5Var2, sr9Var4, str7, (uu5) obj, iK, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i9 | 1);
                                    cz1.v(z, z2, str9, str2, et5Var, et5Var2, sr9Var4, str7, (uu5) obj, iK2, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            str6 = str5;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b3 = 1;
                ut5Var = new ut5() { // from class: j43
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        int i9 = i;
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i9 | 1);
                                cz1.v(z, z2, str, str2, et5Var, et5Var2, sr9Var3, str6, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i9 | 1);
                                cz1.v(z, z2, str, str2, et5Var, et5Var2, sr9Var3, str6, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i3 |= 1572864;
        sr9Var2 = sr9Var;
        i4 = i2 & 128;
        i5 = 12582912;
        if (i4 != 0) {
            i6 = i3 | 12582912;
            i5 = 12582912;
            str5 = str3;
        } else {
            if ((i & 12582912) == 0) {
                str5 = str3;
                if (uu5Var.g(str5)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            } else {
                str5 = str3;
            }
            i6 = i3;
        }
        if ((i6 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i6 & 1, z3)) {
            if (i8 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i4 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (z) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b4 = 0;
                final String str10 = str4;
                ut5Var = new ut5() { // from class: j43
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        int i9 = i;
                        switch (b5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i9 | 1);
                                cz1.v(z, z2, str10, str2, et5Var, et5Var2, sr9Var4, str7, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i9 | 1);
                                cz1.v(z, z2, str10, str2, et5Var, et5Var2, sr9Var4, str7, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                if ((i6 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | ((i6 & 458752) == 131072);
                objT = uu5Var.T();
                if (z5) {
                    objT = new k20((byte) 3, et5Var2, z2);
                    uu5Var.t0(objT);
                } else {
                    objT = new k20((byte) 3, et5Var2, z2);
                    uu5Var.t0(objT);
                }
                String str11 = str7;
                str5 = str11;
                sr9 sr9Var6 = sr9Var4;
                qf2.a((et5) objT, sr9Var6, null, 0L, null, null, null, ul8.N(-163787725, new c62(str, str2, z2, et5Var2, et5Var, str11), uu5Var), uu5Var, ((i6 >> 15) & 112) | i5, 124);
                sr9Var3 = sr9Var6;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var3 = sr9Var2;
        str6 = str5;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b5 = 1;
            ut5Var = new ut5() { // from class: j43
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b6 = b5;
                    woi woiVar = woi.a;
                    int i9 = i;
                    switch (b6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i9 | 1);
                            cz1.v(z, z2, str, str2, et5Var, et5Var2, sr9Var3, str6, (uu5) obj, iK, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i9 | 1);
                            cz1.v(z, z2, str, str2, et5Var, et5Var2, sr9Var3, str6, (uu5) obj, iK2, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final String v0(String str) {
        o37 o37VarE;
        str.getClass();
        gu3 gu3Var = gu3.a;
        if (gu3.s(str) || (o37VarE = gu3.E(str)) == null) {
            return null;
        }
        return gu3.l(uk4.d(q37.a.e().c(o37VarE)));
    }

    public static final void w(z2h z2hVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(2080741862);
        int i2 = (uu5Var.i(z2hVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            hz1.j(z2hVar, cz2Var, uu5Var, (i2 & 14) | 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ev2(z2hVar, cz2Var, i, b2);
        }
    }

    public static final String w0(int i, String str) {
        if (str.length() <= i) {
            return str;
        }
        String strX1 = xcg.x1(i, str);
        int iB1 = xcg.b1(strX1, new char[]{'.', '!', '?', '\n'}, strX1.length() - 1);
        double d2 = i;
        if (iB1 > 0.6d * d2) {
            i = iB1 + 1;
        } else {
            int iZ0 = xcg.Z0(strX1, ' ', 0, 6);
            if (iZ0 > d2 * 0.5d) {
                i = iZ0;
            }
        }
        return bjb.D(xcg.z1(xcg.x1(i, str)).toString(), "...");
    }

    public static final void x(s3h s3hVar, boolean z, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-579239002);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(s3hVar) : uu5Var.i(s3hVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            hz1.k(s3hVar, z, cz2Var, uu5Var, 8 | (i2 & 14) | (i2 & 112) | (i2 & 896));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fv2(s3hVar, z, cz2Var, i, (byte) 1);
        }
    }

    public static final void y(boolean z, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-2085676359);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 & 126;
            int i5 = i3 << 6;
            pr9 pr9Var = pr9.q;
            v(z, z2, ual.d0(R.string.delete_comment_title, uu5Var), ual.d0(R.string.delete_comment_message, uu5Var), et5Var, et5Var2, pr9Var, null, uu5Var, i4 | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 128);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pa3(z, z2, et5Var, et5Var2, sr9Var2, i);
        }
    }

    public static final rg5 y0(oyc oycVar) {
        return leg.a0(di5.b(oycVar, new p72(3, (ja3) null)));
    }

    public static final void z(cv2 cv2Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        cv2Var.getClass();
        uu5Var.k0(-1565404068);
        int i2 = (uu5Var.i(cv2Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            nu2 nu2Var = (nu2) zsk.B(cv2Var.q, uu5Var).getValue();
            boolean zI = uu5Var.i(cv2Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                un unVar = new un(1, cv2Var, cv2.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/comments/CommentsAction;)V", 0, (byte) 11);
                uu5Var.t0(unVar);
                objT = unVar;
            }
            r(nu2Var, et5Var, gt5Var, (gt5) ((fu5) objT), uu5Var, i2 & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jt2(cv2Var, et5Var, gt5Var, i, (byte) 0);
        }
    }

    public static final ea8 z0(ea8 ea8Var) {
        gu3.b.getClass();
        int i = 0;
        return tl8.A(ea8Var, new zq3(i, i, ((ez1.C(ea8Var.b()) - ez1.C(ez1.d(WeekFields.of(Locale.getDefault()).getFirstDayOfWeek().getValue()))) + 7) % 7, 3));
    }

    public abstract void x0();
}
