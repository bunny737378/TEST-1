package defpackage;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.RectF;
import android.util.Log;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f6 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ f6(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x053a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0540  */
    /* JADX WARN: Code duplicated, block: B:141:0x0542  */
    /* JADX WARN: Code duplicated, block: B:147:0x0553  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean zK;
        long j;
        String strR0;
        byte b = this.q;
        ja3 ja3Var = null;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        boolean z = false;
        z = false;
        z = false;
        boolean z2 = false;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o7g.G((zsi) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                Object[] objArr = (Object[]) obj2;
                objArr.getClass();
                String string = ((Resources) obj3).getString(iIntValue, Arrays.copyOf(objArr, objArr.length));
                string.getClass();
                return string;
            case 2:
                li liVar = (li) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
                    boolean zI = uu5Var.i(liVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == a13.a) {
                        yh yhVar = new yh(0, liVar, li.class, "retry", "retry()V", 0, (byte) 2);
                        uu5Var.t0(yhVar);
                        objT = yhVar;
                    }
                    rpe.l((et5) ((fu5) objT), null, false, null, null, null, null, ihk.c, uu5Var, 805306368, 510);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 3:
                ((ir) obj3).a(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                return woiVar;
            case 4:
                b1d b1dVarG0 = n7b.g0((RectF) obj);
                b1d b1dVarG1 = n7b.g0((RectF) obj2);
                switch (((vm4) obj3).q) {
                    case 22:
                        zK = b1dVarG0.k(b1dVarG1);
                        break;
                    default:
                        zK = b1dVarG1.a(b1dVarG0.d());
                        break;
                }
                return Boolean.valueOf(zK);
            case 5:
                h15 h15Var = (h15) obj3;
                kr4 kr4Var = (kr4) obj;
                kr4 kr4Var2 = (kr4) obj2;
                kr4 kr4Var3 = kr4.u;
                if (kr4Var == kr4Var3 && kr4Var2 == kr4Var3 && !h15Var.a.f) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 6:
                kf0 kf0Var = (kf0) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    xhd xhdVarA = uhd.a(new ee0(5.0f, true, new ds()), xe8.E, uu5Var2, 54);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    rs6.a(cs4.I(), null, ttf.p(pr9Var, 18.0f), 0L, uu5Var2, 48, 8);
                    r4h.b(o7g.l0(kf0Var, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, h7e.h0(uu5Var2), uu5Var2, 0, 24576, 114686);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 7:
                float fFloatValue = ((Float) obj2).floatValue();
                ((w04) obj).getClass();
                return Float.valueOf((((Number) ((yz) obj3).d()).floatValue() + 0.5f) * fFloatValue);
            case 8:
                xqe xqeVar = (xqe) obj3;
                jm1 jm1Var = new jm1(g63.g(((g63) obj2).a), xqeVar, (int) (((a57) obj).a & 4294967295L));
                wg4 wg4Var = new wg4();
                jm1Var.j(wg4Var);
                qw3 qw3Var = new qw3(wg4Var.a, wg4Var.b());
                jr jrVar = xqeVar.e;
                int iOrdinal = ((yqe) jrVar.i.getValue()).ordinal();
                yqe yqeVar = yqe.q;
                if (iOrdinal != 0) {
                    yqe yqeVar2 = yqe.t;
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        boolean z3 = xqeVar.d;
                        yqe yqeVar3 = yqe.u;
                        if (z3) {
                            qw3 qw3VarC = jrVar.c();
                            if (qw3VarC.c(yqeVar3) && qw3VarC.c(yqeVar2) && qw3VarC.f(yqeVar3) == qw3VarC.f(yqeVar2) && qw3Var.c(yqeVar2)) {
                                yqeVar = yqeVar2;
                            } else if (qw3Var.c(yqeVar3)) {
                                yqeVar = yqeVar3;
                            } else if (qw3Var.c(yqeVar2)) {
                                yqeVar = yqeVar2;
                            }
                        } else if (qw3Var.c(yqeVar3)) {
                            yqeVar = yqeVar3;
                        } else if (qw3Var.c(yqeVar2)) {
                            yqeVar = yqeVar2;
                        }
                    } else if (qw3Var.c(yqeVar2)) {
                        yqeVar = yqeVar2;
                    }
                }
                return new k3b(qw3Var, yqeVar);
            case 9:
                ah3 ah3Var = (ah3) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    cz1.E(ah3Var, ((pl8) uu5Var3.k(sl8.a)).b.g, ttf.d(pr9Var, 1.0f), uu5Var3, 384);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 10:
                sm1 sm1Var = (sm1) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    r4h.b(ual.d0(dm1.f(sm1Var), uu5Var4), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var4, 0, 0, 262142);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 11:
                ni2 ni2Var = (ni2) obj3;
                i53.A(ni2Var.h1(), null, null, new ki2(ni2Var, (rma) obj2, ja3Var, z ? (byte) 1 : (byte) 0), 3);
                return woiVar;
            case 12:
                jmb jmbVar = (jmb) obj;
                ((Float) obj2).getClass();
                jmbVar.getClass();
                ((vn2) obj3).j(Float.valueOf(Float.intBitsToFloat((int) (jmbVar.c >> 32))));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                euh euhVar = (euh) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    jw6 jw6VarE = lt4.E();
                    String strD0 = ual.d0(R.string.gif_add, uu5Var5);
                    sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
                    if (euhVar != null) {
                        uu5Var5.i0(-1520582555);
                        j = ((hc2) uu5Var5.k(p6h.g)).i;
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-1520469281);
                        j = ((pl8) uu5Var5.k(sl8.a)).a.s;
                        uu5Var5.r(false);
                    }
                    rs6.a(jw6VarE, strD0, sr9VarP, j, uu5Var5, 0, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 14:
                kb0 kb0Var = (kb0) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    String upperCase = xcg.q1('-', kb0Var.u, "").toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    if (upperCase.length() == 2) {
                        int i = 0;
                        while (true) {
                            if (i < upperCase.length()) {
                                char cCharAt = upperCase.charAt(i);
                                if ('A' > cCharAt || cCharAt >= '[') {
                                    strR0 = "🌐";
                                } else {
                                    i++;
                                }
                            } else {
                                ArrayList arrayList = new ArrayList(upperCase.length());
                                for (int i2 = 0; i2 < upperCase.length(); i2++) {
                                    char[] chars = Character.toChars(upperCase.charAt(i2) + 61861);
                                    chars.getClass();
                                    arrayList.add(new String(chars));
                                }
                                strR0 = ql2.R0(arrayList, "", null, null, null, 62);
                            }
                        }
                    } else {
                        strR0 = "🌐";
                    }
                    r4h.b(strR0, null, 0L, null, qt.D(18), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var6, 24576, 0, 262126);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 15:
                wv0 wv0Var = (wv0) obj;
                i4 i4Var = (i4) obj2;
                wv0Var.getClass();
                i4Var.getClass();
                ((mge) obj3).b.j(new yee(wv0Var, i4Var));
                return woiVar;
            case 16:
                ((Integer) obj2).getClass();
                yy1.C((z2h) obj3, (uu5) obj, nal.K(9));
                return woiVar;
            case 17:
                ((Integer) obj2).getClass();
                yy1.v((nj3) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 18:
                return (id5) obj3;
            case 19:
                uu5 uu5Var7 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var7.i0(666084174);
                String str = ((a0h) obj3).b;
                uu5Var7.r(false);
                return str;
            case 20:
                ((Integer) obj2).getClass();
                yy1.i((id9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                c44.f((ea6) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 22:
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                ((yj2) obj3).f(fFloatValue2);
                return woiVar;
            case 23:
                v70 v70Var = (v70) obj3;
                m64 m64Var = (m64) v70Var.u;
                pe8 pe8Var = (pe8) v70Var.q;
                ujc ujcVar = (ujc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ujcVar.getClass();
                se8 se8Var = se8.VERBOSE;
                np4 np4Var = np4.q;
                if (zBooleanValue) {
                    se8 se8Var2 = m23.a;
                    if (se8Var2.compareTo(se8Var) <= 0) {
                        Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Error syncing diagnostics file: " + ujcVar + ". Will retry the next time the SDK is initialized");
                    }
                    zj7 zj7Var = (zj7) pe8Var.t;
                    int i3 = ((SharedPreferences) zj7Var.getValue()).getInt("consecutive_failures_count", 0) + 1;
                    ((SharedPreferences) zj7Var.getValue()).edit().putInt("consecutive_failures_count", i3).apply();
                    if (i3 >= 3) {
                        if (se8Var2.compareTo(se8Var) <= 0) {
                            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Error syncing diagnostics file: " + ujcVar + ". This was the final attempt (3). Deleting diagnostics file without posting.");
                        }
                        pe8Var.G();
                        m64Var.c(e64.MAX_DIAGNOSTICS_SYNC_RETRIES_REACHED, np4Var);
                    }
                } else {
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Error syncing diagnostics file: " + ujcVar + ". Deleting diagnostics file without retrying.");
                    }
                    pe8Var.G();
                    m64Var.c(e64.CLEARING_DIAGNOSTICS_AFTER_FAILED_SYNC, np4Var);
                }
                ((AtomicBoolean) v70Var.x).set(false);
                return woiVar;
            case 24:
                ((Integer) obj2).getClass();
                ((u64) obj3).a(nal.K(1), (uu5) obj);
                return woiVar;
            case 25:
                float fFloatValue3 = ((Float) obj2).floatValue();
                ((jmb) obj).a();
                ((l1d) obj3).q = fFloatValue3;
                return woiVar;
            case 26:
                ((Integer) obj2).getClass();
                hz1.s((z9e) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 27:
                ym4 ym4Var = (ym4) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 14.0f, 9.0f);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var8, 48);
                    int iHashCode2 = Long.hashCode(uu5Var8.U);
                    scb scbVarM2 = uu5Var8.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var8, sr9VarG0);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, xhdVarA2);
                    tl8.P(akd.x, uu5Var8, scbVarM2);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF1);
                    jw6 jw6VarK = ual.K();
                    sr9 sr9VarP2 = ttf.p(pr9Var, 18.0f);
                    zk4 zk4Var = sl8.a;
                    rs6.a(jw6VarK, null, sr9VarP2, ((pl8) uu5Var8.k(zk4Var)).a.q, uu5Var8, 48, 0);
                    ayc.k(uu5Var8, ttf.t(pr9Var, 8.0f));
                    r4h.b(ual.d0(ym4Var == ym4.t ? R.string.editor_mode_advanced : R.string.editor_mode_simple, uu5Var8), null, ((pl8) uu5Var8.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var8.k(zk4Var)).b.m, uu5Var8, 1572864, 0, 131002);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 28:
                ((gt5) ((fu5) obj3)).j(new k55(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                return woiVar;
            default:
                long jLongValue = ((Long) obj).longValue();
                String str2 = (String) obj2;
                str2.getClass();
                ((ml5) obj3).f(new vk5(str2, jLongValue));
                return woiVar;
        }
    }

    public /* synthetic */ f6(Object obj, int i, byte b) {
        this.q = b;
        this.t = obj;
    }
}
