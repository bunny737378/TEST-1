package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f9g implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ f9g(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        int iOffsetByCodePoints;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l8e) obj).getClass();
                return woiVar;
            case 1:
                kag kagVar = (kag) obj;
                kagVar.getClass();
                switch (iag.a[kagVar.ordinal()]) {
                    case 1:
                        return "app_store";
                    case 2:
                        return "mac_app_store";
                    case 3:
                        return "play_store";
                    case 4:
                        return "stripe";
                    case 5:
                        return "promotional";
                    case 6:
                        return "unknown";
                    case 7:
                        return "amazon";
                    case 8:
                        return "rc_billing";
                    case 9:
                        return "external";
                    case 10:
                        return "paddle";
                    case 11:
                        return "test_store";
                    case 12:
                        return "galaxy";
                    default:
                        qp3.c();
                        return null;
                }
            case 2:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                ph4.U0(ei7Var, bbg.a, 0L, 0L, 0.0f, null, 9, 62);
                return woiVar;
            case 3:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 4:
                qgc qgcVar = (qgc) obj;
                qgcVar.getClass();
                return bjb.C(qgcVar.a, "all_");
            case 5:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 6:
                qgc qgcVar2 = (qgc) obj;
                qgcVar2.getClass();
                return bjb.C(qgcVar2.a, "my_");
            case 7:
                String str = (String) obj;
                str.getClass();
                return str;
            case 8:
                n00 n00Var = (n00) obj;
                n00Var.getClass();
                return n00Var.a(rn3.e0(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2)), new auf(false, new r8g((byte) 4)));
            case 9:
                ph1 ph1Var = (ph1) obj;
                ph1Var.getClass();
                return r1d.a(ph1Var.getClass());
            case 10:
                ((l8e) obj).getClass();
                return woiVar;
            case 11:
                fv0 fv0Var = (fv0) obj;
                fv0Var.getClass();
                return fv0Var.a;
            case 12:
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return woiVar;
            case 14:
                ((l8e) obj).getClass();
                return woiVar;
            case 15:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
            case 16:
                return Float.valueOf((((Integer) obj).intValue() * 0.05f) + 0.04f + 0.16f);
            case 17:
                int iIntValue = ((Integer) obj).intValue();
                float f = jlg.e + jlg.g + 0.0f;
                float f2 = jlg.f;
                return new cf4((f2 / 2.0f) + 0.0f + (iIntValue * f2) + 0.0f + f + 0.0f + 0.0f);
            case 18:
                ((Float) obj).getClass();
                return woiVar;
            case 19:
                ((Integer) obj).intValue();
                return j1h.a;
            case 20:
                return woiVar;
            case 21:
                m2h m2hVar = (m2h) obj;
                String str2 = m2hVar.g.t;
                long j = m2hVar.f;
                int i = h5h.c;
                int i2 = (int) (j & 4294967295L);
                if (i2 <= 0) {
                    iOffsetByCodePoints = -1;
                } else {
                    io4 io4VarF0 = c6e.f0();
                    if (io4VarF0 != null) {
                        int iB = io4VarF0.b(str2, i2 - 1);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i2 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str2, i2, -1);
                        }
                    } else if (i2 > 0) {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str2, i2, -1);
                    } else {
                        iOffsetByCodePoints = -1;
                    }
                }
                if (iOffsetByCodePoints != -1) {
                    return new n04(((int) (m2hVar.f & 4294967295L)) - iOffsetByCodePoints, 0);
                }
                return null;
            case 22:
                m2h m2hVar2 = (m2h) obj;
                String str3 = m2hVar2.g.t;
                long j2 = m2hVar2.f;
                int i3 = h5h.c;
                int iC0 = c6e.c0((int) (j2 & 4294967295L), str3);
                if (iC0 != -1) {
                    return new n04(0, iC0 - ((int) (m2hVar2.f & 4294967295L)));
                }
                return null;
            case 23:
                m2h m2hVar3 = (m2h) obj;
                Integer numE = m2hVar3.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue2 = numE.intValue();
                long j3 = m2hVar3.f;
                int i4 = h5h.c;
                return new n04(((int) (j3 & 4294967295L)) - iIntValue2, 0);
            case 24:
                m2h m2hVar4 = (m2h) obj;
                Integer numD = m2hVar4.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue3 = numD.intValue();
                long j4 = m2hVar4.f;
                int i5 = h5h.c;
                return new n04(0, iIntValue3 - ((int) (j4 & 4294967295L)));
            case 25:
                m2h m2hVar5 = (m2h) obj;
                Integer numC = m2hVar5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue4 = numC.intValue();
                long j5 = m2hVar5.f;
                int i6 = h5h.c;
                return new n04(((int) (j5 & 4294967295L)) - iIntValue4, 0);
            case 26:
                m2h m2hVar6 = (m2h) obj;
                Integer numB = m2hVar6.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue5 = numB.intValue();
                long j6 = m2hVar6.f;
                int i7 = h5h.c;
                return new n04(0, iIntValue5 - ((int) (j6 & 4294967295L)));
            case 27:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                dsa dsaVar = ((Boolean) obj2).booleanValue() ? dsa.q : dsa.t;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new r2h(dsaVar, ((Float) obj3).floatValue());
            case 28:
                return woiVar;
            default:
                return Boolean.valueOf(((b1d) obj) == null);
        }
    }
}
